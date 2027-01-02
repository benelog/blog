package net.benelog.logging;

import static net.benelog.logging.Scenario.JCL;
import static net.benelog.logging.Scenario.JUL;
import static net.benelog.logging.Scenario.LOG4J1;
import static net.benelog.logging.Scenario.LOG4J_API;
import static net.benelog.logging.Scenario.SLF4J;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/** '파사드 호출을 다른 파사드로 전달하는 연결 모듈' 절의 표 가운데 FacadeImplementationTest에 없는 조합 */
class FacadeBridgeTest {

	@Test
	@DisplayName("JCL 1.4: log4j-to-slf4j 없이 log4j-api만 추가하면 Simple Logger가 ERROR만 출력한다")
	void jclWithLog4jApiOnly() {
		var result = Scenario.run(JCL, "commons-logging", "log4j-api", "slf4j-api", "logback-classic", "logback-core");

		assertThat(result.stdout()).contains("selected=org.apache.commons.logging.impl.Log4jApiLogFactory$");
		assertThat(result.output()).doesNotContain("LOGBACK").doesNotContain("결제 승인").contains("결제 실패");
	}

	@Test
	@DisplayName("JCL 1.4: log4j-to-slf4j가 함께 있으면 SLF4J로 바로 보낸다")
	void jclWithLog4jToSlf4j() {
		var result = Scenario.run(JCL, "commons-logging", "log4j-api", "log4j-to-slf4j",
				"slf4j-api", "logback-classic", "logback-core");

		assertThat(result.stdout())
				.contains("selected=org.apache.commons.logging.impl.Slf4jLogFactory$")
				.contains("LOGBACK INFO", "결제 승인: 1");
	}

	@Test
	@DisplayName("SLF4J 1.7 - slf4j-jcl - JCL 1.2 - JUL")
	void slf4jToJcl() {
		var result = Scenario.run(SLF4J, "slf4j17-api", "slf4j17-jcl", "commons-logging12");

		assertThat(result.stdout()).contains("selected=org.slf4j.impl.JCLLoggerFactory");
		assertThat(result.stderr()).contains("JUL INFO", "결제 승인: 1");
	}

	@Test
	@DisplayName("Log4j API - log4j-to-slf4j - Logback")
	void log4jApiToSlf4j() {
		var result = Scenario.run(LOG4J_API, "log4j-api", "log4j-to-slf4j",
				"slf4j-api", "logback-classic", "logback-core");

		assertThat(result.stdout()).contains("LOGBACK INFO  app - 결제 승인: 1");
	}

	@Test
	@DisplayName("Log4j API - log4j-to-jul - JUL")
	void log4jApiToJul() {
		var result = Scenario.run(LOG4J_API, "log4j-api", "log4j-to-jul");

		assertThat(result.stderr()).contains("JUL INFO app - 결제 승인: 1");
	}

	@Test
	@DisplayName("Log4j 1.x API - log4j-over-slf4j - Logback")
	void log4j1ToSlf4j() {
		var result = Scenario.run(LOG4J1, "log4j-over-slf4j", "slf4j-api", "logback-classic", "logback-core");

		assertThat(result.stdout()).contains("LOGBACK INFO  app - 결제 승인: 1");
	}

	@Test
	@DisplayName("Log4j 1.x API - log4j-1.2-api - Log4j 2")
	void log4j1ToLog4j2() {
		var result = Scenario.run(LOG4J1, "log4j-v1-compat", "log4j-api", "log4j-core");

		assertThat(result.stdout()).contains("LOG4J2 INFO  app - 결제 승인: 1");
	}

	@Test
	@DisplayName("JUL - jul-to-slf4j - Logback: 핸들러를 등록해야 전달된다")
	void julToSlf4j() {
		String[] jars = {"jul-to-slf4j", "slf4j-api", "logback-classic", "logback-core"};

		assertThat(Scenario.main(JUL, jars).args("remove-console").run().stdout())
				.contains("LOGBACK INFO  app - 결제 승인: 1");
		assertThat(Scenario.run(JUL, jars).output())
				.contains("JUL INFO app - 결제 승인: 1").doesNotContain("LOGBACK");
	}

	@Test
	@DisplayName("JUL - log4j-jul - Log4j 2: 시스템 프로퍼티로 LogManager를 바꾼다")
	void julToLog4j2() {
		var result = Scenario.main(JUL, "log4j-jul", "log4j-api", "log4j-core")
				.jvmArgs("-Djava.util.logging.manager=org.apache.logging.log4j.jul.LogManager")
				.run();

		assertThat(result.stdout()).contains("LOG4J2 INFO  app - 결제 승인: 1");
	}

	@ParameterizedTest(name = "resetJUL={0}이면 레벨을 직접 지정한 JUL 로거의 FINE은 {1}")
	@CsvSource({"false, true", "true, false"})
	@DisplayName("LevelChangePropagator는 Logback의 레벨을 JUL에 전파한다")
	void levelChangePropagator(String resetJul, boolean explicitFine) {
		var result = Scenario.main("net.benelog.logging.jul.LevelChangePropagatorMain",
				"jul-to-slf4j", "slf4j-api", "logback-classic", "logback-core").args(resetJul).run();

		assertThat(result.stdout().lines())
				.contains("root FINE=false", "explicit FINE=" + explicitFine);
	}
}

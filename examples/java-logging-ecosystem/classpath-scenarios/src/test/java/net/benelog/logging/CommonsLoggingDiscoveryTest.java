package net.benelog.logging;

import static net.benelog.logging.Scenario.JCL;
import static org.assertj.core.api.Assertions.assertThat;

import java.io.File;
import java.nio.file.Path;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import net.benelog.logging.fork.ForkedJvm;

/** 'JCL의 LogFactory 탐색', 'Commons Logging 1.3의 Log4j API, SLF4J 지원', 'spring-jcl' 관련 절 */
class CommonsLoggingDiscoveryTest {

	private static final String IMPL = "selected=org.apache.commons.logging.impl.";
	private static final String SPRING_ADAPTER = "selected=org.apache.commons.logging.LogAdapter$";

	@ParameterizedTest(name = "{0} -> {1}")
	@CsvSource({
			"log4j-to-slf4j log4j-api slf4j-api logback-classic logback-core, Slf4jLogFactory$",
			"log4j-api log4j-core slf4j-api logback-classic logback-core, Log4jApiLogFactory$",
			"slf4j-api logback-classic logback-core, Slf4jLogFactory$",
			"'', Jdk14Logger"})
	@DisplayName("Commons Logging 1.4의 선택 순서")
	void selectionOrder(String jars, String expected) {
		var jvm = Scenario.main(JCL, "commons-logging");
		if (!jars.isEmpty()) {
			jvm.classpath(jars.split(" "));
		}

		assertThat(jvm.run().stdout()).contains(IMPL + expected);
	}

	@Test
	@DisplayName("Log4j 1.x가 있으면 1.2는 Log4j 1.x를, 1.4는 JUL을 선택한다")
	void log4j1() {
		assertThat(Scenario.run(JCL, "commons-logging12", "log4j1").stdout()).contains(IMPL + "Log4JLogger");
		assertThat(Scenario.run(JCL, "commons-logging", "log4j1").stdout()).contains(IMPL + "Jdk14Logger");
	}

	@Test
	@DisplayName("1.2는 SLF4J를 스스로 찾지 않는다")
	void version12DoesNotFindSlf4j() {
		var result = Scenario.run(JCL, "commons-logging12", "slf4j-api", "logback-classic", "logback-core");

		assertThat(result.stdout()).contains(IMPL + "Jdk14Logger");
	}

	@Test
	@DisplayName("commons-logging.properties: 1.3.5는 적용하고 spring-jcl 6.2.0은 무시한다")
	void propertiesFile() {
		Path properties = Path.of("src/scenarios/jcl-logfactoryimpl");
		String[] logback = {"slf4j-api", "logback-classic", "logback-core"};

		var commonsLogging = Scenario.main(JCL, "commons-logging135").classpath(logback).directory(properties).run();
		assertThat(commonsLogging.stderr()).contains("JUL INFO", "결제 승인: 1");

		var springJcl = Scenario.main(JCL, "spring-jcl620").classpath(logback).directory(properties).run();
		assertThat(springJcl.stdout()).contains("LOGBACK INFO", "결제 승인: 1");
	}

	@Test
	@DisplayName("spring-jcl 5.0: Logback과 log4j-api가 함께 있으면 Log4j API가 먼저 선택된다")
	void springJcl50() {
		var withLog4jApi = Scenario.run(JCL, "spring-jcl500", "log4j-api", "slf4j-api", "logback-classic", "logback-core");
		assertThat(withLog4jApi.stdout()).contains("Log4jLog").doesNotContain("LOGBACK");

		var withoutLog4jApi = Scenario.run(JCL, "spring-jcl500", "slf4j-api", "logback-classic", "logback-core");
		assertThat(withoutLog4jApi.stdout()).contains("LOGBACK INFO");
	}

	@Test
	@DisplayName("log4j-to-slf4j가 있을 때 spring-jcl 5.1.3은 Log4j API를 거치고 5.1.4부터는 SLF4J로 바로 보낸다")
	void springJcl514() {
		String[] starter = {"log4j-to-slf4j", "log4j-api", "slf4j-api", "logback-classic", "logback-core"};

		assertThat(Scenario.main(JCL, "spring-jcl513").classpath(starter).run().stdout())
				.contains(SPRING_ADAPTER + "Log4jLog", "LOGBACK INFO");
		assertThat(Scenario.main(JCL, "spring-jcl514").classpath(starter).run().stdout())
				.contains(SPRING_ADAPTER + "Slf4jLocationAwareLog", "LOGBACK INFO");
		assertThat(Scenario.main(JCL, "spring-jcl620").classpath(starter).run().stdout())
				.contains(SPRING_ADAPTER + "Slf4jLocationAwareLog", "LOGBACK INFO");
	}

	@Test
	@DisplayName("commons-logging이 먼저 로딩되어도 spring-jcl 6.2.0으로 연결되고, jar를 제거하라는 메시지가 출력된다")
	void springJclWithCommonsLogging() {
		var result = Scenario.run(JCL, "commons-logging12", "spring-jcl620",
				"slf4j-api", "logback-classic", "logback-core");

		assertThat(result.output())
				.contains(SPRING_ADAPTER)
				.containsIgnoringCase("please remove commons-logging.jar from classpath");
	}

	@Test
	@DisplayName("모듈 경로에 spring-jcl과 commons-logging을 함께 두면 패키지가 충돌한다")
	void modulePathConflict() {
		var result = Scenario.main(JCL)
				.jvmArgs("--module-path", ForkedJvm.pathOf("commons-logging135")
								+ File.pathSeparator + ForkedJvm.pathOf("spring-jcl620"),
						"--add-modules", "ALL-MODULE-PATH")
				.run();

		assertThat(result.exitCode()).isNotZero();
		assertThat(result.output()).contains("org.apache.commons.logging", "spring.jcl", "ResolutionException");
	}

	@ParameterizedTest(name = "{0} -> toString() {1}회")
	@CsvSource({
			"spring-core620 spring-jcl620, 0",
			"spring-core709 commons-logging135, 5",
			"spring-core7010 commons-logging135, 0"})
	@DisplayName("LogAccessor는 7.0.9까지의 7.0에서만 DEBUG가 꺼져 있어도 메시지를 만든다")
	void logAccessor(String jars, int expectedCount) {
		var result = Scenario.main("net.benelog.logging.spring.LogAccessorMain", jars.split(" "))
				.classpath("slf4j-api", "logback-classic", "logback-core").run();

		assertThat(result.stdout().lines()).as(result.output()).contains("toString=" + expectedCount);
	}

	@Test
	@DisplayName("LogCaptor는 log4j-slf4j2-impl이 함께 있으면 JCL 로그를 수집하지 못한다")
	void logCaptorWithCompetingProvider() {
		String main = Scenario.PACKAGE + "jcl.LogCaptorMain";
		String[] logCaptor = {"commons-logging", "slf4j-api", "logcaptor", "log4j-to-slf4j", "jul-to-slf4j", "log4j-api",
				"logback-classic", "logback-core"};

		assertThat(Scenario.run(main, logCaptor).stdout()).contains("captured=[결제 승인: 1]");

		var conflict = Scenario.main(main, "log4j-slf4j2-impl", "log4j-core").classpath(logCaptor).run();
		assertThat(conflict.exitCode()).isNotZero();
		assertThat(conflict.stderr()).contains("log4j-slf4j2-impl cannot be present with log4j-to-slf4j");
	}
}

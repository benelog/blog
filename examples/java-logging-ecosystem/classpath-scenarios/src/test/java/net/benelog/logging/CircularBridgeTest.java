package net.benelog.logging;

import static net.benelog.logging.Scenario.JCL;
import static net.benelog.logging.Scenario.JUL;
import static net.benelog.logging.Scenario.LOG4J1;
import static net.benelog.logging.Scenario.SLF4J;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** '파사드 호출을 다른 파사드로 전달하는 연결 모듈' 절에서 설명하는 순환 호출 */
class CircularBridgeTest {

	@Test
	@DisplayName("jul-to-slf4j + slf4j-jdk14: 같은 로그를 수백 번 넘게 출력한 뒤 StackOverflowError로 끝난다")
	void julAndSlf4j() {
		var result = Scenario.main(JUL, "jul-to-slf4j", "slf4j-jdk14", "slf4j-api").args("keep-console").run();

		assertThat(result.exitCode()).isNotZero();
		assertThat(result.stderr()).contains("StackOverflowError");
		assertThat(result.stderr().lines().filter(line -> line.contains("결제 승인: 1")).count()).isGreaterThan(200);
	}

	@Test
	@DisplayName("jcl-over-slf4j + slf4j-jcl: 충돌을 감지해 예외를 던진다")
	void jclAndSlf4j() {
		var result = Scenario.run(JCL, "slf4j17-jcl-over-slf4j", "slf4j17-jcl", "slf4j17-api");

		assertThat(result.exitCode()).isNotZero();
		assertThat(result.stderr())
				.contains("Detected both jcl-over-slf4j.jar AND bound slf4j-jcl.jar")
				.doesNotContain("StackOverflowError: null");
	}

	@Test
	@DisplayName("log4j-over-slf4j + slf4j-reload4j: 충돌을 감지해 예외를 던진다")
	void log4j1AndSlf4j() {
		var result = Scenario.run(LOG4J1, "log4j-over-slf4j", "slf4j-reload4j", "reload4j", "slf4j-api");

		assertThat(result.exitCode()).isNotZero();
		// slf4j-reload4j 2.0도 메시지에는 예전 모듈 이름인 slf4j-log4j12를 출력한다.
		assertThat(result.stderr()).contains("Detected both log4j-over-slf4j.jar AND bound slf4j-log4j12.jar");
	}

	@Test
	@DisplayName("log4j-to-slf4j + log4j-slf4j2-impl: 충돌을 감지해 로거를 만들 때 예외를 던진다")
	void log4jApiAndSlf4j() {
		var result = Scenario.run(SLF4J, "log4j-to-slf4j", "log4j-slf4j2-impl", "log4j-api", "slf4j-api");

		assertThat(result.exitCode()).isNotZero();
		assertThat(result.stdout()).contains("selected=org.apache.logging.slf4j.Log4jLoggerFactory");
		assertThat(result.stderr()).contains("LoggingException");
	}

	@Test
	@DisplayName("Commons Logging 1.4 + slf4j-jcl 1.7: 충돌을 감지하지 못하고 Recursive update 예외가 발생한다")
	void commonsLoggingAndSlf4jJcl() {
		var result = Scenario.run(JCL, "commons-logging", "slf4j17-jcl", "slf4j17-api");

		assertThat(result.exitCode()).isNotZero();
		assertThat(result.stderr()).contains("IllegalStateException: Recursive update");
	}

	private static final String[] THREE_MODULES = {
			"log4j-slf4j2-impl", "log4j-to-jul", "jul-to-slf4j", "log4j-api", "slf4j-api"};

	@Test
	@DisplayName("log4j-slf4j2-impl + log4j-to-jul + jul-to-slf4j: JUL을 호출하면 StackOverflowError가 발생한다")
	void threeModulesFromJul() {
		var result = Scenario.main(JUL, THREE_MODULES).args("remove-console").run();

		assertThat(result.exitCode()).isNotZero();
		assertThat(result.stderr()).contains("StackOverflowError");
	}

	@Test
	@DisplayName("log4j-slf4j2-impl + log4j-to-jul + jul-to-slf4j: SLF4J를 호출하면 예외 없이 로그만 사라진다")
	void threeModulesFromSlf4j() {
		var result = Scenario.main(SLF4J, THREE_MODULES).args("remove-console").run();

		assertThat(result.exitCode()).isZero();
		assertThat(result.stdout()).contains("finished");
		assertThat(result.output().lines()).noneMatch(line -> line.endsWith("결제 승인: 1"));
	}
}

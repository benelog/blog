package net.benelog.logging;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/** Spring Boot 기본 스타터의 로깅 구성과, 공유 ILoggerFactory를 Bean으로 등록할 때의 destroyMethod */
class SpringTest {

	private static final String BOOT = "net.benelog.logging.spring.SpringBootMain";

	@Test
	@DisplayName("Spring Boot 기본 스타터는 JCL, Log4j API, JUL, SLF4J 호출을 모두 Logback으로 모은다")
	void springBootStarter() {
		var result = Scenario.run(BOOT, "spring-boot-app");

		assertThat(result.stdout()).contains("jcl=org.apache.commons.logging.impl.Slf4jLogFactory$");
		assertThat(result.stdout().lines()).contains(
				"LOGBACK INFO  app - from JCL",
				"LOGBACK INFO  app - from Log4j API",
				"LOGBACK INFO  app - from JUL",
				"LOGBACK INFO  app - from SLF4J");
		assertThat(result.stderr()).doesNotContain("from JUL");
	}

	@Test
	@DisplayName("다른 SLF4J 구현체가 선택되면 LogbackLoggingSystem이 예외를 던진다")
	void competingProvider() {
		var result = Scenario.run(BOOT, "valfirst-slf4j-test", "spring-boot-app");

		assertThat(result.exitCode()).isNotZero();
		assertThat(result.output())
				.contains("LoggerFactory is not a Logback LoggerContext but Logback is on the classpath")
				.doesNotContain("started");
	}

	@Test
	@DisplayName("slf4j.provider로 slf4j-test를 지정해도 LogbackLoggingSystem의 검사를 통과하지 못한다")
	void explicitProvider() {
		var result = Scenario.main(BOOT, "spring-boot-app", "valfirst-slf4j-test")
				.jvmArgs("-Dslf4j.provider=com.github.valfirst.slf4jtest.TestSLF4JServiceProvider").run();

		assertThat(result.exitCode()).isNotZero();
		assertThat(result.output()).contains("LoggerFactory is not a Logback LoggerContext");
	}

	@Test
	@DisplayName("구현체가 Log4j 2이면 slf4j.provider로 slf4j-test를 지정해 Spring Boot를 기동할 수 있다")
	void explicitProviderWithLog4j2() {
		String main = "net.benelog.logging.spring.SpringBootTestLoggerMain";
		String[] jars = {"spring-boot-without-backend", "log4j-slf4j2-impl", "log4j-api", "log4j-core", "log4j-jul",
				"valfirst-slf4j-test"};

		var conflict = Scenario.run(main, jars);
		assertThat(conflict.exitCode()).isNotZero();
		assertThat(conflict.stdout()).contains("started", "selected=org.apache.logging.slf4j.Log4jLoggerFactory");
		assertThat(conflict.stderr()).contains("ClassCastException", "Log4jMDCAdapter");

		var explicit = Scenario.main(main, jars)
				.jvmArgs("-Dslf4j.provider=com.github.valfirst.slf4jtest.TestSLF4JServiceProvider").run();
		assertThat(explicit.exitCode()).as(explicit.output()).isZero();
		assertThat(explicit.stdout()).contains(
				"started", "selected=com.github.valfirst.slf4jtest.TestLoggerFactory", "events=1");
	}

	@Test
	@DisplayName("JUL 설정을 다시 읽으면 Spring Boot가 등록한 SLF4JBridgeHandler가 제거된다")
	void julBridgeRemovedByReadConfiguration() {
		var result = Scenario.run("net.benelog.logging.spring.SpringBootJulResetMain", "spring-boot-app");

		assertThat(result.stdout().lines()).contains(
				"before=org.slf4j.bridge.SLF4JBridgeHandler",
				"LOGBACK INFO  app - JUL before",
				"after=java.util.logging.ConsoleHandler");
		assertThat(result.stdout()).doesNotContain("JUL after");
		assertThat(result.stderr()).contains("JUL after");
	}

	@Test
	@DisplayName("LoggingSystem을 none으로 지정하면 검사를 피한다")
	void loggingSystemNone() {
		var result = Scenario.main(BOOT, "valfirst-slf4j-test", "spring-boot-app")
				.jvmArgs("-Dorg.springframework.boot.logging.LoggingSystem=none").run();

		assertThat(result.exitCode()).as(result.output()).isZero();
		assertThat(result.stdout()).contains("started");
	}

	@ParameterizedTest(name = "{0}: destroyMethod를 추론하면 종료 후 같은 로거 = {1}")
	@CsvSource({
			"logback-classic logback-core, true",
			"log4j-slf4j2-impl log4j-api log4j-core, false"})
	@DisplayName("destroyMethod를 비우지 않으면 Log4jLoggerFactory가 컨테이너와 함께 닫힌다")
	void sharedLoggerFactory(String jars, boolean sameLogger) {
		var result = Scenario.main("net.benelog.logging.spring.SharedLoggerFactoryMain",
				"slf4j-api", "spring-context-app").classpath(jars.split(" ")).run();

		assertThat(result.stdout().lines()).as(result.output())
				.contains("disabled=true", "inferred=" + sameLogger);
	}
}

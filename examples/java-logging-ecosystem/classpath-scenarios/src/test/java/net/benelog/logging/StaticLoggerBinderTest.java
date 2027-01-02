package net.benelog.logging;

import static net.benelog.logging.Scenario.SLF4J;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/** 'SLF4J 1.7까지의 StaticLoggerBinder' 절 */
class StaticLoggerBinderTest {

	@ParameterizedTest(name = "{0} -> {1}")
	@CsvSource({
			"logback12-classic logback12-core, ch.qos.logback.classic.LoggerContext",
			"log4j-slf4j-impl log4j-api log4j-core, org.apache.logging.slf4j.Log4jLoggerFactory",
			"lidalia-slf4j-test, uk.org.lidalia.slf4jtest.TestLoggerFactory"})
	@DisplayName("같은 이름의 StaticLoggerBinder가 모듈마다 다른 ILoggerFactory를 돌려준다")
	void loggerFactoryOfEachModule(String jars, String expected) {
		var result = Scenario.main(SLF4J, "slf4j17-api").classpath(jars.split(" ")).run();

		assertThat(result.stdout()).contains("selected=" + expected);
	}

	@Test
	@DisplayName("slf4j-test가 Logback보다 앞에 있으면 경고를 출력하고 slf4j-test를 선택한다")
	void slf4jTestFirst() {
		var result = Scenario.run(SLF4J, "slf4j17-api", "lidalia-slf4j-test", "logback12-classic", "logback12-core");

		assertThat(result.stderr().lines().filter(line -> line.startsWith("SLF4J:")).map(StaticLoggerBinderTest::hideDirectory))
				.containsExactly(
						"SLF4J: Class path contains multiple SLF4J bindings.",
						"SLF4J: Found binding in [jar:file:/.../slf4j-test-1.2.0.jar!/org/slf4j/impl/StaticLoggerBinder.class]",
						"SLF4J: Found binding in [jar:file:/.../logback-classic-1.2.13.jar!/org/slf4j/impl/StaticLoggerBinder.class]",
						"SLF4J: See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.",
						"SLF4J: Actual binding is of type [uk.org.lidalia.slf4jtest.TestLoggerFactory]");
	}

	@Test
	@DisplayName("두 jar의 순서를 바꾸면 Logback이 선택된다")
	void logbackFirst() {
		var result = Scenario.run(SLF4J, "slf4j17-api", "logback12-classic", "logback12-core", "lidalia-slf4j-test");

		assertThat(result.stdout()).contains("selected=ch.qos.logback.classic.LoggerContext");
	}

	private static String hideDirectory(String line) {
		return line.replaceAll("jar:file:/.*/([^/]+\\.jar)", "jar:file:/.../$1");
	}
}

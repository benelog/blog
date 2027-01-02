package net.benelog.logging;

import static net.benelog.logging.Scenario.JCL;
import static net.benelog.logging.Scenario.SLF4J;
import static net.benelog.logging.Scenario.SYSTEM_LOGGER;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.params.provider.Arguments.argumentSet;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/** '라이브러리 조합과 연결 모듈' 절의 표. 파사드 3개와 구현체 3개의 조합 */
class FacadeImplementationTest {

	static Stream<Arguments> combinations() {
		return Stream.of(
				argumentSet("JCL 1.4 - Log4j 2", JCL, "LOG4J2 INFO",
						List.of("commons-logging", "log4j-api", "log4j-core")),
				argumentSet("JCL 1.2 - log4j-jcl - Log4j 2", JCL, "LOG4J2 INFO",
						List.of("commons-logging12", "log4j-jcl", "log4j-api", "log4j-core")),
				argumentSet("JCL - jcl-over-slf4j - Logback", JCL, "LOGBACK INFO",
						List.of("jcl-over-slf4j", "slf4j-api", "logback-classic", "logback-core")),
				argumentSet("JCL 1.4 - Logback", JCL, "LOGBACK INFO",
						List.of("commons-logging", "slf4j-api", "logback-classic", "logback-core")),
				argumentSet("JCL 1.4 - JUL", JCL, "JUL INFO",
						List.of("commons-logging")),
				argumentSet("JCL 1.2 - JUL", JCL, "JUL INFO",
						List.of("commons-logging12")),
				argumentSet("SLF4J 2.0 - log4j-slf4j2-impl - Log4j 2", SLF4J, "LOG4J2 INFO",
						List.of("slf4j-api", "log4j-slf4j2-impl", "log4j-api", "log4j-core")),
				argumentSet("SLF4J 1.7 - log4j-slf4j-impl - Log4j 2", SLF4J, "LOG4J2 INFO",
						List.of("slf4j17-api", "log4j-slf4j-impl", "log4j-api", "log4j-core")),
				argumentSet("SLF4J - Logback", SLF4J, "LOGBACK INFO",
						List.of("slf4j-api", "logback-classic", "logback-core")),
				argumentSet("SLF4J - slf4j-jdk14 - JUL", SLF4J, "JUL INFO",
						List.of("slf4j-api", "slf4j-jdk14")),
				argumentSet("System.Logger - log4j-jpl - Log4j 2", SYSTEM_LOGGER, "LOG4J2 INFO",
						List.of("log4j-jpl", "log4j-api", "log4j-core")),
				argumentSet("System.Logger - slf4j-jdk-platform-logging - Logback", SYSTEM_LOGGER, "LOGBACK INFO",
						List.of("slf4j-jdk-platform-logging", "slf4j-api", "logback-classic", "logback-core")),
				argumentSet("System.Logger - JUL", SYSTEM_LOGGER, "JUL INFO",
						List.of()));
	}

	@ParameterizedTest
	@MethodSource("combinations")
	void connects(String mainClass, String expectedPrefix, List<String> jars) {
		var result = Scenario.run(mainClass, jars.toArray(String[]::new));

		assertThat(result.exitCode()).as(result.output()).isZero();
		assertThat(result.output().lines())
				.filteredOn(line -> line.contains("결제 승인: 1"))
				.singleElement().asString().startsWith(expectedPrefix);
	}
}

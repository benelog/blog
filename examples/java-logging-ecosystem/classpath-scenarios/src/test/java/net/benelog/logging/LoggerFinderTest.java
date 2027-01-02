package net.benelog.logging;

import static net.benelog.logging.Scenario.SYSTEM_LOGGER;
import static org.assertj.core.api.Assertions.assertThat;

import java.io.File;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import net.benelog.logging.fork.ForkedJvm;

/** 'System.Logger의 LoggerFinder 탐색' 절. LoggerFinder가 있는 구성은 FacadeImplementationTest에 있다. */
class LoggerFinderTest {

	@Test
	@DisplayName("java.logging 모듈이 없으면 INFO 이상만 System.err에 출력한다")
	void withoutJavaLoggingModule() {
		var result = Scenario.main(SYSTEM_LOGGER).jvmArgs("--limit-modules", "java.base").run();

		assertThat(result.stdout()).doesNotContain("결제 승인");
		assertThat(result.stderr()).contains("결제 승인: 1").doesNotContain("디버그 메시지");
	}

	@Test
	@DisplayName("자식 클래스로더에만 있는 연결 모듈은 발견되지 않는다")
	void bridgeInChildClassLoader() {
		String jars = Stream.of("slf4j-jdk-platform-logging", "slf4j-api", "logback-classic", "logback-core")
				.map(ForkedJvm::pathOf).collect(Collectors.joining(File.pathSeparator));

		var child = Scenario.main("net.benelog.logging.systemlogger.ChildClassLoaderMain").args(jars).run();
		var none = Scenario.run(SYSTEM_LOGGER);

		assertThat(child.exitCode()).as(child.output()).isZero();
		assertThat(child.stdout().strip()).doesNotContain("slf4j")
				.isEqualTo(none.stdout().lines().findFirst().orElseThrow());
	}
}

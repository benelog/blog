package example;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import net.benelog.logging.fork.ForkedJvm;

/** 'Java 표준 API ServiceLoader의 동작 방식' 절 */
class ServiceLoaderTest {

	@Test
	@DisplayName("provider와 등록 파일이 클래스패스에 있으면 찾아서 호출한다")
	void providerOnClasspath() {
		var result = ForkedJvm.main("example.app.Main").classpath("app", "api", "console").run();

		assertThat(result.exitCode()).isZero();
		assertThat(result.stdout().lines())
				.containsExactly("example.console.ConsoleLogWriter", "[console] hello");
	}

	@Test
	@DisplayName("provider를 클래스패스에서 빼면 아무것도 출력하지 않고 끝난다")
	void noProvider() {
		var result = ForkedJvm.main("example.app.Main").classpath("app", "api").run();

		assertThat(result.exitCode()).isZero();
		assertThat(result.output()).isEmpty();
	}
}

package net.benelog.logging;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import net.benelog.logging.fork.ForkedJvm;

/** 'JUL의 FileHandler와 크기 기준 로테이션' 절 */
class JulFileHandlerTest {

	@TempDir
	Path directory;

	@Test
	@DisplayName("1000바이트마다 새 파일로 바꾸고 최근 파일 3개만 유지한다")
	void rotation() throws IOException {
		Files.createDirectory(directory.resolve("logs"));
		var result = run("logging.properties");

		assertThat(result.exitCode()).as(result.output()).isZero();
		try (Stream<Path> files = Files.list(directory.resolve("logs"))) {
			assertThat(files.map(file -> file.getFileName().toString()).filter(name -> name.endsWith(".log")))
					.containsExactlyInAnyOrder("app.0.log", "app.1.log", "app.2.log");
		}
		assertThat(log(0)).contains("message 100", "IllegalStateException: 잔액 부족", "\tat ");
		assertThat(log(2)).doesNotContain("message 1\n");
		assertThat(firstNumber(log(2))).isLessThan(firstNumber(log(1)));
		assertThat(Files.size(directory.resolve("logs/app.1.log"))).isBetween(1000L, 1050L);
		assertThat(log(1).lines().findFirst().orElseThrow().length()).isBetween(35, 45);
	}

	@Test
	@DisplayName("formatter를 지정하지 않으면 XML로 기록한다")
	void defaultFormatter() throws IOException {
		Files.createDirectory(directory.resolve("logs"));
		run("without-formatter.properties");

		assertThat(log(0)).contains("<?xml", "<message>결제 실패</message>");
	}

	@Test
	@DisplayName("format에서 %6$s를 빠뜨리면 예외가 기록되지 않는다")
	void formatWithoutThrowable() throws IOException {
		Files.createDirectory(directory.resolve("logs"));
		run("without-throwable.properties");

		assertThat(log(0)).contains("결제 실패").doesNotContain("잔액 부족");
	}

	@Test
	@DisplayName("logs 디렉터리가 없으면 NoSuchFileException이 발생한다")
	void missingDirectory() {
		var result = run("logging.properties");

		assertThat(result.stderr()).contains("java.nio.file.NoSuchFileException");
		assertThat(directory.resolve("logs")).doesNotExist();
	}

	private ForkedJvm.Result run(String config) {
		Path file = Path.of("src/scenarios/jul", config).toAbsolutePath();
		return ForkedJvm.main("net.benelog.logging.jul.FileHandlerMain").classpath("app")
				.jvmArgs("-Djava.util.logging.config.file=" + file)
				.workingDirectory(directory).run();
	}

	private String log(int generation) throws IOException {
		return Files.readString(directory.resolve("logs/app." + generation + ".log"));
	}

	private static int firstNumber(String log) {
		return Integer.parseInt(log.lines().findFirst().orElseThrow().replaceAll(".*message ", ""));
	}
}

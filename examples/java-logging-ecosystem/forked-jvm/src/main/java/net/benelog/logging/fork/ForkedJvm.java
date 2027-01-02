package net.benelog.logging.fork;

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 클래스패스를 직접 지정해 별도 JVM에서 main 클래스를 실행한다.
 * 클래스패스는 Gradle이 시스템 프로퍼티 {@code classpath.<이름>}으로 전달한 경로의 이름을 순서대로 나열해 지정한다.
 */
public final class ForkedJvm {

	private static final long TIMEOUT_SECONDS = 60;

	private final String mainClass;
	private final List<String> classpath = new ArrayList<>();
	private final List<String> jvmArgs = new ArrayList<>();
	private final List<String> args = new ArrayList<>();
	private Path workingDirectory = Path.of("").toAbsolutePath();

	private ForkedJvm(String mainClass) {
		this.mainClass = mainClass;
	}

	public static ForkedJvm main(String mainClass) {
		return new ForkedJvm(mainClass);
	}

	/** Gradle이 전달한 이름을 실제 경로로 바꾼다. */
	public static String pathOf(String name) {
		String path = System.getProperty("classpath." + name);
		if (path == null) {
			throw new IllegalArgumentException("등록되지 않은 클래스패스 이름: " + name);
		}
		return path;
	}

	public ForkedJvm classpath(String... names) {
		Arrays.stream(names).map(ForkedJvm::pathOf).forEach(classpath::add);
		return this;
	}

	public ForkedJvm directory(Path directory) {
		if (!Files.isDirectory(directory)) {
			throw new IllegalArgumentException("없는 디렉터리: " + directory.toAbsolutePath());
		}
		classpath.add(directory.toAbsolutePath().toString());
		return this;
	}

	public ForkedJvm jvmArgs(String... values) {
		jvmArgs.addAll(List.of(values));
		return this;
	}

	public ForkedJvm args(String... values) {
		args.addAll(List.of(values));
		return this;
	}

	public ForkedJvm workingDirectory(Path directory) {
		this.workingDirectory = directory;
		return this;
	}

	public Result run() {
		List<String> command = new ArrayList<>();
		command.add(Path.of(System.getProperty("java.home"), "bin", "java").toString());
		// 로캘과 콘솔 인코딩에 따라 출력이 달라지지 않게 한다.
		command.addAll(List.of("-Duser.language=en", "-Duser.country=US",
				"-Dfile.encoding=UTF-8", "-Dstdout.encoding=UTF-8", "-Dstderr.encoding=UTF-8"));
		command.addAll(jvmArgs);
		command.add("-cp");
		command.add(classpath.stream().collect(Collectors.joining(File.pathSeparator)));
		command.add(mainClass);
		command.addAll(args);
		try {
			return execute(command);
		} catch (IOException e) {
			throw new UncheckedIOException(e);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			throw new IllegalStateException(e);
		}
	}

	private Result execute(List<String> command) throws IOException, InterruptedException {
		Path stdout = Files.createTempFile("forked-jvm", ".out");
		Path stderr = Files.createTempFile("forked-jvm", ".err");
		try {
			Process process = new ProcessBuilder(command)
					.directory(workingDirectory.toFile())
					.redirectOutput(stdout.toFile())
					.redirectError(stderr.toFile())
					.start();
			if (!process.waitFor(TIMEOUT_SECONDS, TimeUnit.SECONDS)) {
				process.destroyForcibly().waitFor();
				throw new IllegalStateException(TIMEOUT_SECONDS + "초 안에 끝나지 않음: " + mainClass);
			}
			return new Result(process.exitValue(), Files.readString(stdout), Files.readString(stderr));
		} finally {
			Files.deleteIfExists(stdout);
			Files.deleteIfExists(stderr);
		}
	}

	public record Result(int exitCode, String stdout, String stderr) {

		/** 표준 출력과 표준 오류를 이어 붙인 문자열 */
		public String output() {
			return stdout + stderr;
		}
	}
}

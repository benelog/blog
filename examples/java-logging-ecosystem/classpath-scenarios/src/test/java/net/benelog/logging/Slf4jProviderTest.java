package net.benelog.logging;

import static net.benelog.logging.Scenario.SLF4J;
import static org.assertj.core.api.Assertions.assertThat;

import java.io.File;
import java.io.IOException;
import java.lang.module.ModuleDescriptor;
import java.lang.module.ModuleFinder;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.jar.JarFile;
import java.util.stream.Collectors;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import net.benelog.logging.fork.ForkedJvm;

/** 'SLF4J 2.0의 ServiceLoader 탐색' 절 */
class Slf4jProviderTest {

	private static final String SERVICE = "org.slf4j.spi.SLF4JServiceProvider";
	private static final String LOGBACK_PROVIDER = "ch.qos.logback.classic.spi.LogbackServiceProvider";

	@Test
	@DisplayName("logback-classic의 등록 파일에는 LogbackServiceProvider가 있다")
	void registrationFile() throws IOException {
		try (JarFile jar = new JarFile(ForkedJvm.pathOf("logback-classic"))) {
			var entry = jar.getEntry("META-INF/services/" + SERVICE);
			assertThat(new String(jar.getInputStream(entry).readAllBytes()).strip()).isEqualTo(LOGBACK_PROVIDER);
		}
	}

	@Test
	@DisplayName("두 jar의 module-info는 uses와 provides로 같은 관계를 선언한다")
	void moduleInfo() {
		assertThat(descriptor("slf4j-api").uses()).contains(SERVICE);
		assertThat(descriptor("logback-classic").provides())
				.anyMatch(provides -> provides.service().equals(SERVICE)
						&& provides.providers().contains(LOGBACK_PROVIDER));
	}

	private static ModuleDescriptor descriptor(String jar) {
		return ModuleFinder.of(Path.of(ForkedJvm.pathOf(jar))).findAll().iterator().next().descriptor();
	}

	@Test
	@DisplayName("provider가 둘 이상이면 모두 출력하고 첫 번째를 사용한다")
	void multipleProviders() {
		var logbackFirst = Scenario.run(SLF4J, "slf4j-api", "logback-classic", "logback-core", "slf4j-jdk14");
		assertThat(logbackFirst.stdout()).contains("selected=ch.qos.logback.classic.LoggerContext");
		assertThat(logbackFirst.stderr().lines().filter(line -> line.contains("Found provider"))).hasSize(2);

		var jdk14First = Scenario.run(SLF4J, "slf4j-api", "slf4j-jdk14", "logback-classic", "logback-core");
		assertThat(jdk14First.stdout()).contains("selected=org.slf4j.jul.JDK14LoggerFactory");
	}

	@Test
	@DisplayName("provider가 없으면 경고를 출력하고 NOP 구현으로 동작한다")
	void noProvider() {
		var result = Scenario.run(SLF4J, "slf4j-api");

		assertThat(result.exitCode()).isZero();
		assertThat(result.stdout()).contains("selected=org.slf4j.helpers.NOPLoggerFactory");
		assertThat(result.stderr()).contains("No SLF4J providers were found").doesNotContain("결제 승인");
	}

	@Test
	@DisplayName("1.7용 StaticLoggerBinder는 위치만 출력하고 무시한다")
	void ignoresStaticLoggerBinder() {
		var result = Scenario.run(SLF4J, "slf4j-api", "logback12-classic", "logback12-core");

		assertThat(result.stdout()).contains("selected=org.slf4j.helpers.NOPLoggerFactory");
		assertThat(result.stderr()).contains("Ignoring binding found at", "logback-classic-1.2.13.jar");
	}

	@Test
	@DisplayName("slf4j.provider를 지정하면 탐색을 건너뛰고 그 provider를 사용한다")
	void explicitProvider() {
		var result = Scenario.main(SLF4J, "slf4j-api", "logback-classic", "logback-core", "valfirst-slf4j-test")
				.jvmArgs("-Dslf4j.provider=com.github.valfirst.slf4jtest.TestSLF4JServiceProvider")
				.run();

		assertThat(result.stdout()).contains("selected=com.github.valfirst.slf4jtest.TestLoggerFactory");
		assertThat(result.stderr()).doesNotContain("Found provider");
	}

	@Test
	@DisplayName("slf4j.provider의 클래스를 로딩하지 못하면 ServiceLoader 탐색으로 넘어간다")
	void explicitProviderNotFound() {
		var result = Scenario.main(SLF4J, "slf4j-api", "logback-classic", "logback-core")
				.jvmArgs("-Dslf4j.provider=example.MissingProvider")
				.run();

		assertThat(result.stderr()).contains("example.MissingProvider");
		assertThat(result.stdout()).contains("selected=ch.qos.logback.classic.LoggerContext");
	}

	private static final String INJECTED_TEST_LOGGER = Scenario.PACKAGE + "slf4j.InjectedTestLoggerMain";

	@ParameterizedTest(name = "{1}이 선택되었을 때")
	@CsvSource({
			"logback-classic logback-core, LogbackMDCAdapter",
			"log4j-slf4j2-impl log4j-api log4j-core, Log4jMDCAdapter"})
	@DisplayName("slf4j-test의 로거는 다른 구현체가 선택되면 MDC 어댑터가 맞지 않아 ClassCastException을 던진다")
	void slf4jTestWithOtherProvider(String provider, String mdcAdapter) {
		var conflict = Scenario.main(INJECTED_TEST_LOGGER, "slf4j-api")
				.classpath(provider.split(" ")).classpath("valfirst-slf4j-test").run();
		assertThat(conflict.exitCode()).isNotZero();
		assertThat(conflict.stderr()).contains("ClassCastException", mdcAdapter);

		var explicit = Scenario.main(INJECTED_TEST_LOGGER, "slf4j-api")
				.classpath(provider.split(" ")).classpath("valfirst-slf4j-test")
				.jvmArgs("-Dslf4j.provider=com.github.valfirst.slf4jtest.TestSLF4JServiceProvider").run();
		assertThat(explicit.stdout()).contains("events=1");
	}

	@Test
	@DisplayName("slf4j-test만 있으면 직접 만든 TestLoggerFactory가 정상으로 동작한다")
	void slf4jTestOnly() {
		var result = Scenario.run(INJECTED_TEST_LOGGER, "slf4j-api", "valfirst-slf4j-test");

		assertThat(result.stdout()).contains("events=1");
	}

	@Test
	@DisplayName("구현체는 LoggerFactory를 로딩한 클래스로더마다 하나씩 선택된다")
	void providerPerClassLoader() {
		var result = Scenario.main(Scenario.PACKAGE + "slf4j.TwoClassLoadersMain")
				.args(paths("slf4j-api", "logback-classic", "logback-core"), paths("slf4j-api", "valfirst-slf4j-test"))
				.run();

		assertThat(result.stdout().lines()).containsExactly(
				"selected=ch.qos.logback.classic.LoggerContext",
				"selected=com.github.valfirst.slf4jtest.TestLoggerFactory");
	}

	private static String paths(String... names) {
		return Arrays.stream(names).map(ForkedJvm::pathOf).collect(Collectors.joining(File.pathSeparator));
	}

	@Test
	@DisplayName("logback-test.xml이 있으면 logback.xml보다 먼저 사용한다")
	void logbackTestXmlFirst() {
		var result = Scenario.main(SLF4J, "slf4j-api", "logback-classic", "logback-core")
				.directory(Path.of("src/scenarios/logback-test")).run();

		assertThat(result.stdout()).contains("LOGBACK-TEST INFO");
	}

	@Test
	@DisplayName("Logback이 직접 읽은 설정 파일에서 appender 이름이 틀리면 경고를 콘솔에 출력한다")
	void wrongAppenderRefPrinted() {
		var result = Scenario.main(SLF4J, "slf4j-api", "logback-classic", "logback-core")
				.directory(Path.of("src/scenarios/logback-wrong-ref")).run();

		assertThat(result.stdout()).contains("Appender named [CONSOL] could not be found");
	}
}

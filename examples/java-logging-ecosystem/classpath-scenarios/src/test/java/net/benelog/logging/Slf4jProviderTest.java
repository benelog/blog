package net.benelog.logging;

import static net.benelog.logging.Scenario.SLF4J;
import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.lang.module.ModuleDescriptor;
import java.lang.module.ModuleFinder;
import java.nio.file.Path;
import java.util.jar.JarFile;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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

	@Test
	@DisplayName("slf4j-test의 로거는 Logback이 선택되면 MDC 어댑터가 맞지 않아 ClassCastException을 던진다")
	void slf4jTestWithLogback() {
		String main = Scenario.PACKAGE + "slf4j.InjectedTestLoggerMain";
		String[] logbackFirst = {"slf4j-api", "logback-classic", "logback-core", "valfirst-slf4j-test"};

		var conflict = Scenario.run(main, logbackFirst);
		assertThat(conflict.exitCode()).isNotZero();
		assertThat(conflict.stderr()).contains("ClassCastException", "LogbackMDCAdapter");

		var explicit = Scenario.main(main, logbackFirst)
				.jvmArgs("-Dslf4j.provider=com.github.valfirst.slf4jtest.TestSLF4JServiceProvider").run();
		assertThat(explicit.stdout()).contains("events=1");

		var withoutLogback = Scenario.run(main, "slf4j-api", "valfirst-slf4j-test");
		assertThat(withoutLogback.stdout()).contains("events=1");
	}
}

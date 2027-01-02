subprojects {
	apply(plugin = "java-library")

	extensions.configure<JavaPluginExtension> {
		toolchain {
			languageVersion.set(JavaLanguageVersion.of(25))
		}
	}

	tasks.withType<JavaCompile>().configureEach {
		options.encoding = "UTF-8"
	}

	dependencies {
		"testImplementation"(rootProject.libs.junit.jupiter)
		"testImplementation"(rootProject.libs.assertj.core)
		"testRuntimeOnly"(rootProject.libs.junit.platform.launcher)
	}

	tasks.withType<Test>().configureEach {
		useJUnitPlatform()
		testLogging {
			events("passed", "failed", "skipped")
			exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
		}
	}
}

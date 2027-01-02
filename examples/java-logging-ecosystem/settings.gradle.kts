rootProject.name = "java-logging-ecosystem"

include("forked-jvm", "service-loader", "classpath-scenarios", "logger-injection")
include("log-testing:slf4j-test", "log-testing:logback", "log-testing:log4j2", "log-testing:jul", "log-testing:jcl")

dependencyResolutionManagement {
	repositories {
		mavenCentral()
	}
}

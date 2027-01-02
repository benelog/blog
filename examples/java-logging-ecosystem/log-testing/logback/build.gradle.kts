dependencies {
	implementation(libs.slf4j.api)
	implementation(libs.logback.classic)
	testImplementation(libs.logcaptor)
	testImplementation(libs.spring.boot.test)
	testImplementation(libs.logunit.core)
	testRuntimeOnly(libs.logunit.logback)
}

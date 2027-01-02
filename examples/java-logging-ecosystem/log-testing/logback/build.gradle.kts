dependencies {
	implementation(libs.slf4j.api)
	implementation(libs.logback.classic)
	testImplementation(libs.logcaptor)
	testImplementation(libs.spring.boot.test)
	testImplementation(libs.logunit.core)
	testRuntimeOnly(libs.logunit.logback)
}

tasks.test {
	// LogCaptor가 바꾼 JUL 설정이 다른 테스트에 영향을 주지 않도록 테스트 클래스마다 JVM을 따로 실행한다.
	forkEvery = 1
}

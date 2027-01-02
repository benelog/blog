dependencies {
	testImplementation(libs.spring.boot.test)
	implementation(libs.log4j.api)
	runtimeOnly(libs.log4j.core)
	testImplementation(libs.log4j.core.test)
	testImplementation(libs.logunit.core)
	testRuntimeOnly(libs.logunit.log4j2)
}

tasks.test {
	// @LoggerContextSource는 LoggerContext를 새로 만든다. 정적 필드의 로거는 처음 연결된 LoggerContext를
	// 계속 사용하므로, 테스트 클래스마다 JVM을 따로 실행한다.
	forkEvery = 1
}

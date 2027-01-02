dependencies {
	implementation(libs.commons.logging)
	testImplementation(libs.logcaptor)
}

tasks.test {
	// 시스템 프로퍼티와 JCL의 팩토리 캐시가 섞이지 않도록 테스트 클래스마다 JVM을 따로 실행한다.
	forkEvery = 1
}

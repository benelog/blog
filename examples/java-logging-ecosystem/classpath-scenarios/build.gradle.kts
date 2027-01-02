dependencies {
	// 실행할 때의 jar는 테스트가 시나리오마다 따로 지정하므로 컴파일에만 사용한다.
	compileOnly(libs.commons.logging)
	compileOnly(libs.slf4j.api)
	compileOnly(libs.jul.to.slf4j)
	compileOnly(libs.logback.classic)
	compileOnly(libs.log4j.api)
	compileOnly(libs.log4j1)
	compileOnly(libs.logcaptor)
	compileOnly(libs.spring.boot.starter)
	compileOnly(libs.valfirst.slf4j.test)

	testImplementation(project(":forked-jvm"))
}

// libs.versions.toml의 라이브러리를 전이 의존성 없이 jar 하나씩 준비한다.
// 테스트는 "logback-classic"처럼 카탈로그의 이름으로 필요한 jar를 모두 나열한다.
val catalog = extensions.getByType<VersionCatalogsExtension>().named("libs")
val classpathEntries: MutableMap<String, FileCollection> = catalog.libraryAliases.associateTo(mutableMapOf()) { alias ->
	val jar = configurations.detachedConfiguration(dependencies.create(catalog.findLibrary(alias).get().get()))
	jar.isTransitive = false
	alias.replace('.', '-') to jar
}

// 전이 의존성까지 필요한 구성
fun withTransitives(alias: String, vararg excludedGroups: String): FileCollection {
	val files = configurations.detachedConfiguration(dependencies.create(catalog.findLibrary(alias).get().get()))
	excludedGroups.forEach { files.exclude(mapOf("group" to it)) }
	return files
}
classpathEntries["spring-boot-app"] = withTransitives("spring.boot.starter")
// Logback과 Log4j 모듈을 제외한 구성. 테스트에서 구현체를 따로 추가한다.
classpathEntries["spring-boot-without-backend"] =
	withTransitives("spring.boot.starter", "ch.qos.logback", "org.apache.logging.log4j")
classpathEntries["spring-context-app"] = withTransitives("spring.context")
classpathEntries["lidalia-slf4j-test"] = withTransitives("lidalia.slf4j.test", "org.slf4j", "ch.qos.logback")
classpathEntries["valfirst-slf4j-test"] = withTransitives("valfirst.slf4j.test", "org.slf4j", "ch.qos.logback")
classpathEntries["app"] = sourceSets.main.get().output

tasks.test {
	classpathEntries.values.forEach { inputs.files(it) }
	inputs.dir("src/scenarios")
	jvmArgumentProviders.add(CommandLineArgumentProvider {
		classpathEntries.map { (name, files) -> "-Dclasspath.$name=${files.asPath}" }
	})
}

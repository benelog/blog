// 글과 같이 서비스, provider, 호출하는 코드를 따로 컴파일한다.
val api: SourceSet by sourceSets.creating
val console: SourceSet by sourceSets.creating {
	compileClasspath += api.output
}
val app: SourceSet by sourceSets.creating {
	compileClasspath += api.output
}

dependencies {
	testImplementation(project(":forked-jvm"))
}

tasks.test {
	val outputs = mapOf("api" to api.output, "console" to console.output, "app" to app.output)
	outputs.values.forEach { inputs.files(it) }
	jvmArgumentProviders.add(CommandLineArgumentProvider {
		outputs.map { (name, files) -> "-Dclasspath.$name=${files.asPath}" }
	})
}

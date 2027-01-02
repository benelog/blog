package net.benelog.logging;

import net.benelog.logging.fork.ForkedJvm;

/** 이 모듈의 main 클래스와 설정 파일을 클래스패스의 맨 앞에 두고, 나머지 jar는 나열한 순서대로 추가한다. */
final class Scenario {

	static final String PACKAGE = "net.benelog.logging.";
	static final String JCL = PACKAGE + "jcl.JclMain";
	static final String SLF4J = PACKAGE + "slf4j.Slf4jMain";
	static final String SYSTEM_LOGGER = PACKAGE + "systemlogger.SystemLoggerMain";
	static final String LOG4J_API = PACKAGE + "log4japi.Log4jApiMain";
	static final String LOG4J1 = PACKAGE + "log4j1.Log4j1Main";
	static final String JUL = PACKAGE + "jul.JulMain";

	private Scenario() {
	}

	static ForkedJvm main(String mainClass, String... jars) {
		return ForkedJvm.main(mainClass)
				.jvmArgs("-Djava.util.logging.SimpleFormatter.format=JUL %4$s %3$s - %5$s%n")
				.classpath("app")
				.classpath(jars);
	}

	static ForkedJvm.Result run(String mainClass, String... jars) {
		return main(mainClass, jars).run();
	}
}

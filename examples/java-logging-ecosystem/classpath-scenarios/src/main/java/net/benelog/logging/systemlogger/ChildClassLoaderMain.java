package net.benelog.logging.systemlogger;

import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.util.Arrays;

/** WAR의 WEB-INF/lib처럼 연결 모듈이 자식 클래스로더에만 있는 구성. 인자로 jar 경로를 받는다. */
public class ChildClassLoaderMain {
	public static void main(String[] args) throws Exception {
		URL[] jars = Arrays.stream(args[0].split(File.pathSeparator))
				.map(path -> {
					try {
						return Path.of(path).toUri().toURL();
					} catch (java.net.MalformedURLException e) {
						throw new IllegalArgumentException(e);
					}
				})
				.toArray(URL[]::new);
		try (URLClassLoader child = new URLClassLoader(jars, ChildClassLoaderMain.class.getClassLoader())) {
			child.loadClass("org.slf4j.LoggerFactory");
			Thread.currentThread().setContextClassLoader(child);
			System.out.println("selected=" + System.getLogger("app").getClass().getName());
		}
	}
}

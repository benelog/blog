package net.benelog.logging.slf4j;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.util.Arrays;

/** 인자로 받은 클래스패스마다 클래스로더를 따로 만들고, 각 LoggerFactory가 선택한 구현체를 출력한다. */
public class TwoClassLoadersMain {
	public static void main(String[] args) throws Exception {
		for (String classpath : args) {
			URL[] jars = Arrays.stream(classpath.split(File.pathSeparator))
					.map(TwoClassLoadersMain::toUrl).toArray(URL[]::new);
			try (URLClassLoader loader = new URLClassLoader(jars, ClassLoader.getPlatformClassLoader())) {
				Object factory = loader.loadClass("org.slf4j.LoggerFactory")
						.getMethod("getILoggerFactory").invoke(null);
				System.out.println("selected=" + factory.getClass().getName());
			}
		}
	}

	private static URL toUrl(String path) {
		try {
			return Path.of(path).toUri().toURL();
		} catch (MalformedURLException e) {
			throw new IllegalArgumentException(e);
		}
	}
}

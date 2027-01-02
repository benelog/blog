package net.benelog.logging.spring;

import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** SLF4J의 기본 ILoggerFactory를 Bean으로 등록하고, 컨테이너를 종료한 뒤에도 같은 로거가 반환되는지 출력한다. */
public class SharedLoggerFactoryMain {

	@Configuration
	static class DestroyMethodDisabled {
		@Bean(destroyMethod = "")
		ILoggerFactory loggerFactory() {
			return LoggerFactory.getILoggerFactory();
		}
	}

	@Configuration
	static class DestroyMethodInferred {
		@Bean
		ILoggerFactory loggerFactory() {
			return LoggerFactory.getILoggerFactory();
		}
	}

	public static void main(String[] args) {
		System.out.println("disabled=" + sameLoggerAfterClose(DestroyMethodDisabled.class));
		System.out.println("inferred=" + sameLoggerAfterClose(DestroyMethodInferred.class));
	}

	private static boolean sameLoggerAfterClose(Class<?> config) {
		Logger before;
		try (var spring = new AnnotationConfigApplicationContext(config)) {
			before = spring.getBean(ILoggerFactory.class).getLogger("app");
		}
		return before == LoggerFactory.getLogger("app");
	}
}

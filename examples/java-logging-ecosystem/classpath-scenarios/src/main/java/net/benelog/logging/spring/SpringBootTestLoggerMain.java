package net.benelog.logging.spring;

import org.slf4j.LoggerFactory;
import org.springframework.boot.Banner;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;

import com.github.valfirst.slf4jtest.TestLogger;
import com.github.valfirst.slf4jtest.TestLoggerFactory;

/** Spring Boot를 기동한 뒤 slf4j-test의 TestLoggerFactory를 직접 만들어 사용한다. */
public class SpringBootTestLoggerMain {
	public static void main(String[] args) {
		new SpringApplicationBuilder(SpringBootTestLoggerMain.class)
				.web(WebApplicationType.NONE)
				.bannerMode(Banner.Mode.OFF)
				.run(args);
		System.out.println("started");
		System.out.println("selected=" + LoggerFactory.getILoggerFactory().getClass().getName());

		TestLogger logger = new TestLoggerFactory().getLogger("app");
		logger.info("결제 승인: {}", "1");
		System.out.println("events=" + logger.getLoggingEvents().size());
	}
}

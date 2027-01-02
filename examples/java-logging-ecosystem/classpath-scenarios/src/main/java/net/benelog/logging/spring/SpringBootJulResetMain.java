package net.benelog.logging.spring;

import java.io.IOException;
import java.util.Arrays;
import java.util.logging.LogManager;
import java.util.logging.Logger;

import org.springframework.boot.Banner;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;

/** Spring Boot를 기동한 뒤 JUL 설정을 다시 읽고, 전후의 루트 핸들러를 출력한다. */
public class SpringBootJulResetMain {
	public static void main(String[] args) throws IOException {
		new SpringApplicationBuilder(SpringBootJulResetMain.class)
				.web(WebApplicationType.NONE)
				.bannerMode(Banner.Mode.OFF)
				.run(args);
		Logger logger = Logger.getLogger("app");

		printRootHandlers("before");
		logger.info("JUL before");

		LogManager.getLogManager().readConfiguration();

		printRootHandlers("after");
		logger.info("JUL after");
	}

	private static void printRootHandlers(String label) {
		Arrays.stream(Logger.getLogger("").getHandlers())
				.forEach(handler -> System.out.println(label + "=" + handler.getClass().getName()));
	}
}

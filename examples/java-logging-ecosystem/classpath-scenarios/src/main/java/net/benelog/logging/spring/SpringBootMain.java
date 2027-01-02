package net.benelog.logging.spring;

import org.apache.commons.logging.LogFactory;
import org.apache.logging.log4j.LogManager;
import org.slf4j.LoggerFactory;
import org.springframework.boot.Banner;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;

public class SpringBootMain {
	public static void main(String[] args) {
		new SpringApplicationBuilder(SpringBootMain.class)
				.web(WebApplicationType.NONE)
				.bannerMode(Banner.Mode.OFF)
				.run(args);
		System.out.println("started");
		System.out.println("jcl=" + LogFactory.getLog("app").getClass().getName());

		LogFactory.getLog("app").info("from JCL");
		LogManager.getLogger("app").info("from Log4j API");
		java.util.logging.Logger.getLogger("app").info("from JUL");
		LoggerFactory.getLogger("app").info("from SLF4J");
	}
}

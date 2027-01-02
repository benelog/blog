package net.benelog.logging.log4japi;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Log4jApiMain {
	public static void main(String[] args) {
		Logger logger = LogManager.getLogger("app");
		System.out.println("selected=" + logger.getClass().getName());
		logger.info("결제 승인: {}", "1");
	}
}

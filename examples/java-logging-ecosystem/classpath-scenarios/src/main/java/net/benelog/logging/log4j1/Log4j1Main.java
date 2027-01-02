package net.benelog.logging.log4j1;

import org.apache.log4j.Logger;

public class Log4j1Main {
	public static void main(String[] args) {
		Logger logger = Logger.getLogger("app");
		logger.info("결제 승인: 1");
	}
}

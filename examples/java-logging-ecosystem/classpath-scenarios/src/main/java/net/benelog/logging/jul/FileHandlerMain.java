package net.benelog.logging.jul;

import java.util.logging.Level;
import java.util.logging.Logger;

public class FileHandlerMain {
	public static void main(String[] args) {
		Logger logger = Logger.getLogger("app");
		for (int i = 1; i <= 100; i++) {
			logger.info("message " + i);
		}
		logger.log(Level.WARNING, "결제 실패", new IllegalStateException("잔액 부족"));
	}
}

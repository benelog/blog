package net.benelog.logging.slf4j;

import com.github.valfirst.slf4jtest.TestLogger;
import com.github.valfirst.slf4jtest.TestLoggerFactory;

/** LoggerFactory를 거치지 않고 slf4j-test의 TestLoggerFactory를 직접 만들어 사용한다. */
public class InjectedTestLoggerMain {
	public static void main(String[] args) {
		TestLogger logger = new TestLoggerFactory().getLogger("app");
		logger.info("결제 승인: {}", "1");
		System.out.println("events=" + logger.getLoggingEvents().size());
	}
}

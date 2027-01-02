package net.benelog.logging.jcl;

import org.apache.commons.logging.LogFactory;

import nl.altindag.log.LogCaptor;

/** JCL로 기록한 로그를 LogCaptor로 수집한다. */
public class LogCaptorMain {
	public static void main(String[] args) {
		try (LogCaptor logCaptor = LogCaptor.forName("app")) {
			LogFactory.getLog("app").info("결제 승인: 1");
			System.out.println("captured=" + logCaptor.getInfoLogs());
		}
	}
}

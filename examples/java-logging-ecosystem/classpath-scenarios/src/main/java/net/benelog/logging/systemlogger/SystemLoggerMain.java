package net.benelog.logging.systemlogger;

import java.lang.System.Logger.Level;

public class SystemLoggerMain {
	public static void main(String[] args) {
		System.Logger logger = System.getLogger("app");
		System.out.println("selected=" + logger.getClass().getName());
		new PaymentService().approve("1");
		logger.log(Level.DEBUG, "디버그 메시지");
	}
}

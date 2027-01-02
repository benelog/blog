package net.benelog.logging.slf4j;

import org.slf4j.LoggerFactory;

import net.benelog.logging.jul.JulBridge;

public class Slf4jMain {
	public static void main(String[] args) {
		if (args.length > 0) {
			JulBridge.install(args[0]);
		}
		System.out.println("selected=" + LoggerFactory.getILoggerFactory().getClass().getName());
		new PaymentService().approve("1");
		System.out.println("finished");
	}
}

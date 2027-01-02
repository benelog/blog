package net.benelog.logging.jul;

import java.util.logging.Logger;

public class JulMain {
	public static void main(String[] args) {
		if (args.length > 0) {
			JulBridge.install(args[0]);
		}
		Logger.getLogger("app").info("결제 승인: 1");
	}
}

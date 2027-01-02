package net.benelog.logging.jul;

import org.slf4j.bridge.SLF4JBridgeHandler;

public class JulBridge {
	/**
	 * @param mode {@code keep-console}이면 JUL의 기본 ConsoleHandler를 유지하고, {@code remove-console}이면 제거한다.
	 */
	public static void install(String mode) {
		switch (mode) {
			case "keep-console" -> { }
			case "remove-console" -> SLF4JBridgeHandler.removeHandlersForRootLogger();
			default -> throw new IllegalArgumentException(mode);
		}
		SLF4JBridgeHandler.install();
	}
}

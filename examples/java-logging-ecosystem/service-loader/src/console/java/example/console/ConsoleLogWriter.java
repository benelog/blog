package example.console;

import example.api.LogWriter;

public class ConsoleLogWriter implements LogWriter {
	@Override
	public void write(String message) {
		System.out.println("[console] " + message);
	}
}

package example.app;

import java.util.ServiceLoader;

import example.api.LogWriter;

public class Main {
	public static void main(String[] args) {
		ServiceLoader<LogWriter> loader = ServiceLoader.load(LogWriter.class);
		for (LogWriter writer : loader) {
			System.out.println(writer.getClass().getName());
			writer.write("hello");
		}
	}
}

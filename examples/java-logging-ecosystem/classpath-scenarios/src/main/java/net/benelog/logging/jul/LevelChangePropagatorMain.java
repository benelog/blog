package net.benelog.logging.jul;

import java.util.logging.Level;
import java.util.logging.Logger;

import org.slf4j.LoggerFactory;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.jul.LevelChangePropagator;

/** Logback의 루트 레벨이 INFO일 때 JUL 로거의 레벨이 어떻게 바뀌는지 출력한다. 인자는 resetJUL의 값이다. */
public class LevelChangePropagatorMain {
	public static void main(String[] args) {
		Logger root = Logger.getLogger("");
		Logger explicit = Logger.getLogger("explicit");
		root.setLevel(Level.FINE);
		explicit.setLevel(Level.FINE);

		LoggerContext context = (LoggerContext) LoggerFactory.getILoggerFactory();
		LevelChangePropagator propagator = new LevelChangePropagator();
		propagator.setContext(context);
		propagator.setResetJUL(Boolean.parseBoolean(args[0]));
		propagator.start();
		context.addListener(propagator);

		System.out.println("root FINE=" + root.isLoggable(Level.FINE));
		System.out.println("explicit FINE=" + explicit.isLoggable(Level.FINE));
	}
}

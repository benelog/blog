package net.benelog.payment;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.slf4j.ILoggerFactory;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.joran.JoranConfigurator;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.classic.util.LogbackMDCAdapter;
import ch.qos.logback.core.Appender;
import ch.qos.logback.core.joran.spi.JoranException;
import ch.qos.logback.core.read.ListAppender;
import ch.qos.logback.core.status.StatusUtil;

/** ILoggerFactory를 Spring Bean으로 등록하는 두 예제 */
class LoggingConfigTest {

	@AfterEach
	void clearMdc() {
		MDC.clear();
	}

	@Test
	@DisplayName("기본 ILoggerFactory: LoggerFactory와 설정, MDC를 공유하고 컨테이너를 종료해도 닫히지 않는다")
	void defaultContext() {
		LoggerContext context;
		ListAppender<ILoggingEvent> appender;
		try (var spring = new AnnotationConfigApplicationContext(
				DefaultContextLoggingConfig.class, PaymentService.class)) {
			context = (LoggerContext) spring.getBean(ILoggerFactory.class);
			assertThat(context).isSameAs(LoggerFactory.getILoggerFactory());

			appender = addListAppender(context);
			MDC.put("tx", "t1");
			spring.getBean(PaymentService.class).approve(1L);
		}

		assertThat(appender.list).singleElement().satisfies(event -> {
			assertThat(event.getFormattedMessage()).isEqualTo("결제 승인: 1");
			assertThat(event.getMDCPropertyMap()).containsEntry("tx", "t1");
		});
		assertThat(consoleAppender(context).isStarted()).isTrue();
		context.getLogger(Logger.ROOT_LOGGER_NAME).detachAppender(appender);
	}

	@Test
	@DisplayName("직접 만든 LoggerContext: LoggerFactory와 별개이고 MDC를 공유하지 않으며 컨테이너와 함께 종료된다")
	void ownContext() {
		Appender<ILoggingEvent> console;
		try (var spring = new AnnotationConfigApplicationContext(
				OwnContextLoggingConfig.class, PaymentService.class)) {
			LoggerContext context = (LoggerContext) spring.getBean(ILoggerFactory.class);
			assertThat(context).isNotSameAs(LoggerFactory.getILoggerFactory());
			console = consoleAppender(context);
			assertThat(console.isStarted()).isTrue();

			ListAppender<ILoggingEvent> appender = addListAppender(context);
			MDC.put("tx", "t1");
			spring.getBean(PaymentService.class).approve(1L);
			assertThat(appender.list).singleElement().satisfies(event -> {
				assertThat(event.getFormattedMessage()).isEqualTo("결제 승인: 1");
				assertThat(event.getMDCPropertyMap()).isEmpty();
			});
		}

		assertThat(console.isStarted()).isFalse();
	}

	@ParameterizedTest(name = "{0}: isErrorFree = {3}, isWarningOrErrorFree = {4}")
	@CsvSource(quoteCharacter = '`', value = {
			"정상 설정, <encoder><pattern>%msg</pattern></encoder>, CONSOLE, true, true",
			"encoder 누락, ``, CONSOLE, false, false",
			"appender-ref 이름 오타, <encoder><pattern>%msg</pattern></encoder>, CONSOL, true, false"})
	@DisplayName("직접 설정한 LoggerContext의 설정 문제는 콘솔에 출력되지 않고 StatusManager에만 기록된다")
	void configurationProblem(String description, String encoder, String appenderRef, boolean errorFree,
			boolean warningOrErrorFree) throws JoranException {
		String xml = """
				<configuration>
					<appender name="CONSOLE" class="ch.qos.logback.core.ConsoleAppender">%s</appender>
					<root level="INFO"><appender-ref ref="%s"/></root>
				</configuration>
				""".formatted(encoder, appenderRef);
		LoggerContext context = new LoggerContext();
		context.setMDCAdapter(new LogbackMDCAdapter());
		JoranConfigurator configurator = new JoranConfigurator();
		configurator.setContext(context);

		PrintStream originalOut = System.out;
		PrintStream originalErr = System.err;
		ByteArrayOutputStream console = new ByteArrayOutputStream();
		PrintStream captured = new PrintStream(console, true);
		StatusUtil status = new StatusUtil(context);
		try {
			System.setOut(captured);
			System.setErr(captured);
			configurator.doConfigure(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));

			assertThat(console.toString()).isEmpty();
			assertThat(status.isErrorFree(0)).isEqualTo(errorFree);
			assertThat(status.isWarningOrErrorFree(0)).isEqualTo(warningOrErrorFree);

			context.getLogger("app").info("approved");
			assertThat(console.toString()).isEqualTo(warningOrErrorFree ? "approved" : "");
		} finally {
			System.setOut(originalOut);
			System.setErr(originalErr);
			context.stop();
		}
	}

	private static Appender<ILoggingEvent> consoleAppender(LoggerContext context) {
		return context.getLogger(Logger.ROOT_LOGGER_NAME).getAppender("CONSOLE");
	}

	private static ListAppender<ILoggingEvent> addListAppender(LoggerContext context) {
		ListAppender<ILoggingEvent> appender = new ListAppender<>();
		appender.setContext(context);
		appender.start();
		context.getLogger(Logger.ROOT_LOGGER_NAME).addAppender(appender);
		return appender;
	}
}

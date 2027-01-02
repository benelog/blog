package net.benelog.payment;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;

import com.github.valfirst.slf4jtest.LoggingEvent;
import com.github.valfirst.slf4jtest.TestLogger;
import com.github.valfirst.slf4jtest.TestLoggerFactory;

/** valfirst/slf4j-test의 TestLoggerFactory를 생성자로 전달하는 예제 */
class PaymentServiceTest {

	@Test
	@DisplayName("TestLoggerFactory를 생성자로 전달하고 기록된 로그를 확인한다")
	void approve() {
		TestLoggerFactory loggerFactory = new TestLoggerFactory();

		PaymentService paymentService = new PaymentService(loggerFactory);
		paymentService.approve(1L);

		TestLogger logger = loggerFactory.getLogger(PaymentService.class);
		assertThat(logger.getLoggingEvents())
				.extracting(LoggingEvent::getFormattedMessage)
				.containsExactly("결제 승인: 1");
	}

	@Test
	@DisplayName("팩토리마다 로그를 따로 저장한다")
	void isolated() {
		TestLoggerFactory first = new TestLoggerFactory();
		TestLoggerFactory second = new TestLoggerFactory();

		new PaymentService(first).approve(1L);

		assertThat(first.getLoggingEventsFromLoggers()).hasSize(1);
		assertThat(second.getLoggingEventsFromLoggers()).isEmpty();
	}

	@Test
	@DisplayName("SLF4J 2.0의 fluent API로 기록한 로그와 키-값도 저장한다")
	void fluentApi() {
		TestLogger logger = new TestLoggerFactory().getLogger(PaymentService.class);

		logger.atInfo().addKeyValue("paymentId", 1L).log("결제 승인");

		LoggingEvent event = logger.getLoggingEvents().get(0);
		assertThat(event.getFormattedMessage()).isEqualTo("결제 승인");
		assertThat(event.getKeyValuePairs()).singleElement()
				.satisfies(pair -> assertThat(pair.key).isEqualTo("paymentId"));
	}

	@Test
	@DisplayName("정적 필드의 로거로 기록한 로그는 TestLoggerFactory.getTestLogger()로 확인한다")
	void staticLogger() {
		LoggerFactory.getLogger("static").info("결제 승인: {}", 1L);

		assertThat(TestLoggerFactory.getTestLogger("static").getLoggingEvents())
				.extracting(LoggingEvent::getFormattedMessage)
				.containsExactly("결제 승인: 1");
	}

	@Test
	@DisplayName("getLoggingEvents()는 현재 스레드의 로그만, getAllLoggingEvents()는 모든 스레드의 로그를 반환한다")
	void eventsPerThread() throws InterruptedException {
		TestLoggerFactory loggerFactory = new TestLoggerFactory();
		PaymentService paymentService = new PaymentService(loggerFactory);

		Thread thread = new Thread(() -> paymentService.approve(1L));
		thread.start();
		thread.join();

		TestLogger logger = loggerFactory.getLogger(PaymentService.class);
		assertThat(logger.getLoggingEvents()).isEmpty();
		assertThat(logger.getAllLoggingEvents()).hasSize(1);
	}
}

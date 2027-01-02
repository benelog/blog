package net.benelog.payment;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.classic.util.LogbackMDCAdapter;
import ch.qos.logback.core.read.ListAppender;

/** '별도 설정 파일로 만든 LoggerContext 등록' 절의 PaymentServiceTest */
class PaymentServiceLogbackTest {

	@Test
	@DisplayName("로그를 메모리에 저장하는 LoggerContext를 생성자로 전달한다")
	void approve() {
		LoggerContext context = new LoggerContext();
		context.setMDCAdapter(new LogbackMDCAdapter());

		ListAppender<ILoggingEvent> appender = new ListAppender<>();
		appender.setContext(context);
		appender.start();
		context.getLogger(Logger.ROOT_LOGGER_NAME).addAppender(appender);

		PaymentService paymentService = new PaymentService(context);
		paymentService.approve(1L);

		assertThat(appender.list.get(0).getFormattedMessage()).isEqualTo("결제 승인: 1");
	}

	@Test
	@DisplayName("MDC 어댑터를 설정하지 않으면 getMDCPropertyMap()에서 NullPointerException이 발생한다")
	void withoutMdcAdapter() {
		LoggerContext context = new LoggerContext();
		ListAppender<ILoggingEvent> appender = new ListAppender<>();
		appender.setContext(context);
		appender.start();
		context.getLogger(Logger.ROOT_LOGGER_NAME).addAppender(appender);

		new PaymentService(context).approve(1L);

		assertThatNullPointerException().isThrownBy(() -> appender.list.get(0).getMDCPropertyMap());
	}
}

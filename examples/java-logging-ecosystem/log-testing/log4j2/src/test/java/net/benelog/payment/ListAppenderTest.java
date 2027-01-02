package net.benelog.payment;

import static org.assertj.core.api.Assertions.assertThat;

import org.apache.logging.log4j.core.test.appender.ListAppender;
import org.apache.logging.log4j.core.test.junit.LoggerContextSource;
import org.apache.logging.log4j.core.test.junit.Named;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Log4j 2가 제공하는 log4j-core-test의 ListAppender로 로그를 수집하는 예제 */
@LoggerContextSource("log4j2-list.xml")
class ListAppenderTest {

	@BeforeEach
	void clear(@Named("List") ListAppender appender) {
		appender.clear();
	}

	@Test
	@DisplayName("설정 파일에 등록한 ListAppender를 파라미터로 받아 확인한다")
	void approve(@Named("List") ListAppender appender) {
		new PaymentService().approve("1");

		assertThat(appender.getEvents())
				.extracting(event -> event.getMessage().getFormattedMessage())
				.containsExactly("결제 승인: 1");
	}
}

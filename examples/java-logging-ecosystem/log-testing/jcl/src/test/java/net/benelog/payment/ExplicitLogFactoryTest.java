package net.benelog.payment;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import nl.altindag.log.LogCaptor;

/** LogFactory와 Log 구현체를 직접 지정하면 LogCaptor로 수집되지 않는 예제 */
class ExplicitLogFactoryTest {

	@BeforeAll
	static void specifySimpleLog() {
		System.setProperty("org.apache.commons.logging.LogFactory", "org.apache.commons.logging.impl.LogFactoryImpl");
		System.setProperty("org.apache.commons.logging.Log", "org.apache.commons.logging.impl.SimpleLog");
	}

	@Test
	@DisplayName("SimpleLog를 지정하면 로그가 Logback으로 전달되지 않는다")
	void notCaptured() {
		try (LogCaptor logCaptor = LogCaptor.forClass(PaymentService.class)) {
			new PaymentService().approve("1");

			assertThat(logCaptor.getLogs()).isEmpty();
		}
	}
}

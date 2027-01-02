package net.benelog.payment;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import nl.altindag.log.LogCaptor;

/** LogCaptor로 SLF4J 로거의 로그를 수집하는 예제 */
class LogCaptorTest {

	@Test
	@DisplayName("SLF4J 호출이 Logback으로 전달되어 수집된다")
	void approve() {
		try (LogCaptor logCaptor = LogCaptor.forClass(PaymentService.class)) {
			new PaymentService().approve("1");

			assertThat(logCaptor.getInfoLogs()).containsExactly("결제 승인: 1");
		}
	}
}

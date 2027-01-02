package net.benelog.payment;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.slf4j.event.LoggingEvent;

import io.github.netmikey.logunit.api.LogCapturer;

/** logunit-jul로 JUL의 로그를 수집하는 예제 */
class LogUnitTest {

	@RegisterExtension
	LogCapturer logs = LogCapturer.create().captureForType(PaymentService.class);

	@Test
	@DisplayName("JUL에서는 getMessage()가 치환하기 전의 메시지를 반환하므로 인자를 따로 확인한다")
	void approve() {
		new PaymentService().approve("1");

		LoggingEvent event = logs.assertContains("결제 승인");
		assertThat(event.getMessage()).isEqualTo("결제 승인: {0}");
		assertThat(event.getArguments()).containsExactly("1");
	}
}

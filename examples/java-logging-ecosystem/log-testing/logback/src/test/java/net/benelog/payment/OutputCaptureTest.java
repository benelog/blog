package net.benelog.payment;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;

/** Spring Boot의 OutputCaptureExtension으로 콘솔 출력을 확인하는 예제 */
@ExtendWith(OutputCaptureExtension.class)
class OutputCaptureTest {

	@Test
	@DisplayName("콘솔에 출력된 로그를 문자열로 확인한다")
	void approve(CapturedOutput output) {
		new PaymentService().approve("1");

		assertThat(output).contains("결제 승인: 1");
	}
}

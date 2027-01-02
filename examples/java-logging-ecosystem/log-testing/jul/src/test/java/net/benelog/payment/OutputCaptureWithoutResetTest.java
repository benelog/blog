package net.benelog.payment;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;

@ExtendWith(OutputCaptureExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("JUL 설정을 다시 읽지 않으면 두 번째 테스트부터 수집되지 않는다")
class OutputCaptureWithoutResetTest {

	@Test
	@Order(1)
	void first(CapturedOutput output) {
		new PaymentService().approve("1");
		assertThat(output).contains("결제 승인: 1");
	}

	@Test
	@Order(2)
	void second(CapturedOutput output) {
		new PaymentService().approve("2");
		assertThat(output).doesNotContain("결제 승인: 2");
	}
}

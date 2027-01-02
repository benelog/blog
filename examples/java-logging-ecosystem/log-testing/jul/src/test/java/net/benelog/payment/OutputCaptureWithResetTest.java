package net.benelog.payment;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.util.logging.LogManager;

import org.junit.jupiter.api.AfterEach;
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
@DisplayName("테스트가 끝날 때마다 JUL 설정을 다시 읽으면 계속 수집된다")
class OutputCaptureWithResetTest {

	@AfterEach
	void reset() throws IOException {
		LogManager.getLogManager().readConfiguration();
	}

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
		assertThat(output).contains("결제 승인: 2");
	}
}

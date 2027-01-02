package net.benelog.payment;

import static org.assertj.core.api.Assertions.assertThat;

import org.apache.logging.log4j.core.config.Configurator;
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
@DisplayName("Console appender에 follow=\"true\"가 없으면 두 번째 테스트부터 수집되지 않는다")
class OutputCaptureNoFollowTest {

	@Test
	@Order(1)
	void first(CapturedOutput output) {
		Configurator.initialize("output-capture", "log4j2-console-no-follow.xml");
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

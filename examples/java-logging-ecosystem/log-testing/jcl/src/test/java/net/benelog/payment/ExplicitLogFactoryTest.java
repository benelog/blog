package net.benelog.payment;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.apache.commons.logging.LogFactory;
import org.apache.commons.logging.impl.SimpleLog;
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
	@DisplayName("SimpleLog를 지정하면 로그가 System.err에 출력되고 Logback으로 전달되지 않는다")
	void notCaptured() {
		assertThat(LogFactory.getLog(PaymentService.class)).isInstanceOf(SimpleLog.class);
		PrintStream originalErr = System.err;
		ByteArrayOutputStream err = new ByteArrayOutputStream();

		try (LogCaptor logCaptor = LogCaptor.forClass(PaymentService.class)) {
			System.setErr(new PrintStream(err, true, StandardCharsets.UTF_8));
			new PaymentService().approve("1");

			assertThat(err.toString(StandardCharsets.UTF_8)).contains("결제 승인: 1");
			assertThat(logCaptor.getLogs()).isEmpty();
		} finally {
			System.setErr(originalErr);
		}
	}
}

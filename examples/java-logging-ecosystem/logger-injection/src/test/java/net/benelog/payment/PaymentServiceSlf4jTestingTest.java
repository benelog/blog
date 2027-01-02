package net.benelog.payment;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;

import ch.qos.logback.classic.LoggerContext;
import slf4jtest.LogLevel;
import slf4jtest.Settings;
import slf4jtest.TestLogger;
import slf4jtest.TestLoggerFactory;

/** 'slf4jtesting: DI 전용 라이브러리의 제약' 절. 글에는 코드를 싣지 않고 사용법과 제약을 테스트로 확인한다. */
class PaymentServiceSlf4jTestingTest {

	@Test
	@DisplayName("TestLoggerFactory를 생성자로 전달하고 기록된 로그를 확인한다")
	void approve() {
		TestLoggerFactory loggerFactory = Settings.instance()
				.enable(LogLevel.InfoLevel)
				.buildLogging();

		PaymentService paymentService = new PaymentService(loggerFactory);
		paymentService.approve(1L);

		TestLogger logger = loggerFactory.getLogger(PaymentService.class);
		assertThat(logger.matches(LogLevel.InfoLevel, "결제 승인: 1")).isTrue();
	}

	@Test
	@DisplayName("matches()는 메시지 전체가 정규식과 일치해야 true를 반환한다")
	void matchesWholeMessage() {
		TestLoggerFactory loggerFactory = Settings.instance().enableAll().buildLogging();
		new PaymentService(loggerFactory).approve(1L);

		TestLogger logger = loggerFactory.getLogger(PaymentService.class);
		assertThat(logger.matches(LogLevel.InfoLevel, "결제 승인")).isFalse();
		assertThat(logger.matches(LogLevel.InfoLevel, "결제 승인: \\d+")).isTrue();
	}

	@Test
	@DisplayName("기본 설정에서는 ERROR 레벨만 기록한다")
	void defaultSettingsRecordOnlyError() {
		TestLoggerFactory loggerFactory = new TestLoggerFactory();
		new PaymentService(loggerFactory).approve(1L);
		loggerFactory.getLogger(PaymentService.class).error("결제 실패");

		assertThat(loggerFactory.lines()).extracting(line -> line.text).containsExactly("결제 실패");
	}

	@Test
	@DisplayName("Logback과 함께 클래스패스에 두어도 LoggerFactory는 Logback을 선택한다")
	void doesNotAffectLoggerFactory() {
		assertThat(LoggerFactory.getILoggerFactory()).isInstanceOf(LoggerContext.class);
	}

	@Test
	@DisplayName("slf4jtesting 1.2.0의 로거는 fluent API 호출에 null을 반환한다")
	void fluentApiReturnsNull() {
		TestLoggerFactory loggerFactory = Settings.instance().enableAll().buildLogging();

		assertThat(loggerFactory.getLogger(PaymentService.class).atInfo()).isNull();
	}
}

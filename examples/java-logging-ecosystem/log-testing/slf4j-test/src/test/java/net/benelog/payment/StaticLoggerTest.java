package net.benelog.payment;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.github.valfirst.slf4jtest.TestLogger;
import com.github.valfirst.slf4jtest.TestLoggerFactory;
import com.github.valfirst.slf4jtest.TestLoggerFactoryExtension;

/** 정적 로거의 로그가 누적되는 범위와 초기화 방법 */
@ExtendWith(TestLoggerFactoryExtension.class)
class StaticLoggerTest {

	private static final Logger log = LoggerFactory.getLogger(StaticLoggerTest.class);

	@RepeatedTest(2)
	@DisplayName("TestLoggerFactoryExtension은 테스트마다 현재 스레드의 로그를 지운다")
	void extensionClearsEvents() {
		log.info("결제 승인");

		assertThat(TestLoggerFactory.getTestLogger(StaticLoggerTest.class).getLoggingEvents()).hasSize(1);
	}

	@Test
	@DisplayName("clear()는 현재 스레드의 로그만, clearAll()은 모든 스레드의 로그를 지운다")
	void clearAndClearAll() {
		TestLoggerFactory.clearAll();
		log.info("첫 번째");
		log.info("두 번째");
		TestLogger logger = TestLoggerFactory.getTestLogger(StaticLoggerTest.class);
		assertThat(logger.getLoggingEvents()).hasSize(2);

		TestLoggerFactory.clear();
		assertThat(logger.getLoggingEvents()).isEmpty();
		assertThat(logger.getAllLoggingEvents()).hasSize(2);

		TestLoggerFactory.clearAll();
		assertThat(logger.getAllLoggingEvents()).isEmpty();
	}

	@Test
	@DisplayName("clearAll()은 다른 스레드가 getLoggingEvents()로 확인할 로그도 지운다")
	void clearAllAffectsOtherThreads() throws Exception {
		TestLogger logger = TestLoggerFactory.getTestLogger(StaticLoggerTest.class);
		try (ExecutorService otherThread = Executors.newSingleThreadExecutor()) {
			otherThread.submit(() -> log.info("다른 스레드")).get();

			TestLoggerFactory.clear();
			assertThat(otherThread.submit(() -> logger.getLoggingEvents().size()).get()).isEqualTo(1);

			TestLoggerFactory.clearAll();
			assertThat(otherThread.submit(() -> logger.getLoggingEvents().size()).get()).isZero();
		}
	}
}

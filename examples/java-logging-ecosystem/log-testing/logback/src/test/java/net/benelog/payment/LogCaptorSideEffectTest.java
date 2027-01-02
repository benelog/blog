package net.benelog.payment;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.logging.ConsoleHandler;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;
import org.slf4j.bridge.SLF4JBridgeHandler;

import ch.qos.logback.classic.Logger;
import nl.altindag.log.LogCaptor;

/** LogCaptor를 닫은 뒤에도 복원되지 않는 설정 */
class LogCaptorSideEffectTest {

	@Test
	@DisplayName("LogCaptor를 닫아도 JUL의 핸들러, 레벨과 Logback의 additivity는 복원되지 않는다")
	void notRestoredAfterClose() {
		var julRoot = java.util.logging.Logger.getLogger("");
		var julLogger = java.util.logging.Logger.getLogger("app");
		Logger logger = (Logger) LoggerFactory.getLogger("app");
		logger.setAdditive(false);
		assertThat(julRoot.getHandlers()).hasSize(1).hasOnlyElementsOfType(ConsoleHandler.class);
		assertThat(julLogger.getLevel()).isNull();

		LogCaptor.forName("app").close();

		assertThat(julRoot.getHandlers()).hasSize(1).hasOnlyElementsOfType(SLF4JBridgeHandler.class);
		assertThat(julLogger.getLevel()).isEqualTo(java.util.logging.Level.ALL);
		assertThat(logger.isAdditive()).isTrue();
	}
}

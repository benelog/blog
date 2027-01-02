package net.benelog.payment;

import static org.assertj.core.api.Assertions.assertThat;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.apache.logging.log4j.core.LoggerContext;
import org.apache.logging.log4j.core.config.Configurator;
import org.apache.logging.log4j.core.test.appender.ListAppender;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** 정적 필드의 로거와 @LoggerContextSource를 한 JVM에서 여러 번 사용할 때의 문제를 재현한다. */
class StaticLoggerContextTest {

	@Test
	@DisplayName("LoggerContext를 새로 만들어도 이미 만들어진 로거는 이전 LoggerContext에 기록한다")
	void loggerKeepsFirstContext() {
		LoggerContext first = Configurator.initialize("first", "log4j2-list.xml");
		Logger logger = (Logger) LogManager.getLogger("static");
		Configurator.shutdown(first);

		LoggerContext second = Configurator.initialize("second", "log4j2-list.xml");
		logger.info("결제 승인: 1");

		ListAppender appender = second.getConfiguration().getAppender("List");
		assertThat(logger.getContext()).isSameAs(first).isNotSameAs(second);
		assertThat(appender.getEvents()).isEmpty();
	}
}

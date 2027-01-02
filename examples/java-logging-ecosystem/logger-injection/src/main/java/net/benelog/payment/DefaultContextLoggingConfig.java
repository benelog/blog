package net.benelog.payment;

import org.slf4j.ILoggerFactory;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** 'logback.xml로 설정된 기본 ILoggerFactory 등록' 절의 LoggingConfig */
@Configuration
class DefaultContextLoggingConfig {

	@Bean(destroyMethod = "")
	ILoggerFactory loggerFactory() {
		return LoggerFactory.getILoggerFactory();
	}
}

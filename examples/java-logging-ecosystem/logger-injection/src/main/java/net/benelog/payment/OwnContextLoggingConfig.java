package net.benelog.payment;

import org.slf4j.ILoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.joran.JoranConfigurator;
import ch.qos.logback.classic.util.LogbackMDCAdapter;
import ch.qos.logback.core.joran.spi.JoranException;

/** '별도 설정 파일로 만든 LoggerContext 등록' 절의 LoggingConfig */
@Configuration
class OwnContextLoggingConfig {

	@Bean(destroyMethod = "stop")
	ILoggerFactory loggerFactory() throws JoranException {
		LoggerContext context = new LoggerContext();
		context.setMDCAdapter(new LogbackMDCAdapter());

		JoranConfigurator configurator = new JoranConfigurator();
		configurator.setContext(context);
		configurator.doConfigure(OwnContextLoggingConfig.class.getResource("/app-logback.xml"));
		return context;
	}
}

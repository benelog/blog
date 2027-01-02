package net.benelog.payment;

import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;

class PaymentService {

	private final Logger logger;

	PaymentService(ILoggerFactory loggerFactory) {
		this.logger = loggerFactory.getLogger(PaymentService.class.getName());
	}

	void approve(long paymentId) {
		logger.info("결제 승인: {}", paymentId);
	}
}

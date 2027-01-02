package net.benelog.logging.slf4j;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PaymentService {
	private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

	public void approve(String paymentId) {
		log.info("결제 승인: {}", paymentId);
	}
}

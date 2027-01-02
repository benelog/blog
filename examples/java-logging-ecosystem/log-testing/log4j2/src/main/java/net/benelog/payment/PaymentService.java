package net.benelog.payment;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PaymentService {
	private static final Logger log = LogManager.getLogger(PaymentService.class);

	public void approve(String paymentId) {
		log.info("결제 승인: {}", paymentId);
	}
}

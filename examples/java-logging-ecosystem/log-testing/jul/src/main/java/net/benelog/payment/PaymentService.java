package net.benelog.payment;

import java.util.logging.Level;
import java.util.logging.Logger;

public class PaymentService {
	private static final Logger log = Logger.getLogger(PaymentService.class.getName());

	public void approve(String paymentId) {
		log.log(Level.INFO, "결제 승인: {0}", paymentId);
	}
}

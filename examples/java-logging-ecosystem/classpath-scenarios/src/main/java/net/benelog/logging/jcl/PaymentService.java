package net.benelog.logging.jcl;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class PaymentService {
	private static final Log log = LogFactory.getLog(PaymentService.class);

	public void approve(String paymentId) {
		log.info("결제 승인: " + paymentId);
	}
}

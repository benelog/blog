package net.benelog.logging.systemlogger;

// java.lang에 있지만 System 클래스의 중첩 타입이어서 import가 필요합니다.
import java.lang.System.Logger;
import java.lang.System.Logger.Level;

public class PaymentService {
	private static final Logger log = System.getLogger(PaymentService.class.getName());

	public void approve(String paymentId) {
		log.log(Level.INFO, "결제 승인: {0}", paymentId);
	}
}

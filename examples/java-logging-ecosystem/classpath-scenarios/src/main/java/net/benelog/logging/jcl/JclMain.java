package net.benelog.logging.jcl;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class JclMain {
	public static void main(String[] args) {
		Log log = LogFactory.getLog(JclMain.class);
		System.out.println("selected=" + log.getClass().getName());
		new PaymentService().approve("1");
		log.error("결제 실패");
	}
}

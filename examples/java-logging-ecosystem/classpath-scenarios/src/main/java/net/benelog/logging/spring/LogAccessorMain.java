package net.benelog.logging.spring;

import org.springframework.core.log.LogAccessor;
import org.springframework.core.log.LogMessage;

/** DEBUG 레벨이 꺼진 상태에서 LogAccessor.debug()를 5회 호출하고 메시지 인자의 toString() 실행 횟수를 출력한다. */
public class LogAccessorMain {

	private static int count;

	public static void main(String[] args) {
		Object argument = new Object() {
			@Override
			public String toString() {
				count++;
				return "argument";
			}
		};
		LogAccessor accessor = new LogAccessor("app");
		for (int i = 0; i < 5; i++) {
			accessor.debug(LogMessage.format("결제 승인: %s", argument));
		}
		System.out.println("selected=" + accessor.getLog().getClass().getName());
		System.out.println("toString=" + count);
	}
}

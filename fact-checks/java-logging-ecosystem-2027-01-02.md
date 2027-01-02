# Java 로깅 라이브러리 생태계 사실 관계 검증 — 2027-01-02

- 대상: [java-logging-ecosystem.adoc](../src/content/java-logging-ecosystem.adoc)
- 검토 기준 커밋: `ad5145f6219cbcf876b0da274104c71e3b9470f0`
- 이전 기록: [2027-01-01 4차 검증](java-logging-ecosystem-2027-01-01-4.md), [3차](java-logging-ecosystem-2027-01-01-3.md), [2차](java-logging-ecosystem-2027-01-01-2.md), [1차](java-logging-ecosystem-2027-01-01.md), [2026-09-27 검증](java-logging-ecosystem-2026-09-27.md)
- 범위: `19afaa4` 이후 추가하거나 바꾼 내용. DI 방식의 로거 주입(1033~1142행), 로그를 검증하는 테스트 라이브러리(1144~1406행), Service Locator 설명(486행, 1036행, 1171~1192행), 정리의 마지막 항목(1417행)을 봤다. 그 밖의 절은 다시 검증하지 않았다.
- 방법: Codex 적대적 리뷰(8건)와 Claude의 독립 재검증을 합친 뒤 Claude가 1차 출처와 JDK 25 실행으로 확인했다. Codex의 지적 8건은 모두 실행이나 원문으로 재현했다.
- 결과: **우선 수정할 사항 6건, 표현을 보완할 사항 7건.** 예제 코드와 Fowler 인용, 선택 기준의 큰 방향은 맞는다. 라이브러리를 함께 사용할 때의 조건과 부작용이 빠졌거나 잘못 서술된 곳이 주된 문제다.
- 반영 상태: **본문 반영 완료.** 아래 13개 항목을 모두 반영했고, 본문 수정은 이 기록의 갱신과 같은 커밋(제목 "Java 로깅 글에 사실 검증 결과 반영")에 들어 있다. 재현 테스트는 바로 앞 커밋에서 `examples/java-logging-ecosystem`에 추가했다.
- 아래 행 번호는 위 커밋 기준이다.

## 우선 수정할 사항

### 1. `OutputCaptureExtension`은 로깅 라이브러리와 무관하게 동작하지 않음 (Claude, Codex)

**위치: 본문 1308행.** "로깅 라이브러리와 무관하게 동작하지만"이라고 서술한다.

Log4j 2의 `Console` appender와 JUL의 `ConsoleHandler`는 초기화할 때의 출력 스트림을 계속 참조한다. 같은 JVM에서 테스트 메서드 두 개를 실행하니 첫 번째만 통과하고 두 번째는 출력을 수집하지 못했다.

| 구현체 | 첫 번째 테스트 | 두 번째 테스트 |
|---|---|---|
| Logback 1.5.38 | 통과 | 통과 |
| Log4j 2.26.1 | 통과 | 실패. `follow="true"`를 지정하면 통과 |
| JUL | 통과 | 실패 |

수정 제안:

> ``System.out``과 ``System.err``의 출력을 수집하는 방식이므로, 로그 레벨이나 로거 이름은 출력된 문자열에서 찾아야 합니다.
> Logback에서는 추가 설정 없이 동작했지만, Log4j 2는 ``Console`` appender에 ``follow="true"``를 지정하고 JUL은 테스트가 끝날 때마다 설정을 다시 읽어야 합니다.

근거: [OutputCaptureExtension Javadoc](https://docs.spring.io/spring-boot/4.1/api/java/org/springframework/boot/test/system/OutputCaptureExtension.html). 실행 확인. JUL의 설정을 다시 읽는 방법은 Javadoc 대조 판정이다.

반영 완료. 재현 테스트: `log-testing/log4j2`의 `OutputCaptureFollowTest`와 `OutputCaptureNoFollowTest`, `log-testing/jul`의 `OutputCaptureWithResetTest`와 `OutputCaptureWithoutResetTest`. JUL의 설정을 다시 읽는 방법도 실행으로 확인했다.

### 2. valfirst/slf4j-test는 Log4j 2와도 충돌함 (Claude)

**위치: 본문 1230행, 1261행.** 1230행은 "테스트에서 Logback을 사용하지 않거나 제외할 수 있을 때" 이 라이브러리를 선택하라고 하고, 1261행은 Logback과의 충돌만 설명한다.

`log4j-slf4j2-impl` 2.26.1이 먼저 선택되는 구성에서도 `Log4jMDCAdapter`를 `TestMDCAdapter`로 바꿀 수 없다는 `ClassCastException`이 발생했다. 원인은 Logback이 아니라 slf4j-test가 아닌 provider가 선택된 것이다. 1230행의 기준대로라면 Log4j 2를 사용하는 프로젝트가 이 라이브러리를 선택하게 된다.

수정 제안:

> * 테스트에서 다른 SLF4J 구현체를 사용하지 않거나 제외할 수 있을 때: valfirst/slf4j-test

> * 다른 SLF4J 구현체와의 충돌: 이 라이브러리의 jar는 SLF4J provider로 등록됩니다. 3.0.3을 Logback 1.5.38이나 ``log4j-slf4j2-impl`` 2.26.1과 함께 두고 실행해 보니, 다른 구현체가 선택되면 ``TestLoggerFactory``를 직접 만들어 전달해도 로그를 기록할 때 ``ClassCastException``이 발생했습니다.

근거: [TestLogger.java](https://github.com/valfirst/slf4j-test/blob/slf4j-test-3.0.3/src/main/java/com/github/valfirst/slf4jtest/TestLogger.java)의 `mdc()`. 실행 확인.

반영 완료. 재현 테스트: `Slf4jProviderTest.slf4jTestWithOtherProvider`.

### 3. `slf4j.provider` 지정으로는 Spring Boot 테스트의 충돌을 해결할 수 없음 (Codex)

**위치: 본문 1261행.** `slf4j.provider`를 지정하면 정상으로 동작한다고 하지만, 761~764행은 Spring Boot에서는 Logback을 제외해야 한다고 설명한다.

Spring Boot 4.1.1에 `slf4j.provider`를 `TestSLF4JServiceProvider`로 지정하고 실행하니 `LoggerFactory is not a Logback LoggerContext`라는 `IllegalStateException`으로 기동하지 못했다.

수정 제안(1261행의 마지막 문장):

> 다른 구현체를 테스트 실행 구성에서 제외하거나, 시스템 프로퍼티 ``slf4j.provider``를 ``com.github.valfirst.slf4jtest.TestSLF4JServiceProvider``로 지정하면 정상으로 동작합니다. 단, Spring Boot를 기동하는 테스트에서는 앞에서 설명한 ``LogbackLoggingSystem``의 검사 때문에 시스템 프로퍼티만으로는 해결되지 않습니다.

근거: [LogbackLoggingSystem.java 4.1.1](https://github.com/spring-projects/spring-boot/blob/v4.1.1/core/spring-boot/src/main/java/org/springframework/boot/logging/logback/LogbackLoggingSystem.java) 423~434행. 실행 확인.

반영 완료. 재현 테스트: `SpringTest.explicitProvider`. 본문에서는 하위 항목으로 나누었다.

### 4. LogCaptor는 닫은 뒤에도 JUL과 Logback 설정을 바꿔 놓음 (Codex)

**위치: 본문 1192행, 1292~1305행.** try-with-resources 예제만으로는 설정이 모두 복원되는 것으로 이해될 수 있다.

`additive`를 `false`로 지정한 로거에 LogCaptor 2.13.1을 사용한 결과는 아래와 같다.

| 시점 | JUL 루트의 핸들러 | JUL 로거의 레벨 | Logback 로거의 `additive` |
|---|---|---|---|
| 사용 전 | `ConsoleHandler` | 지정 안 함 | `false` |
| 사용 중 | `SLF4JBridgeHandler` | `ALL` | `false` |
| `close()` 후 | `SLF4JBridgeHandler` | `ALL` | `true` |

수정 제안(1305행 뒤에 추가):

> LogCaptor를 닫아도 일부 설정은 원래대로 돌아가지 않습니다. 2.13.1로 실행해 보니 JUL 루트 로거의 핸들러는 ``SLF4JBridgeHandler``로 바뀐 채였고, ``additivity``를 ``false``로 지정해 둔 Logback 로거는 ``true``로 바뀌었습니다. 이런 설정에 의존하는 테스트는 JVM을 분리해서 실행합니다.

근거: [JavaUtilLoggingLoggerUtils.java 2.13.1](https://github.com/Hakky54/log-captor/blob/v2.13.1/src/main/java/nl/altindag/log/util/JavaUtilLoggingLoggerUtils.java), [LogCaptor.java 2.13.1](https://github.com/Hakky54/log-captor/blob/v2.13.1/src/main/java/nl/altindag/log/LogCaptor.java)의 `close()`. 실행 확인.

반영 완료. 재현 테스트: `log-testing/logback`의 `LogCaptorSideEffectTest`.

### 5. `MemoryLog`는 제안에 그치지 않고 커밋되었음 (Claude)

**위치: 본문 1401행.** LOGGING-87이 등록되었지만 배포된 jar에는 없다고 서술해, 반영되지 않은 제안처럼 이해된다.

`MemoryLog`는 2004-11-04에 `optional` 하위 컴포넌트로 추가되었고(`23e71e6`), 이슈도 "Fixed"로 닫혔다. 2005-12-11에 `optional` 배포가 `contrib`로 옮겨지면서 삭제되었다(`d215df3`). 1.0.5 alpha1 태그에는 있고 1.1.0의 모든 태그에는 없다.

수정 제안:

> 단위 테스트용으로 로그를 메모리에 저장하는 ``MemoryLog``가 2004년에 https://issues.apache.org/jira/browse/LOGGING-87[LOGGING-87]로 추가된 적이 있지만, 2005년에 배포 대상에서 빠져 1.1 이후의 정식 버전에는 들어 있지 않습니다.

근거: [23e71e6](https://github.com/apache/commons-logging/commit/23e71e6), [d215df3](https://github.com/apache/commons-logging/commit/d215df3), LOGGING-87의 댓글. 저장소 이력과 1.1, 1.1.3, 1.2, 1.3.5, 1.4.0의 jar 대조 판정.

반영 완료.

### 6. SLF4J 구현체는 프로세스마다 하나가 아님 (Claude, Codex)

**위치: 본문 1190행.** "``LoggerFactory``가 연결하는 구현체는 프로세스에 하나"라고 서술한다.

provider는 `LoggerFactory` 클래스의 정적 필드에 저장되므로 그 클래스를 로딩한 클래스로더마다 하나다. 한 JVM에서 `slf4j-api`를 따로 로딩한 두 `URLClassLoader`로 실행하니 각각 `LoggerContext`와 `TestLoggerFactory`가 선택되었다. 733행도 클래스로더를 기준으로 설명한다.

수정 제안:

> 정적 필드의 로거도 검증할 수 있지만, 같은 ``LoggerFactory`` 클래스를 사용하는 코드에는 구현체가 하나만 연결되므로 Logback 같은 기존 구현체와 함께 사용하기 어렵습니다.

근거: [LoggerFactory.java 2.0.20](https://github.com/qos-ch/slf4j/blob/v_2.0.20/slf4j-api/src/main/java/org/slf4j/LoggerFactory.java). 실행 확인.

반영 완료. 재현 테스트: `Slf4jProviderTest.providerPerClassLoader`.

## 표현을 보완할 사항

### 1. `logback-test.xml`이 있으면 `logback.xml`을 사용하지 않음 (Claude)

**위치: 본문 1048행.** Logback은 시스템 프로퍼티 `logback.configurationFile`, `logback-test.xml`, `logback.xml` 순서로 찾는다. 두 파일을 함께 두고 실행하니 `logback-test.xml`이 적용되었다. 테스트를 다루는 글이므로 밝히는 편이 좋다.

수정 제안:

> 클래스패스에 ``logback.xml``이 있고 이보다 우선하는 ``logback-test.xml``이나 시스템 프로퍼티 설정이 없으면, Logback은 이 파일로 기본 ``LoggerContext``를 설정합니다. ``LoggerFactory.getILoggerFactory()``는 그 객체를 반환합니다.

근거: [Logback Configuration](https://logback.qos.ch/manual/configuration.html). 실행 확인.

반영 완료. 재현 테스트: `Slf4jProviderTest.logbackTestXmlFirst`.

### 2. LogCaptor를 "구현체는 그대로 두고"로 분류함 (Claude)

**위치: 본문 1192행.** 1304행은 LogCaptor가 Logback을 구현체로 사용한다고 설명한다. Log4j 2나 JUL을 사용하는 프로젝트에서는 테스트의 구현체가 Logback으로 바뀐다.

수정 제안(1192행 끝에 추가):

> 단, LogCaptor는 Logback을 구현체로 사용하므로 다른 구현체를 사용하는 프로젝트에서는 테스트의 로그가 Logback으로 전달됩니다.

근거: [logcaptor 2.13.1 POM](https://repo1.maven.org/maven2/io/github/hakky54/logcaptor/2.13.1/logcaptor-2.13.1.pom). `logback-classic`, `log4j-to-slf4j`, `jul-to-slf4j`가 compile 범위다.

반영 완료.

### 3. 정적 로거의 로그는 테스트 사이에 누적됨 (Codex)

**위치: 본문 1257행, 1262행.** `ThreadLocal`에 저장한다는 설명만으로는 같은 스레드에서 차례로 실행되는 테스트도 분리된다고 이해될 수 있다. 같은 이름의 정적 로거로 두 번 기록하니 이벤트가 2개로 누적되었다. `clear()`는 현재 스레드의 기록만 지우고, `getAllLoggingEvents()`의 기록은 `clearAll()`을 호출해야 지워졌다.

수정 제안(1257행 뒤에 추가):

> 정적 로거의 로그는 테스트가 바뀌어도 누적되므로, 테스트 클래스에 ``@ExtendWith(TestLoggerFactoryExtension.class)``를 지정해 테스트마다 초기화합니다. 이 확장은 현재 스레드의 로그만 지우므로 ``getAllLoggingEvents()``로 검증한다면 ``TestLoggerFactory.clearAll()``을 호출합니다.

근거: [SLF4J Test Usage](https://valfirst.github.io/slf4j-test/usage.html), `TestLoggerFactoryExtension.java`. 누적과 `clear()`, `clearAll()`의 범위는 실행 확인, 확장의 동작은 소스 대조 판정이다.

반영 완료. 재현 테스트: `log-testing/slf4j-test`의 `StaticLoggerTest`. 확장의 동작도 실행으로 확인했다.

### 4. 정규식은 값이 맞는지를 검증하지 못함 (Codex)

**위치: 본문 1169행.** 1160행은 기록한 용량이 맞는지 확인되지 않는 것을 문제로 들었지만, `\d{1,3}%`는 형식만 확인한다. 책도 정확한 값을 검증하려면 `DiskSpaceMeter`를 인터페이스로 추상화하라고 설명한다.

수정 제안:

> 남은 디스크 용량처럼 실행할 때마다 달라지는 값이 메시지에 들어간다면 ``남은 용량 \d{1,3}%`` 같은 정규식으로 형식을 검증합니다. 값이 맞는지까지 검증하려면 용량을 측정하는 객체도 주입받게 하고, 테스트에서 고정된 값을 반환하는 객체를 전달합니다.

근거: [CheckDiskSpaceTaskTest.java](https://github.com/wikibook/spring-batch-with-ai/blob/main/ch03-log-batch/src/test/java/kr/co/wikibook/logbatch/CheckDiskSpaceTaskTest.java), 책 3장. 원문 대조 판정.

반영 완료.

### 5. Commons Logging에 LogCaptor만 추가하면 된다는 결론의 전제 (Codex)

**위치: 본문 1404~1405행.** 786행에서 설명한 명시적 팩토리 설정이 있으면 결과가 다르다. 시스템 프로퍼티로 `LogFactoryImpl`과 `SimpleLog`를 지정하니 LogCaptor가 수집한 로그가 없었다.

수정 제안(1404행):

> Commons Logging 1.3 이상에서는 ``LogFactory``를 따로 지정하지 않았다면 LogCaptor를 추가하는 것으로 충분합니다.

근거: [LogFactory.java 1.4.0](https://github.com/apache/commons-logging/blob/rel/commons-logging-1.4.0/src/main/java/org/apache/commons/logging/LogFactory.java). 실행 확인. 설정이 없는 구성에서는 1.3.0, 1.3.5, 1.4.0 모두 수집되었다.

반영 완료. 재현 테스트: `log-testing/jcl`의 `ExplicitLogFactoryTest`.

### 6. 직접 만든 `LoggerContext`는 설정 오류를 출력하지 않음 (Codex)

**위치: 본문 1093~1115행.** 틀린 서술은 아니지만 알아 둘 차이다. encoder를 빠뜨린 설정을 `doConfigure()`로 읽으니 예외가 발생하지 않았고 로그도 출력되지 않았다. 같은 설정을 `logback.xml`로 두면 Logback이 오류를 콘솔에 출력했다. XML 문법 오류는 `JoranException`이 발생한다.

수정 제안(1115행 뒤에 추가):

> 기본 설정과 달리, 직접 만든 ``LoggerContext``는 encoder 누락 같은 설정 오류를 콘솔에 출력하지 않습니다. 설정을 읽은 뒤 ``new StatusUtil(context).isErrorFree(0)``으로 오류가 있는지 확인하는 편이 안전합니다.

근거: [StatusUtil.java 1.5.38](https://github.com/qos-ch/logback/blob/v_1.5.38/logback-core/src/main/java/ch/qos/logback/core/status/StatusUtil.java). 실행 확인. 본문처럼 MDC 어댑터를 지정한 정상 설정에서는 `true`, encoder가 없으면 `false`였다.

반영 완료. 재현 테스트: `LoggingConfigTest.configurationError`.

### 7. 정리 항목에도 충돌 조건이 필요함 (Claude)

**위치: 본문 1417행.** "테스트용 팩토리를 전달하고"는 2번과 3번의 조건을 생략한다. 1228~1232행의 선택 기준과 맞춰 "Logback의 ``LoggerContext``나 slf4j-test의 팩토리를 전달하고"로 구체화하면 충분하다.

반영 완료.

## 확인한 사항

| 주장 | 판정 | 근거 |
|---|---|---|
| Service Locator 인용문(1179행)과 2004년 발표(1174행) | **확인.** 글자 단위 대조. 글의 날짜는 2004-01-23이다 | [Fowler](https://martinfowler.com/articles/injection.html) |
| 테스트하기 쉬운지로는 두 패턴에 차이가 없음(1187행) | **확인.** "there is really no difference here between dependency injection and service locator: both are very amenable to stubbing" | [Fowler](https://martinfowler.com/articles/injection.html) |
| `LoggerFactory`는 로거 전용 Service Locator(486행, 1185행) | **확인.** 출처가 있는 분류가 아니라 저자의 해석이고, 1185행이 이를 밝힌다 | 본문 대조 |
| 기본 팩토리 Bean의 `destroyMethod = ""`(1064~1065행) | **확인.** 실행. 비우지 않으면 Log4j 2에서 종료 후 다른 로거 객체가 반환되었다 | 예제 `SpringTest` |
| 직접 만든 `LoggerContext`의 `destroyMethod = "stop"`(1115행) | **확인.** 실행. 지정하지 않으면 appender가 종료되지 않았다 | 예제 `LoggingConfigTest`. 지정하지 않은 경우는 별도 코드로 실행 |
| DI 절과 테스트 라이브러리 절의 코드 | **확인.** 예제 프로젝트의 코드와 같고 테스트가 통과했다. `LoggingConfig`는 예제에서 클래스 이름만 다르다 | `examples/java-logging-ecosystem` |
| 책의 디스크 용량 예제와 `NotificationService`(1160행, 1164~1167행) | **확인.** 3장 원고와 공개 저장소 대조 | [예제 저장소](https://github.com/wikibook/spring-batch-with-ai/tree/main/ch03-log-batch) |
| 오류 콜백이 평소에 호출되지 않음(1162행), 실패 로그의 경보(1158행) | **확인.** 12장, 15장 원고 대조 | 책 원고 |
| LogUnit의 기본 레벨과 병렬 실행 제약(1289~1290행) | **확인.** 원문 대조 | [LogUnit README](https://github.com/netmikey/logunit) |
| LogUnit 2.0.0은 2023년 버전이고 Log4j 2.26.1에서 동작함 | **확인.** 2023-06-01 릴리스, 실행 | [릴리스](https://github.com/netmikey/logunit/releases) |
| LogCaptor가 Log4j API와 JUL 호출을 수집함(1304행) | **확인.** 실행. `log4j-core`가 함께 있어도 수집되었다 | LogCaptor 2.13.1 |
| `log4j-core-test`는 Log4j Core를 확장할 때 유용한 도구(1326행) | **확인.** "test fixtures useful to extend the reference implementation" | [Log4j Components](https://logging.apache.org/log4j/2.x/components.html#log4j-core-test) |
| 정적 로거는 처음 연결된 `LoggerContext`를 계속 사용함(1368행) | **확인.** 실행 | 예제 `StaticLoggerContextTest` |
| `MemoryHandler`에는 저장한 로그를 꺼내는 메서드가 없음(1375행) | **확인.** 공개 메서드 대조 | [MemoryHandler Javadoc](https://docs.oracle.com/en/java/javase/25/docs/api/java.logging/java/util/logging/MemoryHandler.html) |
| JUL에서 LogUnit의 `getMessage()`는 치환 전 메시지를 반환함 | **확인.** 실행 | 예제 `log-testing/jul` |
| slf4jtesting 1.2.0은 2021년에 SLF4J 1.7.32 기준으로 빌드됨 | **확인.** 2021-11-21 배포, `build.gradle`과 POM 대조 | [Maven Central](https://repo1.maven.org/maven2/com/portingle/slf4jtesting/1.2.0/) |

## 한계

- JCL 전용 테스트 라이브러리가 없다는 것은 증명할 수 없다. 본문의 "찾지 못했습니다"라는 표현이 적절하다.
- 책의 인용은 원고로 대조했다. 조판된 책의 쪽 번호와 문구는 확인하지 않았다.
- LogUnit과 LogCaptor를 병렬로 실행했을 때 로그가 섞이는 현상은 재현하지 않았다. LogUnit의 제약은 README 대조 판정이다.
- 앱 서버처럼 클래스로더가 여러 개인 환경은 `URLClassLoader` 두 개로만 재현했다.
- `MemoryLog`의 이력은 저장소 이력으로만 확인했으므로 재현 테스트가 없다.

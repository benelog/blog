# Java 로깅 라이브러리 생태계 사실 관계 검증 — 2027-01-02 (2차)

- 대상: [java-logging-ecosystem.adoc](../src/content/java-logging-ecosystem.adoc), [examples/java-logging-ecosystem](../examples/java-logging-ecosystem/)
- 검토 기준 커밋: `d8543a8093d53889038250457714171c183e0354`
- 이전 기록: [2027-01-02 1차 검증](java-logging-ecosystem-2027-01-02.md)
- 범위: 1차 검증 결과를 반영한 두 커밋(`58b56ab`, `d8543a8`). 본문에서 바뀐 문장 전부, 새로 추가한 재현 테스트, 예제 프로젝트의 `README.adoc`을 봤다. 바뀌지 않은 본문은 앞뒤 모순을 확인하는 데만 참고했다.
- 방법: Codex 적대적 리뷰(8건)와 Claude의 독립 재검증. Codex의 지적은 모두 JDK 25에서 별도 코드를 실행하거나 파일을 대조해 다시 확인했다. 예제 프로젝트는 `./gradlew test --parallel --rerun-tasks`로 전체를 다시 실행했고 114개가 모두 통과했다.
- 결과: **본문에서 우선 수정할 사항 3건, 표현을 보완할 사항 3건. 예제에서 보완할 사항 5건.** 1차 검증에서 지적한 13개 항목의 방향은 맞는다. 다만 반영한 문장 일부가 조건을 빠뜨렸고, 그중 3건은 그대로 따르면 오류를 놓치거나 로그 설정을 망가뜨릴 수 있다.
- 반영 상태: **반영 완료.** 본문 6건과 예제 5건을 모두 반영했다. 본문 수정은 이 기록과 같은 커밋(제목 "Java 로깅 글에 2차 사실 검증 결과 반영")에, 테스트와 `README.adoc` 수정은 바로 앞 커밋(제목 "Java 로깅 예제에 2차 검증 재현 테스트 추가")에 들어 있다.
- 아래 행 번호는 위 커밋 기준이다.

## 우선 수정할 사항

### 1. `isErrorFree(0)`은 appender 이름 오타를 찾지 못함 (Claude)

**위치: 본문 1119행.** 설정을 읽은 뒤 `new StatusUtil(context).isErrorFree(0)`으로 확인하는 편이 안전하다고 서술한다.

`isErrorFree()`는 `ERROR`만 검사한다. Logback 1.5.38은 `appender-ref`의 이름이 틀린 설정을 `WARN`으로 기록하므로, 로그가 하나도 출력되지 않는데도 `true`를 반환한다. 같은 설정을 `logback.xml`로 두면 Logback은 경고까지 콘솔에 출력한다(`StatusPrinter.printInCaseOfErrorsOrWarnings`).

| 설정 | 로그 출력 | `isErrorFree(0)` | `isWarningOrErrorFree(0)` |
|---|---|---|---|
| 정상 | 됨 | `true` | `true` |
| encoder 누락 | 안 됨 | `false` | `false` |
| `appender-ref` 이름 오타 | 안 됨 | **`true`** | `false` |
| 없는 속성 이름 | 됨 | **`true`** | `false` |
| 없는 appender 클래스 | 안 됨 | `false` | `false` |

수정 제안:

> 또한 Logback이 ``logback.xml``을 읽을 때와 달리, 이렇게 설정하면 encoder 누락이나 ``appender-ref``의 이름 오타 같은 문제가 콘솔에 출력되지 않고 예외도 발생하지 않습니다.
> 설정을 읽은 뒤 ``new StatusUtil(context).isWarningOrErrorFree(0)``으로 경고나 오류가 있는지 확인하는 편이 안전합니다.

근거: [StatusUtil.java 1.5.38](https://github.com/qos-ch/logback/blob/v_1.5.38/logback-core/src/main/java/ch/qos/logback/core/status/StatusUtil.java) 102~108행, [LogbackServiceProvider.java 1.5.38](https://github.com/qos-ch/logback/blob/v_1.5.38/logback-classic/src/main/java/ch/qos/logback/classic/spi/LogbackServiceProvider.java) 70~71행. 실행 확인. 1차 검증의 수정 제안에 있던 누락이다.

반영 완료. 재현 테스트: `LoggingConfigTest.configurationProblem`, `Slf4jProviderTest.wrongAppenderRefPrinted`. 본문에는 `isErrorFree(0)`으로 찾지 못하는 이유도 추가했다.

### 2. Spring Boot에서 `slf4j.provider`가 실패하는 것은 Logback이 클래스패스에 있을 때임 (Codex)

**위치: 본문 1270행.** "Spring Boot를 기동하는 테스트에서는" `slf4j.provider`를 지정하는 것만으로 해결되지 않는다고 서술한다.

바로 위 1268행이 Log4j 2와의 충돌까지 다루므로, Log4j 2를 사용하는 Spring Boot 프로젝트에도 해당한다고 이해된다. Spring Boot 4.1.1로 실행한 결과는 다르다.

| 클래스패스의 구현체 | `slf4j.provider` | 결과 |
|---|---|---|
| Log4j 2.26.1 | 지정 안 함 | 기동하지만 `TestLoggerFactory`의 로거에서 `ClassCastException` 발생 |
| Log4j 2.26.1 | slf4j-test | **정상 기동, 로그 수집됨** |
| Logback 1.5.38 | slf4j-test | `IllegalStateException`으로 기동 실패 |

763행은 "Logback이 클래스패스에 있으면"이라는 조건을 명시한다.

수정 제안:

> ** 단, Logback이 클래스패스에 있는 채로 Spring Boot를 기동하는 테스트에서는 <<slf4j2-provider,앞에서>> 설명한 ``LogbackLoggingSystem``의 검사 때문에 ``slf4j.provider``를 지정하는 것만으로는 해결되지 않습니다. 이때는 Logback을 제외합니다.

근거: [LogbackLoggingSystem.java 4.1.1](https://github.com/spring-projects/spring-boot/blob/v4.1.1/core/spring-boot/src/main/java/org/springframework/boot/logging/logback/LogbackLoggingSystem.java). 실행 확인. 1차 검증의 수정 제안에 있던 과도한 일반화다.

반영 완료. 재현 테스트: `SpringTest.explicitProviderWithLog4j2`.

### 3. JUL 설정을 다시 읽으면 Spring Boot의 JUL 브리지가 제거됨 (Codex)

**위치: 본문 1321행.** JUL은 테스트가 끝날 때마다 설정을 다시 읽어야 한다고 서술한다. 1319행은 "Spring Boot를 사용한다면"으로 시작한다.

Spring Boot 4.1.1의 기본 스타터 구성에서 `LogManager.readConfiguration()`을 호출하니 루트 로거의 핸들러가 `SLF4JBridgeHandler`에서 `ConsoleHandler`로 바뀌었다. 그 뒤의 JUL 로그는 Logback을 거치지 않고 JUL 형식으로 출력되었다. 기본 스타터에서는 JUL 로그도 Logback으로 출력되므로 설정을 다시 읽을 필요가 없다. 이 조언은 JUL의 `ConsoleHandler`로 직접 출력하는 구성에만 해당한다.

수정 제안:

> Logback에서는 추가 설정 없이 동작했지만, Log4j 2는 ``Console`` appender에 ``follow="true"``를 지정해야 합니다.
> JUL의 ``ConsoleHandler``로 직접 출력하는 구성에서는 테스트가 끝날 때마다 ``LogManager.getLogManager().readConfiguration()``으로 설정을 다시 읽어야 합니다.
> Spring Boot의 기본 스타터처럼 JUL 로그를 ``SLF4JBridgeHandler``로 전달하는 구성에서는 이 핸들러가 제거되므로 설정을 다시 읽지 않습니다.

근거: [OutputCaptureExtension Javadoc](https://docs.spring.io/spring-boot/4.1/api/java/org/springframework/boot/test/system/OutputCaptureExtension.html), [LogManager Javadoc](https://docs.oracle.com/en/java/javase/25/docs/api/java.logging/java/util/logging/LogManager.html). 실행 확인. Javadoc의 권고 자체는 본문과 같지만 브리지 구성을 구분하지 않는다. Spring Boot가 제공하는 기본 [log4j2.xml](https://github.com/spring-projects/spring-boot/blob/v4.1.1/core/spring-boot/src/main/resources/org/springframework/boot/logging/log4j2/log4j2.xml)에는 `follow="true"`가 이미 있으므로, Log4j 2의 조건은 직접 작성한 설정 파일에 해당한다.

반영 완료. 재현 테스트: `SpringTest.julBridgeRemovedByReadConfiguration`.

## 표현을 보완할 사항

### 1. `MemoryLog`는 어떤 정식 버전에도 포함된 적이 없음 (Claude)

**위치: 본문 1414행.** "1.1 이후의 정식 버전에는 들어 있지 않습니다"는 그 이전의 정식 버전에는 있었다는 뜻으로 이해될 수 있다.

Maven Central에 있는 1.0부터 1.4.0까지의 정식 버전 18개 jar를 모두 확인하니 `MemoryLog`가 없었다. 저장소 태그 중에는 `LOGGING_1_0_5_ALPHA1`과 `LOGGING_1_0_5_RC1`에만 있고, 1.0.5는 정식 버전으로 배포되지 않았다.

수정 제안:

> 단위 테스트용으로 로그를 메모리에 저장하는 ``MemoryLog``가 2004년에 https://issues.apache.org/jira/browse/LOGGING-87[LOGGING-87]로 추가된 적이 있지만, 2005년에 배포 대상에서 빠져 정식 버전에는 한 번도 포함되지 않았습니다.

근거: [Maven Central](https://repo1.maven.org/maven2/commons-logging/commons-logging/), [d215df3](https://github.com/apache/commons-logging/commit/d215df3). jar와 저장소 이력 대조 판정.

반영 완료. 저장소 이력과 배포된 jar로 확인한 내용이라 재현 테스트는 없다.

### 2. LogCaptor를 추가하는 것으로 충분하려면 다른 SLF4J 구현체가 없어야 함 (Codex)

**위치: 본문 1417행, 1197행.** 1417행의 조건은 `LogFactory`를 따로 지정하지 않는 것뿐이다.

`log4j-slf4j2-impl` 2.26.1이 먼저 선택되는 구성에서는 `log4j-slf4j2-impl cannot be present with log4j-to-slf4j`라는 `LoggingException`이 발생했다. 1314행이 다른 구현체를 제외하라고 설명하므로 글 전체로는 모순이 아니지만, 1417행만 읽으면 빠진 조건이다. 1197행의 "테스트의 로그가 Logback으로 전달됩니다"도 다른 구현체를 제외한 뒤의 결과다.

수정 제안:

> Commons Logging 1.3 이상에서는 ``LogFactory``를 따로 지정하지 않았고 Logback 외의 SLF4J 구현체가 없다면 LogCaptor를 추가하는 것으로 충분합니다.

> 단, LogCaptor는 Logback을 구현체로 사용하므로, 다른 구현체를 사용하는 프로젝트에서는 그 구현체를 제외하고 테스트의 로그를 Logback으로 전달해야 합니다.

근거: [LogCaptor README](https://github.com/Hakky54/log-captor#using-log-captor-alongside-with-other-logging-libraries). 실행 확인. Logback이 먼저 선택되는 순서에서는 두 모듈이 함께 있어도 SLF4J와 Log4j API의 로그가 수집되었다.

반영 완료. 재현 테스트: `CommonsLoggingDiscoveryTest.logCaptorWithCompetingProvider`.

### 3. `clearAll()`은 병렬로 실행 중인 다른 테스트의 로그도 지움 (Codex)

**위치: 본문 1264행.** `getAllLoggingEvents()`로 검증한다면 `TestLoggerFactory.clearAll()`을 호출하라고만 안내한다.

다른 스레드가 기록한 뒤 메인 스레드에서 `clearAll()`을 호출하니, 그 스레드의 `getLoggingEvents()`도 0개가 되었다. 1271행은 병렬 테스트의 로그가 섞이지 않는다고 설명하므로 이 예외를 밝히는 편이 좋다.

수정 제안:

> 이 확장은 현재 스레드의 로그만 지우므로, 뒤에서 설명할 ``getAllLoggingEvents()``로 검증한다면 ``TestLoggerFactory.clearAll()``을 호출합니다.
> ``clearAll()``은 모든 스레드의 로그를 지우므로 이런 테스트는 병렬로 실행하지 않습니다.

근거: [SLF4J Test Usage](https://valfirst.github.io/slf4j-test/usage.html), [TestLoggerFactory.java 3.0.3](https://github.com/valfirst/slf4j-test/blob/slf4j-test-3.0.3/src/main/java/com/github/valfirst/slf4jtest/TestLoggerFactory.java). 실행 확인.

반영 완료. 재현 테스트: `StaticLoggerTest.clearAllAffectsOtherThreads`.

## 예제에서 보완할 사항

테스트가 틀린 결과를 내는 것은 아니다. 1~3번은 다른 이유로도 통과할 수 있는 단언이고, 4~5번은 `README.adoc`의 설명이다.

### 1. `LogCaptorSideEffectTest`는 핸들러가 하나도 없어도 통과함 (Codex)

**위치: `log-testing/logback`의 `LogCaptorSideEffectTest.java` 25행, 30행.** AssertJ 3.27.7의 `hasOnlyElementsOfType`은 빈 배열에서도 통과한다. 실행 확인. `hasSize(1)`을 함께 검증한다.

반영 완료.

### 2. `ExplicitLogFactoryTest`는 로그가 기록되지 않아도 통과함 (Codex)

**위치: `log-testing/jcl`의 `ExplicitLogFactoryTest.java` 26행.** 수집된 로그가 없다는 것만 확인한다. `SimpleLog`의 레벨을 `off`로 지정해 아무것도 기록하지 않아도 수집 결과는 똑같이 비어 있었다. 별도로 실행해 `SimpleLog`가 실제로 선택되고 `System.err`에 기록하는 것은 확인했으므로 본문의 결론은 맞는다. 테스트에는 `LogFactory.getLog()`가 `SimpleLog`를 반환하는지 확인하는 단언을 추가한다.

반영 완료. 표준 오류에 기록된 메시지도 확인한다.

### 3. `configurationError`는 콘솔에 출력되지 않는다는 주장을 검증하지 않음 (Codex, Claude)

**위치: `logger-injection`의 `LoggingConfigTest.java` 87~101행.** `StatusUtil`의 결과와 appender의 시작 여부만 확인한다. 표준 출력과 표준 오류가 비어 있는지도 확인하고, 본문의 1번 항목을 반영할 때 `appender-ref` 이름 오타 사례를 추가한다.

본문 2번과 3번 항목에도 대조 테스트가 없다. `SpringTest`에 Log4j 2로 구성한 Spring Boot의 성공 사례와 `readConfiguration()` 호출 전후의 JUL 핸들러를 확인하는 테스트를 추가하면 된다. `StaticLoggerTest.clearAndClearAll`은 스레드를 하나만 사용하므로 다른 스레드에 미치는 영향은 검증하지 않는다.

반영 완료. 테스트 이름을 `configurationProblem`으로 바꾸었고, 위에서 제안한 대조 테스트도 모두 추가했다.

### 4. `README.adoc`의 전이 의존성 설명에 예외가 빠짐 (Codex)

**위치: `README.adoc` 106행.** "`classpath-scenarios`는 전이 의존성을 추가하지 않으므로 필요한 jar를 모두 나열해야 합니다"라고 하지만, `classpath-scenarios/build.gradle.kts` 30~33행의 네 항목은 전이 의존성을 포함한다.

수정 제안:

> `classpath-scenarios`는 기본적으로 전이 의존성을 추가하지 않으므로 필요한 jar를 모두 나열해야 합니다.
> `spring-boot-app`, `spring-context-app`, `lidalia-slf4j-test`, `valfirst-slf4j-test`는 전이 의존성을 포함하며, slf4j-test 두 항목에서는 SLF4J와 Logback을 제외합니다.

반영 완료. 새로 추가한 `spring-boot-without-backend` 구성까지 설명하도록 문장을 바꾸었다.

### 5. `README.adoc`의 테스트 목록이 새 테스트를 반영하지 않음 (Claude)

**위치: `README.adoc` 80행.** `Slf4jProviderTest`를 "slf4j-test와 Logback의 충돌"로 소개하지만 이제 Log4j 2와의 충돌도 확인한다. 같은 절의 주장을 재현하는 `SpringTest.explicitProvider`는 이 행에 없다.

수정 제안: "slf4j-test와 다른 구현체의 충돌"로 바꾸고, `SpringTest`를 "Spring Boot에서 `slf4j.provider`를 지정했을 때"라는 설명과 함께 추가한다.

반영 완료. JCL 행에는 `CommonsLoggingDiscoveryTest`도 추가했다.

## 확인한 사항

| 주장 | 판정 | 근거 |
|---|---|---|
| `logback-test.xml`과 시스템 프로퍼티가 `logback.xml`보다 우선함(1049행) | **확인.** 소스 대조, 실행. `ServiceLoader`로 등록한 `Configurator`도 먼저 호출되지만 드문 구성이라 본문에 추가할 필요는 없다 | [DefaultJoranConfigurator.java](https://github.com/qos-ch/logback/blob/v_1.5.38/logback-classic/src/main/java/ch/qos/logback/classic/util/DefaultJoranConfigurator.java), [ContextInitializer.java](https://github.com/qos-ch/logback/blob/v_1.5.38/logback-classic/src/main/java/ch/qos/logback/classic/util/ContextInitializer.java) |
| encoder 누락 오류가 콘솔에 출력되지 않고 예외도 발생하지 않음(1118행) | **확인.** 실행. Codex는 XML 문법 오류와 `debug="true"`를 예외로 지적했으나, 본문은 "encoder 누락 같은 설정 오류"로 한정했고 예제 설정에 `debug`가 없으므로 본문 수정 사항에서는 기각 | [Logback Configuration](https://logback.qos.ch/manual/configuration.html) |
| 정규식은 형식만 검증하고, 값은 측정 객체를 주입받아 검증함(1173~1174행) | **확인.** 앞의 1164행과 일관됨 | 본문 대조 |
| 같은 `LoggerFactory` 클래스에는 구현체가 하나만 연결됨(1195행) | **확인.** 실행. 768행과도 일치 | `Slf4jProviderTest.providerPerClassLoader` |
| 다른 구현체가 선택되면 slf4j-test에서 `ClassCastException` 발생(1268행) | **확인.** 실행 | `Slf4jProviderTest.slf4jTestWithOtherProvider` |
| 구현체를 제외하거나 `slf4j.provider`를 지정하면 정상 동작(1269행) | **확인.** 실행. 예외는 우선 수정할 사항 2번 | 같은 테스트 |
| `TestLoggerFactoryExtension`은 테스트마다 현재 스레드의 로그만 지움(1263~1264행) | **확인.** 소스 대조, 실행. 기본값은 테스트 메서드 실행 직전에 `clear()`를 호출하므로 `@BeforeEach`에서 기록한 로그도 지워진다 | [TestLoggerFactoryExtension.java](https://github.com/valfirst/slf4j-test/blob/slf4j-test-3.0.3/src/main/java/com/github/valfirst/slf4jtest/TestLoggerFactoryExtension.java) |
| LogCaptor를 닫아도 JUL 핸들러와 `additivity`가 복원되지 않음(1315~1317행) | **확인.** 소스 대조, 실행. `close()`가 `setAdditive(true)`를 호출한다 | [LogCaptor.java 2.13.1](https://github.com/Hakky54/log-captor/blob/v2.13.1/src/main/java/nl/altindag/log/LogCaptor.java) |
| Log4j 2의 `follow="true"` 조건(1321행) | **확인.** Javadoc 대조, 실행 | `OutputCaptureFollowTest`, `OutputCaptureNoFollowTest` |
| `LogFactory`를 지정하지 않으면 LogCaptor로 JCL 로그가 수집됨(1417~1419행) | **확인.** 실행. 조건은 표현을 보완할 사항 2번 | `log-testing/jcl` |
| 정리의 마지막 항목(1430행) | **확인.** 1233~1237행의 선택 기준과 일치 | 본문 대조 |
| `README.adoc`의 실행 환경과 Maven 예제 설명 | **확인.** Gradle 9.3.1, `slf4j-api` 1.7.32 선택, `-Ppin-slf4j`로 2.0.20 선택, Spring 4.3 예제에 `commons-logging` 없음. 모두 실행 | `dependency:tree` |

## 한계

- Spring Boot와 Log4j 2의 조합은 `spring-boot-starter-log4j2`가 아니라 필요한 jar를 직접 나열한 클래스패스로 실행했다.
- JUL 브리지가 제거되는 현상은 `@SpringBootTest`가 아니라 `SpringApplication`을 기동한 프로그램에서 확인했다.

# Java 로깅 라이브러리 생태계 사실 관계 검증 — 2027-01-01 (3차)

- 대상: [java-logging-ecosystem.adoc](../src/content/java-logging-ecosystem.adoc)
- 검토 기준 커밋: `de2d3adfb44b714c1fb895b5fdf7b7c6c2a9ee4b`
- 이전 기록: [2027-01-01 2차 검증](java-logging-ecosystem-2027-01-01-2.md), [2027-01-01 1차 검증](java-logging-ecosystem-2027-01-01.md), [2026-09-27 검증](java-logging-ecosystem-2026-09-27.md)
- 범위: 글 전체. 2차 검증 이후의 커밋 5개(용어 설명, `ServiceLoader` 절 이동, Spring 로깅 역사의 표와 목록)에서 바뀐 문장을 집중해서 봤다. 이전 판정은 승계하지 않고 다시 대조했고, 이번에 대조하지 않은 항목은 "한계"에 밝혔다.
- 방법: Codex 리뷰(23건) 후 Claude가 1차 출처로 재검증. 연결 모듈 조합, provider 선택, `FileHandler`, DI 예제, Spring Boot 4.1.1의 `LoggerContext` 검사는 JDK 25(Temurin)에서 실행했다.
- 결과: **우선 수정할 사항 6건, 표현을 보완할 사항 10건.** 버전 표, 인용문, 탐색 방식의 변천이라는 핵심 전개는 출처와 맞는다. 특정 구성에서만 성립하는 결과를 조건 없이 서술한 문장이 주된 문제다.
- 반영 상태: **본문 반영 완료.** 아래 16개 항목을 모두 반영했고, 본문 수정은 이 기록과 같은 커밋(제목 "Java 로깅 글의 구성별 실행 조건 보완")에 들어 있다. 제안 문장과 다르게 반영한 곳은 해당 항목에 밝혔다.
- 아래 행 번호는 위 커밋 기준이다.

"Codex 지적"이라고 표시하지 않은 항목은 Claude가 찾은 것이다.

## 우선 수정할 사항

### 1. LogAccessor 회귀의 버전과 어댑터 범위가 빠짐 (Codex 지적)

**위치: 본문 1049행, 902행.** 7.0.10 이전 버전에서는 DEBUG 레벨이 꺼져 있어도 메시지를 만든다고 서술했다.

"7.0.10 이전"은 6.2.x까지 포함하는 것으로 해석될 수 있다. 영향을 받는 버전은 7.0.0~7.0.9이고, 이슈는 6.2.x가 해당하지 않는다고 밝힌다. 또 결과는 Commons Logging이 선택한 어댑터에 따라 다르다. DEBUG를 끄고 `LogAccessor.debug(LogMessage.format(...))`을 5회 호출해 인자의 `toString()` 실행 횟수를 셌다.

| Spring Framework | 선택된 어댑터 | `toString()` 실행 |
|---|---|---|
| 7.0.9 | `Slf4jLogFactory` (Logback 1.5.38) | 5회 |
| 7.0.9 | `Jdk14Logger` | 5회 |
| 7.0.9 | `Log4jApiLogFactory` (Log4j Core 2.26.1) | 0회 |
| 7.0.10 | `Slf4jLogFactory` (Logback 1.5.38) | 0회 |

수정 제안:

> 7.0.0~7.0.9에서 로그가 SLF4J나 JUL로 전달되면 DEBUG 레벨이 꺼져 있어도 메시지 문자열을 만듭니다(#37266). 7.0.10 이상을 사용하면 됩니다. Spring Boot 4.1.1은 7.0.9를, 4.1.2는 7.0.10을 사용합니다.

902행의 "7.0에서"도 이 조건에 맞춘다. 마지막 문장은 선택 사항이다.

근거: [#37266](https://github.com/spring-projects/spring-framework/issues/37266), [LogAccessor.java 7.0.10](https://github.com/spring-projects/spring-framework/blob/v7.0.10/spring-core/src/main/java/org/springframework/core/log/LogAccessor.java), `spring-boot-dependencies` 4.1.1과 4.1.2의 POM. 실행 확인.

반영 완료. 물결표는 AsciiDoc의 아래 첨자 문법과 겹칠 수 있어 "7.0.0부터 7.0.9까지"로 바꿨다. 902행에서는 "메시지"를 "메시지 문자열"로 바꿨다.

### 2. LogbackLoggingSystem을 유지하려고 Logback을 제외한다는 모순 (Codex 지적)

**위치: 본문 798행.** `LogbackLoggingSystem`을 바꾸지 않고 구현체를 교체하려면 Logback을 제외해야 한다고 서술했다.

Logback을 제외하면 `LogbackLoggingSystem`도 선택되지 않으므로 전제와 방법이 양립하지 않는다. 이 전제는 2차 검증의 제안을 반영하면서 들어갔다. Spring Boot 4.1.1로 실행한 결과는 아래와 같다.

| 구성 | 결과 |
|---|---|
| Logback + `slf4j-simple` (`slf4j-simple`이 앞) | `IllegalStateException: LoggerFactory is not a Logback LoggerContext ...` |
| 위와 같은 구현체, `slf4j.provider`로 `slf4j-simple` 지정 | 같은 예외 |
| 위와 같은 구현체, `LoggingSystem=none` | 시작됨. `SimpleLoggerFactory` 사용 |
| Logback 제외, `slf4j-simple`만 사용 | 시작됨. `SimpleLoggerFactory` 사용 |

수정 제안:

> 그러나 Spring Boot 4.1.1은 Logback이 클래스패스에 있으면 기본으로 ``LogbackLoggingSystem``을 선택하고, 선택된 팩토리가 ``LoggerContext``인지 검사합니다. 따라서 테스트용 구현체를 사용하려면 Logback을 테스트 실행 구성에서 제외해 다른 로깅 시스템이 선택되게 해야 합니다.

근거: [LogbackLoggingSystem.java 4.1.1](https://github.com/spring-projects/spring-boot/blob/v4.1.1/core/spring-boot/src/main/java/org/springframework/boot/logging/logback/LogbackLoggingSystem.java) 423~434행. 실행 확인.

반영 완료.

### 3. Commons Logging 1.3 이상과 slf4j-jcl이 순환하는 조건 (Codex 지적)

**위치: 본문 247행.** 두 모듈을 함께 사용하면 순환한다고 조건 없이 서술했다.

Commons Logging이 SLF4J를 선택하고, SLF4J가 1.7 계열일 때만 순환한다. 179행의 우선순위와도 맞춰야 한다.

| 구성 (Commons Logging 1.4.0 + `slf4j-jcl` 1.7.36) | 결과 |
|---|---|
| `slf4j-api` 1.7.36 | `IllegalStateException: Recursive update` |
| `slf4j-api` 1.7.36, `log4j-api` 추가 | 순환 없음. `Log4jApiLogFactory` 선택 |
| `slf4j-api` 2.0.20 | 순환 없음. 1.7용 바인딩을 무시하고 NOP로 동작 |

수정 제안:

> Commons Logging 1.3 이상이 SLF4J를 선택하는 구성에서는 SLF4J 1.7의 ``slf4j-jcl``과 함께 사용해도 순환합니다.

근거: [LogFactory.java 1.4.0](https://github.com/apache/commons-logging/blob/rel/commons-logging-1.4.0/src/main/java/org/apache/commons/logging/LogFactory.java) 1415~1444행, [ignoredBindings](https://www.slf4j.org/codes.html#ignoredBindings). 실행 확인.

반영 완료.

### 4. 충돌을 감지하는 시점이 조합마다 다름 (Codex 지적)

**위치: 본문 246행.** 세 조합 모두 초기화 단계에서 예외를 던진다고 서술했다.

`log4j-to-slf4j`와 `log4j-slf4j2-impl` 2.26.1에서는 `LoggerFactory.getILoggerFactory()`가 `Log4jLoggerFactory`를 정상으로 돌려주고, 그다음 `getLogger()`가 `LoggingException`을 던졌다. 나머지 두 조합은 `ExceptionInInitializerError`로 끝났다.

수정 제안:

> (…) 조합은 모듈이 충돌을 감지해 초기화하거나 로거를 만들 때 예외를 던집니다.

근거: [Log4jLoggerFactory.java 2.26.1](https://github.com/apache/logging-log4j2/blob/rel/2.26.1/log4j-slf4j2-impl/src/main/java/org/apache/logging/slf4j/Log4jLoggerFactory.java). 실행 확인.

반영 완료.

### 5. Spring 5.0에서 Logback만 넣으면 된다는 서술에 조건이 빠짐 (Codex 지적)

**위치: 본문 985행.** Log4j 2나 Logback을 클래스패스에 넣기만 하면 그 구현체로 전달된다고 서술했다.

980행의 순서대로 Log4j API를 먼저 찾으므로, Logback과 `log4j-api`가 함께 있으면 Logback으로 전달되지 않는다. `spring-jcl` 5.0.0, Logback 1.5.38, `log4j-api` 2.26.1로 실행하니 `Log4jLog`가 선택되고 INFO 로그는 출력되지 않았다. `log4j-api`를 빼면 Logback으로 전달되었다.

수정 제안:

> Log4j 2나 Logback을 클래스패스에 넣기만 하면 Spring의 로그가 그 구현체로 전달됩니다. 단, Logback을 사용하면서 ``log4j-to-slf4j`` 없이 ``log4j-api``만 추가하면 Log4j API가 먼저 선택되어 Logback으로 전달되지 않습니다.

근거: [spring-jcl 5.0.0 LogFactory.java](https://github.com/spring-projects/spring-framework/blob/v5.0.0.RELEASE/spring-jcl/src/main/java/org/apache/commons/logging/LogFactory.java). 실행 확인.

반영 완료.

### 6. FileHandler의 27번째와 93번째가 재현되는 조건

**위치: 본문 453~454행.** 짧은 메시지에서는 27번째, 300자가 넘는 메시지에서는 93번째라고 서술했으나 로거 이름과 로캘을 밝히지 않았다.

두 값은 재현되지만 조건이 좁다. 한국어 로캘에서는 레벨이 "정보"로 출력되어 한 줄이 2바이트 길어지고, 같은 메시지의 결과가 27번째에서 50번째로 바뀐다.

| 로캘 | 로거 이름 | 메시지 | `app.2.log`의 첫 로그 |
|---|---|---|---|
| en | `x` | `message 1` | 27번째 |
| ko | `x` | `message 1` | 50번째 |
| en | `com.example.Main` | `message 1` | 58번째 |
| en, ko | `x` | 301자 | 93번째 |
| en | `x` | 310자 | 94번째 |
| en | `x` | 600자 | 97번째 |

수정 제안:

> JDK 25의 영문 로캘에서 한 글자 이름의 로거로 실행하고, 가장 오래된 파일인 ``app.2.log``의 첫 로그를 확인했습니다. "message 1"처럼 짧은 메시지에서는 27번째, 301자인 메시지에서는 93번째 로그였고, 그 앞의 로그는 삭제되었습니다. 한국어 로캘에서는 레벨이 "정보"로 출력되어 한 줄이 2바이트 길어지고, 같은 "message 1"의 결과도 50번째로 바뀌었습니다.

근거: 실행 확인. JDK 25 `FileHandler.java` 751행의 `written >= limit` 검사.

반영 완료.

## 표현을 보완할 사항

모두 반영 완료했다. 연결 모듈을 제공하기 시작한 버전은 126행 대신 184행과 199행에 넣었다. 그림은 제목과 화살표 설명을 고쳐 다시 내보냈고, 대체 텍스트의 "SLF4J 1.x"도 1.7로 바꿨다.

| 위치 | 문제와 제안 | 근거 |
|---|---|---|
| 214행, 1057행 (Codex 지적) | 핸들러를 루트 로거에 등록해야 동작한다고 단정했다. 개별 로거에만 등록해도 그 로거의 로그는 전달되었다. "JUL 로거에 등록해야 하며, 보통 루트 로거에 등록합니다"로 바꾼다. 2차에서는 문서가 안내하는 방법이라는 이유로 기각했으나, "해야 합니다"는 실행 결과와 맞지 않아 판정을 바꿨다 | [SLF4JBridgeHandler](https://www.slf4j.org/api/org/slf4j/bridge/SLF4JBridgeHandler.html), 실행 확인 |
| 741~749행 (Codex 지적) | 본문의 검증 코드는 동작하지만, MDC 어댑터가 없어 이벤트의 `getMDCPropertyMap()`을 호출하면 `NullPointerException`이 발생한다. 705행처럼 `context.setMDCAdapter(new LogbackMDCAdapter());`를 추가한다 | Logback 1.5.38, 실행 확인 |
| 253행 (Codex 지적) | "예외가 발생하지 않았고"를 "호출한 코드에 예외가 전달되지 않았고"로 좁힌다. 내부에서 예외를 잡았는지는 확인하지 않았다 | 실행 확인 |
| 260행 (Codex 지적) | `LevelChangePropagator`의 `resetJUL` 기본값은 `false`다. JUL 하위 로거에 FINE을 직접 지정하면 Logback의 DEBUG가 꺼져 있어도 FINE이 켜진 채였고, `resetJUL=true`에서는 꺼졌다. 이 조건을 덧붙인다. 2차에서는 초점이 흐려진다는 이유로 올리지 않았다 | [LevelChangePropagator.java](https://github.com/qos-ch/logback/blob/v_1.5.38/logback-classic/src/main/java/ch/qos/logback/classic/jul/LevelChangePropagator.java), 실행 확인 |
| 578행 | 572행은 자동 탐지를 `LogFactoryImpl`의 단계로 설명하지만, 팩토리를 찾아 캐시하는 것은 `LogFactory.getFactory()`다. "``LogFactory``는 스레드 컨텍스트 클래스로더(TCCL)를 기준으로 팩토리와 로깅 클래스를 찾고, 찾은 팩토리를 클래스로더별로 캐시합니다"로 바꾼다 | [LogFactory.java 1.2](https://github.com/apache/commons-logging/blob/LOGGING_1_2/src/main/java/org/apache/commons/logging/LogFactory.java) 631행, 893행 |
| 878행 | "논의가 #19081로 합쳐졌습니다"는 추론이다. 두 이슈는 `status: declined`로 2016-07-27에 함께 닫혔고, #19081과 서로 링크되어 있다. "반영하지 않기로 하고 닫혔습니다. 관련 논의는 #19081에서 이어졌습니다"로 바꾼다 | [#10000](https://github.com/spring-projects/spring-framework/issues/10000), [#11273](https://github.com/spring-projects/spring-framework/issues/11273) |
| 1037~1041행 | 세 번째 항목은 `spring-jcl`을 없앤 이유가 아니라 JCL API를 유지한 이유다. 이유를 두 가지로 줄이고 이 항목은 목록 밖의 문장으로 옮긴다. 패키지 충돌은 제안자가 든 이유이고, Hoeller는 의도한 설계라는 입장이었다는 점도 밝힌다 | [#32459](https://github.com/spring-projects/spring-framework/issues/32459) |
| 793행의 그림 (Codex 지적) | 그림 제목의 "SLF4J 1.x"는 1.8.0 알파부터 `ServiceLoader`를 사용했다는 765행과 어긋난다. "SLF4J 1.7까지"로 바꾼다. 그림의 `getResources()`도 중복을 확인하는 호출이므로, 실제 연결은 클래스를 직접 참조해 이루어진다는 643~646행과 구분하면 좋다 | [LoggerFactory.java 1.7.36](https://github.com/qos-ch/slf4j/blob/v_1.7.36/slf4j-api/src/main/java/org/slf4j/LoggerFactory.java) |
| 469~470행 (Codex 지적) | 파사드라면 반드시 클래스패스를 탐색해야 한다는 서술이 690행 이후의 `ILoggerFactory` 주입 예제와 어긋난다. "``LoggerFactory.getLogger()`` 같은 정적 메서드로 로거를 얻으려면 파사드가 실행 시점에 구현체를 찾아야 합니다"로 좁힌다 | 본문 690~753행 |
| 126행, 198~199행 (Codex 지적) | 연결 모듈을 제공하기 시작한 버전이 없다. `log4j-slf4j2-impl`은 2.19.0, `log4j-to-jul`은 2.17.2부터 배포되었다. 이전 버전을 사용하는 독자를 위해 덧붙일 수 있다 | Maven Central의 버전 목록 |

## 확인한 사항

| 주장 | 판정 | 근거 |
|---|---|---|
| 268~296행 표의 버전과 날짜 | **확인.** 릴리스 노트 대조. SLF4J, Logback, Log4j 2, Commons Logging은 Maven Central의 목록에서도 최신 버전이다 | [SLF4J](https://www.slf4j.org/news.html), [Logback](https://logback.qos.ch/news.html), [Log4j 2](https://logging.apache.org/log4j/2.x/release-notes.html), [Log4j 3](https://logging.apache.org/log4j/3.x/release-notes.html), [Commons Logging](https://commons.apache.org/proper/commons-logging/changes.html) |
| JCL의 구현체 선택(114~122행, 169행, 179행, 818~823행) | **확인.** 소스 대조와 실행. `log4j-api`만 추가하면 ERROR만 출력되는 것도 확인 | Commons Logging 1.2, 1.4.0 |
| 순환 조합의 결과(244~254행) | **확인.** 3번과 4번 항목의 조건 외에는 실행 결과가 본문과 같다. `jul-to-slf4j`와 `slf4j-jdk14`는 같은 로그를 1,254회 출력한 뒤 `StackOverflowError`로 끝났다 | SLF4J 2.0.20, 1.7.36, Log4j 2.26.1 |
| `PropertyConfigurator`와 `Filter`의 빈 구현(204행) | **확인.** `javap`로 확인 | `log4j-over-slf4j` 2.0.20 |
| `slf4j-jdk-platform-logging`의 추가와 수정 버전(224행), `slf4j-jcl`의 제거 버전(189행), `slf4j-log4j12`의 대체 버전(601행) | **확인.** | [SLF4J News](https://www.slf4j.org/news.html) |
| Log4j와 Logback의 위치 정보 인용문(401행, 410행) | **확인.** 원문 일치 | [Logback Layouts](https://logback.qos.ch/manual/layouts.html), [Log4j 2 Layouts](https://logging.apache.org/log4j/2.x/manual/layouts.html) |
| 위치 정보가 비동기 로거와 appender에 더 큰 영향을 줌(415행) | **확인.** Codex 지적, 재검증 결과 기각. 현행 문서에 "The impact on asynchronous loggers and appenders is even higher"라는 문장이 있다 | [Log4j 2 Async](https://logging.apache.org/log4j/2.x/manual/async.html) |
| Disruptor와 garbage-free 모드의 새 설명(367~369행) | **확인.** 문서 대조 | [Disruptor User Guide](https://lmax-exchange.github.io/disruptor/user-guide/index.html), [Garbage-free logging](https://logging.apache.org/log4j/2.x/manual/garbagefree.html) |
| `AsyncAppender`의 256과 20%(371행) | **확인.** Codex 지적, 재검증 결과 기각. 정수 나눗셈으로 생기는 차이는 한 칸이고, 본문은 매뉴얼의 설명과 일치한다 | [AsyncAppender](https://logback.qos.ch/manual/appenders-async-sift.html) |
| `NoSuchFileException`(461행) | **확인.** 실행 | JDK 25 |
| `StaticLoggerBinder` 비교 표와 발췌(605~641행) | **확인.** 세 소스 대조. 빈 줄과 주석을 뺀 길이는 `slf4j-test`가 가장 짧다 | 본문에 링크된 소스 |
| 다중 바인딩의 출력과 순서를 바꾼 결과(658~669행) | **확인.** 실행 | SLF4J 1.7.36, `slf4j-test` 1.2.0, Logback 1.2.13 |
| DI 예제와 테스트 예제(696~756행) | **확인.** 실행. `slf4j-simple`이 먼저 선택되는 구성에서도 Logback으로 기록되었고, `org.slf4j.MDC`의 값은 전달되지 않았다 | Logback 1.5.38, Spring Framework 7.1.1 |
| SLF4J 2.0의 provider 탐색, 지정, 실패, 1.7용 바인딩 무시(784~790행) | **확인.** 실행. 본문은 클래스를 로딩하지 못한 경우만 설명하므로 Codex의 `LinkageError` 지적은 기각 | `LoggerFactory.java` 2.0.20 |
| `slf4j-api`와 `logback-classic`의 모듈 선언(780~781행) | **확인.** jar의 `module-info` 확인 | 2.0.20, 1.5.38 |
| `System.Logger`의 JUL, SLF4J, 단순 로거 경로(806~809행) | **확인.** 실행. Log4j 쪽은 `Log4jSystemLogger`가 선택되는 것까지 확인. INFO는 Javadoc이 설명하는 기본 동작이므로 Codex 지적은 기각 | [LoggerFinder](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/System.LoggerFinder.html) |
| 자식 클래스로더의 연결 모듈은 발견되지 않음(810~811행) | **확인.** `URLClassLoader`에만 연결 모듈을 두고 컨텍스트 클래스로더로 지정해도 JUL이 선택되었다. 2차 기록의 한계 항목 | 실행 확인 |
| Spring Framework의 릴리스 날짜와 의존 jar(838~866행) | **확인.** Maven Central의 last-modified와 POM 대조 | Maven Central |
| Spring 이슈의 등록 시점과 결과(875~903행) | **확인.** 878행의 표현 외에는 GitHub API의 내용과 맞는다 | 본문에 링크된 이슈 |
| Spring 4.3 레퍼런스와 SLF4J FAQ의 설명(909~944행), Spring Boot 1.5와 2.0.0의 스타터 구성(945~948행, 986행) | **확인.** 문서와 POM 대조 | [Spring 4.3 Reference](https://docs.spring.io/spring-framework/docs/4.3.x/spring-framework-reference/html/overview.html), [SLF4J FAQ](https://www.slf4j.org/faq.html#excludingJCL) |
| Hoeller가 정리한 이유와 인용문(952~966행) | **확인.** 원문 대조 | [#19081](https://github.com/spring-projects/spring-framework/issues/19081) |
| `LogAdapter` 6.2.0 발췌(1007~1031행) | **확인.** 주석 생략 외에는 같다 | [LogAdapter.java](https://github.com/spring-projects/spring-framework/blob/v6.2.0/spring-jcl/src/main/java/org/apache/commons/logging/LogAdapter.java) |
| 모듈 경로의 패키지 충돌(885~888행, 1040행) | **확인.** `spring-jcl` 6.2.0과 `commons-logging` 1.3.5를 함께 두니 컴파일 오류가 났다 | 실행 확인 |
| Spring Boot 4.1.1의 JCL, JUL, Log4j API 전달(339~347행) | **확인.** 실행. 세 호출이 모두 Logback으로 출력되었다 | Spring Boot 4.1.1 |
| 본문의 외부 링크 61개 | **확인.** 모두 200 | curl |

Codex의 지적 중 아래는 항목으로 올리지 않았다. 본문이 틀리지 않고, 덧붙이면 설명의 초점이 흐려진다고 판단했다.

- `System.Logger` 예제의 import를 생략하는 표기, `ServiceLoader`의 바이너리 이름과 등록 파일의 위치
- `log4j-jcl` 2.21.0의 회귀, `SLF4JProvider` 클래스가 없는 `log4j-to-slf4j` 2.8.2 이하의 동작
- `use_tccl=false`의 한계. 591~593행은 문제를 줄일 수 있다고 했고 탐색과 캐시 구조는 그대로라고 밝혔다
- JCL에서 `isDebugEnabled()`가 필요하다는 서술(311행). 본문은 문자열 결합 비용을 설명하므로 `toString()` 지연과는 다른 문제다
- "2.0부터"를 정식 릴리스 기준이라고 밝히자는 제안. 765행이 알파 버전을 따로 설명한다
- 글의 작성일(3행)과 조사 기준일(262행)의 차이. 글이 `draft` 상태이므로 게시할 때 날짜를 갱신하면 된다

## 한계

- `jul-to-slf4j`의 60배와 20%는 SLF4J 문서의 수치다. 재측정하지 않았다.
- `log4j-to-jul`과 `log4j-jul` 조합(240행)은 이번에 실행하지 않았다. 1차 기록에 실행 결과가 있다.
- `Log4jBridgeHandler`(219행)는 문서만 대조했다.
- Spring Boot 실행에는 `spring-boot-dependencies` 4.1.1이 지정한 버전과 일부 다른 버전(SLF4J 2.0.20, Log4j 2.26.1, Commons Logging 1.3.5)을 사용했다. 테스트 프레임워크가 아니라 `SpringApplication`으로 실행했다.
- `LoggerFinder`는 서블릿 컨테이너가 아니라 `URLClassLoader`로 재현했다.
- 라이브러리별 파사드(152행), slf4jtesting의 README(688행), lidalia와 valfirst의 지원 버전(796행)은 이번에 다시 대조하지 않았다.
- CVE-2021-44228의 범위(299~300행)는 Codex가 원문과 대조한 결과를 따랐다. Claude의 대조는 2차 기록에 있다.

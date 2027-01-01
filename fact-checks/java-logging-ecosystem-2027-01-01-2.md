# Java 로깅 라이브러리 생태계 사실 관계 검증 — 2027-01-01 (2차)

- 대상: [java-logging-ecosystem.adoc](../src/content/java-logging-ecosystem.adoc)
- 검토 기준 커밋: `a1a08244466e529a280707d200f998a9781251ea`
- 이전 기록: [2027-01-01 1차 검증](java-logging-ecosystem-2027-01-01.md), [2026-09-27 검증](java-logging-ecosystem-2026-09-27.md)
- 범위: 글 전체. 1차 검증에서 새로 들어간 문장도 포함한다. 이전 판정은 승계하지 않고 다시 대조했다.
- 방법: Codex 리뷰 후 Claude가 1차 출처로 재검증. 연결 모듈 조합, provider 선택, JCL 어댑터, `FileHandler`, 본문 예제는 JDK 25(Temurin 25+36)에서 실행했다.
- 결과: **우선 수정할 사항 6건, 표현을 보완할 사항 14건.** 버전 표, 인용문, 탐색 방식의 변천이라는 핵심 전개는 출처와 맞는다. 버전이나 실행 조건이 빠진 서술이 주된 문제다.
- 반영 상태: **본문 반영 완료.** 아래 20개 항목을 모두 반영했고, 본문 수정은 이 기록과 같은 커밋(제목 "Java 로깅 글에 빠진 버전과 실행 조건 보완")에 들어 있다. 제안 문장과 다르게 반영한 곳은 해당 항목에 밝혔다.
- 아래 행 번호는 위 커밋 기준이다.

"Codex 지적"이라고 표시하지 않은 항목은 Claude가 찾은 것이다.

## 우선 수정할 사항

### 1. LogFactoryService의 제거 안내 메시지는 6.0.10에서 추가됨 (Codex 지적)

**위치: 본문 806행.** 5.1의 변경을 설명하는 문단에서 `LogFactoryService`가 생성될 때 `commons-logging.jar`를 제거하라는 메시지를 출력한다고 서술했다.

5.1.0, 5.3.39, 6.0.9의 소스에는 이 메시지가 없다. 2023년 6월의 #30575로 6.0.10에 추가되었다. 이 문장은 1차 검증의 9번 항목을 반영하면서 들어갔다. 1차 검증은 6.2.0 소스만 확인하고 5.1의 동작으로 서술했다.

수정 제안:

> 6.0.10부터는 ``LogFactoryService``가 생성될 때 ``commons-logging.jar``를 클래스패스에서 제거하라는 메시지도 출력합니다.

근거: [#30575](https://github.com/spring-projects/spring-framework/issues/30575), [LogFactoryService.java 5.1.0](https://github.com/spring-projects/spring-framework/blob/v5.1.0.RELEASE/spring-jcl/src/main/java/org/apache/commons/logging/LogFactoryService.java), [6.0.9](https://github.com/spring-projects/spring-framework/blob/v6.0.9/spring-jcl/src/main/java/org/apache/commons/logging/LogFactoryService.java), [6.0.10](https://github.com/spring-projects/spring-framework/blob/v6.0.10/spring-jcl/src/main/java/org/apache/commons/logging/LogFactoryService.java).

소스 대조 판정. 6.2.0은 메시지가 출력되는 것을 실행 확인했다.

반영 완료.

### 2. JCL이 JUL을 선택하는 조건이 버전마다 다름 (Codex 지적)

**위치: 본문 120행.** Log4j API와 SLF4J가 클래스패스에 없으면 `Jdk14Logger`가 JUL로 보낸다고 버전 구분 없이 서술했다.

이 조건은 1.3 이상에 해당한다. 1.2는 Log4j API와 SLF4J를 찾지 않고, Log4j 1.x를 JUL보다 먼저 찾는다. 471행의 설명과도 어긋난다. `log4j` 1.2.17을 함께 두고 실행하니 1.2는 `Log4JLogger`, 1.4.0은 `Jdk14Logger`를 선택했다.

수정 제안:

> Commons Logging 1.3 이상은 Log4j API와 SLF4J가, 1.2는 Log4j 1.x가 클래스패스에 없으면 JCL에 들어 있는 ``Jdk14Logger``가 JUL로 보냅니다. 별도 모듈이 필요 없습니다.

근거: [LogFactoryImpl.java 1.2](https://github.com/apache/commons-logging/blob/LOGGING_1_2/src/main/java/org/apache/commons/logging/impl/LogFactoryImpl.java) 162~167행, [LogFactoryImpl.java 1.4.0](https://github.com/apache/commons-logging/blob/rel/commons-logging-1.4.0/src/main/java/org/apache/commons/logging/impl/LogFactoryImpl.java) 160~163행. 실행 확인.

반영 완료.

### 3. JUL 순환에서 로그가 반복 출력되는 조건

**위치: 본문 242행.** `jul-to-slf4j`와 `slf4j-jdk14` 조합은 같은 로그를 수백 번 넘게 출력하다가 `StackOverflowError`로 끝난다고 서술했다.

반복 출력은 JUL의 루트 로거에 `ConsoleHandler`가 있을 때만 일어난다. `SLF4JBridgeHandler.removeHandlersForRootLogger()`를 먼저 호출하면 로그 출력 없이 `StackOverflowError`만 발생한다.

| 설치 방법 | 출력 횟수 | 결과 |
|---|---|---|
| `install()`만 호출 | 1,255회 | `StackOverflowError` |
| `removeHandlersForRootLogger()` 호출 후 `install()` | 0회 | `StackOverflowError` |

수정 제안:

> JDK 25에서 실행해 보면 ``jul-to-slf4j``와 ``slf4j-jdk14`` 조합은 ``StackOverflowError``로 끝납니다. JUL의 기본 ``ConsoleHandler``를 제거하지 않았다면 그 전에 같은 로그가 수백 번 넘게 출력됩니다.

근거: 실행 확인. `slf4j-api`, `slf4j-jdk14`, `jul-to-slf4j` 2.0.20을 사용했다.

반영 완료.

### 4. SLF4J 1.x가 ServiceLoader를 사용하지 않았다는 서술과 1.8.0 알파 (Codex 지적)

**위치: 본문 529행, 480행 제목.** SLF4J 1.x는 `ServiceLoader`를 사용하지 않았다고 서술했으나, 623행은 1.8.0 알파 버전부터 사용했다고 설명한다.

1.8.0-alpha1의 `LoggerFactory`에 `ServiceLoader.load(SLF4JServiceProvider.class)` 호출이 있다. 482행처럼 1.7까지로 좁히면 모순이 없어진다.

수정 제안:

> 그러나 SLF4J 1.7까지는 Java의 표준 서비스 탐색 API인 ``ServiceLoader``를 사용하지 않았습니다.

480행의 제목도 "SLF4J 1.7까지의 StaticLoggerBinder"로 바꿀 수 있다. 그림 `slf4j-binding.png`의 "SLF4J 1.x"에도 같은 문제가 있지만, 상자에 `slf4j-api 1.7.x`라고 표시되어 있어 급하지 않다.

근거: [LoggerFactory.java 1.8.0-alpha1](https://github.com/qos-ch/slf4j/blob/v_1.8.0-alpha1/slf4j-api/src/main/java/org/slf4j/LoggerFactory.java) 104행. 소스 대조 판정.

반영 완료. 제목과 본문 17행, 452행, 640행의 "SLF4J 1.x"도 1.7로 바꿨다. 그림은 그대로 두었다.

### 5. ServiceLoader 도입으로 선언 방법만 바뀌었다는 결론 (Codex 지적)

**위치: 본문 657~658행.** 표준 등록 파일을 사용하도록 선언하는 방법이 바뀌었을 뿐이라고 결론을 내렸다.

491행은 1.x의 단점으로 어느 구현체를 선택할지 지정할 방법이 없다는 점을 들었고, 645행과 654행은 2.0.9부터 `slf4j.provider`로 지정할 수 있다고 설명한다. 바뀐 것이 하나 더 있으므로 "뿐입니다"는 앞의 설명과 맞지 않는다.

수정 제안:

> ``ServiceLoader``로 바뀌었다고 해서 구현체 두 개를 함께 사용할 수 있게 된 것은 아닙니다. 구현체를 선언하는 방법이 표준 등록 파일로 바뀌었고, 2.0.9부터 선택할 provider를 지정할 수 있게 되었지만, ``LoggerFactory``가 연결하는 provider는 여전히 하나입니다.

근거: [LoggerFactory.java 2.0.20](https://github.com/qos-ch/slf4j/blob/v_2.0.20/slf4j-api/src/main/java/org/slf4j/LoggerFactory.java)의 `bind()`, [SLF4J News](https://www.slf4j.org/news.html)의 2.0.9. 실행 확인.

반영 완료.

### 6. LogFactory.release()와 메모리 누수의 조건이 빠짐 (Codex 지적)

**위치: 본문 468행.** `release(ClassLoader)`를 호출하지 않으면 메모리 누수가 생길 수 있다고만 서술했다.

사용자 가이드는 바로 이어서 `WeakHashtable`을 사용하므로 `release()`를 호출하지 않아도 클래스로더가 회수될 수 있고, 표준 `LogFactory` 구현은 일반적인 배포에서 문제가 없다고 설명한다. 누수가 생기는 경우로는 `LogFactory`를 부모 클래스로더가, 사용자 정의 팩토리를 자식 클래스로더가 로딩하는 구성을 든다.

수정 제안:

> JCL의 사용자 가이드는 부모 클래스로더가 ``LogFactory``를, 자식 클래스로더가 직접 만든 ``LogFactory`` 구현 클래스를 로딩하는 구성에서 ``LogFactory.release(ClassLoader)``를 호출하지 않으면 자식 클래스로더가 회수되지 않는 메모리 누수가 생길 수 있다고 설명합니다.

근거: [Commons Logging User Guide](https://commons.apache.org/proper/commons-logging/guide.html). 문서 대조 판정.

반영 완료.

## 표현을 보완할 사항

모두 반영 완료했다. 345행과 348행은 출처가 없는 보급 배경과 "프로젝트가 많고"를 삭제하고, Logback이 Log4j 1.x의 후속을 목표로 했다는 [Logback 매뉴얼의 Introduction](https://logback.qos.ch/manual/introduction.html)의 설명과 글쓴이의 의견으로 바꿨다.

| 위치 | 문제와 제안 | 근거 |
|---|---|---|
| 230~243행 (일부 Codex 지적) | 순환을 두 모듈의 조합으로만 설명한다. `log4j-slf4j2-impl`, `log4j-to-jul`, `jul-to-slf4j`를 함께 두면 세 모듈이 순환한다. 실행하니 JUL 호출은 `StackOverflowError`로 끝났고, SLF4J 호출은 `ConsoleHandler`를 제거한 경우 예외 없이 로그만 사라졌다. Commons Logging 1.4.0과 `slf4j-jcl` 1.7.36은 충돌 검사에 걸리지 않고 `Recursive update` 예외가 났다. "모듈 세 개 이상이 이어져 순환하는 경우도 있습니다"를 덧붙인다. 결과는 모듈 버전에 따라 달라질 수 있다는 점도 밝힌다 | 실행 확인 (SLF4J 2.0.20, Log4j 2.26.1) |
| 433행 (Codex 지적), 435행 | 초과량은 마지막 로그 한 건의 크기에 좌우된다. 5,000자 메시지를 기록하니 파일이 5,033바이트였다. "조금 넘을 수 있습니다"를 "마지막 로그 한 건의 크기만큼 넘을 수 있습니다"로 바꾼다. 27번째에서 66번째라는 범위도 메시지가 길면 벗어난다. 81번째와 93번째부터 시작한 경우가 있었다. 범위 대신 "로그 한 건이 길수록 뒤쪽 메시지부터 시작했다"고 설명한다 | JDK 25 `FileHandler.java`의 `written >= limit` 검사, 실행 확인 |
| 104행, 457~462행 (Codex 지적) | JCL의 연결 모듈 설명은 별도 팩토리를 지정하지 않은 구성에서 성립한다. 이 전제는 673행에만 있으므로 표 앞에도 덧붙인다. 462행의 `LogFactoryImpl`은 1.2까지의 기본 구현이므로 457행을 "JCL 1.2까지의 ``LogFactory``는"으로 한정한다 | [LogFactory.java 1.4.0](https://github.com/apache/commons-logging/blob/rel/commons-logging-1.4.0/src/main/java/org/apache/commons/logging/LogFactory.java) |
| 217행 (Codex 지적) | 문서는 `Log4jBridgeHandler`가 Log4j Core를 요구하고 다른 구현체에서는 실패한다고 명시한다. 이 조건을 덧붙인다. 다만 2.26.1을 `log4j-to-slf4j`, Logback과 실행하니 기본 설정에서는 동작했고, `propagateLevels`를 켰을 때만 `NoClassDefFoundError`가 났다 | [JUL-to-Log4j bridge](https://logging.apache.org/log4j/2.x/log4j-jul.html), 실행 확인 |
| 655행 (Codex 지적) | `LoggingSystem` 프로퍼티에는 `none` 외에 다른 구현 클래스의 이름도 지정할 수 있다. "Spring Boot의 로깅 초기화를 유지하면서"를 "기본으로 선택되는 ``LogbackLoggingSystem``을 바꾸지 않으면서"로 한정한다 | [LoggingSystem.java 4.1.1](https://github.com/spring-projects/spring-boot/blob/v4.1.1/core/spring-boot/src/main/java/org/springframework/boot/logging/LoggingSystem.java), 소스 대조 |
| 645행, 654행 (Codex 지적) | `slf4j.provider`에 지정한 클래스를 로딩하지 못하면 오류를 출력하고 `ServiceLoader` 탐색으로 넘어간다. 없는 클래스를 지정하니 Logback이 선택되었다. 테스트 설정의 오타를 놓칠 수 있으므로 한 문장을 덧붙인다 | `loadExplicitlySpecified()` 2.0.20, 실행 확인 |
| 663~666행 (Codex 지적) | `LoggerFinder`는 시스템 클래스로더로 찾는다. WAR의 `WEB-INF/lib`에 연결 모듈을 넣는 것으로는 부족할 수 있다는 점을 덧붙인다 | [JEP 264](https://openjdk.org/jeps/264), [LoggerFinder](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/System.LoggerFinder.html) |
| 702행, 794행 (Codex 지적) | 5.0에서 제외 설정이 필요 없어졌다는 서술이 801행, 870행과 어긋나 보인다. `spring-core`가 가져오던 `commons-logging`의 제외 설정이라고 범위를 밝힌다. 다른 라이브러리가 가져오는 `commons-logging`은 Hoeller도 제외를 권했다 | [#19081](https://github.com/spring-projects/spring-framework/issues/19081), [#21127](https://github.com/spring-projects/spring-framework/issues/21127) |
| 886행 (Codex 지적) | 레벨과 무관하게 `String.valueOf(message)`를 호출하는 것은 SLF4J 어댑터만이 아니다. `Jdk14Logger`도 같다. DEBUG가 꺼진 상태에서 메시지 객체의 `toString()`이 `spring-jcl` 6.2.0은 0회, Commons Logging 1.3.5는 호출마다 실행되었다. "SLF4J와 JUL 어댑터"로 넓힌다 | [Jdk14Logger.java 1.3.5](https://github.com/apache/commons-logging/blob/rel/commons-logging-1.3.5/src/main/java/org/apache/commons/logging/impl/Jdk14Logger.java), 실행 확인 |
| 378행 (Codex 지적) | Log4j Transform Maven Plugin은 Log4j API 호출만 변환한다. 이 글이 권하는 SLF4J 호출에는 적용되지 않는다는 조건을 덧붙인다 | [Log4j Transform Maven Plugin](https://logging.apache.org/log4j/transform/log4j-transform-maven-plugin.html) |
| 177행, 247행 (Codex 지적) | Simple Logger의 ERROR와 콘솔 출력은 기본값이므로 "기본 설정에서는"을 넣는다. SLF4J 문서의 60배는 "can seriously increase"라는 가능성의 표현이므로 "60배 정도로 늘 수 있고"로 낮춘다 | [Simple Logger](https://logging.apache.org/log4j/2.x/manual/simple-logger.html), [Bridging legacy APIs](https://www.slf4j.org/legacy.html) |
| 754행 (Codex 지적) | SLF4J FAQ는 `provided`로 선언해도 IDE의 클래스패스에는 `commons-logging.jar`가 들어간다고 경고한다. 이 단점을 덧붙인다 | [SLF4J FAQ](https://www.slf4j.org/faq.html#excludingJCL) |
| 895행, 909행, 927행 (Codex 지적) | 정리에서 `jul-to-slf4j`의 핸들러 설치 조건이 빠졌다. 참고 자료의 `LoggerFactory.java`와 `LogFactory.java`는 `master`를 가리키므로 `v_2.0.20`, `rel/commons-logging-1.4.0` 태그로 고정한다 | 본문 212행, 334~336행 |
| 345행, 348행 (Codex 지적) | Logback이 널리 사용되기 시작한 배경과 "선택하는 프로젝트가 많고"에는 출처가 없다. 글쓴이의 관찰이라고 밝히거나 출처를 넣는다 | 해당 없음 |

## 확인한 사항

| 주장 | 판정 | 근거 |
|---|---|---|
| 251~286행 표의 버전과 날짜 | **확인.** 릴리스 노트와 Maven Central의 목록 대조 | [SLF4J](https://www.slf4j.org/news.html), [Logback](https://logback.qos.ch/news.html), [Log4j 2](https://logging.apache.org/log4j/2.x/release-notes.html), [Log4j 3](https://logging.apache.org/log4j/3.x/release-notes.html), [Commons Logging](https://commons.apache.org/proper/commons-logging/changes.html) |
| CVE-2021-44228은 `log4j-core`만 해당(288~289행) | **확인.** 원문 대조 | [Security](https://logging.apache.org/security.html) |
| 세 조합의 충돌 감지와 예외(243행) | **확인.** 실행 | SLF4J 1.7.36과 2.0.20, Log4j 2.26.1 |
| Commons Logging 1.3 이상의 선택 순서(167행, 177행, 675~678행) | **확인.** 소스 대조와 실행 | `LogFactory.java` 1.3.0, 1.4.0 |
| `log4j-jcl`과 Commons Logging 1.2의 연결(112행, 473행) | **확인.** 실행 | `log4j-jcl` 2.26.1 |
| `System.Logger`의 JUL, SLF4J, 단순 로거 경로(144행, 665~666행) | **확인.** 실행. 단순 로거는 `--limit-modules java.base`로 확인. Log4j 쪽은 `Log4jSystemLogger`가 선택되는 것까지 확인 | JDK 25 |
| Logback과 Log4j 2의 위치 정보 인용문(384행, 393행) | **확인.** 글자 단위 일치 | [Logback Layouts](https://logback.qos.ch/manual/layouts.html), [Log4j 2 Layouts](https://logging.apache.org/log4j/2.x/manual/layouts.html) |
| `AsyncAppender`의 256과 20%(355행), 비동기 로깅의 단점 네 가지(361~364행) | **확인.** 문서 대조 | [AsyncAppender](https://logback.qos.ch/manual/appenders-async-sift.html), [Log4j 2 Performance](https://logging.apache.org/log4j/2.x/manual/performance.html) |
| `%6$s`와 `NoSuchFileException`(428행, 442행) | **확인.** 실행 | JDK 25 |
| provider가 여럿일 때와 없을 때의 동작(644~646행) | **확인.** 실행. 클래스패스 순서를 바꾸면 선택도 바뀌었다 | SLF4J 2.0.20 |
| Logback의 provider 등록과 모듈 선언(630~639행) | **확인.** jar 확인 | `logback-classic` 1.5.38 |
| 컨텍스트 클래스로더의 문제 두 가지(466~467행) | **확인.** 문서 대조 | [Tech Guide](https://commons.apache.org/proper/commons-logging/tech.html) |
| slf4jtesting README의 static과 singleton(514행) | **확인.** "statics and singletons are an impediment to testable code" | [README](https://github.com/portingle/slf4jtesting) |
| Spring Boot 4.1.1의 스타터와 JUL 핸들러 조건(317~336행) | **확인.** POM과 소스 대조 | [LogbackLoggingSystem.java](https://github.com/spring-projects/spring-boot/blob/v4.1.1/core/spring-boot/src/main/java/org/springframework/boot/logging/logback/LogbackLoggingSystem.java) |
| Spring Boot 1.5와 2.0.0의 스타터 구성(757~759행, 796행) | **확인.** POM 대조 | Maven Central |
| `spring-core` 7.0.0의 `commons-logging` 1.3.5 의존(721행) | **확인.** 최신 버전인 7.1.1도 1.3.5에 의존한다 | Maven Central |
| Spring 이슈 9건의 번호, 날짜, 답변 내용(762~888행) | **확인.** GitHub API로 본문과 댓글 대조 | [#19081](https://github.com/spring-projects/spring-framework/issues/19081), [#32459](https://github.com/spring-projects/spring-framework/issues/32459), [#37266](https://github.com/spring-projects/spring-framework/issues/37266) 등 |
| Hoeller 인용문(778행), `LogAdapter` 6.2.0 발췌(818~842행) | **확인.** 발췌는 주석 일부를 생략한 것 외에는 같다 | [LogAdapter.java](https://github.com/spring-projects/spring-framework/blob/v6.2.0/spring-jcl/src/main/java/org/apache/commons/logging/LogAdapter.java) |
| 본문 예제 네 가지(32~81행, 546~613행) | **확인.** 본문에서 추출해 실행 | JDK 25 |
| 외부 링크 54개 | **확인.** 모두 200 | curl |
| 그림 3장 | **확인.** 4번 항목의 표기 외에는 본문과 맞는다 | 육안 대조 |
| JCL에서는 `isDebugEnabled()`로 감싸야 비용을 피할 수 있음(300행) | **확인.** Codex 지적, 재검증 결과 기각. 지연 평가 객체를 전달해도 Commons Logging 1.2, 1.3.5, 1.4.0은 레벨과 무관하게 `toString()`을 호출했다 | 실행 확인 |
| `SLF4JBridgeHandler`를 루트 로거에 설치(212행) | **확인.** Codex 지적, 재검증 결과 기각. 개별 로거에도 등록할 수 있지만 문서가 안내하는 방법은 루트 로거다 | [SLF4JBridgeHandler](https://www.slf4j.org/api/org/slf4j/bridge/SLF4JBridgeHandler.html) |
| `use_tccl=false`의 효과(474~476행) | **확인.** Codex 지적, 재검증 결과 기각. 본문은 문제를 줄일 수 있다고 했고 캐시 구조는 그대로라고 밝혔다 | [LogFactory.java 1.2](https://github.com/apache/commons-logging/blob/LOGGING_1_2/src/main/java/org/apache/commons/logging/LogFactory.java) |
| `spring-jcl`과 Commons Logging의 탐색 순서가 같음(680행, 851행) | **확인.** Codex 지적, 재검증 결과 기각. Karwasz의 발언과 일치하고, 851행은 "같은 순서"로 한정했다 | [#32459](https://github.com/spring-projects/spring-framework/issues/32459) |

Codex의 지적 중 `log4j-jcl` 2.21.0의 회귀, `LevelChangePropagator`의 `resetJUL`, Log4j의 `Discard` 정책, Android의 다중 바인딩 검사 생략, `System.Logger`의 `Supplier`와 `ResourceBundle` 지원, `ServiceLoader` 서비스 타입의 예외, JPMS의 모듈 해석, 스타터를 사용하지 않는 Spring Boot 구성, 450~451행의 일반화는 항목으로 올리지 않았다. 본문의 서술이 틀리지 않고, 덧붙이면 설명의 초점이 흐려진다고 판단했다.

## 한계

- `jul-to-slf4j`의 60배와 20%는 SLF4J 문서의 수치다. 재측정하지 않았다.
- Spring Boot의 `LoggerContext` 검사와 `LoggingSystem` 지정은 소스로만 확인했다.
- 모듈 경로의 패키지 충돌(857~870행)은 이번에 실행하지 않고 #21146의 오류 메시지만 대조했다. 1차 기록에는 실행 결과가 있다.
- `LoggerFinder`가 WAR의 `WEB-INF/lib`에서 발견되지 않는 상황은 JEP 264의 설명에서 추론했다. 서블릿 컨테이너로 재현하지 않았다.
- 150행의 라이브러리별 파사드는 HikariCP와 Apache POI의 POM만 다시 확인했다. gRPC Java의 JUL 호출은 1차 기록의 소스 확인을 따른다.
- lidalia slf4j-test와 valfirst/slf4j-test의 지원 버전(499행, 653행)은 이번에 다시 대조하지 않았다.

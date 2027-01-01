# Java 로깅 라이브러리 생태계 사실 관계 검증 — 2027-01-01

- 대상: [java-logging-ecosystem.adoc](../src/content/java-logging-ecosystem.adoc)
- 검토 기준 커밋: `f917c032040b5293a91d70b0f7ece923d22c4930`
- 이전 기록: [2026-09-27 검증](java-logging-ecosystem-2026-09-27.md)
- 범위: 글 전체. 버전과 날짜, 인용문, 연결 모듈의 동작, 소스 발췌, 실행 결과, 외부 링크를 봤다. 이전 판정은 승계하지 않고 다시 대조했다.
- 방법: Codex 리뷰(26건) 후 Claude가 1차 출처로 재검증. 연결 모듈 조합, provider 선택, `FileHandler` 로테이션, 모듈 경로 충돌, 본문 예제는 JDK 25에서 실행 확인했다.
- 결과: **우선 수정할 사항 10건, 표현을 보완할 사항 13건.** 파사드와 구현체의 구분, 탐색 방식의 변천이라는 핵심 전개와 버전 표는 출처와 맞는다. 조건 없이 단정한 서술이 주된 문제였다.
- 반영 상태: **본문 반영 완료.** 아래 항목을 모두 반영했고, 본문 수정은 이 기록과 같은 커밋(제목 "Java 로깅 글의 단정에 조건과 예외 보완")에 들어 있다.
- 아래 행 번호는 위 커밋 기준이다.

"Codex 지적"이라고 표시하지 않은 항목은 Claude가 찾은 것이다. "공통"은 둘이 따로 찾은 항목이다.

## 우선 수정할 사항

### 1. log4j-core의 유무만으로 Log4Shell 영향을 판단할 수 없음 (공통)

**위치: 본문 283행.** 의존성 목록에 `log4j-core`가 있는지만 확인해도 영향을 판단할 수 있다고 서술했다.

`log4j-core`가 없으면 제외할 수 있지만, 있으면 버전까지 봐야 한다. 다른 jar에 클래스가 포함된 경우는 의존성 목록에 나타나지 않는다.

수정 제안:

> ``log4j-core``를 배포하지 않는 애플리케이션은 영향 대상에서 제외하고, ``log4j-core``가 있는 애플리케이션만 그 버전이 취약한 범위에 속하는지 확인하면 됩니다.

근거: [Apache Logging Security](https://logging.apache.org/security.html)의 CVE-2021-44228. 문서 대조 판정. 반영 완료.

### 2. 순환 조합이 모두 무한 반복한다는 서술 (공통)

**위치: 본문 229~237행.** 반대 방향의 연결 모듈을 함께 넣으면 호출이 무한히 반복된다고 단정했다.

JDK 25에서 실행한 결과는 조합마다 달랐다.

| 조합 | 결과 |
|---|---|
| `jul-to-slf4j` + `slf4j-jdk14` 2.0.20 (핸들러 설치) | 같은 로그를 반복 출력하다가 `StackOverflowError` |
| `jcl-over-slf4j` + `slf4j-jcl` 1.7.36 | "preempting StackOverflowError" 메시지와 초기화 예외 |
| `log4j-over-slf4j` + `slf4j-reload4j` 2.0.20 | 위와 같음 |
| `log4j-to-slf4j` + `log4j-slf4j2-impl` 2.26.1 | `LoggingException: log4j-slf4j2-impl cannot be present with log4j-to-slf4j` |
| `log4j-to-jul` + `log4j-jul` 2.26.1 | JUL 호출은 provider를 찾지 못했다는 오류, Log4j API 호출은 `LogManager` 초기화 중 `NullPointerException` |
| Commons Logging 1.4.0 + `slf4j-jcl` 1.7.36 | `IllegalStateException: Recursive update` |

수정 제안:

> 호출이 두 파사드 사이에서 반복될 수 있습니다. (…) 실제로 호출이 반복되는지는 조합에 따라 다릅니다.

근거: [Bridging legacy APIs](https://www.slf4j.org/legacy.html), [SLF4J codes](https://www.slf4j.org/codes.html), [Log4jLoggerFactory.java 2.26.1](https://github.com/apache/logging-log4j2/blob/rel/2.26.1/log4j-slf4j2-impl/src/main/java/org/apache/logging/slf4j/Log4jLoggerFactory.java). 실행 확인. 반영 완료.

### 3. Commons Logging 1.3 이상이 SLF4J를 선택하는 조건 (Codex 지적)

**위치: 본문 116행, 165행, 321행, 867행.** `slf4j-api`가 있으면 SLF4J를 선택한다고 서술해 175행과 649~654행의 우선순위와 어긋났다.

`log4j-api`가 있고 `log4j-to-slf4j`가 없으면 Log4j API가 선택된다. Commons Logging 1.4.0, Logback 1.6.10, `log4j-api` 2.26.1을 함께 두고 실행하니 JCL의 INFO와 WARN 로그는 출력되지 않고, ERROR만 Log4j API의 Simple Logger가 출력했다. `log4j-to-slf4j`를 추가하면 모두 Logback으로 전달되었다.

수정 제안:

> ``log4j-api``가 없거나 ``log4j-to-slf4j``가 함께 있으면 ``LogFactory``가 스스로 선택합니다.

근거: [LogFactory.java 1.4.0](https://github.com/apache/commons-logging/blob/rel/commons-logging-1.4.0/src/main/java/org/apache/commons/logging/LogFactory.java)의 `newStandardFactory()`. 실행 확인. 반영 완료.

### 4. log4j-over-slf4j에 appender와 filter 클래스가 없다는 서술 (Codex 지적)

**위치: 본문 200행.** 이 클래스들이 모듈에 없어서 오류가 난다고 서술했다.

2.0.20 jar에는 `Appender`, `ConsoleAppender`, `FileAppender`, `RollingFileAppender`, `Filter` 등이 들어 있다. `Filter`는 생성자만 있는 빈 클래스다. 호환되지 않는 이유가 클래스 부재만은 아니다.

수정 제안:

> appender나 filter를 직접 사용하는 코드는 호환되지 않을 수 있습니다. 일부 클래스는 이 모듈에 없고, ``Filter``처럼 이름만 같은 빈 클래스도 있기 때문입니다.

근거: `log4j-over-slf4j` 2.0.20 jar를 `javap`로 확인, [Bridging legacy APIs](https://www.slf4j.org/legacy.html). 반영 완료.

### 5. Spring Boot의 JUL 전달 조건 (Codex 지적)

**위치: 본문 320~324행.** JUL 호출이 항상 SLF4J로 모인다고 서술했다.

`LogbackLoggingSystem`은 JUL 루트 로거에 핸들러가 없거나 `ConsoleHandler` 하나만 있을 때 `SLF4JBridgeHandler`를 설치한다. Boot 문서는 서블릿 컨테이너나 애플리케이션 서버에 배포하면 JUL 로그가 전달되지 않는다고 명시한다.

수정 제안:

> JUL 호출은 조건이 맞을 때만 SLF4J로 전달됩니다. (…) 아래 그림은 내장 서버로 실행하는 기본 구성의 경로입니다.

근거: [LogbackLoggingSystem.java 4.1.1](https://github.com/spring-projects/spring-boot/blob/v4.1.1/core/spring-boot/src/main/java/org/springframework/boot/logging/logback/LogbackLoggingSystem.java) 142~167행, [Spring Boot Logging](https://docs.spring.io/spring-boot/reference/features/logging.html). 소스 대조 판정. 반영 완료.

### 6. 클래스로더 탐색을 피하는 방법 (Codex 지적)

**위치: 본문 455행.** `commons-logging.jar`를 통째로 대체해야만 한다고 서술했다.

Commons Logging 1.2에도 `use_tccl=false` 설정이 있어서 `LogFactory`를 로딩한 클래스로더로 로깅 클래스를 찾게 할 수 있었다. 클래스로더별 캐시와 팩토리 탐색 구조는 그대로다.

수정 제안:

> 컨텍스트 클래스로더에서 생기는 문제는 ``commons-logging.properties``에 ``use_tccl=false``를 지정해 줄일 수 있었습니다.

근거: [LogFactory.java 1.2](https://github.com/apache/commons-logging/blob/LOGGING_1_2/src/main/java/org/apache/commons/logging/LogFactory.java)의 `getFactory()`. 소스 대조 판정. 반영 완료.

### 7. 테스트 구현체로 교체할 때 Logback을 반드시 제외해야 한다는 서술 (공통)

**위치: 본문 477행, 632행.** 623행에서 `slf4j.provider`를 설명해 놓고 제외가 필수라고 서술했다.

`slf4j-api` 2.0.20, Logback 1.6.10, `slf4j-simple`을 함께 두고 `-Dslf4j.provider=org.slf4j.simple.SimpleServiceProvider`를 지정하니 `SimpleLoggerFactory`가 선택되었다. Spring Boot에서는 `LoggerContext` 검사 때문에 제외가 필요하고, `org.springframework.boot.logging.LoggingSystem=none`으로 로깅 초기화를 끄는 방법도 있다. 1.7용인 lidalia slf4j-test는 SLF4J 2.0을 사용하는 Boot 4.1.1에서 선택되지 않는다.

수정 제안:

> Spring Boot를 사용하지 않는 테스트에서는 Logback이 클래스패스에 함께 있어도 ``slf4j.provider``로 테스트용 provider를 지정할 수 있습니다.

근거: 실행 확인, [LoggingSystem.java 4.1.1](https://github.com/spring-projects/spring-boot/blob/v4.1.1/core/spring-boot/src/main/java/org/springframework/boot/logging/LoggingSystem.java). `none` 설정은 실행하지 않고 소스와 문서로 확인했다. 반영 완료.

### 8. commons-logging을 빼는 다른 방법 (Codex 지적)

**위치: 본문 673행, 706행, 730행.** 의존성마다 제외 설정을 넣는 방법만 있었던 것처럼 서술했다.

SLF4J FAQ는 `provided` 범위 선언과 빈 jar를 안내하고, Spring 4.3 레퍼런스도 빈 jar를 소개한다.

수정 제안:

> SLF4J의 FAQ는 (…) ``provided`` 범위로 선언하는 방법과, 내용이 빈 ``commons-logging`` jar로 대체하는 방법도 안내합니다.

근거: [SLF4J FAQ](https://www.slf4j.org/faq.html#excludingJCL), [Spring 4.3 Reference](https://docs.spring.io/spring-framework/docs/4.3.x/spring-framework-reference/html/overview.html). 반영 완료.

### 9. 두 jar가 함께 있을 때 spring-jcl로 연결되는 조건 (Codex 지적)

**위치: 본문 777행, 841행.** 결과를 조건 없이 단정했다.

`LogFactoryService`는 JCL의 서비스 탐색이 선택했을 때만 동작한다. 시스템 프로퍼티로 다른 팩토리를 지정하면 그쪽이 먼저다. 생성자는 `commons-logging.jar`를 제거하라는 메시지를 출력한다. #20457의 표현도 "most likely JUL"이다.

수정 제안:

> JCL 본래의 ``LogFactory``가 로딩되어도, 다른 팩토리를 지정하지 않았다면 5.1의 ``LogFactoryService``를 거쳐 ``spring-jcl``의 탐색으로 연결됩니다.

근거: [LogFactoryService.java 6.2.0](https://github.com/spring-projects/spring-framework/blob/v6.2.0/spring-jcl/src/main/java/org/apache/commons/logging/LogFactoryService.java), [#20457](https://github.com/spring-projects/spring-framework/issues/20457). 소스 대조 판정. 반영 완료.

### 10. Spring Framework 6.2 레퍼런스 링크가 열리지 않음

**위치: 본문 905행.** `docs.spring.io/spring-framework/reference/6.2/core/spring-jcl.html`이 404를 반환한다. 6.1과 6.2의 다른 주소도 404였다. 나머지 외부 링크는 모두 200이었다.

수정 제안: v6.2.19 태그의 AsciiDoc 원본으로 교체한다.

근거: [spring-jcl.adoc v6.2.19](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/core/spring-jcl.adoc). 반영 완료.

## 표현을 보완할 사항

모두 반영 완료했다.

| 위치 | 문제와 수정 | 출처 |
|---|---|---|
| 420행 (공통) | 파일 이름에 세대 번호만 넣을 수 있다고 했으나 `%u`, `%t`, `%h`도 지원한다. 날짜 기호가 없다고 수정했다. `%u`는 실행 확인 | [FileHandler Javadoc](https://docs.oracle.com/en/java/javase/25/docs/api/java.logging/java/util/logging/FileHandler.html) |
| 392행, 412~415행 (Codex 지적) | `FileHandler`는 기록한 뒤 `written >= limit`를 검사하므로 "넘으면"이 아니라 "도달하면"이다. 48번째라는 값은 메시지 길이에 따라 달라진다. 로거 이름, 메시지, 언어를 바꾼 18가지 실행에서 27~66번째였다 | JDK 25 `FileHandler.java` 751행, 실행 확인 |
| 405행 (Codex 지적) | 형식에 `%6$s`가 없어 스택 트레이스가 기록되지 않는다. 예제에 추가하고 출력되는 것을 실행 확인했다 | [SimpleFormatter Javadoc](https://docs.oracle.com/en/java/javase/25/docs/api/java.logging/java/util/logging/SimpleFormatter.html) |
| 344~348행 (Codex 지적) | 비동기 로깅의 단점은 네 가지다. 변경 가능한 메시지(Stateful messages)가 빠졌다. vCPU 항목은 "느려질 수 있다"를 원문대로 "좋아지기 어렵다"로 낮췄다 | [Log4j 2 Performance](https://logging.apache.org/log4j/2.x/manual/performance.html) |
| 239~242행 (Codex 지적) | JUL에서 꺼진 레벨은 레코드를 만들지 않는다. JUL에서 켜져 있고 SLF4J에서 꺼진 호출의 비용으로 한정했다 | JDK 25 `Logger.java` 1007~1013행, [Bridging legacy APIs](https://www.slf4j.org/legacy.html) |
| 361행, 381행 (Codex 지적) | Log4j Transform Maven Plugin은 빌드 시점에 위치 정보를 기록한다. "비중이 크다"는 문서의 서술(영향이 더 크다)로 바꿨다 | [Log4j 2 Layouts](https://logging.apache.org/log4j/2.x/manual/layouts.html), [Async](https://logging.apache.org/log4j/2.x/manual/async.html) |
| 210행, 215행 (Codex 지적) | `SLF4JBridgeHandler` 설치와 `Log4jBridgeHandler` 방식을 덧붙였다 | [Log4j JUL Bridge](https://logging.apache.org/log4j/2.x/log4j-jul.html) |
| 22행, 144행, 514행 (Codex 지적) | "인터페이스만"에서 "만"을 뺐다. `java.logging` 모듈 조건과 모듈 선언을 덧붙였다 | [LoggerFinder](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/System.LoggerFinder.html), [ServiceLoader](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/ServiceLoader.html) |
| 438행, 449행, 462행 (Codex 지적) | "순서"를 "우선순위"로, `release()`를 정적 메서드인 `release(ClassLoader)`로 바꿨다. `slf4j-log4j12`가 1.7.35부터 `slf4j-reload4j`로 대체된 사실을 덧붙였다 | [LogFactory.java 1.2](https://github.com/apache/commons-logging/blob/LOGGING_1_2/src/main/java/org/apache/commons/logging/LogFactory.java), [SLF4J News](https://www.slf4j.org/news.html) |
| 295~297행 (Codex 지적) | JCL과 `System.Logger`도 `ServiceLoader`를 사용하므로 그 자체는 SLF4J의 차별점이 아니다. 탐색 규칙이 단순하다는 근거로 바꿨다. 글쓴이의 의견이므로 확인이 필요하다 | `LoggerFactory.java` 2.0.20, `LogFactory.java` 1.4.0 |
| 432행, 507행, 870행 (Codex 지적) | SLF4J 1.x도 `getResources()` 같은 표준 API를 사용했다. `ServiceLoader`를 사용하지 않았다고 좁혔다. Commons Logging 1.3은 탐색의 일부만 대체했다 | 위와 같음 |
| 785행, 830행, 840행 (Codex 지적) | `LocationAwareLogger` 조건, 두 모듈을 함께 사용할 때라는 조건, `log4j-jcl`에 관한 Karwasz의 정정을 덧붙였다. 830행은 `spring-core` 6.2.19와 HttpClient 4.5.14를 모듈 경로에 두고 컴파일 오류와 `ResolutionException`을 실행 확인했다 | [#22118](https://github.com/spring-projects/spring-framework/issues/22118), [#32459](https://github.com/spring-projects/spring-framework/issues/32459) |
| 14행, 287행, 342행, 867~868행 (Codex 지적) | "대부분", "일반적"처럼 통계 근거가 없는 단정을 낮추고, 선택 기준은 글쓴이의 선호로 밝혔다 | 해당 없음 |

149행은 사용자 요청으로 예시를 넣었다. Spring Framework(JCL), HikariCP 7.1.0(SLF4J), Apache POI 6.0.1(Log4j API), gRPC Java(JUL)는 배포 POM과 소스의 import로 확인했다.

## 확인한 사항

| 주장 | 판정 | 근거 |
|---|---|---|
| 244~279행 표의 버전과 날짜 전부 | **확인.** 릴리스 노트와 Maven Central의 last-modified가 일치 | [SLF4J](https://www.slf4j.org/news.html), [Logback](https://logback.qos.ch/news.html), [Log4j 2](https://logging.apache.org/log4j/2.x/release-notes.html), [Log4j 3](https://logging.apache.org/log4j/3.x/release-notes.html), [Commons Logging](https://commons.apache.org/proper/commons-logging/changes.html) |
| Logback 1.5.36 이하에서 Janino 조건문을 고쳐야 함(258행) | **확인.** | [Logback News](https://logback.qos.ch/news.html) |
| `log4j-api`만 사용하면 CVE-2021-44228의 영향이 없음(282행) | **확인.** 원문 대조. 이전 기록의 한계 항목 | [Security](https://logging.apache.org/security.html) |
| `AsyncAppender`의 256과 20%(340행) | **확인.** Codex의 정밀화 지적은 반영하지 않음. 매뉴얼의 설명과 일치한다 | [AsyncAppender](https://logback.qos.ch/manual/appenders-async-sift.html) |
| Logback과 Log4j 2의 위치 정보 인용문(367행, 376행) | **확인.** 글자 단위 일치 | [Logback Layouts](https://logback.qos.ch/manual/layouts.html), [Log4j 2 Layouts](https://logging.apache.org/log4j/2.x/manual/layouts.html) |
| 세 파사드 예제와 ServiceLoader 예제(32~81행, 524~590행) | **확인.** 본문에서 추출해 실행 | JDK 25 |
| `logs` 디렉터리가 없으면 `NoSuchFileException`(422행) | **확인.** 실행 | JDK 25 |
| Logback의 provider 등록과 모듈 선언(607~617행) | **확인.** 1.6.10, `slf4j-api` 2.0.20 jar에서도 같다 | jar 확인 |
| SLF4J 2.0.19 `LoggerFactory`의 탐색(620~625행) | **확인.** 2.0.20과 파일이 같다 | [LoggerFactory.java](https://github.com/qos-ch/slf4j/blob/v_2.0.20/slf4j-api/src/main/java/org/slf4j/LoggerFactory.java) |
| Commons Logging 1.4.0의 선택 순서(651~654행) | **확인.** 소스 대조 | `LogFactory.java` 1.4.0 |
| Spring Framework 릴리스 날짜와 1.3.5 의존(666~699행, 852행) | **확인.** | Maven Central |
| Spring Boot 1.5와 2.0.0의 스타터 구성(732~734행, 771행) | **확인.** 1.5.22, 2.0.0 POM 대조 | Maven Central |
| Hoeller 인용문과 세 가지 이유(742~755행) | **확인.** | [#19081](https://github.com/spring-projects/spring-framework/issues/19081) |
| `LogAdapter` 6.2.0 발췌(788~816행) | **확인.** 주석 생략 외에는 같다 | [LogAdapter.java](https://github.com/spring-projects/spring-framework/blob/v6.2.0/spring-jcl/src/main/java/org/apache/commons/logging/LogAdapter.java) |
| #37266의 보고, 당일 수정, 7.0.10 포함(857~860행) | **확인.** 7.0.10 소스에 `isDebugEnabled()` 확인이 있다 | [#37266](https://github.com/spring-projects/spring-framework/issues/37266) |
| 그림 3장 | **확인.** 본문과 어긋나는 연결은 없다 | 육안 대조 |

## 한계

- `jul-to-slf4j`의 60배, 20%는 SLF4J 문서의 수치를 인용한 것이다. 재측정하지 않았다.
- Spring Boot 테스트에서 `LoggerContext` 검사가 실패하는 상황은 소스로만 확인하고 실행하지 않았다.
- SLF4J 1.8.0-alpha0은 태그가 없어 소스를 확인하지 못했다. 601행의 "알파 버전부터"는 alpha1 소스로 확인했다.
- 2027-01-01 기준 Spring Boot의 최신 버전은 4.2.1이다. 본문이 기준으로 삼은 4.1.1의 스타터 의존성과 `LoggerContext` 검사는 4.2.1에서도 같다.

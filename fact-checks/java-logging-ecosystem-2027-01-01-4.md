# Java 로깅 라이브러리 생태계 논리 검증 — 2027-01-01 (4차)

- 대상: [java-logging-ecosystem.adoc](../src/content/java-logging-ecosystem.adoc)
- 검토 기준 커밋: `c257679b7c9497338bcb63af9b92b0b6ed29aa65`
- 이전 기록: [2027-01-01 3차 검증](java-logging-ecosystem-2027-01-01-3.md), [2차](java-logging-ecosystem-2027-01-01-2.md), [1차](java-logging-ecosystem-2027-01-01.md), [2026-09-27 검증](java-logging-ecosystem-2026-09-27.md)
- 범위: 글 전체와 그림 3장의 논리 오류. 문단·표·그림·정리 사이의 모순, 결론이 나오지 않는 추론, 인과와 시간 순서, 과도한 일반화, 용어 정의와 사용의 불일치를 봤다. 버전 표와 인용문 전체는 다시 대조하지 않았다.
- 방법: Codex 리뷰(12건)와 Fable 에이전트의 독립 리뷰(9건), Claude의 검토를 합친 뒤 Claude가 본문, 1차 출처, JDK 25 실행으로 재검증했다. Fable에는 이전 기록과 다른 리뷰의 결과를 보여 주지 않았다.
- 결과: **우선 수정할 사항 5건, 표현을 보완할 사항 14건.** 탐색 방식의 변천이라는 핵심 전개는 성립한다. SLF4J를 선택하는 이유에서 Log4j API와의 비교가 빠진 점과, `spring-jcl` 제거의 결론에서 달라진 동작이 빠진 점이 주된 문제다.
- 반영 상태: **본문 반영 완료.** 아래 19개 항목을 모두 반영했고, 본문과 그림 수정은 이 기록과 같은 커밋에 들어 있다.
- 아래 행 번호는 위 커밋 기준이다.

## 우선 수정할 사항

### 1. SLF4J를 선호하는 이유가 Log4j API와의 비교에서는 성립하지 않음 (Claude, Fable)

**위치: 본문 307~319행, 1064행.** 1064행은 SLF4J와 비교할 대상이 Log4j API라고 하지만, 선택 절은 JCL, `System.Logger`와만 비교했다.

제시한 두 이유인 `{}` 치환과 `ServiceLoader` 탐색은 Log4j API에도 있다. 962행은 API만 보면 Log4j 2가 더 낫다는 평가까지 인용한다.

반영 완료. 두 이유를 JCL과 비교한 장점으로 한정하고, Log4j API와 비교하는 문단과 제목을 추가했다. 이 문단에서 든 이유(Logback이 SLF4J를 직접 구현함)는 본문의 사실에서 끌어낸 것이므로 **저자의 실제 이유와 맞는지 확인이 필요하다.**

근거: [ProviderUtil.java 2.26.1](https://github.com/apache/logging-log4j2/blob/rel/2.26.1/log4j-api/src/main/java/org/apache/logging/log4j/util/ProviderUtil.java), [#19081](https://github.com/spring-projects/spring-framework/issues/19081). 소스 대조 판정.

### 2. spring-jcl을 없앤 뒤 달라진 탐색 동작이 결론에 빠짐 (Claude, Fable)

**위치: 본문 873행, 1043~1060행, 1070행.** 983~985행은 시스템 프로퍼티, 설정 파일, 컨텍스트 클래스로더를 사용하지 않는 것을 `spring-jcl`의 특징으로 들었으나, 7.0의 결론은 탐색 순서가 같다는 점만 근거로 삼았다.

Commons Logging 1.3 이상에는 이 단계들이 있다. `commons-logging.properties`에 `LogFactoryImpl`을 지정하고 Logback 1.5.38과 함께 실행했다.

| JCL API를 제공하는 jar | 설정 없음 | `commons-logging.properties` | 시스템 프로퍼티 |
|---|---|---|---|
| `spring-jcl` 6.2.0 | Logback | Logback | Logback |
| `commons-logging` 1.3.5 | Logback | JUL | JUL |
| `commons-logging` 1.4.0 | Logback | JUL | JUL |

반영 완료. 달라진 단계를 설명하는 문단과 확인이 필요한 경우를 추가하고, "같은 순서"의 범위를 Log4j API와 SLF4J로 한정했다.

근거: [LogFactory.java 1.3.5](https://github.com/apache/commons-logging/blob/rel/commons-logging-1.3.5/src/main/java/org/apache/commons/logging/LogFactory.java)의 `getFactory()`. 실행 확인. 컨텍스트 클래스로더를 끄는 조건은 소스 대조 판정이다.

### 3. 불편을 소개하는 문장과 목록이 맞지 않고, 시간 순서도 어긋남 (Claude, Fable)

**위치: 본문 944~955행.** 불편이 SLF4J 전환 요청으로 이어졌다고 했으나, 목록의 세 항목 중 둘은 대안과 완화책이다. 요청은 2008년과 2009년에 등록되었으므로 Spring Boot 1.5는 원인이 될 수 없다.

반영 완료. 도입 문장을 고치고, 의존성 정리의 불편을 언급한 2008년 12월의 댓글을 근거로 추가했다.

근거: [#10000](https://github.com/spring-projects/spring-framework/issues/10000), [#11273](https://github.com/spring-projects/spring-framework/issues/11273).

### 4. JUL에 직접 지정한 레벨이 계속 적용된다는 설명에 조건이 빠짐 (Codex)

**위치: 본문 261행.** `LevelChangePropagator`를 등록하고 JUL 로거에 FINE을 지정해 실행했다.

| 같은 이름의 Logback 로거 | `resetJUL` | 전파 후 JUL 레벨 |
|---|---|---|
| 레벨 없음 | `false` | FINE |
| 레벨 없음 | `true` | 지정 해제(상위 레벨 상속) |
| INFO | `false` | INFO |
| INFO | `true` | INFO |

이 문장은 3차 검증을 반영하면서 들어갔다.

반영 완료. 근거: Logback 1.5.38 실행 확인.

### 5. 구현체를 모른다는 이유만으로 탐색이 필요하다는 결론은 나오지 않음 (Codex)

**위치: 본문 765~766행.** 바로 앞의 `OrderService`도 구현체를 모르지만 주입으로 해결한다. SLF4J의 정적 접근이 그 요구에서 나왔다는 서술에도 출처가 없었다.

반영 완료. 애플리케이션이 라이브러리에 팩토리를 전달하는 부담을 피하려면 탐색이 필요하다고 바꾸고, 설계 동기에 관한 서술은 뺐다.

## 표현을 보완할 사항

모두 반영 완료했다.

| 위치 | 문제와 수정 | 지적 |
|---|---|---|
| 87행 | 122행의 `Jdk14Logger`처럼 파사드에 포함된 구현 클래스가 빠졌다 | Claude |
| 103행 그림 | `log4j-slf4j2-impl`을 Log4j Core로 바로 연결해 184행의 표, 240행의 순환 설명과 달랐다. Log4j API로 연결했다 | Fable |
| 155행 표 | 238행의 순환 사례인 `slf4j-jdk14`가 표에 없었다. 행을 추가하고 생략한 경로를 밝혔다 | Fable |
| 278행 | 1.6.0에서 제거된 deprecated API를 호출하는 코드도 고쳐야 한다. 공식 문서의 예외는 Janino뿐이지만 릴리스 노트에 제거 목록이 있다 | Codex |
| 325행 | 치환 형식의 차이를 기능이 적다는 근거로 들었다. 기능이 없는 것과 형식이 다른 것을 나눴다 | Claude |
| 388행, 1068행 | JUL에는 `PatternLayout`이 없다. 정리 절의 권고에서는 성능이 중요하다는 조건이 빠졌다 | Claude, Fable |
| 418행 | 다른 스레드의 스택도 `Thread.getStackTrace()`로 조회된다(실행 확인). 이벤트를 처리할 때 호출 위치를 이미 벗어났을 수 있다는 이유로 바꿨다 | Codex |
| 473행, 603행, 774행 | 연결 모듈을 구현체라고 불러 84행의 정의와 달랐다. 603행을 고치고, 이 절에서 넓은 뜻으로 사용한다고 밝혔다 | Claude, Codex, Fable |
| 485행 | 등록 파일이 provider와 다른 jar에 있어도 된다 | Codex |
| 589~592행 | 확장 방식을 더 큰 제약이라고 했지만, `log4j-jcl`처럼 jar만 추가해도 연결되었다. 비교 표현을 뺐다 | Claude, Fable |
| 655행, 792행, 799행 그림 | 지정할 방법이 없다는 서술이 672행의 실험과 어긋났다. 2.0의 목록 순서도 클래스패스에 따라 달라진다고 밝혔다 | Claude, Codex, Fable |
| 848행 | JUL과 `jul-to-slf4j`를 거쳐도 SLF4J로 전달된다(실행 확인). "추가해야 했습니다"를 "보통 추가했습니다"로 바꿨다 | Codex |
| 999~1000행 | Hoeller는 두 jar가 함께 있는 상황을 알고 제외를 권했다. 먼저 로딩된 쪽이 선택된다는 948행과도 맞췄다 | Claude, Fable |
| 1046행 | Gregory는 `spring-jcl`이 불필요하다고만 했고, 같은 알고리즘이라는 설명은 Karwasz의 댓글이다 | Claude, Fable |

## 확인한 사항

| 주장 | 판정 | 근거 |
|---|---|---|
| `spring-jcl`과 `commons-logging`이 함께 있으면 클래스패스 순서에 따라 로딩됨(948행) | **확인.** 실행 | `spring-jcl` 6.2.0, `commons-logging` 1.3.5 |
| Logback을 추가하면 Spring의 로그가 전달됨(992행) | **확인.** Codex 지적, 재검증 결과 기각. 구현체가 여러 개일 때의 동작은 649~655행과 792행에서 설명한다 | 본문 대조 |
| `log4j-to-slf4j`가 있으면 JCL 호출이 SLF4J로 전달됨(1066행) | **확인.** Codex 지적, 재검증 결과 기각. 기본 구성을 요약한 문장이고, 조건은 106행과 825행에 있다 | 본문 대조 |
| 로깅 설정을 두 벌 관리해야 함(762행) | **확인.** Codex 지적, 재검증 결과 기각. 같은 파일을 읽게 하더라도 두 컨텍스트에 각각 적용하고 관리해야 한다 | 본문 대조 |
| 위치 정보를 얻으려면 스택을 캡처해야 함(395행) | **확인.** Codex 지적, 재검증 결과 기각. 396행이 예외를 바로 밝힌다 | 본문 대조 |
| 위치 정보가 비동기 로거와 appender에 더 큰 영향을 줌(417행) | **확인.** 원문 대조 | [Log4j 2 Async](https://logging.apache.org/log4j/2.x/manual/async.html) |

## 한계

- 버전 표, 인용문 전체, 순환 조합의 실행 결과는 다시 확인하지 않았다. 3차 기록의 판정이 최신이다.
- Spring Framework 7.0 애플리케이션 전체가 아니라 JCL API jar만 바꿔 탐색 결과를 비교했다.
- 글의 작성일(3행)과 조사 기준일(264행)은 `draft` 상태를 게시할 때 맞춰야 한다.

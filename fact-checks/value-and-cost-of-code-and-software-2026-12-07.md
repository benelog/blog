# 코드와 소프트웨어의 가치와 비용이 0원에 가까워진다는 주장에 대하여 사실 관계 검증 — 2026-12-07

- 대상: [value-and-cost-of-code-and-software.adoc](../src/content/value-and-cost-of-code-and-software.adoc)
- 검토 기준 커밋: `806648da4ab0e902b6f94b7459d4b354d25eb69b` (작업 트리에 글쓴이의 미커밋 변경 1행이 있으나 검증 범위 밖이고 행 번호에 영향이 없다)
- 이전 기록: [2026-12-06 13차](value-and-cost-of-code-and-software-2026-12-06-13.md) (그 이전 기록은 13차 기록의 머리말에 있다)
- 범위: 2026-12-07 수정분(`375686b`, `c90db02`, `806648d`, 비교 기준 `7e5e6821a0cd9f3d6948abfba6c1d6c039aa5538`). 하이럼의 법칙 인용과 그 해석, AspectJ 소개, 테스트로 구현 코드를 재생성하는 조건과 테스트의 보존 가치, Böckeler 인용의 주어, 바이너리 전망 절의 결론, 비용 절로 옮긴 복제품·오픈소스 검증 문단, 변경이력을 봤다.
- 방법: Codex 적대적 리뷰(`adversarial-review --base 7e5e682`)로 의심 지점 6건을 모은 뒤 Claude가 재검증했다. hyrumslaw.com, Böckeler의 글, Carlini의 글, AspectJ 공식 페이지, Spring Framework 문서는 curl로 받아 태그를 벗기고 문장을 대조했다. GitHub 저장소 2건은 `gh api`로 생성일과 README를 받았다. 모두 소스 대조 판정이고, 실행으로 재현한 항목은 없다.
- 결과: **우선 수정할 사항 2건, 표현을 보완할 사항 4건.** 인용문(하이럼의 법칙)과 출처 소개(Hyrum Wright의 경력, AspectJ, Spring AOP)는 원문과 맞는다. 수정 1은 바이너리 전망 절의 "실험적인 연구에서도 실용적인 사례는 보이지 않는다"는 결론에 글 작성 전(2026-11-26)에 공개된 반례가 있다는 것이다. 수정 2는 Böckeler의 우려를 SDD 전체로 넓힌 주어다.
- 반영 상태: **6건 모두 반영했다(2026-12-07, 미커밋).** 수정 1, 2와 표현 보완 3, 4는 제안 문장 그대로 넣었다. 수정 1은 셋째 문장을 343행의 "일반적인 방식이 되지 않았습니다"와 겹치지 않게 "실험에서는 소스 코드를 건너뛴 바이너리가 나오기 시작했지만, …"으로 바꾸고, 참고 자료에 저장소를 추가했다. 표현 보완 1은 글쓴이의 요청에 따라 '해석으로 유지할 때'의 문장을 골랐다. 표현 보완 2는 글쓴이가 '지켜야 하는'보다 구체적인 표현을 요청해 "바뀌면 장애나 성능 저하로 이어지는 결정마다, 그 문제가 다시 생기면 실패하는 테스트가 있어야 합니다"로 넣었다. 같은 작업에서 `:sectnums:`를 켜고 첫 절과 참고 자료의 번호를 꺼서 절 번호를 주장 번호 (1)~(4)와 맞췄다. 행 번호가 바뀌므로 아래 행 번호는 반영 전 기준이다. 반영 뒤 `korean-tech-writing`의 `lint.py`(금지 0건)와 `./gradlew bake`로 확인했다.
- 아래 행 번호는 위 커밋 기준이다.

## 우선 수정할 사항

### 1. 컴파일러 없이 모델이 작성한 기계어가 기존 구현보다 빠르게 동작한 공개 실험이 있다

**반영 완료.**

**위치: 본문 341~342행.** "아직까지는 실무뿐 아니라 실험적인 연구에서도 소스 코드를 컴파일러로 빌드해 바이너리를 만드는 기존 과정을 벗어난 실용적인 사례는 보이지 않습니다. AI가 더 효율적인 바이너리를 만든다는 이득도 아직 분명하지 않습니다."

2026-11-26에 공개된 저장소 `alesha-pro/machine-code-llm-battle`은 Claude Opus 5.5와 Gemini 4 Neon에게 Qwen3-0.6B(Q8_0)의 추론 엔진을 "raw machine code"로 작성하게 했다. 조건은 "No compiler, no assembler, no linker, no libc"이고, 모델이 작성한 `engine.hex`를 `sed`와 `xxd`로 바이트로 바꾸기만 해서 실행 파일을 만든다. 두 엔진 모두 4개 프롬프트의 기준 토큰을 정확히 재현했고(16/16), AMD EPYC 7642의 32스레드에서 llama.cpp가 초당 103.82토큰일 때 Gemini 4 Neon의 엔진은 188.35토큰(+81.4%), Claude Opus 5.5의 엔진은 125.13토큰(+20.5%)을 냈다. API 비용은 각각 $16.72와 $21.40, 작업 시간은 1시간 43분과 약 65분이다.

한 사람이 특정 모델과 장비에서 측정해 보고한 결과이고, README도 스레드 고정이 EPYC 7642에 맞춰져 있어 다른 CPU에서는 속도가 달라진다고 밝힌다. 그래도 "실험적인 연구에서도 실용적인 사례는 보이지 않는다"와 "더 효율적인 바이너리를 만든다는 이득도 분명하지 않다"는 단정에는 직접 반례가 된다.

이 실험은 글의 논지와도 맞닿는다. 실험자는 바이트 단위 형식 명세(`FORMAT_SPEC.md`), 정답 토큰 목록(`golden_refs.json`), 검증 스크립트(`verify_battle.py`)를 미리 갖췄고, 모델이 작성한 `engine.hex`에는 명령어마다 니모닉 주석이 달려 있다. 정밀한 명세와 판정 기준이 있는 좁은 과제였다는 점을 함께 밝히면 단정을 피하면서 결론도 유지된다.

수정 제안:

> 2026년 11월에는 컴파일러, 어셈블러, 링커 없이 모델이 기계어를 직접 작성한 Qwen3-0.6B 추론 엔진이 특정 서버에서 llama.cpp보다 빠르게 동작했다는 https://github.com/alesha-pro/machine-code-llm-battle[공개 실험]도 나왔습니다.
> 다만 이 실험도 바이트 단위의 형식 명세, 정답 토큰 목록, 검증 스크립트를 미리 갖춘 좁은 과제였고, 모델이 작성한 파일에는 명령어마다 사람이 읽을 수 있는 주석이 달려 있었습니다.
> 실무에서 소스 코드를 건너뛰는 방식이 일반적이 되었다고 보기는 아직 어렵고, 더 빠른 바이너리를 얻는 이득이 다른 종류의 소프트웨어에서도 재현되는지는 분명하지 않습니다.

근거: [machine-code-llm-battle README](https://github.com/alesha-pro/machine-code-llm-battle) (저장소 생성 2026-11-26T09:24:51Z, `gh api`로 확인).

소스 대조 판정. 벤치마크는 재현하지 않았다.

### 2. Böckeler가 경직성과 비결정성을 함께 안을 수 있다고 본 대상은 SDD 전체가 아니다

**반영 완료.**

**위치: 본문 487행.** "그래서 SDD는 MDD의 경직성과 LLM의 비결정성이라는 두 단점을 함께 안게 될 수 있다고 우려했습니다."

원문은 "I wonder if spec-as-source, and even spec-anchoring, might end up with the downsides of both MDD and LLMs: Inflexibility *and* non-determinism."이다. 같은 글은 SDD를 spec-first, spec-anchored, spec-as-source로 나누므로, 'SDD는'이라고 하면 구현 전에 스펙만 먼저 작성하는 spec-first까지 비판 대상으로 넓어진다. 바로 앞 484행도 spec-as-source가 MDD와 닮았다는 지적이다.

수정 제안:

> 그래서 spec-as-source, 나아가 spec-anchored 방식도 MDD의 경직성과 LLM의 비결정성이라는 두 단점을 함께 안게 될 수 있다고 우려했습니다.

근거: [Understanding Spec-Driven-Development: Kiro, spec-kit, and Tessl](https://martinfowler.com/articles/exploring-gen-ai/sdd-3-tools.html), "Spec-anchored and spec-as-source: Are we learning from the past?" 절.

소스 대조 판정.

## 표현을 보완할 사항

### 1. 하이럼의 법칙은 문서와 실행 중인 코드의 동작이 둘 다 변경을 제약한다고 설명한다

**반영 완료.**

**위치: 본문 360~363행, 16행(변경이력).** "그래서 운영 중인 시스템에서는 실행 중인 코드가 문서보다 우선하는 사실상의 명세가 됩니다."

hyrumslaw.com은 사용으로 생긴 암묵적 인터페이스가 구현의 변경을 제약해서, 구현이 "both the explicitly documented interface, as well as the implicit interface captured by usage"를 따라야 한다고 설명한다. 문서에 없는 동작도 사실상의 명세가 된다는 데까지는 원문에서 나오지만, 실행 중인 코드가 문서보다 '우선한다'는 순위는 원문에 없는 글쓴이의 해석이다. 주문 목록 예시(360행)도 정렬을 바꿀 때 점검해야 할 의존성을 보여 줄 뿐, 문서와 구현이 충돌할 때 어느 쪽을 따를지는 정하지 않는다.

해석임을 밝히거나 원문의 범위로 좁히면 된다.

수정 제안(원문 범위로 좁힐 때):

> 그래서 운영 중인 시스템에서는 문서에 명시한 계약뿐 아니라 실행 중인 코드의 동작도 바꾸기 어려운 사실상의 명세가 됩니다.

수정 제안(해석으로 유지할 때):

> 저는 운영 중인 시스템에서는 실행 중인 코드가 문서보다 우선하는 사실상의 명세가 된다고 생각합니다.

근거: [Hyrum's Law](https://www.hyrumslaw.com/) 본문의 "The Law of Implicit Interfaces" 설명.

### 2. 테스트가 실패해야 하는 대상은 모든 구현 결정이 아니라 지켜야 하는 결정이다

**반영 완료.**

**위치: 본문 555행.** "앞에서 본 인덱스 hint나 타임아웃 값처럼 구현 코드에 담긴 결정마다, 그 결정을 바꾸면 실패하는 테스트가 있어야 합니다."

313행의 첫째 조건은 "다시 만들 때도 지켜야 하는" 결정이다. 그런데 555행은 모든 결정에 테스트를 요구한다. 406~408행처럼 인덱스 hint 자체가 아니라 응답 시간이 지켜야 할 조건이라면, hint가 바뀌었다고 실패하는 테스트는 같은 응답 시간을 내는 다른 구현까지 탈락시킨다. 글이 391~393행에서 소개한 spec-kit의 방식(요구 응답 시간과 성능 테스트)과도 어긋난다.

수정 제안:

> 다만 그렇게 할 수 있으려면 앞에서 본 인덱스 hint나 타임아웃 값처럼 구현 코드에 담긴 결정 가운데 다시 만들 때도 지켜야 하는 것마다, 그것을 어기면 실패하는 테스트가 있어야 합니다.

근거: 본문 313행, 391~393행, 406~408행과의 논리 대조. Codex가 함께 제시한 [Testing on the Toilet: Test Behavior, Not Implementation](https://testing.googleblog.com/2013/08/testing-on-toilet-test-behavior-not.html)도 같은 취지다(링크 응답 200 확인).

### 3. 테스트가 있어도 구현을 다시 생성하는 비용과 품질 차이는 따로 든다

**반영 완료.**

**위치: 본문 569~572행.** "수준 높은 테스트가 있다면 AI가 그 테스트를 기준으로 구현 코드를 다시 생성할 수 있기 때문입니다."

바로 앞에서 인용한 Carlini의 실험에서 컴파일러는 GCC torture test를 포함한 대부분의 테스트 스위트에서 99%를 통과했지만, "Even with all optimizations enabled, it outputs less efficient code than GCC with all optimizations disabled"였고 실제 컴파일러를 대체할 수준은 아니었다. 테스트를 통과하는 구현을 다시 만들 수 있다는 것과 기존 구현을 대체할 수 있다는 것은 다르다. 이 차이는 598~600행(생산 비용 절)에서 다루지만, 570행만 보면 테스트만 있으면 구현을 대체할 수 있다고 해석될 수 있다.

이번 수정에서 글쓴이가 간결화를 위해 운영 중인 구현의 교체 비용 문단을 의도적으로 지웠으므로, 문단을 되살리기보다 한정어만 붙이는 것을 제안한다.

수정 제안:

> 수준 높은 테스트가 있다면 그 테스트가 판정하는 범위에서는 AI가 구현 코드를 다시 생성할 수 있기 때문입니다.

근거: [Building a C compiler with a team of parallel Claudes](https://www.anthropic.com/research/building-c-compiler).

### 4. 나 혼자 쓰는 복제품이 충분하다고 해서 원래 제품을 따라잡는 시간이 짧아지지는 않는다

**반영 완료.**

**위치: 본문 281행.** "이런 소프트웨어라면 칼럼의 말대로 복제품으로도 충분할 수 있고, 원래 제품을 따라잡는 데 걸리는 시간도 짧습니다."

276~280행의 조건(실행 환경 하나, 사용자 한 명, 운영 없음)이 줄여 주는 것은 내가 필요한 기능을 갖추는 시간이다. 원래 제품 전체를 따라잡는 시간은 원래 제품의 기능과 호환성 범위가 좌우한다. 칼럼이 예로 든 종류의 Photoshop 복제 프로젝트를 보면, 같은 시기의 PhotoCraft(2026-09-30 생성)는 PSD 호환성을 psd-tools 테스트 파일 309개로 검증하고 있다. 나 혼자 쓰는 용도라는 조건이 이런 범위를 줄여 주지는 않는다.

수정 제안:

> 이런 소프트웨어라면 칼럼의 말대로 복제품으로도 충분할 수 있고, 내게 필요한 기능을 갖추는 데 걸리는 시간도 짧습니다.

근거: 본문 276~280행과의 논리 대조, [PhotoCraft README](https://github.com/storytold/photocraft).

## 확인한 사항

| 주장 | 판정 | 근거 |
|---|---|---|
| 하이럼의 법칙 인용문(352~358행) | **확인.** 페이지의 blockquote를 curl로 받아 글자 단위로 대조했다. | [Hyrum's Law](https://www.hyrumslaw.com/) |
| Hyrum Wright가 Google에서 C++ 핵심 라이브러리를 개선하는 일을 했다(350행) | **확인.** "spent several years improving Google's core C++ libraries". 페이지에 성은 없고 @hyrumwright 계정으로 연결된다. | [Hyrum's Law](https://www.hyrumslaw.com/) "Who's Hyrum?" |
| 그 설명이 하이럼의 법칙으로 알려졌다(350행) | **확인.** 페이지는 Titus Winters가 "Hyrum's Law"라는 이름을 붙이고 널리 알렸다고 밝힌다. | [Hyrum's Law](https://www.hyrumslaw.com/) |
| AspectJ는 Java에 AOP를 더하는 확장 언어다(535행) | **확인.** "a seamless aspect-oriented extension to the Java programming language". | [AspectJ](https://eclipse.dev/aspectj/) |
| Spring AOP도 AspectJ의 애너테이션과 pointcut 표현식을 사용한다(535행) | **확인.** Spring은 AspectJ 5와 같은 애너테이션을 해석하고, pointcut 파싱과 매칭에 AspectJ가 제공하는 라이브러리를 사용한다. 런타임은 Spring AOP이고 AspectJ 컴파일러·위버에는 의존하지 않는다. | [Spring Framework: @AspectJ support](https://docs.spring.io/spring-framework/reference/core/aop/ataspectj.html) |
| Böckeler의 우려가 MDD의 경직성과 LLM의 비결정성을 함께 안는 것(487행) | **확인.** 내용은 맞고 주어만 수정 2에서 다룬다. | [Böckeler](https://martinfowler.com/articles/exploring-gen-ai/sdd-3-tools.html) |
| Carlini 실험의 99% 통과율, GCC보다 비효율적인 생성 코드(표현 보완 3의 전제) | **확인.** | [Carlini](https://www.anthropic.com/research/building-c-compiler) |
| 바이너리 전망 절의 Cornwell 인용과 64% 수치(334~335행) | **확인.** 문장 위치만 옮겼고 내용은 13차 기록에서 확인한 그대로다. | [13차 기록](value-and-cost-of-code-and-software-2026-12-06-13.md) |
| 비용 절로 옮긴 오픈소스 검증 문단(218~221행)과 Photoshop 전망(272~273행) | **확인.** 기존 문장을 옮기며 연결어만 바꿨고, 출처 대조 결과는 이전 기록과 같다. | [13차 기록](value-and-cost-of-code-and-software-2026-12-06-13.md) |
| Codex 지적: 테스트 보존 문단에서 운영 중인 구현의 교체 비용을 복원하라 | **일부 기각.** 같은 논지가 하이럼의 법칙 절(359~363행)과 생산 비용 절(598~600행)에 있어 문단 복원은 필요하지 않다. 한정어만 표현 보완 3으로 제안했다. | 본문 |

## 한계

- machine-code-llm-battle의 벤치마크는 재현하지 않았다. 측정값은 README의 자기 보고다.
- 칼럼이 예로 든 Photoshop 복제 프로젝트가 PhotoCraft인지는 이번에 InfoWorld 원문으로 다시 확인하지 않았다. 표현 보완 4는 논리 대조만으로도 성립한다.
- Hyrum Wright라는 성명은 hyrumslaw.com 본문에 없고 계정 이름(@hyrumwright)으로만 연결된다.

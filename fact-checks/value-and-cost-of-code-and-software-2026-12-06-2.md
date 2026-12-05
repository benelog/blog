# 코드와 소프트웨어의 가치와 비용: '0원이 된다'는 네 가지 주장 사실 관계 검증 (2차) — 2026-12-06

- 대상: [value-and-cost-of-code-and-software.adoc](../src/content/value-and-cost-of-code-and-software.adoc)
- 검토 기준 커밋: `566fa76a7bb1ff8e4fba75aa109e7c46233a4f90` (미커밋 변경 포함)
- 이전 기록: [2026-12-05 1차](value-and-cost-of-code-and-software-2026-12-05.md), [2차](value-and-cost-of-code-and-software-2026-12-05-2.md), [3차(논리)](value-and-cost-of-code-and-software-2026-12-05-3.md), [2026-12-06 1차](value-and-cost-of-code-and-software-2026-12-06.md). 이전 판정을 승계하지 않고 다시 대조했다.
- 범위: 구조 변경 뒤의 논리 흐름(네 주장의 출처를 도입부에서 각 h2 절로 옮김, 도입부에 두 가지 해석 목록을 넣음, 1절 첫머리에 가격과 가치를 구분하는 문단을 넣음), 옮긴 출처 요약이 원문과 맞는지, 앞뒤 참조와 섹션 제목이 본문과 맞는지.
- 방법: 옮긴 출처 네 건(InfoWorld 칼럼, Leonis Capital 분석, spec-kit 문서, Optiver 글)을 curl로 받아 태그를 벗기고 인용문과 핵심 표현을 검색했다. Amodei 발언은 yt-dlp로 받은 WSJ 인터뷰의 영어 자동 자막에서 4분 39초~6분 17초 구간을 읽었다. 본문의 "앞에서", "다음 절에서", "두 갈래" 같은 지시 표현은 grep으로 모아 가리키는 대상의 위치를 확인했다. Codex 작업(`task`)도 돌렸지만 사용량 한도로 지적을 내기 전에 중단되어, 판정은 모두 Claude의 대조에 근거한다. 실행 재현은 없다(소스 대조 판정).
- 결과: **우선 수정할 사항 3건, 표현을 보완할 사항 3건.** 옮긴 인용문은 모두 원문과 글자 단위로 일치하고, 각 절이 출처를 소개한 뒤 반박하는 순서도 맞다. 고칠 곳은 도입부 해석 목록이 남의 해석처럼 서술된 점, 정리 절이 도입부의 바뀐 표현을 따라가지 못한 점, 2절 제목과 본문이 운영 비용을 다르게 다루는 점이다.
- 반영 상태: **6건 모두 작업 트리에 반영함(2026-12-06, 미커밋).** 함께 요청받은 단락 정리(아래 '추가 반영')도 반영했다. 반영 뒤 `korean-tech-writing`의 `lint.py`(검출 0건)와 `./gradlew bake`로 확인했다.
- 아래 행 번호는 기록 작성 시점의 작업 트리(위 커밋 + 미커밋 변경) 기준이다.

## 우선 수정할 사항

### 1. 두 가지 해석을 다른 사람들의 해석처럼 서술했다

**위치: 본문 35행.** "위의 네 주장들은 연결되어 아래와 같이도 해석되고 있습니다." 피동형 "해석되고 있습니다"는 누군가 실제로 네 주장을 이렇게 이어서 해석하고 있다는 사실 진술로 읽힌다. 그런데 이 글에서 인용한 출처 가운데 이 연결을 주장한 곳은 없다. InfoWorld는 복제 비용에서 바로 가격으로 넘어가고, Optiver의 글은 Meyer의 발언 바로 뒤에서 아키텍처, 테스트, 거버넌스, 유지보수가 여전히 필요하다고 덧붙인다. 3차(논리) 기록도 "사슬은 글쓴이가 재구성한 가설이다"라고 판정했고, 그에 따라 커밋 `566fa76`까지의 본문은 "저는 네 주장을 두 갈래로 이어서 읽습니다"라고 글쓴이의 재구성임을 밝혔었다.

수정 제안:

> 저는 네 주장을 다음 두 가지로 이어서 읽습니다.

또는 실제로 이런 해석이 퍼져 있다는 점을 말하려면 그렇게 해석한 글을 출처로 들어야 한다.

근거: [InfoWorld 칼럼](https://www.infoworld.com/article/4234704/the-value-of-software-is-approaching-zero.html), [Optiver 글](https://www.optiver.com/in-exchange/beyond-ai-models-databricks-and-optiver-on-the-future-of-enterprise-ai/)("Software still needs architecture, testing, governance and maintenance, of course."), [3차(논리) 기록](value-and-cost-of-code-and-software-2026-12-05-3.md).

**반영 완료.** 제안 문장 대신 "네 주장을 이어 보면 다음 두 가지 해석이 나옵니다."로 고쳤다. 바로 뒤 40행의 "저는 위의 두 가지 해석에 대해서도 다른 의견을 가지고 있습니다"와 이어 읽으면, 제안 문장("저는 … 이어서 읽습니다")은 글쓴이가 스스로 세운 해석에 반대하는 것처럼 읽히기 때문이다. 고친 문장도 다른 사람이 이렇게 해석한다고 주장하지 않는다.

### 2. 정리 절이 도입부의 바뀐 목록을 가리키지 못한다

**위치: 본문 38행, 409행, 412행.** 정리 절은 "앞의 두 갈래에서 추론이 이어지지 않는 곳은 다음과 같습니다"(409행)로 시작하고, 셋째 단계로 "생산 비용에서 코드 보관이 필요 없다는 결론으로 넘어가는 단계"(412행)를 든다. 도입부는 '두 갈래'라는 말 대신 '두 가지 해석'이라고 부르도록 바뀌었고(35·40행), 둘째 항목(38행)은 "코드는 언제든 다시 만들 수 있고, 자연어로 된 스펙이 진실의 원천(source of truth)이 된다"여서 '보관할 필요가 없다'는 결론이 빠졌다. 3절이 반박하는 대상도 "코드를 보관하지 않고 스펙에서 다시 생성하면 된다는 주장"(231행)이다.

수정 제안:

- 38행: "* 코드의 생산 비용이 내려가니 코드는 언제든 다시 만들 수 있어 보관할 필요가 없고, 자연어로 된 스펙이 진실의 원천(source of truth)이 된다"
- 409행: "앞의 두 가지 해석에서 추론이 이어지지 않는 곳은 다음과 같습니다."

근거: 본문 대조 판정.

**반영 완료.** 두 문장 모두 제안대로 고쳤다.

### 3. 2절 제목은 운영 비용을 개발 비용에 포함하고, 본문은 따로 더한다

**위치: 본문 107행, 115행.** 제목은 "소프트웨어의 개발 비용 : 스펙 결정, 검증, 운영의 비용이 포함됨"이다. 본문 115행은 "사서 사용하는 대신 직접 만드는 쪽이 유리한지를 판단하려면 배포한 뒤의 운영 비용까지 합쳐서 비교해야 하므로, 이 절에서는 운영 비용도 함께 봅니다"라고, 운영 비용이 개발 비용 밖에 있지만 비교를 위해 더한다고 설명한다. Amodei의 발언도 만든 비용을 사용자에게 나눠 회수하는 문제(개발 비용)이고, 188행의 반박은 운영 비용이 이와 별개로 존재한다는 논리다. 제목대로 운영 비용이 개발 비용에 포함된다고 하면 이 반박의 구분이 흐려진다. 커밋 `566fa76`의 제목은 "소프트웨어의 개발과 운영 비용: 스펙 결정, 검증, 운영"이었다.

수정 제안:

> == 소프트웨어의 개발 비용: 스펙 결정, 검증, 그리고 운영 비용

또는 원래 제목 "소프트웨어의 개발과 운영 비용: 스펙 결정, 검증, 운영"으로 되돌린다. 제목 규칙(명사형)에 맞추려면 "포함됨" 같은 서술형 어미를 빼는 편이 낫다.

근거: 본문 대조 판정.

**반영 완료.** "== 소프트웨어의 개발 비용과 운영 비용: 스펙 결정, 검증, 운영"으로 고쳤다.

## 표현을 보완할 사항

### 1. Amodei의 발언은 '개인이 본인에게 맞는 소프트웨어'까지 말하지 않는다

**위치: 본문 74행.** "다음 절에서 소개할 Amodei의 말처럼 개인이 본인에게 맞는 소프트웨어를 직접 만들어 사용하는 경우도 늘어납니다." 자막에서 Amodei가 한 말은 수백만 사용자에게 나눠 회수해야 한다는 전제가 틀릴 수 있다는 것, 그리고 이 회의를 위해 사람들이 서로 대화하는 앱을 몇 센트에 만드는 예다. 적은 사용자를 위해 만드는 소프트웨어라는 점은 맞지만, 사용 주체가 '개인'이고 '본인에게 맞춘' 소프트웨어라는 내용은 없다. 2절의 Amodei 소개에서 회의 앱 설명을 뺐기 때문에 독자가 이 차이를 확인할 단서도 없어졌다.

수정 제안:

> 다음 절에서 소개할 Amodei의 말처럼 소수의 사용자만을 위해 소프트웨어를 만들어 사용하는 경우도 늘어납니다.

근거: [WSJ 인터뷰](https://www.youtube.com/watch?v=K7F6ohcBJus) 자동 자막 5분 34초~5분 59초("the premise that you need to amortize a piece of software you build across millions of users that may start to be false like for this meeting it might cost a few cents to just say I don't know let's let's let's make some app so people can talk to each other or you know I it just it it just may be very flexible and recyclable").

**반영 완료.** 제안대로 고쳤다.

### 2. 1절의 Leonis 요약에 가격 결정력 하락을 근거로 더할 수 있다

**위치: 본문 69행, 73~75행.** 본문은 Leonis가 말한 0을 기업 가치로 정리했고(69행), 이는 원문의 "zero-value threshold"와 "Traditional valuation frameworks like ARR multiples"에 맞다. 다만 Leonis 글은 가격도 다룬다. AI SDR 사례에서 기존 플랫폼이 같은 기능을 복제해 구독 상품에 묶으면 "stand-alone pricing power takes a significant hit"라고 쓴다. 73~75행의 "코드를 만드는 비용이 내려가면 비슷한 기능의 소프트웨어가 많아지고 … 가격이 내려가거나 0원이 될 수 있습니다"를 뒷받침하는 원문 근거로 사용할 수 있다. 현재 서술이 틀린 것은 아니다.

수정 제안(선택):

> Leonis Capital의 분석대로 코드를 만드는 비용이 내려가면 비슷한 기능의 소프트웨어가 많아집니다. 이 글은 기존 플랫폼이 같은 기능을 복제해 구독 상품에 묶으면 단독 제품의 가격 결정력이 크게 떨어진다는 사례도 듭니다.

근거: [Leonis Capital, Zero or hero (Part II)](https://www.leoniscap.com/research/zero-or-hero-a-technical-framework-for-valuing-ai-companies-(part-ii-ai-applications))("Platform bundling erodes pricing power. … When an incumbent CRM or marketing‑automation suite folds an AI SDR into its subscription tier, stand‑alone pricing power takes a significant hit.").

**반영 완료.** 둘째 문장의 주어는 이 블로그 글과 헷갈리지 않게 "Leonis Capital의 글은"으로 바꾸고, `lint.py`가 은유 동사로 검출한 "묶으면"은 "포함하면"으로 바꿨다.

### 3. h2 제목의 쌍점 띄어쓰기가 섞여 있다

**위치: 본문 43행, 107행, 212행, 359행.** 43행과 107행은 "가치 : 시장", "개발 비용 : 스펙"처럼 쌍점 앞을 띄었고, 212행과 359행은 "가치: 세부", "생산 비용: 토큰"처럼 붙였다. 한글 맞춤법의 문장 부호 규정은 쌍점을 앞말에 붙여 쓴다. 사실 관계와는 무관한 표기 문제다.

수정 제안: 43행과 107행의 " : "를 ": "로 바꾼다.

근거: 국립국어원 한글 맞춤법 부록 '문장 부호' 쌍점(:) 항목.

**반영 완료.** 107행은 우선 수정 3번에서 제목을 바꾸면서 함께 고쳤다.

## 추가 반영: 1절의 오픈소스 검증 단락

검증 결과는 아니지만 같은 요청에서 함께 반영했다. 1절의 "다시 작성하는 비용이 내려가도 줄지 않는 가치가 있습니다"로 시작하는 단락(88~92행)은 앞 문단의 HBS 추정과 정리 절의 소프트웨어 가치 항목, 355행의 "앞에서 오픈소스의 가치로 든 오랜 검증"이 기대는 1절의 논거라서 그대로 두었다. 뒤 절을 미리 알리던 마지막 문장(92행)만 지우고, 검증 비용 절의 사례 소개 끝에 "앞에서 오픈소스의 가치로 든 오랜 검증을 새로 생성한 코드가 쉽게 대신하지 못하는 이유도 이 사례들에서 볼 수 있습니다."를 넣어 거꾸로 연결했다.

## 확인한 사항

| 주장 | 판정 | 근거 |
|---|---|---|
| 45~54행: InfoWorld 칼럼(Andrew C. Oliver, 2026년 10월)의 인용문과 네트워크 효과 결론 | **확인.** 인용문 글자 단위 일치. "If your software doesn't have a network effect, there is no reason to pay you; I'll make my own" | [InfoWorld](https://www.infoworld.com/article/4234704/the-value-of-software-is-approaching-zero.html) |
| 66~68행: 칼럼은 '가치'라는 단어를 사용했지만 근거와 결론은 돈을 낼 이유에 관한 것이고, 0달러는 가격에 해당 | **확인.** "software is approaching the value of $0", "If the value of software turns to $0, then what is the motivator and business model for the software industry?" 칼럼의 'value'는 판매 수익과 사업 모델의 문맥에서 사용됐다 | 위와 같음 |
| 57~64행: Leonis Capital 2025년 4월 분석, 저자 셋, 인용문 | **확인.** 인용문 글자 단위 일치. 게시일 2025-04-22 | [Leonis Capital](https://www.leoniscap.com/research/zero-or-hero-a-technical-framework-for-valuing-ai-companies-(part-ii-ai-applications)) |
| 69행: Leonis가 말한 0은 기반 모델에 기능을 흡수당한 AI 애플리케이션의 기업 가치 | **확인.** "the zero-value threshold, where an application's value plummets to nothing once a foundation model catches up", "Traditional valuation frameworks like ARR multiples fall short" | 위와 같음 |
| 70행: 이 글에서 인용한 출처 가운데 효용이 0이 된다고 주장한 곳은 없음 | **확인.** InfoWorld(가격·사업 모델), Leonis(기업 가치), Optiver(코드의 비용), Amodei(소프트웨어의 비용), spec-kit(코드의 위상), CNBC-TV18 D'Souza 인터뷰(코딩이라는 행위의 가치) 모두 사용자가 얻는 효용을 대상으로 하지 않는다 | 각 출처 |
| 109~111행: Amodei, 2026 다보스 WSJ 인터뷰, "거의 무료", 수백만 사용자에게 나눠 회수한다는 전제, 몇 센트(a few cents) | **확인.** 자막 5분 34초~5분 50초. 앞 문맥(4분 39초~5분 34초)은 Anthropic 엔지니어가 코드를 직접 작성하지 않고 Opus가 만든 코드를 고치기만 한다는 이야기와 Claude Cowork를 1주 반 만에 거의 전부 Claude Opus로 만들었다는 예이므로, "cheap"은 만드는 비용의 하락을 가리킨다. 두 번째 주장(개발 비용)에 대응시킨 분류와 맞다 | [WSJ](https://www.youtube.com/watch?v=K7F6ohcBJus) |
| 111행: 몇 센트가 어떤 비용 항목인지 | **한계.** 자막에는 토큰 비용이나 사람의 시간 같은 비용 항목이 나오지 않는다. 본문은 "몇 센트면 될 수 있다"까지만 옮겨 원문의 범위를 넘지 않는다 | 위와 같음 |
| 214행: 세 번째 주장이 SDD와 함께 나온다는 소개, 219~225행 spec-kit 인용문 | **확인.** 인용문 글자 단위 일치 | [spec-kit: spec-driven.md](https://github.com/github/spec-kit/blob/main/spec-driven.md) |
| 361~370행: Optiver의 2026년 7월 글, Meyer의 "The cost of code is going to zero.", 바로 다음 문장의 덧붙임 | **확인.** 인용 바로 다음 문장이 "Software still needs architecture, testing, governance and maintenance, of course." | [Optiver](https://www.optiver.com/in-exchange/beyond-ai-models-databricks-and-optiver-on-the-future-of-enterprise-ai/) |
| 출처를 소개하기 전에 참조하는 곳 | **확인.** 1절의 Amodei 참조(74행)는 "다음 절에서 소개할"로 미리 알린다. 2절의 "앞에서 본 InfoWorld의 칼럼"(127·184행)은 1절에서 소개한 뒤다. 3절의 "앞에서 소개한 워크숍"(230행)은 135행에서 소개한 뒤다. 4절의 C 컴파일러 실험 참조는 346행 이후다 | 본문 대조 |
| 104~105행: InfoWorld와 Leonis가 대가를 받을 조건으로 든 항목(네트워크 효과, 깊은 업무 통합·규제 대응·독점 데이터) | **확인.** "moats from deep workflow integration, regulation and compliance, and proprietary data advantages" | [Leonis Capital](https://www.leoniscap.com/research/zero-or-hero-a-technical-framework-for-valuing-ai-companies-(part-ii-ai-applications)) |

## 한계

- Codex 적대적 리뷰는 사용량 한도로 지적을 내기 전에 중단됐다. 이번 기록에는 Codex의 지적이 없고, 판정은 모두 Claude가 원문과 본문을 대조한 결과다. 다른 눈으로 찾는 과도한 일반화나 빠진 예외는 이번에 보강되지 않았으므로, 한도가 풀린 뒤 다시 돌려 볼 만하다.
- 이번 범위는 구조 변경과 옮긴 출처였다. Linux·HBS 연구·게임 사례·C 컴파일러 실험·MDE 연구 같은 나머지 인용과 수치는 [2026-12-06 1차 기록](value-and-cost-of-code-and-software-2026-12-06.md) 이후 바뀌지 않았으므로 다시 받지 않았다.
- 검증 중 대화에서 "Leonis 글에는 가격 이야기가 없다"고 말했으나 틀렸다. 원문은 AI SDR 사례에서 가격 결정력 하락을 다룬다(표현 보완 2번). 본문에서 지운 88행("Leonis Capital의 글도 모든 소프트웨어의 가격이 0원이 된다는 주장은 아니였습니다")의 문제는 가격을 전혀 다루지 않아서가 아니라, Leonis의 0이 기업 가치를 가리키고 이 절의 출처 소개와 겹친다는 데 있었다.

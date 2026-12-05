# 코드와 소프트웨어의 가치와 비용: '0원이 된다'는 네 가지 주장 사실 관계 검증 (3차) — 2026-12-06

- 대상: [value-and-cost-of-code-and-software.adoc](../src/content/value-and-cost-of-code-and-software.adoc)
- 검토 기준 커밋: `81057cbb34b55bfcce8b78e8a066ee948d9aae7e`
- 이전 기록: [2026-12-05 1차](value-and-cost-of-code-and-software-2026-12-05.md), [2차](value-and-cost-of-code-and-software-2026-12-05-2.md), [3차(논리)](value-and-cost-of-code-and-software-2026-12-05-3.md), [2026-12-06 1차](value-and-cost-of-code-and-software-2026-12-06.md), [2차](value-and-cost-of-code-and-software-2026-12-06-2.md). 이전 기록은 이번 범위의 문단을 다루지 않았다.
- 범위: 커밋 `81057cb`에서 추가된 자연어 규약 문단(299~305행)과 참고 자료 세 건(543~545행). 같은 커밋의 '효용 가치' → '사용 가치' 용어 변경은 사실 주장이 아니어서 범위에서 뺐다.
- 방법: Codex 적대적 리뷰(`adversarial-review --base HEAD~1`) 후 Claude가 1차 출처로 재검증. RFC 2119·8174는 rfc-editor.org의 텍스트판을, ASD-STE100은 소개 페이지와 Issue 9 PDF(434쪽)를 curl로 받아 pdftotext로 검색했다. 컴파일러 관련 주장은 Go 언어 명세와 C11 초안 N1570(port70.net HTML판)으로 대조했다. 실행 재현은 없다(소스 대조 판정).
- 결과: **우선 수정할 사항 1건, 표현을 보완할 사항 2건.** RFC와 STE의 사실 관계(연도, 저자, 정의, 수치)는 원문과 맞다. 다만 문단의 결론(305행)이 '컴파일러는 코드가 단 하나의 동작으로 해석됨을 보장한다'는 잘못된 전제에 기대고 있고, STE의 '한 단어 한 뜻·한 품사'는 원문이 '대체로(In general)'라고 한정한 원칙이다.
- 반영 상태: **3건 모두 반영함(2026-12-06).** 반영 커밋은 이 기록을 갱신한 커밋과 같다.
- 아래 행 번호는 위 커밋 기준이다.

## 우선 수정할 사항

### 1. 컴파일러는 코드가 단 하나의 동작으로 해석된다고 보장하지 않는다

**위치: 본문 304~305행.** "이런 규약을 따르더라도 자연어 명세는 컴파일러가 검증하는 소스 코드에 비하면 상대적으로 모호하고 느슨할 수밖에 없습니다. 규약을 지켰는지는 사람이나 검사 도구가 확인할 수 있어도, 문장이 단 하나의 동작으로 해석되는지를 컴파일러처럼 보장해 주지는 않기 때문입니다."

305행은 컴파일러가 '단 하나의 동작'을 보장한다고 전제한다. 그러나 언어 사양은 정상적으로 컴파일되는 코드에도 여러 동작을 허용한다. Go 명세는 맵 순회 순서를 정하지 않고 순회할 때마다 같다고 보장하지도 않는다. C11은 표준이 둘 이상의 가능성을 두고 어느 것을 고를지 정하지 않는 '미지정 동작(unspecified behavior)'을 정의하고, 그 예로 함수 인자의 평가 순서를 든다. 컴파일러가 보장하는 것은 코드가 문법과 타입 규칙에 맞는다는 점이고, 동작이 하나로 정해진다는 점이 아니다.

304행의 비교(자연어 명세가 소스 코드보다 상대적으로 모호하다) 자체는 문단 앞뒤의 논지와 맞으므로, 근거 문장만 고치면 된다. 소스 코드의 뜻은 언어 사양이 정하고, 사양이 여러 동작을 허용하는 곳도 사양에 명시되어 있다는 점이 자연어와의 차이다.

수정 제안:

> 규약을 지켰는지는 사람이나 검사 도구가 확인할 수 있지만, 그 문장의 뜻을 하나로 정해 주는 사양은 없기 때문입니다. 소스 코드는 언어 사양이 문법과 의미를 정하고, 동작을 하나로 정하지 않는 곳도 사양에 명시되어 있습니다.

근거: [Go 언어 명세, For statements with range clause](https://go.dev/ref/spec#For_range)("The iteration order over maps is not specified and is not guaranteed to be the same from one iteration to the next."), [C11 초안 N1570 3.4.4](http://port70.net/~nsz/c/c11/n1570.html#3.4.4)("EXAMPLE An example of unspecified behavior is the order in which the arguments to a function are evaluated.").

Codex 지적(high), 재검증 결과 확인. Codex가 제안한 대체 문장("명세가 정하지 않은 예외 처리나 처리 순서는 구현자가 코드로 결정해야 할 수 있습니다")은 304행의 비교 대상(자연어 대 소스 코드)을 바꿔 버리므로 채택하지 않았다.

**반영 완료.** 수정 제안 문장 그대로 305행을 두 문장으로 바꿨다.

## 표현을 보완할 사항

### 1. STE의 '한 단어 한 뜻·한 품사'는 예외가 있는 원칙이다

**위치: 본문 303행.** "단어마다 뜻과 품사를 하나씩만 허용한 약 900개의 승인 단어와 53개의 작성 규칙으로 영어 자체를 제한합니다."

STE 소개 페이지와 Issue 9 본문은 모두 "In general"을 붙인다. Issue 9는 둘 이상의 품사로 승인된 단어가 있다고 밝히고 `clean`(동사·형용사)을 예로 들며, 둘 이상의 품사와 뜻으로 승인된 소수의 단어로 `flush`(동사 '액체를 흘려 제거하다', 형용사 '다른 표면과 같은 높이인')를 든다. 사전 항목에도 `FLUSH (adj)`와 `FLUSH (v)`가 따로 있다. 또 STE는 사전에 없는 회사·분야별 기술 명사와 기술 동사(technical nouns, technical verbs)를 허용한다. 수치(약 900개, 9개 절 53개 규칙)는 원문과 맞다.

수정 제안:

> 항공 정비 문서에 사용하는 ASD-STE100 Simplified Technical English는 약 900개의 승인 단어와 53개의 작성 규칙으로 영어 자체를 제한하고, 승인 단어는 원칙적으로 뜻과 품사를 하나씩만 갖도록 했습니다.

근거: [About ASD-STE100](https://asd-ste100.org/about_STE.html)("In general, each word has only one meaning and is approved with only one part of speech.", "53 writing rules in 9 sections", "approximately 900 words"), [ASD-STE100 Issue 9 PDF](https://www.asd-ste100.org/assets/files/ASD-STE100_ISSUE9.pdf) 36쪽("In general, each word has only one meaning…"), 47쪽(`clean`), 121쪽(`flush` 설명), 253쪽(사전의 `FLUSH (adj)`·`FLUSH (v)` 항목). 쪽 번호는 PDF 뷰어 기준이다.

Codex 지적(medium), 재검증 결과 확인.

**반영 완료.** 수정 제안 문장 그대로 반영했다(링크는 유지).

### 2. SHOULD 예시는 모호함보다 구현자의 재량을 보여 준다

**위치: 본문 301행.** "그런데 SHOULD는 '특정 상황에서는 무시할 타당한 이유가 있을 수 있다'는 뜻이라 어떤 상황이 그런지는 여전히 구현하는 사람이 판단해야 합니다."

번역은 RFC 2119 §3과 맞는다. 다만 원문은 이어서 "but the full implications must be understood and carefully weighed before choosing a different course"라는 조건을 둔다. SHOULD의 요구 수준 자체는 정의되어 있고, 예외에 해당하는지가 구현자의 판단으로 넘어간다는 뜻이다. 그래서 이 예시는 '규약을 지켜도 판단의 여지가 남는다'(304행의 '느슨하다')는 뒷받침하지만, 단어의 뜻이 여러 가지로 읽힌다는 의미의 '모호하다'를 직접 보여 주지는 않는다. 표기 자체에 해석 차이가 있었던 사례는 302행의 RFC 8174다.

수정 제안:

> 그런데 SHOULD는 '특정 상황에서는 무시할 타당한 이유가 있을 수 있지만, 다른 방식을 택하기 전에 그 영향을 충분히 이해하고 신중히 따져야 한다'는 뜻이라, 어떤 상황이 그런지는 여전히 구현하는 사람이 판단해야 합니다.

근거: [RFC 2119 §3](https://www.rfc-editor.org/rfc/rfc2119#section-3).

Codex 지적(medium), 재검증 결과 확인. 다만 304행이 '모호하고 느슨할 수밖에'라고 두 성질을 함께 말하고 있어 논리 오류로 보지는 않고, 원문 조건을 생략한 점만 보완 사항으로 둔다.

**반영 완료.** 수정 제안 문장 그대로 반영했다.

## 확인한 사항

| 주장 | 판정 | 근거 |
|---|---|---|
| RFC 2119(1997)는 MUST, SHOULD, MAY 같은 단어가 나타내는 요구 수준을 정의한다(300행) | **확인.** 제목 "Key words for use in RFCs to Indicate Requirement Levels", March 1997, §1~5의 정의 대조 | [RFC 2119](https://www.rfc-editor.org/rfc/rfc2119) |
| RFC 2119는 인터넷 표준 문서에서 사용한다(300행) | **확인.** 초록이 "standards track documents"와 "IETF documents"를 대상으로 밝힌다. 엄밀히는 표준 트랙이 아닌 RFC에도 쓰이지만 본문 서술과 충돌하지 않는다 | [RFC 2119 Abstract](https://www.rfc-editor.org/rfc/rfc2119) |
| SHOULD는 '특정 상황에서는 무시할 타당한 이유가 있을 수 있다'는 뜻이다(301행) | **확인.** §3 "there may exist valid reasons in particular circumstances to ignore a particular item"과 일치. 뒤따르는 조건 생략은 위 보완 사항 2 | [RFC 2119 §3](https://www.rfc-editor.org/rfc/rfc2119#section-3) |
| 2017년 RFC 8174가 소문자 표기의 모호함을 이유로 대문자일 때만 정의된 뜻을 가진다고 보완했다(302행) | **확인.** May 2017, "Updates: 2119". §1이 "are often capitalized"라는 문구 때문에 소문자 해석에 혼란이 있었다고 밝히고, "only UPPERCASE usage of the key words have the defined special meanings"로 고쳤다 | [RFC 8174 §1, §2](https://www.rfc-editor.org/rfc/rfc8174) |
| STE는 항공 정비 문서에 사용한다(303행) | **확인.** 영어 정비 문서 독자를 위해 1970년대 후반 개발, 상용 항공에 먼저 적용. 지금은 방산과 그 밖의 분야로 넓어졌다 | [About ASD-STE100](https://asd-ste100.org/about_STE.html) |
| 승인 단어 약 900개, 작성 규칙 53개(303행) | **확인.** 소개 페이지 "approximately 900 words", "53 writing rules in 9 sections". Issue 9 41쪽 "9 sections that contain 53 rules" | [About ASD-STE100](https://asd-ste100.org/about_STE.html), [Issue 9 PDF](https://www.asd-ste100.org/assets/files/ASD-STE100_ISSUE9.pdf) |
| 참고 자료: RFC 2119 저자 S. Bradner(1997), RFC 8174 저자 B. Leiba(2017), 두 RFC 제목(543~544행) | **확인.** 두 RFC 머리말 대조 | [RFC 2119](https://www.rfc-editor.org/rfc/rfc2119), [RFC 8174](https://www.rfc-editor.org/rfc/rfc8174) |
| 참고 자료: About ASD-STE100 Simplified Technical English (ASD STEMG)(545행) | **확인.** 페이지 제목과 운영 주체(STEMG, © STEMG) 대조. 표준의 소유자는 ASD다 | [About ASD-STE100](https://asd-ste100.org/about_STE.html) |

## 한계

- STE의 승인 단어 수 '약 900개'는 소개 페이지에서 확인했고, Issue 9 PDF 본문에서는 같은 수치를 찾지 못했다(사전 항목을 직접 세지 않았다).
- Codex가 인용한 STE PDF의 `#page=121`은 `flush` 설명이 있는 쪽으로 맞았다. 사전 항목(253쪽)은 Claude가 추가로 확인했다.

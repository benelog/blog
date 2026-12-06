# 코드와 소프트웨어의 가치와 비용이 0원에 가까워진다는 주장에 대하여: 사실 관계와 논리 검증 (5차) — 2026-12-06

- 대상: [value-and-cost-of-code-and-software.adoc](../src/content/value-and-cost-of-code-and-software.adoc)
- 검토 기준 커밋: `f65df5ed9357a8b8278cc4ed26ed759097b05c95`. 검토를 시작할 때는 `8301432`에 미커밋 변경이 있었고, 검토 도중 글쓴이가 그 변경을 이 커밋으로 묶었다.
- 이전 기록: [2026-12-05 1차](value-and-cost-of-code-and-software-2026-12-05.md), [2차](value-and-cost-of-code-and-software-2026-12-05-2.md), [3차(논리)](value-and-cost-of-code-and-software-2026-12-05-3.md), [2026-12-06 1차](value-and-cost-of-code-and-software-2026-12-06.md), [2차](value-and-cost-of-code-and-software-2026-12-06-2.md), [3차](value-and-cost-of-code-and-software-2026-12-06-3.md), [4차](value-and-cost-of-code-and-software-2026-12-06-4.md). 이전 판정은 승계하지 않고 원문을 다시 받아 대조했다.
- 범위: 글 전체. 처음에는 인용·수치·서지의 사실 관계를 봤고, 글쓴이의 추가 요청으로 논리적 오류(빠진 단계, 일반화, 허수아비, 쟁점 어긋남, 선택적 인용, 용어의 뜻 이동, 정리 절의 강도)와 인과관계를 강화할 자리도 검토했다.
- 방법: 리뷰를 세 갈래로 돌렸다. Codex 작업(`task`) 2회(사실 관계, 논리)와, 글쓴이 요청으로 맡긴 Fable의 독립 논리 검토다. Fable에는 Claude의 판단을 알려 주지 않고 본문만 넘겼다. Claude도 따로 본문을 읽고 판정한 뒤 세 결과를 합쳤다. 원문 약 30건은 curl로 받아 태그를 벗기거나 `pdftotext`로 변환한 뒤 python으로 문장을 검색했다. 세 리뷰가 원문을 근거로 든 지적은 모두 Claude가 원문에서 해당 문장을 다시 찾았다. ANGLE의 텍스처 유닛 한도는 소스 코드로 대조했다. 실행 재현은 없다(소스 대조 판정).
- 결과: **사실·인용 수정 6건(2건은 검증 중 반영), 논리 보강 9건, 표현 보완 17건.** 영어 인용문과 수치는 대조한 범위에서 모두 원문과 맞는다. "코드 생성 비용이 내려간다고 개발 비용, 가격, 코드를 읽고 고칠 필요가 같은 비율로 내려가지는 않는다"는 논지는 본문의 사례로 방어된다. 그러나 서론이 약속한 '전망에 대한 다른 의견'까지는 방어되지 않는다. 반박의 다수가 현재 상태에 기대고, 핵심 근거(Carlini의 2만 달러, Tan의 발언, Hunt·Colyer 인용, HBS 추정치)가 '비용이 내려가고 구현 코드는 다시 만들 수 있다'는 반대 방향으로도 읽히는데, 그 독해를 막는 문장이 없다. 세 리뷰가 독립적으로 같은 결론에 이르렀다.
- 반영 상태: **10건 반영(사실·인용 수정 1~5, 논리 보강 1, 2, 4, 5, 표현 보완 11의 일부), 나머지 미반영.** 반영한 본문과 이 기록을 같은 커밋에 담았다. 반영 뒤 `korean-tech-writing`의 `lint.py`(금지 0건, 검토 6건은 모두 반영하지 않은 기존 문장)와 `./gradlew bake`로 확인했다. 반영으로 본문 행 번호가 바뀌었으므로, 아래 행 번호는 반영 전인 기준 커밋의 번호다.
- 아래 행 번호는 위 커밋 기준이다.
- 항목 끝의 괄호는 그 지적을 낸 리뷰다(C: Claude, X: Codex, F: Fable).

## 사실·인용 수정

### 1. Dan North가 소개한 사고 실험과 결론의 출처를 North에게 돌렸다 (X)

**위치: 본문 125행.** "그는 여기서 학습이 개발 속도를 제약한다는 결론을 이끌어 냈고"

North 본문의 정정문에 따르면 사고 실험과 "Learning is the constraint"라는 말은 Gemba Systems의 Ashley Johnson에게서 나왔다. North 자신의 정리는 "학습이 아니라 무지가 제약"이라는 부분이다. 1/2~1/4은 이미 배운 것을 안다고 상상했을 때의 예상 기간으로, 실측치가 아니다. 본문의 "답이 드물지 않았다"는 그 범위를 넘지 않는다.

근거: [Introducing Deliberate Discovery](https://dannorth.net/blog/introducing-deliberate-discovery/) ("It turned out answers in the order of 1/2 to 1/4 the time to repeat the project were not uncommon. This led to the conclusion that \"Learning is the constraint\". Edit: Liz tells me the thought experiment and quote originated with Ashley Johnson of Gemba Systems", "So it's not really learning that's the constraint—it's ignorance").

**반영 완료.** 반영한 문장: "Gemba Systems의 Ashley Johnson에게서 비롯된 사고 실험을 소개했습니다. 프로젝트를 처음부터 다시 한다면 얼마나 걸리겠느냐고 물으면 처음 기간의 1/2에서 1/4이라는 답이 드물지 않았고, 여기서 학습이 개발 속도를 제약한다는 결론이 나왔다는 것입니다. North는 이 결론을 한 단계 좁혀, 무지가 처리량을 가로막는 가장 큰 장애물이라고 정리했습니다."

### 2. Beck이 MDD를 설명했다고 서술했다 (X, F)

**위치: 본문 333행.** "Martin Fowler과 Kent Beck이 MDD와 한계를 설명하고 이를 닮은 SDD에 대한 우려를 나타낸 적이 있었습니다."

Beck의 LinkedIn 글(Fowler의 2026-01-08 Fragments에 옮겨 실림)은 구현하기 전에 명세 전체를 작성한다는 가정을 비판할 뿐 MDD를 언급하지 않는다. Fowler의 그 글에도 MDD·MDA 언급이 없다. SDD가 MDD와 닮았다고 비교한 사람은 357행의 Böckeler다. 조사도 '과'가 아니라 '와'가 맞다.

근거: [Fragments: January 8](https://martinfowler.com/fragments/2026-01-08.html)(본문에서 "model-driven", "MDD", "MDA" 검색 결과 0건), [Böckeler의 SDD 글](https://martinfowler.com/articles/exploring-gen-ai/sdd-3-tools.html).

**반영 완료.** 반영한 문장: "소프트웨어 업계의 거장인 Martin Fowler는 MDA와 MDD의 한계를 설명했고, Kent Beck은 구현하기 전에 명세 전체를 작성하는 SDD의 방식을 비판했습니다."

### 3. Carlini의 2만 달러를 한쪽 방향으로만 인용했다 (C, X, F)

**위치: 본문 442~444행.** 본문은 2만 달러를 "지금 0원으로 취급할 수 있는 수준은 아니다"의 근거로 사용한다.

Carlini는 바로 다음 문장에서 이 금액이 자신이 직접 만드는 비용의 일부에 불과하다고 밝힌다. 10만 줄에 2만 달러면 줄당 0.2달러여서, 독자는 이 수치를 '0에 가까워진다'의 근거로 읽을 수 있다. 같은 글에는 본문의 논지를 받치는 내용이 더 있는데 사용하지 않았다. 기존 테스트 스위트와 GCC라는 정답 판정 장치(oracle)가 있었다는 점, 실제 컴파일러를 대체할 수준이 아니라는 점, 새 기능이 기존 기능을 자주 깨뜨렸다는 점이다.

수정 제안:

> 앞에서 소개한 C 컴파일러 실험은 10만 줄의 코드를 얻는 데 2만 달러 가까이 들었습니다. Carlini는 이 금액이 자신이 직접 만들 때 드는 비용의 일부에 불과하다고 밝혔고, 저도 생성 비용이 크게 내려갔다는 데는 동의합니다. 다만 이 금액이 가능했던 조건도 같은 글에 있습니다. GCC torture test 같은 기존 테스트 스위트가 있었고, Linux 커널을 컴파일하는 단계에서는 GCC를 정답을 아는 비교 대상으로 사용했습니다. 그렇게 만든 컴파일러도 실제 컴파일러를 대체할 수준은 아니었고, 새 기능과 버그 수정이 기존 기능을 자주 깨뜨렸다고 Carlini는 밝혔습니다. 그리고 코드를 보관하지 않고 필요할 때마다 다시 생성한다면, 테스트를 실행하고 오류를 고치는 이 비용은 재생성할 때마다 다시 듭니다.

근거: [Building a C compiler with a team of parallel Claudes](https://www.anthropic.com/research/building-c-compiler) ("a total cost just under $20,000 … But that total is a fraction of what it would cost me to produce this myself—let alone an entire team", "use GCC as an online known-good compiler oracle", "99% pass rate on most compiler test suites including the GCC torture test suite", "It's not yet a drop-in replacement for a real compiler", "New features and bugfixes frequently broke existing functionality").

**반영 완료.** 제안 문장대로 반영했다. 제안의 문장 순서를 따라 기존 444행("사람이 테스트 환경을 설계한 노력과 …")은 그대로 두었다.

### 4. 가정한 수치로 "수십 배까지 차이가 납니다"라고 단정했다. 493행의 Carlini 연결도 어긋난다 (C, X, F)

**위치: 본문 489~493행.** 30초와 15분은 '가령'으로 설정한 값이고, 15분 ÷ 30초 = 30배는 실패를 알기까지의 대기 시간 비율이다. 수정 전체에 드는 시간이나 토큰, 금액이 30배라는 뜻은 아니다. 읽기·편집에 5분이 든다고 가정하면 한 주기는 5.5분 대 20분, 약 3.6배다. 같은 세션에서 빌드를 기다리면 컨텍스트가 남아 있으므로, 코드를 다시 읽는 비용은 결과가 세션 밖(CI 등)에서 돌아오는 경우에 생긴다.

493행의 "Carlini가 … 들인 것도 같은 이유입니다"도 원문과 어긋난다. Carlini가 테스트 품질을 강조한 주된 이유는 검증 장치가 정확해야 한다는 것("otherwise Claude will solve the wrong problem")이고, 이는 본문이 410~416행에서 이미 인용했다. 피드백 속도에 해당하는 대목은 따로 있다. 테스트의 1% 또는 10%만 무작위로 실행하는 `--fast` 옵션을 기본으로 둔 대목이다.

수정 제안:

> 테스트가 오류를 알려 주는 시점이 늦을수록 AI가 코드를 고치는 데 드는 시간과 토큰이 늘어납니다. 가령 AI가 코드를 고친 직후 관련 단위 테스트를 실행해서 30초 만에 실패를 확인하면, AI는 방금 읽은 코드를 컨텍스트에 그대로 둔 채 바로 다시 고칩니다. 같은 오류를 15분 걸리는 전체 빌드에서야 발견하면 실패를 알기까지만 30배의 시간이 듭니다. 그사이 작업 세션이 끝났다면 실패한 테스트와 관련 코드를 다시 찾아 읽느라 토큰도 더 소비합니다. (…) C 컴파일러 실험에서 Carlini는 테스트 전체를 실행하느라 시간을 보내지 않도록 테스트의 1%나 10%만 무작위로 실행하는 옵션을 기본으로 두었습니다.

근거: [Carlini 원문](https://www.anthropic.com/research/building-c-compiler) ("includes a default --fast option that runs a 1% or 10% random sample").

**반영 완료.** 제안 문장대로 반영했다. 493행은 "앞에서 본 C 컴파일러 실험에서도 Carlini는 Claude가 테스트를 실행하느라 몇 시간씩 보내지 않도록, 테스트의 1%나 10%만 무작위로 골라 실행하는 옵션을 기본으로 두었습니다."로 바꿨다. 원문의 "left alone, will happily spend hours running tests instead of making progress"를 반영한 표현이다.

### 5. 한 개발자의 토큰 비중을 업계 전반의 시간·비용으로 확대했다 (C, X, F)

**위치: 본문 141행.** "이제는 코딩 생성보다 검증에 들어가는 시간과 비용이 더 큽니다."

근거로 든 Tan의 발언은 자신이 소비하는 토큰의 대부분이 검증에 들어간다는 개인 경험이다. 사람의 작업 시간이나 개발비 전체에서 검증이 차지하는 비율을 측정한 것이 아니다. 게다가 토큰으로 지불하는 검증은 토큰 가격과 함께 내려가는 비용이어서, 이 근거는 오히려 반대 방향으로도 읽힌다(논리 보강 2 참고). "코딩 생성"은 "코드 생성"의 오기다.

수정 제안:

> 코드 생성보다 검증에 더 많은 토큰을 소비한다는 현장의 보고도 있습니다.

근거: 이전 기록([2026-12-06 1차](value-and-cost-of-code-and-software-2026-12-06.md))이 대조한 발표 자동 자막("most of my token usage goes to verification"). 이번에는 자막을 다시 받지 못했다(아래 '한계').

**반영 완료.** 제안 문장대로 반영했다. "코딩 생성" 오기도 함께 없어졌다.

### 6. "AI의 도움으로 작성한"에 출처가 없다 (X, F)

**위치: 본문 522행.** 링크한 Lean FRO·Mathlib 공동 성명은 Alpöge가 증명을 공개했고 검증했다는 사실만 밝히며, AI가 관여했다는 내용은 없다. 그 근거는 Alpöge의 발표문에 있다.

수정 제안: "AI의 도움으로 작성한"에 [Alpöge의 발표문](https://alpo.ge/remark.pdf) 링크를 걸고 참고 자료에도 추가한다.

근거: [Alpöge의 발표문](https://alpo.ge/remark.pdf) ("I believe I have, working with Claude, discovered a proof of the Riemann Hypothesis … Claude and I have also formalized the arguments"), [Lean 공동 성명](https://leanprover-community.github.io/blog/posts/riemann-hypothesis/) (본문에서 "AI", "Claude", "LLM" 검색 결과 0건).

## 논리 보강

### 1. 전망을 현재 상태로 반박한다. 모델이 좋아져도 줄지 않는 비용을 따로 묶어야 한다 (X, F)

**위치: 본문 35, 41, 439, 519~525행.** 35행은 상대 주장이 미래 전망임을 인정한다. 그런데 반박은 대부분 현재 시제("지금 0원으로 취급할 수 있는 수준은 아닙니다", "아직 이릅니다")이고, 524~525행은 "AI가 다 알아서 해줄 날도 올 것입니다"와 "But not today"로 전망을 받아들인다. 그러면 글쓴이가 반대하는 것은 시점뿐이어서, '0으로 간다'는 전망과 충돌하지 않는다.

본문에는 모델이 좋아져도 같은 속도로 줄지 않는 비용에 관한 구조적 논거가 이미 있다. 사용자 반응을 확인하고 합의하는 시간(130행), 운영 환경에서만 드러나는 오류(156~175행), 운영 변경을 승인하는 사람의 시간(206~208행), 컴파일과 LLM 생성의 차이(466~470행)다. 맺음 문단이 이 논거까지 '아직'으로 묶는다. [2026-12-05 3차 기록](value-and-cost-of-code-and-software-2026-12-05-3.md)도 같은 문제를 지적했고, 당시 서론에 넣었던 문장은 이후 글쓴이가 지웠다.

수정 제안(519행 앞):

> 네 주장은 모두 미래를 전망하므로, 지금 비용이 든다는 사실만으로는 반박이 되지 않습니다. 그래서 본문의 논거를 둘로 나누겠습니다. 모델의 성능과 토큰 가격이 좋아지면 함께 내려갈 비용은 코드 생성에 드는 토큰과 시간, 에이전트가 개발 장비 안에서 실행하는 테스트의 비용입니다. 모델이 좋아져도 같은 속도로 줄지 않는 비용은 사용자가 시제품을 사용해 보고 이해관계자가 합의하는 시간, 운영 환경의 데이터와 실행 환경에서만 드러나는 오류를 확인하는 시간, 운영 데이터와 구성 변경을 책임지는 사람의 시간입니다. 제가 동의하지 않는 것은 앞의 비용이 0에 가까워지면 뒤의 비용도 따라서 0에 가까워진다는 추론입니다.

**반영 완료.** 제안 문장을 정리 절의 주장별 목록 뒤, "저는 '코드의 비용은 …'" 문단 앞에 넣었다. 이후 글쓴이가 문단 첫 문장을 반론("미래에 … 모두 0에 가까워질 것이라는 주장을 할 수도 있습니다")으로 바꿨고, Claude의 평가에 따라 다음을 더 고쳤다. "0과는 거리가 멀지만"은 본문이 생성 비용 하락을 인정한 대목들과 어긋나서 "0원으로 취급할 수 없지만"으로 바꿨다. '가성비'와 '토큰 가격이 좋아지면'은 "성능이 좋아지고 토큰 가격이 내려가면"으로 통일했다. 줄지 않는 비용 목록에 "스펙이 모호한 곳에서 무엇이 맞는 결과인지 정하는 시간"을 추가했다. 뒤 문단의 "현시점에서는"을 빼서 구조적 주장이 시점의 문제로 되돌아가지 않게 했다. 표현 보완 11의 524행도 이때 함께 반영했다.

### 2. 토큰으로 지불하는 검증과 그렇지 않은 검증을 구분하지 않았다 (C, X, F)

**위치: 본문 141~156행.** 146~154행은 에이전트가 검증 비용을 낮춘다는 Tan의 말을 인용하고, 156행은 '그런데'로 개발 장비에서 재현되지 않는 오류로 넘어간다. 두 문단은 서로 다른 검증을 다루는데, 그 구분을 밝히는 문장이 없다. 그래서 '검증 비용도 결국 토큰 비용이니 함께 내려간다'는 반론이 열려 있다.

수정 제안(156행 앞):

> 검증 비용은 둘로 나누어 보아야 합니다. 에이전트가 개발 장비에서 테스트를 작성하고 실행하는 비용은 토큰으로 지불하므로 코드 생성 비용과 함께 내려갑니다. Lauren Tan이 말한 황금기는 이 비용에 관한 것입니다. 토큰으로 지불할 수 없는 검증도 있습니다. 운영 환경에만 있는 데이터 조합과 실행 환경을 테스트에 갖추는 일, 그리고 무엇이 맞는 결과인지 정하는 일입니다.

**반영 완료.** 제안 문단을 156행 앞에 넣고, 이어지는 문단의 "그런데"를 뺐다. 반영 뒤 글쓴이가 "토큰으로 지불할 수 없는 검증으로 든 일도 AI가 할 수 있지 않느냐"는 반문을 제기해서 다음과 같이 보강했다. 첫 문장을 "토큰만으로는 지불할 수 없는 검증도 있습니다"로 바꾸고, AI가 테스트 데이터 합성과 실기기 테스트 서비스로 이 일을 거들 수 있다는 점을 먼저 인정했다. 그 뒤에 토큰 밖에서 드는 비용을 밝혔다. 운영 데이터 조회 권한과 승인, 장비와 서비스 요금, 그리고 코드를 생성한 AI가 같은 스펙 해석으로 기대 결과까지 정하면 테스트가 해석의 옳고 그름을 판정하지 못한다는 점이다. 마지막 점은 테스트 정답 판정(oracle)의 독립성에 관한 Claude의 추론이며, 별도 출처로 확인하지 않았다.

### 3. 커머스 예시는 데이터의 양이 아니라 정답 판정이 어렵다는 점을 밝혀야 한다 (C, X, F)

**위치: 본문 162~164행.** "조합마다 주문 데이터가 필요하고, 개발 DB에 없는 조합은 테스트되지 않을 수 있습니다." 800가지 조합의 주문 데이터를 합성하는 일은 바로 에이전트가 싸게 하는 일이다. 어려운 것은 조합마다 맞는 결제 금액을 정하는 일과, 정책 문서에 없는 상태의 운영 데이터다. 그렇게 고치면 이 예시가 117~135행의 '스펙을 결정하는 비용'과도 이어진다.

수정 제안(164행 교체):

> 조합마다 주문 데이터를 만드는 일은 AI가 할 수 있습니다. 어려운 것은 두 가지입니다. 조합마다 맞는 결제 금액이 얼마인지는 정책을 정한 사람이 답해야 하고, 운영 DB에는 종료된 프로모션이 적용된 채 부분 취소된 주문처럼 정책 문서에 없는 상태의 데이터가 있습니다.

근거: [NIST의 조합 테스트 연구](https://csrc.nist.gov/projects/automated-combinatorial-testing-for-software)(Codex 제시, 판정에는 사용하지 않음). 이 항목은 논리 판정이다.

### 4. 세 번째 주장을 약한 형태로 재구성했다. spec-kit에 더 강한 문장이 있다 (X, F)

**위치: 본문 227, 238, 265, 500행.** 본문은 상대 주장을 '코드를 보관하지 않는다'로 재구성하고, 238행에서 스스로 "코드를 버리자는 뜻이라기보다는"이라고 푼다. 그런데 바이너리도 저장소에 보관하므로 실제 쟁점은 보관 여부가 아니라 사람이 읽고 고치는 대상이 스펙뿐인가다. spec-kit 문서와 Böckeler의 글에는 그 강한 형태가 직접 나온다. 500행의 "자연어 스펙만 잘 관리하면 된다는 관점"도 이 문장들에 기대면 허수아비가 아니게 된다.

수정 제안(238행 교체):

> spec-kit 문서는 같은 글에서 소프트웨어를 유지보수한다는 것은 명세를 발전시킨다는 뜻이고, 디버깅은 잘못된 코드를 생성한 명세와 구현 계획을 고치는 일이라고 설명합니다. 뒤에서 소개할 Böckeler의 글에 따르면 Tessl은 생성한 코드 파일의 첫머리에 `// GENERATED FROM SPEC - DO NOT EDIT`라는 주석을 넣습니다. 그래서 이 절에서 검토할 주장은 '코드를 지운다'가 아니라 '사람이 읽고 고치는 대상은 스펙이고, 코드는 필요할 때 스펙에서 다시 생성한다'입니다.

265행의 "코드의 보관 가치가 없어지려면"도 "코드를 사람이 읽고 고치지 않아도 되려면"으로 맞춘다.

근거: [spec-kit spec-driven.md](https://github.com/github/spec-kit/blob/main/spec-driven.md) ("Maintaining software means evolving specifications", "Debugging means fixing specifications and their implementation plans that generate incorrect code", "pivots become systematic regenerations rather than manual rewrites"), [Böckeler](https://martinfowler.com/articles/exploring-gen-ai/sdd-3-tools.html) ("only the spec is edited by the human, the human never touches the code", "GENERATED FROM SPEC - DO NOT EDIT").

**반영 완료.** 238행은 첫 문장을 남기고("이 문장만 보면 … 강조로 해석될 수도 있습니다") 뒤에 spec-kit과 Tessl 문장, 검토할 강한 형태를 덧붙였다. 마지막 문장은 "그래서 이 절에서는 이 주장을 '사람이 읽고 고치는 대상은 스펙이고, 코드는 필요할 때 스펙에서 다시 생성한다'는 강한 형태로 검토하겠습니다."로 했다. 265행과 함께, 같은 조건을 다시 가리키는 448행의 "코드를 버려도 되기 위한"도 "코드를 사람이 읽고 고치지 않아도 되기 위한"으로 맞췄다. 이후 글쓴이 요청으로 두 곳을 다시 "코드를 스펙에서 재생성할 대상으로 보려면", "코드를 스펙에서 재생성할 대상으로 보기 위한"으로 바꿨다. 인라인 코드 뒤 조사는 이중 백틱으로 처리하고 빌드 결과에서 `<code>` 렌더링을 확인했다.

### 5. 구현 세부 사항 논증에 SDD 쪽의 답과 딜레마가 빠졌다 (C, X, F)

**위치: 본문 269~291, 327, 376~379행.** 272행은 "명시하지 않으면 재생성한 쿼리에서 hint가 빠질 수 있다"고 한다. 그런데 spec-kit 문서는 이에 대한 답을 이미 내놓았다. 운영 지표와 장애, 성능 병목을 다음 재생성을 위한 명세로 되먹인다는 것이다. 377행도 AI가 코드를 보고 문서 갱신안을 싸게 만든다고 하므로, 'AI가 코드의 결정을 스펙으로 옮기면 되지 않느냐'는 반문이 나온다. 답(그러면 스펙이 코드 분량이 된다)은 269행과 327행에 흩어져 있고 딜레마로 묶여 있지 않다. 상대의 가장 강한 답을 소개한 뒤 반박해야 논증이 단단해진다.

Codex는 '보존해야 할 요구'와 '그 요구를 충족하는 수단'을 구분하라고 지적했다. 응답 시간 목표가 요구라면 다른 인덱스도 답이 될 수 있다. Fable은 인덱스 hint가 동작이 아니라 성능에 관한 결정이라는 점을 짚었다. 두 지적 모두 '스펙에 무엇을 옮겨야 하는가'를 더 정밀하게 하는 데 쓸 수 있다.

수정 제안(291행 뒤):

> spec-kit 문서는 운영에서 발견한 성능 병목과 장애를 다음 재생성을 위한 명세로 되먹인다고 설명합니다. AI가 코드를 읽고 이런 결정을 스펙에 옮겨 줄 수도 있습니다. 그렇게 하면 스펙은 인덱스 이름과 타임아웃 값과 픽셀 수치를 담은, 코드와 같은 분량의 문서가 됩니다. 스펙을 추상적으로 유지하면 다시 생성할 때 결정이 사라지고, 결정을 모두 옮기면 스펙은 덜 엄격한 언어로 작성한 코드가 됩니다.

근거: [spec-kit spec-driven.md](https://github.com/github/spec-kit/blob/main/spec-driven.md) ("Production metrics and incidents don't just trigger hotfixes—they update specifications for the next regeneration. Performance bottlenecks become new non-functional requirements").

**반영 완료.** 291행 뒤에 넣었다. 제안과 다른 점: spec-kit 원문의 "Performance bottlenecks become new non-functional requirements"를 옮긴 문장("운영에서 발견한 성능 병목은 새로운 비기능 요구 사항이 되고, 장애는 명세를 고치는 계기가 된다는 것입니다")을 덧붙였고, "코드와 같은 분량"을 "코드와 비슷한 분량"으로 낮췄다. 인덱스가 계약인지 수단인지 구분하라는 Codex·Fable의 지적은 반영하지 않았다.

### 6. 컴파일러 비유에 직접 답하지 않았다. 305행은 '검증'의 뜻을 문법 검사로 좁혔다 (C, X, F)

**위치: 본문 305, 338, 449, 466~467행.** 두 번째 해석의 핵심 비유는 'C 소스가 어셈블리만큼 정밀하지 않아도 어셈블리를 대체했다'는 것이다. 본문은 비결정성으로만 답하고, 338행 "자연어 스펙이 소스 코드를 대체하려면 코드만큼 정밀해야 합니다"는 그 비유가 부정하는 전제를 근거 없이 단언한다. 이 문장이 Fowler 요약 중간에 있어서 339행 '그는'이 가리키는 대상도 흐려진다.

305행 "컴파일러가 빠른 시점에 적은 비용으로 검증을 합니다"에서 컴파일러가 검사하는 것은 문법과 타입이지, 코드가 의도대로 동작하는지가 아니다. 304행이 말하는 '모호함'과 짝을 이루는 것은 문법 검사가 아니라 언어 사양이 의미를 정한다는 점이다. 3차 기록 반영 때 넣었던 "언어 사양이 문법과 의미를 정하고" 문장이 이번 커밋에서 빠지면서 이 연결이 약해졌다. 449행의 "이전과 같은 코드"도 상대가 요구하는 것은 같은 코드가 아니라 같은 동작이다. Fowler의 원문도 "the same behavior"다.

수정 제안(305행):

> 소스 코드는 언어 사양이 문법과 의미를 정해 두어 같은 코드는 같은 뜻으로 해석되고, 컴파일러는 문법과 타입 규칙을 어긴 곳을 실행하기 전에 적은 비용으로 찾아냅니다.

수정 제안(467행 뒤 또는 338행 교체):

> 컴파일러도 소스 코드에 없는 것을 스스로 정합니다. 어느 레지스터를 사용할지, 함수를 인라인할지는 소스 코드에 없습니다. 그래도 바이너리를 사람이 읽지 않아도 되는 것은, 컴파일러가 정하는 내용이 언어 사양이 정의한 프로그램의 동작을 바꾸지 않기 때문입니다. LLM이 스펙에 없어서 스스로 정하는 내용은 타임아웃 값, 할인 적용 순서, 버튼의 폭처럼 사용자와 운영자가 겪는 동작입니다.

수정 제안(449행): "같은 스펙에서 이전과 같은 동작을 하는 코드가 나온다는 보장이 없습니다."

근거: [Fowler, LLMs bring new nature of abstraction](https://martinfowler.com/articles/2025-nature-abstraction.html) ("know that I'll get the same behavior each time"), [C11 초안 N1570 §3.4.3 undefined behavior](https://port70.net/~nsz/c/c11/n1570.html#3.4.3)(사양이 동작을 정하지 않는 영역도 있으므로 '의미를 정한다'에는 이 예외를 함께 둔다).

### 7. 테스트 가치 절의 인용이 상대 쪽 근거로도 읽힌다 (C, X, F)

**위치: 본문 33, 403~422행.** 33행은 코드를 "결과물을 만드는 소스 코드"로 정의했는데, 404행 "테스트도 코드입니다"와 421행 "비중이 옮겨 가는 것"은 테스트를 코드에 넣어 주장 (3)에 답한다. Colyer, Hunt, Carlini 인용은 모두 '판정 기준이 있으면 구현 코드는 다시 만들 수 있다'는 상대 쪽 근거이기도 하다. 그런데 이를 인정하고 구현 코드에만 남는 가치의 범위를 밝히는 문장이 없다. 테스트 코드는 왜 AI로 싸게 생성되지 않는지도 빠졌다. 151행의 Tan 인용은 테스트 작성 비용이 싸졌다고 말한다. 이 빈틈은 Carlini 실험의 조건(사실·인용 수정 3)으로 메울 수 있다.

수정 제안(405행 뒤):

> 이 인용들은 구현 코드를 다시 만들 수 있다는 쪽의 근거이기도 합니다. 테스트가 판정하는 범위 안에서는 구현 코드를 다시 생성해도 된다는 점에 저도 동의합니다. 구현 코드에만 있는 가치는 테스트가 판정하지 않는 범위에 있습니다.

수정 제안(420행 앞):

> 테스트 코드도 AI가 생성할 수 있지만, 어떤 입력에 어떤 결과가 나와야 맞는지는 생성으로 얻어지지 않습니다. C 컴파일러 실험에서도 판정 기준은 사람이 만들어 둔 기존 테스트 스위트와 GCC였습니다.

### 8. 'AI를 위한 클린 코드' 절이 코드의 가치 논증과 이어지지 않는다 (C, X, F)

**위치: 본문 460~464, 474~500행.** 474~500행의 논거는 '기존 코드의 구조가 AI의 다음 수정 비용을 좌우한다'이다. 이는 '코드는 버리고 스펙에서 다시 만들면 된다'는 3절 주장에 대한 가장 고유한 반론인데, 생산 비용 절에 있고 3절이나 두 번째 해석과 잇는 문장은 500행 하나뿐이다. 463~464행의 증분 컴파일 논거에서 한 걸음만 더 가면 연결된다. 정리 절 511행도 이 논거를 두 번째 해석의 빠진 단계로 들지 않는다.

수정 제안(474행 앞):

> 그래서 실무에서 AI는 스펙에서 전체를 다시 생성하지 않고 기존 코드를 읽고 필요한 부분만 고칩니다. 이 방식에서는 기존 코드가 AI의 입력이고, 그 코드의 상태가 다음 수정의 비용을 정합니다. 코드를 다시 만들 수 있는 산출물로만 보면 이 비용이 계산에서 빠집니다.

475행의 중복 코드 논거는 개인 경험에 더해 Carlini 글로 받칠 수 있다. 근거: [Carlini 원문](https://www.anthropic.com/research/building-c-compiler) ("LLM-written code frequently re-implements existing functionality, so I tasked one agent with coalescing any duplicate code it found").

### 9. 1절이 InfoWorld의 논거에 직접 답하지 않고 결론 없이 끝난다 (C, X, F)

**위치: 본문 50, 67~72, 84~91, 104행.** 69~71행에서 글쓴이는 출처들이 말한 것은 '가격'이고 효용이 0이 된다고 한 곳은 없다고 인정하며, 94행에서는 가격 하락에 동의한다. 그러면 510행의 "가격과 가치를 구분하지 않았고"는 상대의 추론 오류라기보다 단어 선택에 대한 지적이 된다. 1절은 104행에서 두 출처를 나열한 채 끝난다.

InfoWorld에 대한 직접 반박의 재료는 본문과 원문에 이미 있다. Oliver가 말한 것은 "그럭저럭 동작하는(half-way functioning) 복제품"이고, 그 '그럭저럭'과 '오랫동안 검증된'의 차이가 89~91행의 논거다. Oliver 자신도 macOS를 다시 생성하지 않을 유일한 이유로 드라이버와 펌웨어 업데이트를 감당하기 귀찮다는 점을 들었다. 이는 198~200행의 운영 비용 논거를 원저자도 인정한 셈이다. 또 HBS가 계산한 것은 효용이 아니라 대체 비용("replacement value")이어서, 87행의 양보(재작성 비용이 내려가면 추정치가 준다)는 효용이 줄어든다는 뜻이 아니다. 89행은 이 양보에 답하지 않고 넘어간다.

수정 제안(87행 뒤):

> 이 연구가 계산한 것은 효용 자체가 아니라, 그 소프트웨어가 없을 때 같은 것을 얻으려고 지출해야 하는 대체 비용입니다. 대체 비용이 내려가면 추정치는 줄지만, 기업이 그 소프트웨어를 사용해서 얻는 효용이 줄지는 않습니다.

수정 제안(104행 뒤):

> 정리하면 가격이 내려간다는 전망에는 저도 동의합니다. 제가 달리 보는 지점은 두 가지입니다. 첫째, InfoWorld의 칼럼이 말한 것은 그럭저럭 동작하는 복제품이고, 오랫동안 여러 환경에서 검증된 품질은 기능을 복제해도 따라오지 않습니다. 둘째, 네트워크 효과가 없어도 운영 비용을 여러 고객이 나누는 이득이 있으면 구독할 이유가 있습니다. 칼럼의 필자도 macOS를 다시 생성하지 않을 이유로 드라이버와 펌웨어 업데이트를 감당하기 번거롭다는 점을 들었습니다. 둘째 지점은 운영 비용을 다루는 절에서 설명하겠습니다.

근거: [InfoWorld 칼럼](https://www.infoworld.com/article/4234704/the-value-of-software-is-approaching-zero.html) ("get a half-way functioning replica", "my only reason not to regenerate macOS will be because I can't be bothered to deal with the driver and firmware updates"), [HBS 초록](https://www.hbs.edu/faculty/Pages/item.aspx?num=65230) ("a replacement value for each firm that uses the software").

## 표현 보완

### 1. 운영비 분담의 이득은 공유할 운영 업무가 있을 때 생긴다 (X, F)

**위치: 본문 202행.** "운영 비용이 존재하는 한 유지됩니다"는 강하다. SaaS가 고객당 운영비를 낮추려면 여러 고객이 공유할 수 있는 운영 업무가 있어야 하고, 자체 개발 조직도 사내 인프라와 운영 인력을 공유할 수 있다. 200행의 "더 저렴한 경우도 있습니다"가 정확한 강도다. Amodei가 예로 든 것이 회의 참석자들이 서로 대화할 앱이라면, 이는 212~215행에서 글쓴이가 인정하는 범주와 가깝다는 점도 밝히면 반박의 범위가 분명해진다.

수정 제안: "… 운영 비용을 여러 고객이 나누는 이득은, 여러 고객이 공유할 수 있는 운영 업무가 있는 한 개발 비용과 상관없이 유지됩니다."

### 2. 텍스처 한도는 '미리 알 수 없는' 것이 아니라 테스트로 드러나지 않은 것이다 (C, X, F)

**위치: 본문 170~172행.** `MAX_TEXTURE_IMAGE_UNITS`는 사양상 구현 의존 상수이고, ANGLE의 D3D11 경로가 프래그먼트 셰이더에 16을 노출한다는 것은 소스로 확인된다. 이 값은 문서화되어 있어서 에이전트가 지식으로 알 수도 있다. 사례가 입증하는 것은 '제 장비에서는 18장이 동작해서 테스트로 드러나지 않았다'까지다.

수정 제안(172행): "제 장비에서는 18장을 읽어도 정상으로 동작했으므로, 제 개발 장비에서만 테스트를 한 AI 에이전트는 그 문제를 발견하지 못했습니다."

근거: [OpenGL ES 3.0.6 사양 §3.9.2](https://registry.khronos.org/OpenGL/specs/es/3.0/es_spec_3.0.pdf) ("specified by the implementation-dependent constant MAX_TEXTURE_IMAGE_UNITS"), [ANGLE renderer11_utils.cpp](https://github.com/google/angle/blob/main/src/libANGLE/renderer/d3d/d3d11/renderer11_utils.cpp)(`maxShaderTextureImageUnits[gl::ShaderType::Fragment] = GetMaximumPixelTextureUnits(featureLevel)`, 기능 수준 11_0 이상은 `D3D11_COMMONSHADER_SAMPLER_SLOT_COUNT`).

### 3. "의도대로 반영될 확률은 떨어집니다"에 근거가 없다 (C, X)

**위치: 본문 327행.** "앞에서 본 것처럼"이 받치는 것은 분량(270~276행)과 '명시하지 않으면 빠질 수 있다'(272, 274행)까지다. 확률을 비교한 근거는 없다.

수정 제안: "… 앞에서 본 것처럼 분량은 코드와 비슷하거나 늘어나고, 다시 생성할 때 그 세부 사항이 빠지거나 다르게 해석될 여지는 커집니다."

### 4. MDE 연구의 "널리 사용되었지만"은 원문의 단서를 뺐다 (C, X)

**위치: 본문 351행.** 원문은 "might be more widespread than commonly believed"다. 표본도 MDE 실무자여서 업계 전체의 보급률을 보여 주지 않는다.

수정 제안: "MDE는 흔히 생각하는 것보다 널리 사용되고 있을 수 있지만, …"

근거: [InfoQ 전재본](https://www.infoq.com/articles/the-state-of-practice-in-model-driven-engineering) ("although MDE might be more widespread than commonly believed, developers rarely use it to generate whole systems").

### 5. MDE 연구 단락이 SDD에 대한 시사점 없이 끝난다. 논지를 직접 받치는 발견이 빠졌다 (F)

**위치: 본문 350~354행.** 350행의 "더 빠르고 싸게 하는 기술로 소개되었습니다"는 원문("MDE is usually marketed as a technology that can do the same things faster and cheaper")과 맞는다. 다만 단락은 경영진 지시 이야기로 끝나고, 인용한 상쇄 요인(교육 비용, 조직 변화)은 자연어를 사용하는 SDD에 그대로 옮겨지지 않는다. 같은 연구의 "Be careful about gains offset elsewhere" 항목이 본문의 논지(생성한 코드의 검증 비용)를 직접 받친다.

수정 제안(354행 뒤):

> 교육 비용과 조직 변화는 SDD에 그대로 적용되지 않지만, 이 연구에는 SDD에 옮겨 볼 만한 발견이 있습니다. 코드 생성으로 얻은 생산성이 다른 곳에서 상쇄된 사례입니다. 상용 생성기가 만든 코드가 읽기 어렵고 비효율적이어서, 정부 정보 시스템에 사용할 코드를 인증받는 비용이 8배로 늘었다는 것입니다.

근거: [InfoQ 전재본](https://www.infoq.com/articles/the-state-of-practice-in-model-driven-engineering) ("because of the lack of readability and inefficiency of code generated by commercial off-the-shelf generators, code certification costs rose by a factor of eight").

### 6. Brooks가 든 처방이 빠른 시제품 제작이었다는 점을 다루지 않았다 (F)

**위치: 본문 124, 129~130행.** Brooks는 요구사항 문제의 처방으로 rapid prototyping을 들었고, AI가 가장 크게 낮춘 비용이 시제품 제작이다. 이 인용은 상대 쪽 근거로도 읽힌다. 120행의 "가장 비싼 구간일 수 있다"도 세 인용("가장 어렵다", "학습이 제약")과 강도가 다르다.

수정 제안(129~130행 교체):

> Brooks가 이 어려움의 처방으로 든 것이 빠른 시제품 제작이었고, AI는 시제품을 만드는 비용을 크게 낮췄습니다. 그런데 시제품이 요구사항을 드러내는 것은 사용자가 그것을 사용해 본 다음입니다. 시제품을 만드는 시간이 며칠에서 몇 분으로 줄어도, 사용자가 사용해 보고 반응하는 시간과 그 반응을 놓고 이해관계자가 합의하는 시간은 그만큼 줄지 않습니다.

근거: [No Silver Bullet](https://www.rbvi.ucsf.edu/Outreach/pc204/NoSilverBullet.html) ("Requirements refinement and rapid prototyping").

### 7. TechCrunch 기사에서 안심하는 쪽 발언만 옮겼다 (F)

**위치: 본문 194~195행.** 같은 기사에서 96행에 인용한 Abdirahman은 이번 하락이 실제 구조 변화이면서 시장의 과잉 반응일 수도 있다고 말한다.

수정 제안(195행 뒤): "같은 기사에서 F-Prime의 Abdul Abdirahman은 이번 하락이 실제 구조 변화이면서 동시에 시장의 과잉 반응일 수도 있다고 말합니다."

근거: [TechCrunch](https://techcrunch.com/2026/03/01/saas-in-saas-out-heres-whats-driving-the-saaspocalypse/) ("simultaneously a real structural shift and potentially a market overreaction").

### 8. 재검증 비용만큼의 가치에는 조건이 필요하다 (X, F)

**위치: 본문 220~221, 422행.** 자동화된 테스트는 다시 실행하면 된다. 다시 들여야 하는 것은 테스트에 담기지 않은 검증, 곧 운영 환경에서 실제 사용자와 데이터를 만나며 확인한 부분이다. 폐기할 기능에는 재검증 수요도 없다.

수정 제안(422행): "그리고 같은 기능이 계속 필요하다면, 검증을 거쳐 운영 환경에서 돌아가고 있는 구현 코드는 테스트에 담기지 않은 그 검증을 다시 하는 비용만큼의 가치가 있습니다."

### 9. 정리 절 514행이 두 근거를 '처럼'으로 묶었다 (C, X, F)

**위치: 본문 514행.** Linux가 Android와 클라우드의 기반이 된 것은 무료 소프트웨어도 사용 가치가 크다는 근거다. 오랜 검증 때문에 쉽게 대체되지 않는다는 근거는 아니다. 두 주장을 문장으로 나누고, 사실·인용 수정 3의 Carlini 사례(검증 이력이 없는 새 구현의 한계)를 넣으면 '쉽게 대체되지 않습니다'에도 근거가 생긴다.

### 10. 정리 절 516행이 본문의 결론을 빠뜨리고, 511행이 본문의 고유한 논거를 뺐다 (X, F)

**위치: 본문 511, 516행.** 516행은 228행이 약속한 '보존하면 피하는 비용'과 421~422행의 결론을 담지 않는다. 511행은 두 번째 해석의 빠진 단계로 두 가지만 들고, 기존 코드의 상태가 AI의 다음 수정 비용을 좌우한다는 474~500행 논거를 빼놓았다.

수정 제안(516행):

> **코드의 가치**: 테스트가 판정하는 범위 안에서는 구현 코드를 다시 생성할 수 있고, 그만큼 가치의 비중이 구현 코드에서 테스트 코드로 옮겨 갑니다. 그러나 스펙과 테스트에 옮기지 않은 결정과 운영 환경에서 거친 검증은 구현 코드에만 있습니다. 자연어 명세는 소통을 돕는 표현 계층이고, 구현 세부 사항은 코드에 가장 명확하게 담겨 있습니다.

수정 제안(511행 끝): "… 재생성의 비결정성이 빠졌고, 기존 코드의 상태가 AI의 다음 수정 비용을 좌우한다는 점도 빠졌습니다."

### 11. 리만 가설 사례를 본문 논지를 받치는 쪽으로 쓸 수 있다. 524행은 가능성으로 낮춘다 (C, X, F)

**위치: 본문 522~524행.** 지금은 이 사례가 'AI의 한계를 예측하기 어렵다'로만 쓰인다. 그런데 공동 성명에 따르면 이 증명을 믿을 수 있었던 근거는 세 가지다. 증명이 형식 언어로 작성되었고, 여러 독립 검사기가 확인했고, 증명할 명제를 전문가가 미리 검토해 두었다. 이는 Dijkstra 인용(311행)과 테스트의 가치(381~422행)와 같은 구조다. [2026-12-05 3차 기록](value-and-cost-of-code-and-software-2026-12-05-3.md) 13번에서 같은 취지의 문장을 반영했으나 이후 빠졌다. 524행의 "올 것입니다"는 한계를 예측하기 어렵다는 바로 앞 문장과 맞지 않는 단정이다.

수정 제안(523행 뒤):

> 이 증명을 믿을 수 있었던 것은 Lean이라는 형식 언어로 작성되어 여러 검사기가 기계적으로 확인했고, 증명할 명제 자체는 전문가들이 미리 검토해 둔 것이었기 때문입니다. 무엇이 맞는지를 정확한 언어로 정해 두고 기계가 판정하게 하는 일은 여기서도 사람의 몫이었습니다.

수정 제안(524행): "… AI가 다 알아서 해줄 날이 올 수도 있습니다."

근거: [Lean 공동 성명](https://leanprover-community.github.io/blog/posts/riemann-hypothesis/) ("compared against the theorem proved by Alpöge using two independent tools", "checked by several proof checkers").


**524행만 반영 완료.** 제안보다 범위를 좁혀 "정밀한 테스트 시나리오와 실행 환경, 효율적이고 부작용을 예방하는 코드 구조처럼 지금 사람이 신경 써서 감독하는 요소의 상당 부분을 AI가 맡게 될 수도 있습니다."로 바꿨다. '다 알아서'를 '상당 부분'으로 낮춰서, 모델이 좋아져도 줄지 않는 비용이 있다는 정리 절의 문단과 충돌하지 않게 했다. 형식 검증 문장은 반영하지 않았다.
### 12. Musk 절이 현황 보고에 그친다 (F)

**위치: 본문 252~261행.** 기한이 있는 전망(그해 말)을 12월에 현황으로 판정하는 것은 정당하다. 다만 '내년에는 되겠지'에 대한 원리적 답이 없다. 466~467행의 논거를 끌어오면 된다.

수정 제안(261행 뒤):

> 현황과 별개로, 소스 코드를 건너뛰어서 얻는 이득도 분명하지 않습니다. 뒤에서 보듯이 소스 코드에서 바이너리를 만드는 비용은 이미 0원에 가깝고 결과도 결정적입니다. 소스 코드를 건너뛰면 이 구간의 비용은 줄지 않고, 사람이 변경 내용을 읽고 비교할 수단과 컴파일러의 타입 검사를 잃습니다.

### 13. 470행의 조건은 InfoWorld의 근거와 이으면 분명해진다 (F)

**위치: 본문 470행.** "내 컴퓨터에서 전기료만 내고"가 왜 조건인지 설명이 없다. InfoWorld 칼럼은 로컬 워크스테이션 한 대에서 도는 모델이 8개월 전의 frontier 모델을 앞섰다는 점을 근거로 든다. 상대는 조건의 앞 절반을 이미 주장하고 있으므로, 충족되지 않는 것은 뒤 절반이라고 밝히면 된다.

수정 제안: "앞에서 본 InfoWorld 칼럼은 워크스테이션 한 대에서 실행하는 모델이 몇 달 전의 최고 성능 모델을 앞섰다는 점을 근거로 들었습니다. 그 추세가 이어져도 충족되지 않는 조건은, 생성한 코드를 다양한 운영 환경에서 다시 검증하지 않아도 될 만큼 믿을 수 있어야 한다는 것입니다."

근거: [InfoWorld 칼럼](https://www.infoworld.com/article/4234704/the-value-of-software-is-approaching-zero.html) ("Opus 4.6 was the frontier model eight months ago; Qwen3.8-27B now beats it … and Qwen runs on a single local workstation").

### 14. Amodei가 예로 든 앱의 용도를 빠뜨렸다 (X)

**위치: 본문 110행.** "앱 하나를 만드는 데 몇 센트"만 남아서 범용 제품의 개발 비용이 몇 센트라는 뜻으로 읽힐 수 있다. 이전 기록이 대조한 자막에 따르면 예는 그 회의에서 사람들이 서로 대화할 앱이다.

수정 제안: "… 이 회의에서 사람들이 서로 대화할 앱 하나를 만드는 데 몇 센트(a few cents)면 될 수 있다고 했습니다."

근거: [2026-12-06 1차 기록](value-and-cost-of-code-and-software-2026-12-06.md)의 WSJ 인터뷰 자막 인용. 이번에는 영상을 다시 대조하지 않았다.

### 15. Design2Code는 2024~2025년 모델의 결과다 (C, F)

**위치: 본문 290~291행.** 인용은 정확하다. 다만 평가 대상이 GPT-4o, GPT-4V, Gemini, Claude 등 당시 모델이어서, 2026년 12월의 모델 능력을 반박하는 근거로는 약하다. 모델 성능과 무관한 288행(캡처에는 동작 정보가 없다)이 더 강한 논거이므로, 291행 앞에 "논문이 평가한 당시 모델들은"을 넣어 보조 근거로 낮춘다.

### 16. Beck 인용이 '코드의 가치'에 보태는 바가 드러나지 않는다 (F)

**위치: 본문 362~374행.** 374행에서 비판 범위를 스스로 좁혔고, spec-kit도 반복적 개선과 양방향 피드백("Bidirectional Feedback")을 내세우므로 Beck의 비판은 spec-kit에 그대로 맞지 않는다. 116~134행(학습으로서의 개발)과 이으면 이 인용의 역할이 생긴다.

수정 제안(374행 뒤): "구현하면서 배운 것은 먼저 코드에 반영됩니다. 그 결정을 스펙으로 옮기지 않으면 코드에만 있고, 스펙에서 코드를 다시 생성하면 사라집니다."

### 17. RFC는 자연어 명세가 작동한 사례로도 읽힌다 (F)

**위치: 본문 299~304행.** Fable의 추론이다. RFC는 자연어 명세만 보고 여러 팀이 서로 통신하는 구현을 따로 만들어 낸 대표 사례여서, 독자가 '자연어 명세가 진실의 원천으로 작동한 증거'로 뒤집어 읽을 수 있다. 이 반론을 미리 다루면 320~327행의 역할 구분 논지를 받치는 사례가 된다.

수정 제안(304행 앞): "RFC는 자연어 명세만 보고 여러 팀이 서로 통신하는 구현을 따로 만들어 낸 사례이기도 합니다. 다만 RFC가 규정하는 것은 구현끼리 주고받는 메시지처럼 밖에서 관찰되는 동작이고, 구현 내부의 자료 구조나 튜닝은 규정하지 않습니다."

## 확인한 사항

| 주장 | 판정 | 근거 |
|---|---|---|
| 13행: 2026년 10월 D2 기고에서 이 주장에 공감하기 어렵다고 밝힘 | **확인.** 등록일 2026.10, "코드의 가치는 0으로 수렴한다는 주장도 나옵니다 … 저는 이런 주장들에 공감하기 어렵습니다" | [네이버 D2](https://d2.naver.com/helloworld/1975819) |
| 50행: Oliver 인용, 56행: 네트워크 효과 결론 | **확인.** 글자 단위 일치 | [InfoWorld](https://www.infoworld.com/article/4234704/the-value-of-software-is-approaching-zero.html) |
| 58~64행: Leonis Capital 2025년 4월, 인용문 | **확인.** 게시일 Apr 22, 2025. 인용문 일치 | [Leonis](https://www.leoniscap.com/research/zero-or-hero-a-technical-framework-for-valuing-ai-companies-(part-ii-ai-applications)) |
| 81행: 2022년 Azure 고객 컴퓨트 코어의 60% 넘게 Linux | **확인.** "more than 60 percent of Azure customer compute cores are Linux-based" | [Azure 블로그](https://azure.microsoft.com/en-us/blog/learn-how-open-source-plays-a-key-role-in-microsoft-s-cloud-strategy-with-inside-azure-for-it/) |
| 84~86행: HBS 41억 5천만 달러, 8조 8천억 달러, 3.5배, 운영체제 제외 | **확인.** 초록의 세 수치와 PDF의 "our data, e.g., does not include operating systems". Codex는 3.5배의 기준이 2020년 추정 지출이라고 지적했다. 본문의 "지금의"를 독자가 2026년 예산으로 읽을 수 있으나 수정 필요는 낮다고 판단했다 | [초록](https://www.hbs.edu/faculty/Pages/item.aspx?num=65230), [PDF](https://www.hbs.edu/ris/Publication%20Files/24-038_51f8444f-502c-4139-8bf2-56eb4b65c58a.pdf) |
| 96행, 191~195행: Abdirahman, Lex Zhao, Aaron Holiday의 발언 | **확인.** "downward pressure on contracts … during renewals", "The barriers to entry for creating software are so low now thanks to coding agents", "This isn't the death of SaaS". 표현 보완 7 참고 | [TechCrunch](https://techcrunch.com/2026/03/01/saas-in-saas-out-heres-whats-driving-the-saaspocalypse/) |
| 124행: Brooks, 가장 어려운 부분, 요구사항을 반복해서 끌어내고 다듬는 일 | **확인.** "The hardest single part of building a software system is deciding precisely what to build", "the iterative extraction and refinement of the product requirements" | [No Silver Bullet](https://www.rbvi.ucsf.edu/Outreach/pc204/NoSilverBullet.html) |
| 125행: North의 1/2~1/4, 무지가 가장 큰 장애물 | **수정 후 확인.** 사실·인용 수정 1 | [North](https://dannorth.net/blog/introducing-deliberate-discovery/) |
| 170행: Windows Chrome의 D3D11 경로는 프래그먼트 텍스처 16장 | **확인(소스 대조).** ANGLE이 기능 수준 11_0 이상에서 `D3D11_COMMONSHADER_SAMPLER_SLOT_COUNT`를 노출. Codex는 D3D11에 입력 리소스 슬롯 128개가 따로 있다고 지적했으나, WebGL의 텍스처 유닛 한도는 ANGLE이 샘플러 슬롯 수로 정하므로 본문 서술은 맞다 | [ANGLE 소스](https://github.com/google/angle/blob/main/src/libANGLE/renderer/d3d/d3d11/renderer11_utils.cpp) |
| 233행: spec-kit 인용 | **확인.** 글자 단위 일치 | [spec-kit](https://github.com/github/spec-kit/blob/main/spec-driven.md) |
| 255~256행: Cornwell 2026년 9월, 중간 표현, 컴파일 성공률이 낮음 | **확인.** 게시일 September 21, 2026. "with low compilation success rates", "the model works on an intermediate representation" | [Cornwell](https://kevincornwell.com/blog/straight-to-binary-llms-machine-code/) |
| 259~260행: nlc 439바이트, 다섯 번 중 두 번 | **확인.** HTTP server Raw bytes 2/5, "Five independent runs per case" | [nlc README](https://github.com/lusob/nlc) |
| 290~291행: Design2Code가 정적 화면만 평가, 요소 재현과 레이아웃의 한계 | **확인.** 표현 보완 15 참고 | [arXiv](https://arxiv.org/abs/2403.03163) |
| 296행: O'Connor v. Oakhurst Dairy 2017년, 조항이 모호하다고 판단 | **확인.** 판결일 March 13, 2017, "For want of a comma, we have this case" | [판결문](https://media.ca1.uscourts.gov/pdf.opinions/16-1901P-01A.pdf) |
| 300~301행: RFC 2119의 SHOULD, RFC 8174의 대문자 규정 | **확인.** SHOULD 정의 일치. RFC 8174 "The words have the meanings specified herein only when they are in all capitals". Codex가 든 "키워드가 없는 문장도 규범적일 수 있다"는 본문 서술과 충돌하지 않는다 | [RFC 2119](https://www.rfc-editor.org/rfc/rfc2119), [RFC 8174](https://www.rfc-editor.org/rfc/rfc8174) |
| 302행: ASD-STE100 약 900개 승인 단어, 53개 작성 규칙, 원칙적으로 한 단어 한 뜻 | **확인.** "approximately 900 words", "53 writing rules", "In general, each word has only one meaning" | [ASD-STE100](https://asd-ste100.org/about_STE.html) |
| 311행: Dijkstra EWD667 인용 | **확인.** 글자 단위 일치 | [EWD667](https://www.cs.utexas.edu/~EWD/transcriptions/EWD06xx/EWD667.html) |
| 343행: Fowler MDA 인용, 348행: MDSD 2008 요약 | **확인.** 인용문 일치. MDSD는 "models are ipso facto a higher level abstraction"에 회의적이고, 도구가 "source control" 같은 실무 문제를 일으킨다고 함 | [MDA](https://martinfowler.com/bliki/ModelDrivenArchitecture.html), [MDSD](https://martinfowler.com/bliki/ModelDrivenSoftwareDevelopment.html) |
| 350~354행: 더 빠르고 싸게 소개, 450명·22명, 27% 손실~800% 향상, 20~30%, 교육 비용·조직 변화가 상쇄, 경영진 지시 | **확인.** "usually marketed as a technology that can do the same things faster and cheaper", "from a 27 percent loss to an 800 percent gain", "MDE efforts imposed by highlevel management typically struggle". 351행은 표현 보완 4 | [InfoQ](https://www.infoq.com/articles/the-state-of-practice-in-model-driven-engineering) |
| 357~360행: Böckeler의 spec-as-source, 어중간한 추상화와 부담, 비결정성 | **확인.** "spec-as-source", "an awkward abstraction level", "The price for that is LLMs' non-determinism" | [Böckeler](https://martinfowler.com/articles/exploring-gen-ai/sdd-3-tools.html) |
| 367행: Beck 인용, 373행: Fowler의 덧붙임 | **확인.** 인용문 일치. "the learning loop of experimentation is essential to the model building that's at the heart of any kind of worthwhile specification" | [Fragments](https://martinfowler.com/fragments/2026-01-08.html) |
| 407~413행: Carlini 2026년 2월, 에이전트 16개, 노력의 대부분이 환경 설계, 인용문 | **확인.** "I tasked 16 agents", "Most of my effort went into designing the environment around Claude", 인용문 일치 | [Carlini](https://www.anthropic.com/research/building-c-compiler) |
| 426~435행: Optiver 2026년 7월, Meyer 발언, 다음 문장 | **확인.** "The cost of code is going to zero", "architecture, testing, governance" | [Optiver](https://www.optiver.com/in-exchange/beyond-ai-models-databricks-and-optiver-on-the-future-of-enterprise-ai/) |
| 442행: 10만 줄, 2만 달러 가까이 | **확인.** "a total cost just under $20,000", "100,000-line compiler". 사실·인용 수정 3 참고 | [Carlini](https://www.anthropic.com/research/building-c-compiler) |
| 455행: Fowler Fortran 인용 | **확인.** 글자 단위 일치 | [Fowler](https://martinfowler.com/articles/2025-nature-abstraction.html) |
| 522행: 리만 가설 증명의 검증 | **확인.** 2026-11-20 공개, 2026-11-21 공동 성명. "AI의 도움으로"는 사실·인용 수정 6 | [Lean 공동 성명](https://leanprover-community.github.io/blog/posts/riemann-hypothesis/), [Alpöge 발표문](https://alpo.ge/remark.pdf) |
| 247행: Musk 발언 | **한계.** 아래 참고 | |

## 채택하지 않은 지적

- **SaaS 격리 모델, 자동 복구(X, 197~208행):** 고객마다 인프라를 분리하는 SaaS나, 사전 승인한 정책으로 복구를 자동 실행하는 운영도 있다는 지적이다. 202행의 강도 조정(표현 보완 1)으로 충분하고, 208행은 "어려운 곳이 많습니다"(206행)로 이미 범위를 한정했다고 판단했다.
- **결제 멱등성(X, 274·286~288행):** 버튼 비활성화로는 타임아웃 뒤 재시도로 생기는 중복 결제를 막지 못한다는 지적이다. 사실이지만, 캡처의 한계를 보여 주는 예시로서는 현재 문장으로 충분하다. 글쓴이가 예시를 강화하고 싶다면 쓸 수 있는 재료로 남긴다([Stripe idempotent requests](https://docs.stripe.com/api/idempotent_requests)).
- **구독 포함 사용량(X, 470행):** 구독 한도 안에서는 원격 모델 호출의 추가 청구액이 0일 수 있으므로 로컬 실행이 필요조건이 아니라는 지적이다. 일리가 있으나 표현 보완 13의 재구성으로 조건의 초점이 '다시 검증하지 않아도 될 신뢰'로 옮겨 가므로 따로 다루지 않는다.
- **RHEL 반례(F, 184~187행):** 무료 배포판만 사용하는 기업도 많다는 지적이다. 187행이 "일부를 벤더에 맡긴다"고 한정했으므로 수정 필요가 낮다.
- **두 해석의 귀속(F, 36행):** 각 해석이 누구의 논리인지 밝히라는 제안이다. [2026-12-06 2차 기록](value-and-cost-of-code-and-software-2026-12-06-2.md)에서 글쓴이가 '네 주장을 이어 보면 나오는 해석'으로 서술을 정했으므로 다시 제안하지 않는다. 논리 보강 4로 두 번째 해석에는 출처가 생긴다.

## 한계

- **Musk 인용(243~249행):** Malay Mail 기사는 curl과 WebFetch 모두에서 차단되었다(Cloudflare 확인 페이지, HTTP 403). Cornwell의 글이 같은 회의(2026-02-10 xAI 전체 회의)에서 "you don't even bother doing coding"이라고 했다고 전하므로 앞부분은 부분 확인했다. 인용문 전체와 기사의 Reuters 표기는 대조하지 못했다. Codex는 xAI가 X에 올린 회의 영상(https://x.com/xai/status/2021667200885829667)을 제시했으나 열어 보지 않았다.
- **Lauren Tan 발표(144~154, 486~487, 499행):** yt-dlp로 자막을 다시 받으려 했으나 YouTube가 HTTP 429를 돌려줬다. 이번에는 재대조하지 않았고, 이전 기록의 자막 대조에 기댄다. Codex가 언급한 '팀 전체 11,000개', '70%는 Cindy Sridharan의 수치'도 확인하지 않았다.
- **Amodei 인터뷰(109~110행):** 영상을 다시 대조하지 않았다. 표현 보완 14는 이전 기록의 자막 인용에 근거한다.
- **번역서 인용(391~400행):** 『세상을 뒤흔든 프로그래머들의 비밀』 67쪽, 327쪽의 지면은 이번에도 확인하지 못했다. 원서 2장이 Colyer, 11장이 Hunt 인터뷰라는 것은 Codex가 O'Reilly 목차로 제시했으나 Claude는 열어 보지 않았다.
- **게임 사례(168~172행):** 게임 저장소의 기록과 다시 대조하지 않았다. 텍스처 한도는 ANGLE 소스로 확인했고, Android의 GPU 프로세스 종료는 확인하지 않았다.
- **4차 기록의 반영 상태:** [4차 기록](value-and-cost-of-code-and-software-2026-12-06-4.md)의 표현 보완 2건은 커밋 `b479356`에서 본문에 반영된 것으로 보이나(286~287행), 기록은 '미반영'으로 남아 있다.
- **검증 범위 밖의 표기 문제:** 사실 관계와 무관하지만 발견해서 남긴다.
  - 1행: "가까워 진다는" → "가까워진다는"(제목). 519행: "'…가까워 진다'이라는" → "'…가까워진다'는". 1행과 519행 모두 반영 완료(519행은 "'…가까워진다'라는 말을").
  - 141행: "코딩 생성보다" → "코드 생성보다"(사실·인용 수정 5와 함께).
  - 147행: "앞에서 해당 발표에서" → "앞의 발표에서".
  - 238행: "보관하지 않아도 된다고 주장까지도 보입니다" → "보관하지 않아도 된다는 주장으로까지 보입니다".
  - 300행: "신중히 따져야 한다" → "신중히 검토해야 한다"(CLAUDE.md 단어 선택 기준).
  - 379행: "역할에 잘 분담시켜서" → "역할을 나누어", "실용적이고 생각합니다" → "실용적이라고 생각합니다".
  - 516행: "지적 재산으로써" → "지적 재산으로서".
  - 524행: "정밀한 테스트를 시나리오와" → "정밀한 테스트 시나리오와". 반영 완료.

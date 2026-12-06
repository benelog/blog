# 코드와 소프트웨어의 가치와 비용이 0원에 가까워진다는 주장에 대하여 사실 관계 검증 (9차) — 2026-12-06

- 대상: [value-and-cost-of-code-and-software.adoc](../src/content/value-and-cost-of-code-and-software.adoc)
- 검토 기준 커밋: `13cd660df392233749164fa34e8e093fa2175aef`
- 이전 기록: [2026-12-05 1차](value-and-cost-of-code-and-software-2026-12-05.md), [2차](value-and-cost-of-code-and-software-2026-12-05-2.md), [3차](value-and-cost-of-code-and-software-2026-12-05-3.md), [2026-12-06 1차](value-and-cost-of-code-and-software-2026-12-06.md), [2차](value-and-cost-of-code-and-software-2026-12-06-2.md), [3차](value-and-cost-of-code-and-software-2026-12-06-3.md), [4차](value-and-cost-of-code-and-software-2026-12-06-4.md), [5차](value-and-cost-of-code-and-software-2026-12-06-5.md), [6차](value-and-cost-of-code-and-software-2026-12-06-6.md), [7차](value-and-cost-of-code-and-software-2026-12-06-7.md), [8차](value-and-cost-of-code-and-software-2026-12-06-8.md)
- 범위: 글 전체. 8차 검증(`a3c4088`) 이후 들어온 변경, 특히 중복 서술을 정리한 커밋 `493cfa4`에서 문장을 합치거나 옮긴 곳에서 논리 연결이 끊기거나 출처 귀속이 바뀌었는지, 8차까지 반영한 내용이 되돌려지지 않았는지를 중심으로 봤다. 새로 들어온 RFC 독립 구현 문단(372~376행)과 Codex가 새로 지적한 인용의 귀속도 원문으로 확인했다.
- 방법: Codex 적대적 리뷰(`codex-companion task`, 읽기 전용) 후 Claude가 1차 출처로 재검증했다. RFC 2119, 6410, 9413, Carlini, Leonis Capital, InfoWorld, Böckeler, Whittle 등의 원문을 curl로 받아 해당 문장을 확인했다(소스 대조 판정). `493cfa4`의 diff를 8차 기록의 반영 문장과 대조했다. 실행으로 재현할 항목은 없다.
- 결과: **우선 수정할 사항 2건, 논리 보강 3건, 표현 보완 5건.** 두 우선 수정은 모두 `493cfa4`가 8차의 반영분을 되돌린 것이다. `493cfa4`에서 발언자나 출처 귀속이 바뀐 곳은 없다. Codex 지적 가운데 3건은 재검증 결과 기각했다.
- 반영 상태: **모두 반영했다.** 우선 수정 2건은 `e28ef27`에 들어갔고, 글쓴이 요청으로 정리 절 첫머리에 서두의 두 해석을 다시 인용하는 목록도 함께 넣었다. 논리 보강 3건과 표현 보완 5건은 이 기록을 추가하는 커밋에 들어간다. 반영 뒤 `./gradlew bake`로 확인했다. 아래 행 번호는 반영 전인 기준 커밋의 번호다.
- 아래 행 번호는 위 커밋 기준이다.

## 우선 수정할 사항

### 1. 정리 절에서 8차 우선 수정 1의 문장이 빠져 "빠졌습니다"가 다시 반박이 되지 않는다

**위치: 본문 612~613행.** `493cfa4`가 정리 절을 줄이면서 "생산 비용이 내려간 만큼 개발 비용도 내려가지만, 이 두 비용이 함께 0원에 가까워지지 않으면 개발 비용은 0원에 가까워지지 않습니다."를 지웠다. 8차 우선 수정 1이 지적했듯이, 개발 비용이 여러 구간의 합이면 한 구간이 내려갈 때 합도 내려간다. 스펙 결정 비용과 검증 비용이 '빠졌다'는 지적은 그 두 비용이 0원에 가까워지지 않는다는 문장과 함께 있을 때만 '0원에 가까워진다'는 추론을 끊는다.

수정 제안(613행 앞부분):

> 첫 번째 해석에서는 생산 비용에서 개발 비용으로 넘어가는 단계에 스펙을 결정하는 비용과 검증 비용이 빠졌습니다.
> 생산 비용이 내려간 만큼 개발 비용도 내려가지만, 이 두 비용이 함께 0원에 가까워지지 않으면 개발 비용은 0원에 가까워지지 않습니다.
> 개발 비용에서 가치로 넘어가는 단계에서는 가격과 사용 가치가 구분되지 않았습니다.

근거: [8차 기록 우선 수정 1](value-and-cost-of-code-and-software-2026-12-06-8.md), `493cfa4`의 diff.

논리 판정이다. Claude가 직접 찾았고 Codex도 같은 곳을 지적했다.

**반영 완료(`e28ef27`).** 제안 문장 그대로다. 글쓴이가 "글이 길어 서두의 해석을 기억하지 못할 수 있다"고 해서, 문단 앞에 "글의 첫머리에서 네 주장을 이어 제시한 두 해석을 다시 보겠습니다."와 39~40행의 두 해석 목록을 다시 넣었다. `493cfa4`에서 지운 재인용을 되살린 것이다.

### 2. 컴파일 '비용'이 금액과 시간을 가르지 않아 8차 표현 보완 1의 문제가 되살아났다

**위치: 본문 299행, 559행, 565~566행.** 8차 반영 문장은 "소스 코드에서 바이너리를 만드는 데 드는 금액은 개발자가 0원으로 느낄 만큼 작고"였다. `493cfa4`가 이를 "소스 코드를 컴파일하는 비용은 이미 개발자가 의식하지 않을 만큼 작습니다"로 줄였고, `13cd660`이 "크게 의식하지 않을 만큼"으로 고쳤다. '비용'은 시간을 포함하는 말로 해석되는데, 559행은 큰 코드베이스에서 컴파일이 느리다고 하고 300행도 줄어드는 것이 "컴파일 시간 정도"라고 한다. 299행의 "뒤에서 다시 다루겠지만"이 가리키는 565행은 전기료, 곧 금액만 말한다. Codex도 유료 CI처럼 빌드 시간이 과금되는 경우를 들어 같은 곳을 지적했다.

수정 제안(299행):

> 뒤에서 다시 다루겠지만, 소스 코드를 컴파일하는 데 드는 금액은 개발자가 0원으로 느낄 만큼 작습니다.

근거: [8차 기록 표현 보완 1](value-and-cost-of-code-and-software-2026-12-06-8.md), 본문 559행과 565행 대조.

**반영 완료(`e28ef27`).** 제안 문장 그대로다.

## 논리 보강

### 1. Oliver는 복제품의 품질 격차를 인정하고, 그 격차가 빠르게 닫힐 것이라고 전망한다

**위치: 본문 107행.** 본문은 "InfoWorld의 칼럼이 말한 것은 그럭저럭 동작하는 복제품이고, 오랫동안 여러 환경에서 검증된 품질은 기능을 복제해도 함께 복제되지 않습니다"라고 한다. 그런데 Oliver는 같은 칼럼에서 Photoshop을 82% 복제했다는 주장이 버그 리포트로 보아 "nowhere near 82% parity"라고 스스로 인정한 뒤, PR을 보면 "I give it another week or two before LLMs and the network effect close the gap"이라고 전망한다. Oliver가 기대하는 것은 많은 사용자의 버그 리포트와 PR로 품질 격차가 닫히는 것이고, 이는 본문 92~93행이 오픈소스의 가치로 든 '수많은 사용자가 제보하고 고쳐 온 검증'과 같은 메커니즘이다.

따라서 글쓴이와 Oliver가 실제로 갈리는 곳은 '검증된 품질이 복제되느냐'가 아니라 '그 검증이 얼마나 빨리 쌓이느냐'다. 지금 문장은 Oliver가 이 격차를 고려하지 않은 것처럼 해석될 수 있다. 상대가 이미 제시한 답을 다루면 논지가 오히려 단단해진다.

수정 제안(107행):

> 첫째, InfoWorld의 칼럼도 복제품이 원래 제품에 한참 못 미친다는 점은 인정하고, 그 격차가 버그 리포트와 PR로 몇 주 안에 닫힐 것이라고 봅니다. 저는 오랫동안 여러 환경에서 쌓인 검증이 그렇게 빨리 따라잡히지 않는다고 생각합니다.

근거: [Andrew C. Oliver, The value of software is approaching zero](https://www.infoworld.com/article/4234704/the-value-of-software-is-approaching-zero.html) ("the software was nowhere near 82% parity. However, look at the pull requests. I give it another week or two before LLMs and the network effect close the gap.").

소스 대조 판정. Codex 지적을 원문으로 확인했다.

**반영 완료.** 제안 문장을 다듬어 "InfoWorld의 칼럼도 복제품이 원래 제품에 한참 못 미친다는 점은 인정하면서, 그 격차가 LLM과 네트워크 효과로 1~2주 안에 닫힐 것이라고 봅니다."로 했다. 원문의 "LLMs and the network effect"와 "another week or two"에 맞춘 것이다. 이후 글쓴이 요청으로 '격차가 닫힐 것'을 "1~2주 안에 복제품이 원래 제품을 따라잡을 것"으로 구체화했고, 다음 문장의 '따라잡히지 않는다'는 반복을 피해 '복제되지 않는다'로 바꿨다.

### 2. '가격의 한도'가 가격의 하한처럼 해석될 수 있다

**위치: 본문 232행.** 본문은 "그 압력으로 내려가는 가격의 한도는 0원이 아니라, 직접 만드는 비용에 운영하는 비용까지 더한 금액입니다"라고 한다. Codex는 직접 만들고 운영하는 비용이 고객이 낼 구독료의 상한이지 하한이 아니므로 방향이 뒤집혔다고 지적했다.

**재검증 결과 '방향이 뒤집혔다'는 기각한다.** 문장의 주어는 가격 일반이 아니라 "그 압력으로 내려가는 가격"이다. 직접 만들 수 있다는 위협은 가격이 직접 만드는 비용보다 높을 때만 작용하므로, 그 위협만으로 끌어내릴 수 있는 가격은 직접 만드는 비용까지다. 이 해석에서 문장은 맞다. 다만 '한도'라는 말 때문에 SaaS 가격이 그 금액 아래로 내려갈 수 없다는 하한으로도 해석될 수 있고, 그 해석은 틀리다. 그보다 낮은 가격은 다른 공급자와의 경쟁이 결정한다.

수정 제안(232행):

> 앞에서 고객이 직접 만들 수 있다는 사실이 가격을 낮추는 압력이 된다고 했는데, 그 압력이 가격을 끌어내릴 수 있는 곳은 0원이 아니라 직접 만들고 운영하는 비용까지입니다.

근거: [TechCrunch, SaaS in, SaaS out](https://techcrunch.com/2026/03/01/saas-in-saas-out-heres-whats-driving-the-saaspocalypse/) (Abdirahman이 말한 것은 갱신 가격의 하방 압력까지다). 판정은 Claude의 추론이다.

**반영 완료.** 제안 문장 그대로다.

### 3. 정리 절의 가격 해석에서 운영 비용과 품질에 관한 양보가 빠졌다

**위치: 본문 613행.** `493cfa4` 이전의 정리 절은 "개발 비용에서 가치로 넘어가는 단계는 가치를 가격으로 받아들이면 상당 부분 성립하고 (…) 가격으로 받아들이더라도 직접 만들어 운영하는 비용과 오랫동안 여러 환경에서 검증된 품질은 계산에 넣어야 합니다"라고 했다. 지금은 "가격과 사용 가치가 구분되지 않았습니다"만 남아서, 가치를 처음부터 가격으로 읽는 독자에게는 반박이 되지 않는다. 주장별 목록(617~618행)이 이 내용을 나눠 담고 있지만, 해석의 단계를 끊는 문장으로는 없다.

수정 제안(우선 수정 1을 반영한 문단의 셋째 문장 뒤):

> 가치를 가격으로 받아들이더라도, 직접 만들어 운영하는 비용과 오랫동안 여러 환경에서 검증된 품질 때문에 가격은 0원까지 내려가지 않습니다.

근거: 본문 106~109행, 226~232행. 논리 판정이다. Codex 지적을 본문 대조로 확인했다.

**반영 완료.** 제안 문장 그대로, 우선 수정 1을 반영한 문단의 '가격과 사용 가치가 구분되지 않았습니다' 바로 뒤에 넣었다.

## 표현 보완

### 1. 상호 운용 성공이 명세 전체가 같은 뜻으로 해석되었다는 증거는 아니다

**위치: 본문 374행, 376행.** 374행은 "같은 문서를 따로 구현한 팀들의 구현이 서로 통신한다면 그 문서가 같은 뜻으로 해석되었다고 볼 수 있습니다", 376행은 "그 명세가 충분한지를 판정하는 근거는 문서가 아니라 서로 맞물려 동작하는 코드였습니다"라고 한다. 상호 운용이 보여 주는 것은 실제로 주고받은 기능과 입력에서 해석이 맞았다는 데까지다. RFC 9413은 구현이 잘못된 입력을 조용히 받아들이면 상호 운용 문제가 시간이 지나며 쌓인다고 설명한다. 해석이 갈라져도 관대한 구현 때문에 통신은 성공할 수 있다는 뜻이다. RFC 6410의 승격 절차에는 IESG의 IETF 전체 Last Call도 들어 있어서, 코드만이 판정 근거라고 하기는 어렵다.

수정 제안:

> 같은 문서를 따로 구현한 팀들의 구현이 서로 통신한다면, 적어도 실제로 주고받은 범위에서는 그 문서가 같은 뜻으로 해석되었다고 볼 수 있습니다. (374행)
>
> RFC처럼 자연어 명세가 작동한 사례에서도, 그 명세가 충분한지를 판정하는 핵심 근거는 문서가 아니라 서로 맞물려 동작하는 코드였습니다. (376행)

근거: [RFC 6410 §2.2](https://www.rfc-editor.org/rfc/rfc6410#section-2.2) ("The IESG, in an IETF-wide Last Call of at least four weeks, confirms that a document advances"), [RFC 9413 §2](https://www.rfc-editor.org/rfc/rfc9413#section-2) ("negative consequences to interoperability accumulate over time if implementations silently accept faulty input").

소스 대조 판정.

**반영 완료.** 374행과 376행 모두 제안 문장 그대로다.

### 2. MDE 연구의 인증 비용 8배는 연구진이 인용한 사례다

**위치: 본문 428~430행.** 428행은 "이 연구에는 SDD에 옮겨 볼 만한 발견이 있습니다"라고 하고, 430행에서 인증 비용이 8배로 늘었다는 사례를 소개한다. 원문은 이 사례에 참고문헌 10번을 붙이고 "one case study showed"라고 쓴다. 450명 설문과 22명 인터뷰에서 나온 결과가 아니라 연구진이 인용한 사례 연구다. '발견'이라고 하면 연구진의 조사 결과로 해석된다. 426행은 생산성 수치에 대해 "선행 연구를 인용해"라고 출처를 구분했으므로 430행도 같은 방식으로 맞추면 된다.

수정 제안(428~430행):

> 교육 비용과 조직 변화는 자연어를 사용하는 SDD에 그대로 적용되지 않지만, 이 연구가 인용한 사례에는 SDD에 옮겨 볼 만한 것이 있습니다. 코드 생성으로 얻은 생산성이 다른 곳에서 상쇄된 사례입니다. 상용 생성기가 만든 코드가 읽기 어렵고 비효율적이어서, 정부 정보 시스템에 사용할 코드를 인증받는 비용이 8배로 늘었다는 사례 연구입니다.

근거: [Whittle 외, The State of Practice in Model-Driven Engineering](https://www.infoq.com/articles/the-state-of-practice-in-model-driven-engineering) ("A poignant example is when certifying code 10 for use in government information systems: one case study showed that (…) code certification costs rose by a factor of eight.").

소스 대조 판정.

**반영 완료.** '사례'가 세 번 반복되지 않도록 428행은 "연구진이 인용한 사례 가운데 SDD에 옮겨 볼 만한 것이 있습니다", 429행은 "(…) 상쇄된 경우입니다"로 다듬었다. 430행은 제안 문장 그대로다.

### 3. Lauren Tan의 황금기를 '토큰으로 지불하는 테스트 작성 비용'으로 한정한 것은 글쓴이의 해석이다

**위치: 본문 165행.** 본문은 "Lauren Tan이 말한 황금기는 이 비용에 관한 것입니다"라고 한다. 본문의 인용문(158행)에서 Tan이 말한 비용은 기법을 "understand or write or maintain"하는 비용이고, 그것이 개발 장비에서 테스트를 작성하는 비용에 한정된다는 말은 없다. Codex는 Tan이 같은 대목에서 런타임 검증과 형식 검증도 예로 든다고 지적했다. 글쓴이의 구분 자체는 타당하지만, Tan의 말을 그 구분의 한쪽에 귀속하면 Tan의 주장을 좁히는 것이 된다.

수정 제안(165행):

> 이 구분으로 보면 Lauren Tan이 말한 황금기는 주로 앞쪽 비용에 해당합니다.

근거: 본문 158행의 인용문. Codex가 말한 발표 내용(런타임 검증, 형식 검증의 예, 70%라는 수치를 말한 사람이 Cindy Sridharan이라는 점)은 영상 자막을 받지 못해 확인하지 못했다(한계).

**반영 완료.** 165행 시점에는 두 비용 가운데 앞의 것만 소개되어 '앞쪽 비용'이 무엇을 가리키는지 불분명하므로 "이 구분으로 보면 Lauren Tan이 말한 황금기는 주로 이 비용에 해당합니다"로 했다.

### 4. Beck의 비판 대상과 Tessl 관찰 시점을 한정한다

**위치: 본문 408행, 272행.** 408행은 "Kent Beck은 구현하기 전에 명세 전체를 작성하는 SDD의 방식을 비판했습니다"라고 해서 SDD 일반의 방식처럼 서술한다. Beck의 원문은 "The descriptions of Spec-Driven development that I have seen"이고, 442행은 이미 "구현하기 전에 명세 전체를 작성하는 방식"으로 한정했다. 272행의 Tessl 주석은 Böckeler가 2025년에 "Still in private beta"인 Tessl Framework를 사용해 본 관찰인데, 본문은 현재형으로 서술한다.

수정 제안:

> Kent Beck은 자신이 본 SDD 설명들이 강조하는, 구현하기 전에 명세 전체를 작성하는 방식을 비판했습니다. (408행)
>
> 뒤에서 소개할 Böckeler의 글에 따르면, 2025년 비공개 베타 당시 Tessl은 생성한 코드 파일의 첫머리에 ``// GENERATED FROM SPEC - DO NOT EDIT``라는 주석을 넣었습니다. (272행)

근거: [Martin Fowler, Fragments: January 8](https://martinfowler.com/fragments/2026-01-08.html), [Böckeler, Understanding Spec-Driven-Development](https://martinfowler.com/articles/exploring-gen-ai/sdd-3-tools.html) ("Tessl Framework (Still in private beta)", "the code even marked with a comment at the top saying // GENERATED FROM SPEC - DO NOT EDIT").

소스 대조 판정.

**반영 완료.** 408행과 272행 모두 제안 문장 그대로다.

### 5. 운영 환경에서 거친 검증이 '구현 코드에만 있다'는 510행과 어긋나게 해석될 수 있다

**위치: 본문 619행, 510행.** 619행은 "스펙과 테스트에 옮기지 않은 결정과 운영 환경에서 거친 검증은 구현 코드에만 있으므로"라고 한다. 510행은 "어느 동작이 운영에서 실행된 것인지는 구현 코드에 표시되어 있지 않아서"라고 한다. 운영에서 실행된 이력은 배포 기록과 로그에 있고, 구현 코드에 있는 것은 그 검증을 거친 대상이다. 두 문장을 함께 보면 '검증의 기록이 코드에 있다'는 뜻으로 해석될 여지가 있다.

수정 제안(619행 둘째 문장):

> 그러나 스펙과 테스트에 옮기지 않은 결정은 구현 코드에만 있고, 운영 환경에서 검증을 거친 것도 그 구현 코드이므로 코드의 가치가 0원이 되지는 않습니다.

근거: 본문 510행, 513~514행 대조. Codex 지적을 본문 대조로 확인했다.

**반영 완료.** 제안 문장 그대로다.

## 확인한 사항

| 주장 | 판정 | 근거 |
|---|---|---|
| 104행: Leonis가 경쟁 우위의 원천으로 깊은 업무 통합, 규제 대응, 독점 데이터를 든다(`493cfa4`에서 옮긴 문장) | **확인.** 원문은 버티컬 AI 기업의 경쟁 우위로 서술한다("Verticalized AI companies enjoy moats from deep workflow integration, regulation and compliance, and proprietary data advantages"). 옮기기 전 107행도 같은 범위였다 | [Leonis Capital](https://www.leoniscap.com/research/zero-or-hero-a-technical-framework-for-valuing-ai-companies-(part-ii-ai-applications)) |
| 495행: Carlini의 노력 대부분이 주변 환경 설계에 들어갔고, 테스트 스위트를 찾고 검증 스크립트를 작성하고 실수를 지켜보며 새 테스트를 설계했다(`493cfa4`에서 두 문장을 합침) | **확인.** 원문의 "Most of my effort went into designing the environment around Claude—the tests, the environment, the feedback"와 "Improving the testing harness required finding high-quality compiler test suites, writing verifiers and build scripts (…) and watching for mistakes Claude was making, then designing new tests"를 합친 것이다. 활동 목록은 원문에서 테스트 하네스 개선에 필요했던 일로 소개되므로 '노력 대부분'의 내역 전부라고 하기는 어렵지만, '등'으로 예시임을 밝혀 귀속이 틀리지는 않는다 | [Carlini](https://www.anthropic.com/research/building-c-compiler) |
| 229행: Amodei에게 귀속되는 것은 개발 비용 회수의 전제까지이고, 운영 비용 분담은 글쓴이의 논거다(`493cfa4`에서 옮긴 문장) | **확인.** "이렇게 운영 비용을 나누는 이득은"이 앞 문장의 SaaS 회사 설명을 받는다 | 본문 대조 |
| 108~109행의 예고와 226~231행의 회수 | **확인.** 네트워크 효과 없이 구독할 이유를 운영 비용 절에서 설명한다 | 본문 대조 |
| 513~514행: 운영 중인 코드의 대체 비용(`493cfa4`에서 '시스템의 성격' 절에서 옮김) | **확인.** 6차 기록 2번의 반영 문장(자동화된 테스트는 다시 실행하면 되고 운영 환경에서 확인한 부분만 다시 확인)을 그대로 유지한다 | [6차 기록](value-and-cost-of-code-and-software-2026-12-06-6.md) |
| 373행, 375행: RFC 6410의 승격 요건(독립 구현 둘 이상의 상호 운용과 폭넓은 배포·운영 경험, 상호 운용을 깨는 정오표가 없을 것) | **확인.** §2.2의 (1), (2)와 일치한다 | [RFC 6410 §2.2](https://www.rfc-editor.org/rfc/rfc6410#section-2.2) |
| 369행: RFC 2119는 상호 운용에 필요하지 않은 구현 방법을 강제하는 데 MUST 등을 사용하지 말라고 한다 | **확인.** §6 "they must not be used to try to impose a particular method on implementors where the method is not required for interoperability" | [RFC 2119 §6](https://www.rfc-editor.org/rfc/rfc2119#section-6) |
| 47~53행: Oliver 인용문 | **확인.** 글자 단위 일치 | [InfoWorld](https://www.infoworld.com/article/4234704/the-value-of-software-is-approaching-zero.html) |
| 88행: AI로 다시 작성하는 비용이 내려가면 같은 방식의 추정치는 줄어든다 | **확인.** Codex 지적, 재검증 결과 기각. Codex는 같은 COCOMO II 계수와 임금을 넣으면 값이 같으므로 계수를 다시 추정할 때만 줄어든다고 했다. 본문의 "같은 방식"은 같은 추정 방법에 AI 시대의 작성 비용을 반영한다는 뜻으로 해석되고, 그 경우 추정치가 줄어든다는 것이 Codex의 설명과도 맞는다. `493cfa4`에서 지운 옛 90행("줄 수로 환산한 비용에는 (…) 검증되어 온 과정이 반영되지 않습니다")은 바로 다음 문단(91~93행)과 같은 내용이어서 연결이 끊기지 않는다 | [HBS 워킹 페이퍼](https://www.hbs.edu/faculty/Pages/item.aspx?num=65230) |
| 614행: 다시 생성한 코드를 판정하는 기준은 자연어 문서가 아니라 테스트 코드 | **확인.** Codex 지적, 재검증 결과 기각. Codex는 Gherkin처럼 사람이 읽는 시나리오에 기대 결과를 기술하는 방식을 반례로 들었다. Gherkin 시나리오는 구체적인 입력값과 기대값을 담고 step definition 코드로 실행되므로, 본문이 말하는 '실행 가능한 판정 기준'에 해당한다. 본문이 대비한 것은 실행할 수 없는 자연어 스펙이다. 489행도 "테스트가 판정하는 범위 안에서"라는 조건을 유지한다 | [Cucumber Gherkin reference](https://cucumber.io/docs/gherkin/reference/), 본문 대조 |
| 566행: 같은 소스에서는 같은 동작의 바이너리가 나온다 | **확인.** Codex 지적, 재검증 결과 기각. Codex는 전처리기 `-D` 값처럼 빌드 옵션을 고정해야 한다는 조건이 빠졌다고 했다. 본문의 비교 대상은 Fowler가 말한 "백 번을 컴파일해도 똑같은 버그"이고, 빌드 설정을 바꾸면 입력이 바뀐 것이므로 '같은 소스'의 일반적인 이해 안에 있다 | [Fowler](https://martinfowler.com/articles/2025-nature-abstraction.html) |
| 196행: Windows Chrome의 D3D11 경로에서 셰이더 하나의 텍스처 16장 | **확인.** Codex가 ANGLE 소스로 확인했고, 1차 기록의 판정과 같다 | [1차 기록](value-and-cost-of-code-and-software-2026-12-05.md) |
| 294~295행: nlc 439바이트, 다섯 번 중 두 번 | **확인.** Codex가 저장소로 확인했고, 이전 기록의 판정과 같다 | [nlc](https://github.com/lusob/nlc) |

## 한계

- **Musk의 '더 효율적인 바이너리' 발언:** Codex는 Musk가 같은 회의에서 직접 생성한 바이너리가 컴파일러의 결과보다 효율적일 수 있다고 덧붙였으며, 300행("줄어드는 것은 컴파일 시간 정도")이 이 실행 성능 주장을 다루지 않는다고 지적했다. 검색 결과 요약에 "AI can create a much more efficient binary than can be done by any compiler"라는 녹취록 문장이 있었지만, Malay Mail은 Cloudflare 확인 페이지를 돌려줬고 녹취록 사이트는 응답 시간을 넘겨 원문을 받지 못했다. 발언이 확인되면 300행에 '실행 성능이 나아질 수 있다는 기대도 있지만, 그 성능을 검증하려면 다시 테스트해야 한다'는 식의 문장을 더하는 논리 보강을 검토할 수 있다. Codex가 함께 든 QiMeng-NeuComBack 연구(IR 입력, 16개 중 14개가 `clang -O3`보다 빠름)도 원문을 대조하지 않았다.
- **508행 '정책에 맞는다고 볼 수 있습니다':** Codex는 장애 보고가 없어도 할인 순서가 틀릴 수 있으므로 '기존 동작을 보존할 근거가 된다'로 좁히자고 했다. 이 문장은 8차 검증에서 글쓴이의 지적으로 넣은 것이므로([8차 기록 우선 수정 2](value-and-cost-of-code-and-software-2026-12-06-8.md)) 이번 기록에서는 수정 제안으로 올리지 않았다. 글쓴이가 다시 검토한다면 "정책에 맞을 가능성이 높다고 볼 수 있습니다" 정도로 낮추는 안이 있다. **반영 완료.** 글쓴이 요청으로 이 문장 그대로 낮췄다.
- **Lauren Tan 발표:** 5차 기록과 같이 영상 자막을 다시 받지 않았다. 표현 보완 3에서 Codex가 말한 발표 내용은 확인하지 못했다.
- **번역서 인용(67쪽, 327쪽):** 지면을 직접 대조하지 않았다. 이전 기록의 판정에 기댄다.
- **단일 재검증:** Codex 지적의 재검증과 판정은 Claude 혼자 했다. 논리 보강 2의 기각 판단과 논리 보강 3은 Claude의 추론이다.

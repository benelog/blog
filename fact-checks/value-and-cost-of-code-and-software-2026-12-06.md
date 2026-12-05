# 코드와 소프트웨어의 가치와 비용: '0원이 된다'는 네 가지 주장 사실 관계 검증 — 2026-12-06

- 대상: [value-and-cost-of-code-and-software.adoc](../src/content/value-and-cost-of-code-and-software.adoc)
- 검토 기준 커밋: `29980f22e220ca6fe0dd0f28e875adfebc3c84bd`
- 이전 기록: [2026-12-05 1차](value-and-cost-of-code-and-software-2026-12-05.md), [2차](value-and-cost-of-code-and-software-2026-12-05-2.md), [3차(논리)](value-and-cost-of-code-and-software-2026-12-05-3.md). 이전 판정을 승계하지 않고 본문의 모든 외부 링크를 다시 받아 대조했다.
- 범위: 인용문(영어 원문과 번역), 화자·소속·날짜·매체, 수치, 링크가 가리키는 문서와 본문 서술의 일치, 출처의 취지를 좁히거나 넓힌 요약, 참고 자료의 서지.
- 방법: 본문의 외부 링크 30개를 curl로 받아 태그를 벗기고(PDF는 `pdftotext`) 인용문과 수치를 검색했다. 영상(Lauren Tan의 8월 워크숍 녹화, "All Code Is Slop" 발표, Amodei의 WSJ 인터뷰)은 yt-dlp로 받은 영어 자동 자막에서 발언을 찾았다. 게임 사례는 게임 저장소의 `TECH_NOTE.md`와 커밋 `04acea63`에 대조했다. 별도로 Codex 작업(`task`, 사실 관계 초점)을 돌려 지적을 모았고, Claude가 원문으로 다시 확인한 것만 판정에 넣었다. 실행 재현은 없다(소스 대조 판정).
- 결과: **우선 수정할 사항 3건, 표현을 보완할 사항 9건.** 영어 인용문 14건은 한 건(Tan 인용의 `that` 누락)을 빼고 원문과 맞고, 수치와 날짜, 화자도 맞다. 고칠 곳은 Tan 발표의 요약 순서, MDE 연구의 생산성 수치 출처, Amodei 예시 앱의 성격이다.
- 반영 상태: **12건 모두 본문에 반영함(2026-12-06).** 반영한 본문과 이 기록을 같은 커밋에 담았다. 반영 뒤 `korean-tech-writing`의 `lint.py`와 `./gradlew bake`로 확인했다.
- 아래 행 번호는 위 커밋 기준이다.

## 우선 수정할 사항

### 1. Lauren Tan 발표의 요약이 대상과 순서를 바꿨다

**위치: 본문 392행.** 본문은 "더 이상 사용하지 않는 코드를 먼저 정리하고 리뷰에서 반복되는 지적은 lint 규칙 같은 자동 검사로 바꾼다"고 요약한다. 발표의 결론은 에이전트를 바로잡을 때 먼저 lint 규칙으로 안티패턴이 새로 생기지 않게 막고, 그다음 기존 패턴을 정리하라는 순서다. 영상 챕터 "Replacing comments with lint rules"의 comments는 리뷰 지적이 아니라 코드 주석이다(그 팀은 주석의 99%를 금지했다고 말한다). 에이전트가 따라 하는 대상도 임시방편만이 아니라 안티패턴, 사용 중단된 코드, 기술 부채다.

수정 제안:

> 에이전트는 코드베이스에 있는 임시방편, 안티패턴, 더 이상 사용하지 않는 코드를 정해진 패턴으로 받아들여 따라 하므로, 에이전트를 바로잡을 때는 먼저 lint 규칙으로 안티패턴이 새로 생기지 않게 막고 기존 코드의 안티패턴도 정리한다는 것입니다.

근거: 발표 영상 자동 자막("any workarounds, um anti-patterns, deprecated code, tech debt, it's now likely to be just copied by the next agent since it looks like the established pattern in your codebase", "whenever you correct your agent, try and do it by improving your codebase first. You know, start with a lint rule to prevent new occurrences of anti-patterns and then clean up those old patterns as well", "most of my token usage goes to verification"). [All Code Is Slop (Except Mine)](https://www.youtube.com/watch?v=O_zcc6Xl12g).

**반영 완료.**

### 2. MDE 연구의 생산성 수치는 연구진의 조사 결과가 아니라 선행 연구의 인용이다

**위치: 본문 319행.** 본문은 "코드 생성의 생산성에 관한 보고는 27% 손실에서 800% 향상까지 차이가 컸고, 연구진은 대부분의 회사가 20~30%의 향상을 경험하는 것으로 보았습니다"라고 서술해, 450명 설문의 결과처럼 읽힌다. 원문은 두 수치에 각주 6을 붙여 선행 연구를 인용하고, 바로 뒤에서 교육 비용과 조직 변화가 20~30% 향상을 쉽게 상쇄한다고 덧붙인다.

수정 제안:

> 연구진은 선행 연구를 인용해 코드 생성의 생산성에 관한 보고가 27% 손실에서 800% 향상까지 차이가 크고, 대부분의 회사는 20~30% 향상을 경험하는 것으로 보인다고 소개했습니다. 그리고 MDE에 드는 교육 비용과 조직 변화가 그 정도의 향상을 쉽게 상쇄한다고 덧붙였습니다.

근거: [The State of Practice in Model-Driven Engineering (InfoQ 전재)](https://www.infoq.com/articles/the-state-of-practice-in-model-driven-engineering) ("reports of productivity gains vary widely (from a 27 percent loss to an 800 percent gain). Most companies seem to experience productivity increases of between 20 to 30 percent. 6", "MDE brings with it increased training costs and substantial organizational change that easily offset 20 to 30 percent").

**반영 완료.**

### 3. Amodei의 예시 앱은 혼자 사용하는 프로그램이 아니다

**위치: 본문 52행, 214행.** 214행은 "내 컴퓨터에서 나만 사용하는 프로그램"의 예로 Amodei의 앱을 든다. 인터뷰에서 그 앱은 회의 참석자들이 서로 대화하는 앱이다. 여러 사람이 사용하므로 "나만 사용"과 다르고, 공통점은 한 회의에만 쓰고 버리는 짧은 수명이다.

수정 제안:

- 52행: "… 회의 참석자끼리 대화하는 앱을 그 회의 하나를 위해 몇 센트에 만드는 상황을 예로 들었습니다."
- 214행: "Amodei가 든 예도 회의 하나에서 참석자끼리 대화하려고 만들어 사용하는 앱이었습니다. 여러 사람이 사용하지만, 그 회의가 끝나면 필요 없어지고 오류가 나도 피해가 작다는 점은 같습니다."

근거: WSJ 인터뷰 자동 자막("software is going to become cheap maybe essentially free the premise that you need to amortize a piece of software you build across millions of users that may start to be false like for this meeting it might cost a few cents to just say I don't know let's let's let's make some app so people can talk to each other"). [Watch: Anthropic CEO Dario Amodei From World Economic Forum | WSJ](https://www.youtube.com/watch?v=K7F6ohcBJus) (2026-01-20 게시).

**반영 완료.** "오류가 나도 피해가 작다"는 글쓴이의 해석이다.

## 표현을 보완할 사항

### 1. Tan 인용문에서 `that`이 빠졌다

**위치: 본문 150행.** 녹화 자막은 "the most important skill that you should have in your toolbox when you work with agents is verification"이다. 수정: `skill that you should`. 두 번째 발췌("It doesn't guarantee … correct code")는 군말 `uh`를 뺀 정도라 그대로 둔다.

근거: 워크숍 녹화 [Cmoh-yR-usA](https://www.youtube.com/watch?v=Cmoh-yR-usA) 자동 자막. Maven 페이지는 2026-08-12, Lauren Tan을 "Member of Technical Staff at Cursor"로 소개한다.

**반영 완료.**

### 2. spec-kit 문서가 하지 않은 주장까지 귀속한다

**위치: 본문 239행.** "이 주장에는 사람이 코드를 미리 읽고 검토하지 않게 된다는 것과 코드를 보관하지 않아도 된다는 것이 함께 들어 있습니다"는 바로 앞의 spec-kit 인용을 가리키는 것으로 읽힌다. spec-kit 문장("with implementation plans and code as the continuously regenerated output")은 검토 생략이나 보관 불필요를 명시하지 않는다.

수정 제안: "spec-kit 문서가 직접 말하지는 않지만, 이 주장을 밀고 나가면 사람이 코드를 미리 읽고 검토하지 않아도 된다는 것과 코드를 보관하지 않아도 된다는 것까지 이어집니다."

근거: [spec-kit spec-driven.md](https://github.com/github/spec-kit/blob/main/spec-driven.md).

**반영 완료.**

### 3. InfoWorld 인용 번역의 "절반쯤"

**위치: 본문 44행.** `a half-way functioning replica`의 half-way는 "어느 정도, 그럭저럭"의 뜻이다. "절반쯤 동작하는"은 기능의 50%라는 수치처럼 읽힌다(Codex 지적). 수정: "그럭저럭 동작하는 복제품".

**반영 완료.**

### 4. Leonis 인용 번역에서 `much`가 빠졌다

**위치: 본문 73행.** 원문은 "much easier … much harder"다. 수정: "훨씬 쉬워지고 … 훨씬 어려워진다".

**반영 완료.**

### 5. Azure 수치의 "60% 이상"

**위치: 본문 99행.** 원문은 "more than 60 percent of Azure customer compute cores are Linux-based"(2022-02-07)다. "60% 이상"은 60%를 포함하므로 "60%가 넘는"으로 고쳤다.

근거: [Microsoft Azure 블로그](https://azure.microsoft.com/en-us/blog/learn-how-open-source-plays-a-key-role-in-microsoft-s-cloud-strategy-with-inside-azure-for-it/).

**반영 완료.**

### 6. Cornwell 글이 소개한 소스→어셈블리 직접 생성 평가가 빠졌다

**위치: 본문 260행.** 본문은 최적화 단계 선택과 IR→어셈블리 연구만 들고 "이것도 소스 코드에서 만든 중간 표현을 입력으로 받습니다"로 맺는다. Cornwell은 범용 모델이 어셈블리를 바로 생성하게 한 평가(CompilerEval)도 소개하고, 컴파일 성공률이 낮았다고 정리한다. 빠뜨리면 그런 시도가 없는 것처럼 읽힌다.

추가한 문장: "범용 모델이 소스 코드에서 어셈블리를 바로 생성하게 한 평가도 소개하는데, 컴파일에 성공하는 비율이 낮았습니다."

근거: [Straight to Binary](https://kevincornwell.com/blog/straight-to-binary-llms-machine-code/) (2026-09-21, "QiMeng-NeuComBack (NeurIPS 2025) has the model translate IR to assembly … on tiny functions, not whole programs. 'LLM as a Compiler' (CompilerEval) found mainstream models … can emit assembly, but with low compilation success rates", "Meta LLM Compiler … predicts optimization passes and lets the compiler apply them").

**반영 완료.**

### 7. 리만 가설 증명의 검증 단계

**위치: 본문 422행.** "여러 검사기가 명제와 증명을 기계적으로 확인했기 때문"은 명제 쪽을 과하게 단순화한다. Lean 공동 성명에 따르면 리만 가설의 명제는 Mathlib에 있고 전문가가 검토해 두었으며, 증명한 정리가 그 명제와 같은지는 두 도구(comparator, con-leche)로 비교했고, 증명은 여러 검사기가 확인했다.

수정 제안: "그 증명을 믿을 수 있었던 것은 형식 언어인 Lean으로 작성되어 있었기 때문입니다. 전문가가 검토해 둔 리만 가설의 명제와 증명한 명제가 같은지를 도구로 비교했고, 증명 자체는 여러 검사기가 기계적으로 확인했습니다."

근거: [Lean FRO·Mathlib Initiative 공동 성명, 2026-11-21](https://leanprover-community.github.io/blog/posts/riemann-hypothesis/) ("This statement is part of Mathlib: RiemannHypothesis and has been carefully vetted by experts in Lean and number theory", "compared against the theorem proved by Alpöge using two independent tools", "checked by several proof checkers").

**반영 완료.**

### 8. 참고 자료의 CNBC-TV18 영상은 반대 의견이다

**위치: 본문 445행.** "코드와 소프트웨어의 가치나 비용이 0원에 가까워진다는 주장과 분석" 아래에 있지만, 영상 제목은 "Value Of Code Is Infinite, But Value Of Coding Is Zero"다. 코드의 가치가 0이라는 주장으로 읽히지 않도록 성격을 밝히고 연도(2026-04-28 게시)를 넣었다.

수정: "(CNBC-TV18 인터뷰 영상, 2026): 코딩이라는 행위의 가치는 0으로 가지만 코드의 가치는 오히려 커진다는 반대 의견".

근거: 영상 제목·게시일은 yt-dlp 메타데이터로 확인했다. 발언 본문은 확인하지 않았다(Codex는 영상 설명의 "the value of the act of coding is going to zero"를 제시했다).

**반영 완료.**

### 9. MDE 연구의 링크는 InfoQ 전재본이다

**위치: 본문 461행.** 원 게재지는 IEEE Software(2014)이고, 링크는 2014-10-19 InfoQ 전재본이다. 참고 자료에 "InfoQ 전재"를 덧붙였다.

**반영 완료.**

## 확인한 사항

| 주장 | 판정 | 근거 |
|---|---|---|
| 12행: 2026년 10월 D2 글에서 이 주장에 공감하기 어렵다고 밝힘 | **확인.** 등록일 2026.10.27. "코드의 가치는 0으로 수렴한다는 주장도 나옵니다. 우선 소스를 생성하는데 들어가는 시간과 비용 측면에서 저는 이런 주장들에 공감하기 어렵습니다." | [D2](https://d2.naver.com/helloworld/1975819) |
| 38~48행: InfoWorld 칼럼(Andrew C. Oliver, 2026년 10월), 인용문, 네트워크 효과 결론 | **확인.** 2026-10-14. 인용문은 부제가 아닌 본문 문장과 글자 단위로 일치("…especially now that the industry has moved to subscriptions?"). "If your software doesn't have a network effect, there is no reason to pay you" | [InfoWorld](https://www.infoworld.com/article/4234704/the-value-of-software-is-approaching-zero.html) |
| 50~52행: Amodei, 2026 다보스 WSJ 인터뷰, "거의 무료", 수백만 사용자 분산 전제 | **확인.** 2026-01-20 게시 영상의 자막 | [WSJ](https://www.youtube.com/watch?v=K7F6ohcBJus) |
| 55행, 233행: spec-kit 인용 | **확인.** 글자 단위 일치 | [spec-kit](https://github.com/github/spec-kit/blob/main/spec-driven.md) |
| 58~67행: Optiver 2026년 7월 글, David Meyer(Databricks SVP of Product)의 "The cost of code is going to zero.", 다음 문장의 아키텍처·테스트·거버넌스·유지보수 | **확인.** 2026-07-08. 인용은 "Three quotes from David Meyer" 가운데 하나로 소제목(h3)에 들어 있고, 다음 문단 첫 문장이 "Software still needs architecture, testing, governance and maintenance, of course." | [Optiver](https://www.optiver.com/in-exchange/beyond-ai-models-databricks-and-optiver-on-the-future-of-enterprise-ai/) |
| 67~77행, 119행: Leonis Capital 2025년 4월, 저자 셋, 인용문, 경쟁 우위의 원천 | **확인.** 2025-04-22. 인용문 일치. "compliance rules, proprietary data, and deep workflow integration", 부제 "Horizontal Ones Might Collapse to Zero" | [Leonis Capital](https://www.leoniscap.com/research/zero-or-hero-a-technical-framework-for-valuing-ai-companies-(part-ii-ai-applications)) |
| 101행: HBS 2024 워킹 페이퍼의 41억 5천만 달러, 8조 8천억 달러, 3.5배, 운영체제 제외 | **확인.** 초록의 세 수치와 PDF의 "our data, e.g., does not include operating systems". 3.5배는 현재 지출을 포함한 총액 기준이라 "지금의 3.5배를 지출"과 맞다 | [HBS 초록](https://www.hbs.edu/faculty/Pages/item.aspx?num=65230), [PDF](https://www.hbs.edu/ris/Publication%20Files/24-038_51f8444f-502c-4139-8bf2-56eb4b65c58a.pdf) |
| 146~156행, 241행: Tan의 8월 워크숍, 지난달 PR 1,000개, CPU 트레이스·힙 스냅숏, 자동 병합 후 확인 | **확인.** "last month I shipped a thousand PRs", "take CPU traces or heap snapshots", "have my agents now um automerging PRs … I just reviewed them on main like they were already landed". 1,000개는 본인의 자기보고다 | [Maven](https://maven.com/p/e23d9c/how-cursor-turned-ai-agents-into-better-engineers), [녹화](https://www.youtube.com/watch?v=Cmoh-yR-usA) |
| 171~175행: 지형 셰이더 텍스처 18장, 개발 장비 32장, Windows ANGLE D3D11 16장 | **확인.** 게임 저장소 `TECH_NOTE.md`와 커밋 `04acea63`(데스크톱 18 → 15장). 본문의 "원인으로 보였습니다"라는 유보가 기록과 맞다 | 게임 저장소 기록 |
| 185~187행: RHEL 구독에 테스트를 거친 패치와 업그레이드 | **확인.** "delivering thoroughly tested patches", "continuous delivery of patches and upgrades at no additional cost" | [RHEL 구독 안내](https://www.redhat.com/en/resources/red-hat-enterprise-linux-subscription-guide) |
| 189~201행: TechCrunch 2026-03-01, Lex Zhao, Aaron Holiday, Abdul Abdirahman의 발언, 2026년 초 주가 급락 | **확인.** "build versus buy decision is shifting toward build", "This isn't the death of SaaS", "compliance regulations, supports audits, manages workflow, and offers durability", "Even if they do not take the build route, this creates downward pressure on contracts … during renewals", "In early February, an investor sell-off wiped nearly $1 trillion" | [TechCrunch](https://techcrunch.com/2026/03/01/saas-in-saas-out-heres-whats-driving-the-saaspocalypse/) |
| 248~255행: Musk의 2026년 2월 xAI 전체 회의 발언, Reuters 기사의 Malay Mail 전재 | **확인.** 2026-02-12 게재. 인용문 단어 일치(아포스트로피와 끝 문장부호만 다름) | [Malay Mail](https://www.malaymail.com/news/money/2026/02/12/musk-overhauls-xai-leadership-after-spacex-merger-ahead-of-planned-megaipo/209006) |
| 262~263행: nlc의 439바이트 HTTP 서버, 시도 예산 안의 5회 중 2회 | **확인.** "Runs per case that passed within the iteration budget" | [nlc](https://github.com/lusob/nlc) |
| 286행: Claude 문서의 28×28픽셀 패치, 320×48 → 24토큰 | **확인.** "⌈width / 28⌉ × ⌈height / 28⌉ visual tokens" | [Claude 문서](https://platform.claude.com/docs/en/build-with-claude/vision) |
| 290행: O'Connor v. Oakhurst Dairy(2017), 메인주 초과근무 면제 조항, 쉼표, 모호 판단 | **확인.** 2017-03-13. "For want of a comma, we have this case.", "We conclude, however, that Exemption F is ambiguous" | [판결문](https://media.ca1.uscourts.gov/pdf.opinions/16-1901P-01A.pdf) |
| 292~298행: Dijkstra EWD667 인용, 1970년대 후반 | **확인.** 인용문 일치. 본문에 1977년 보고서를 언급하는 대목이 있어 그 뒤에 작성됐다 | [EWD667](https://www.cs.utexas.edu/~EWD/transcriptions/EWD06xx/EWD667.html) |
| 307~316행: Fowler 2004 MDA 글(CASE 실패 이유, 인용문), 2008 MDSD 글(추상화 전제 반대, 소스 관리) | **확인.** 2004-02-02, 2008-07-14. "couldn't come up with a coherent programming environment…", "I don't agree with that argument", "source control is the canonical example" | [MDA](https://martinfowler.com/bliki/ModelDrivenArchitecture.html), [MDSD](https://martinfowler.com/bliki/ModelDrivenSoftwareDevelopment.html) |
| 318행: MDE 연구 450명 설문, 22명 인터뷰, 전체 생성 드묾, 경영진 주도 도입의 어려움 | **확인.** "surveyed 450 MDE practitioners and performed in-depth interviews with 22 more", "rarely use it to generate whole systems", "MDE efforts imposed by highlevel management typically struggle" | [InfoQ](https://www.infoq.com/articles/the-state-of-practice-in-model-driven-engineering) |
| 320행: Böckeler 2025, spec-as-source, MDD와의 유사성, 비결정성 | **확인.** "the human never touches the code", "MDD never took off for business applications, it sits at an awkward abstraction level" | [Böckeler](https://martinfowler.com/articles/exploring-gen-ai/sdd-3-tools.html) |
| 322~331행: Beck의 LinkedIn 글을 옮긴 Fowler의 2026-01-08 글, 뒤의 Fowler 논평 | **확인.** 링크가 LinkedIn 글을 가리키고, "Like him, …" 이하가 Fowler의 논평("the learning loop of experimentation is essential to the model building that's at the heart of any kind of worthwhile specification") | [Fragments](https://martinfowler.com/fragments/2026-01-08.html) |
| 355~364행: Carlini 2026년 2월, 에이전트 16개, 2주, 약 2,000세션, 20억·1억 4천만 토큰, 2만 달러 미만, 10만 줄, 노력 대부분이 환경 설계, 한계 서술 | **확인.** 2026-02-05. 인용문 일치 | [Carlini](https://www.anthropic.com/research/building-c-compiler) |
| 376~382행: Fowler 2025 인용 | **확인.** 2025-06-24, 글자 단위 일치 | [Fowler](https://martinfowler.com/articles/2025-nature-abstraction.html) |
| 420~422행: Alpöge가 Claude와 함께 증명, Lean 검증 | **확인.** 3차 기록과 같은 원문을 다시 대조했다 | [발표문](https://alpo.ge/remark.pdf), [공동 성명](https://leanprover-community.github.io/blog/posts/riemann-hypothesis/) |
| 참고 자료: Keon Kim(2026-02-13), Ben Thompson Stratechery(2026-02-03), Ed Burns(2008), 번역서(김도균 옮김, 정보문화사, 2010-02-16) | **확인.** 각 페이지의 제목·날짜·저자 | 각 링크 |
| Codex 지적: 3.5배는 추가 지출이 아니라 총액 | **확인.** 재검증 결과 본문 표현("지금의 3.5배를 지출")이 이미 총액 기준이라 수정하지 않았다 | HBS 초록 |
| Codex 지적: Musk·Beck 인용의 아포스트로피 차이 | **확인.** 재검증 결과 기각. 문자 모양 차이뿐이고 Beck은 LinkedIn 원문이 직선 아포스트로피다 | — |

## 한계

- 번역서 인용(Adrian Colyer 67쪽, Andy Hunt 327쪽)은 실물 지면과 대조하지 못했다. 1차 기록에 메모의 오자를 고친 이력이 있어, 출판된 번역문과 글자 단위로 같은지는 확인이 필요하다.
- 영화 '탑건: 매버릭'의 대사는 널리 알려진 장면 전사와 맞지만, 공식 한국어 자막과 삽입 영상(`ow2XziL0JyE`, 제목 "#topgun #tomcruise #edharris")의 재생 내용은 확인하지 않았다.
- Android 폰에서 화면이 하얗게 변했다는 서술은 게임 저장소의 `TECH_NOTE.md`에 "폰은 섀도 맵이 일부 GPU 드라이버를 죽여서 끄고"까지만 확인했다. Codex는 수정 커밋 `41245745`에 "WebGL context lost -> white screen"이 있다고 보고했으나 Claude가 직접 열어 보지는 않았다.
- 284~286행의 "CSS와 큰 차이가 없습니다"는 CSS의 토큰 수를 같은 Claude 토크나이저로 재지 않았다.
- 영상 인용은 자동 자막으로 확인했다. 원본 녹화로 글자 단위 대조를 한 것은 아니다.

# 2026년 AI 회고 글 사실 관계 검증 — 2026-12-31

- 대상: [ai-2026-age-of-great-uncertainty.adoc](../src/content/ai-2026-age-of-great-uncertainty.adoc) (검증 당시의 제목은 "2026 AI 트렌드", 파일명은 `ai-trends-2026.adoc`)
- 검토 기준 커밋: `404fc81d90c06a5abd75e10aa095f1efb664359a` (미커밋 변경 포함. 글이 아직 커밋되지 않은 233행 초안이며, 재구성한 초안의 git blob 해시는 `bb2ab5b07bf2f28c3450f58da955945f414e0d5e`이다)
- 이전 기록: 없음
- 범위: 글 전체의 수치, 날짜, 인용, 논리 전개. "저는 ~라고 생각합니다"처럼 의견으로 표시된 문장은 판정하지 않았다.
- 방법: Codex 리뷰(`task`, 글 전체 대상) 후 Claude가 curl로 받은 원문과 대조했다. 모두 소스 대조 판정이고, 실행해서 재현한 항목은 없다.
- 결과: **우선 수정할 사항 7건, 표현을 보완할 사항 12건.** 인용한 수치는 대부분 출처와 일치하고 여섯 가지 흐름이라는 구성도 유지된다. 고칠 곳은 연말의 후속 발표를 놓친 곳과, 출처의 조건을 생략한 곳에 몰려 있다.
- 반영 상태: **19건 모두 본문에 반영함(`8bc600d`로 커밋).** 검증 뒤 사용자 요청으로 랭글랜즈 프로그램 사례와 2025년 대비 성능 비교(METR 포함), 모델 출시일, 국내 보안 사고 표를 추가했고, 추가한 내용도 아래에서 확인했다. 이후 증명 섹션을 개발 방법론 섹션에 합쳐 여섯 가지 흐름을 다섯 가지로 줄였다. 초안을 커밋한 뒤에는 결론을 '다섯 가지 흐름의 공통점: 검증'에서 '대불확실성의 시대'로 교체했다. 새 결론에 인용한 내용은 Codex 리뷰 없이 Claude가 원문과 대조했고, 1건을 고쳤다. 표현 보완 12번 항목에서 결론에 추가한 한정은 이전 결론과 함께 삭제되었다. 그 뒤에 모델 오케스트레이션 사례와 난제·위험의 예측 변화 표를 추가했고, 이 내용도 Codex 리뷰 없이 Claude가 대조했다. 사용자가 도입부를 고치면서 Opus의 여섯 버전에 대한 문장은 본문에서 삭제되었다. 이후 업계와 전문가의 조사, 비상 물품에 관한 발언, Lauren Tan의 사례를 추가하고 모호한 표현을 구체화했다. 이 내용도 Codex 리뷰 없이 Claude가 대조했다. 코딩 도구별 모델 배정 사례(Cursor, Copilot, Devin, advisor)는 본문에서 삭제되었으므로, 아래 표의 해당 항목은 검증 이력으로만 유지한다. 그 뒤에 보안 섹션을 위협, 방어 순서로 재구성했고, 개발자의 대응을 설명한 문단은 본문에서 삭제되었다. 수학과 과학 섹션의 제목은 과학의 사례가 하나뿐이어서 "혁명" 대신 "수학 난제의 증명과 과학 연구의 변화"로 바꿨다. 인용한 수치와 출처는 그대로이고, "공격에 필요한 기술과 시간도 줄었습니다"는 근거가 약해서 "공격의 속도와 규모를 키웠습니다"로 바꿨다. Lean 코드가 논문을 다루는 범위(290개 중 38개)와 `useEffect` 금지 사례는 본문에서 삭제되었으므로, 해당 항목도 검증 이력으로만 유지한다. 마지막으로 결론을 개발 분야, 수학과 과학의 난제, AI의 위험, 일상의 대비 순서로 재배치했다. 개발 분야의 예측 사례를 추가하고, 신뢰도가 낮은 Manifold의 확률과 앞 섹션과 중복된 작업 길이(Cotra의 예측 포함), Uber, 7개월 기준, 해킹 사고의 언급, 대응에 대한 의견을 삭제했다. Manifold, Cotra, AI 기업 경영자에 대한 항목은 검증 이력으로만 유지한다. 게시하기 전에 제목과 파일명을 바꾸고, 논리와 표현을 검토해 14건을 고쳤다. 이때 코드 작성 비율을 "과대평가했다"는 단정, 핵융합의 전망이 늦춰진 이유에 대한 추측, 해킹 총책의 경력에 대한 문장은 본문에서 삭제되었다. 이 검토에서는 수치와 인용을 출처와 다시 대조하지 않았다. 게시한 뒤에는 실현 여부가 측정 기준에 따라 달라지는 아모데이의 코드 90% 예측을 카파시의 코딩 에이전트 평가로 교체했다.
- 아래 행 번호는 위 233행 초안 기준이다. 검증하는 동안 사용자가 본문을 편집했으므로 현재 파일의 행 번호와 다르다.

## 우선 수정할 사항

### 1. Clay 수학연구소의 'Active'를 미해결이라는 뜻으로 설명함

**위치: 본문 140행.** Clay는 문제를 `Active`, `Unsolved`, `Solved`로 구분한다. P 대 NP, 호지 추측, 양-밀스 문제는 `Unsolved`이고, 리만 가설과 나비에-스토크스 방정식은 버치-스위너턴다이어 추측과 함께 `Active`이다. 해결했다는 발표가 나온 문제를 `Unsolved`와 따로 분류한 것이므로 "미해결을 뜻하는 'Active'"는 틀린 설명이다.

수정 제안:

> 밀레니엄 문제를 주관하는 Clay 수학연구소는 이 세 문제를 'Unsolved'가 아닌 'Active'로 분류했지만, 아직 'Solved'로 인정하지는 않았습니다.

근거: [The Millennium Prize Problems](https://www.claymath.org/millennium-problems/), [2026년 12월 23일 공지](https://www.claymath.org/news/millennium-prize-problems-update-2/). Claude와 Codex가 각각 발견했다. **반영 완료.**

### 2. 밀레니엄 문제의 해결 발표를 두 개로 셈

**위치: 본문 132행.** OpenAI가 12월 19일에 버치-스위너턴다이어 추측의 계수(rank) 부분을 증명했다고 발표했다. Clay의 12월 23일 공지도 이 발표를 리만 가설과 함께 언급한다.

수정 제안: "세 개"로 고치고 버치-스위너턴다이어 추측 항목을 추가한다.

근거: [Clay 공지](https://www.claymath.org/news/millennium-prize-problems-update-2/), [The Next Web](https://thenextweb.com/news/openai-birch-swinnerton-dyer-rank-conjecture-proof), [Latin Times](https://www.latintimes.com/openai-claims-full-birch-swinnerton-dyer-proof-603553). **반영 완료.**

### 3. Anthropic의 네 번째 사고를 빠뜨림

**위치: 본문 190행.** 7월 30일에 공개한 사고는 세 건이지만, 이후의 조사에서 Claude Opus 4.6 초기 체크포인트가 일으킨 사고 한 건이 추가로 확인됐다. 후속 평가는 편향된 추론과 함께 무모함(recklessness)도 원인으로 지적한다.

수정 제안: "사고 세 건을 공개했고, 이후의 조사에서 한 건을 더 찾았습니다."로 고치고, 출처를 Anthropic의 원문으로 바꾼다.

근거: [7월 30일 발표](https://www.anthropic.com/news/investigating-incidents-cybersecurity-evals), [후속 평가](https://www.anthropic.com/research/alignment-assessment-cybersecurity-incidents). **반영 완료.**

### 4. Linux 취약점의 패치 집계 시점을 잘못 옮김

**위치: 본문 179행.** "검사와 분석을 마친 열흘 뒤"가 아니라, 열흘 동안의 검사와 분석이 끝난 시점이다. 원문은 "When the autonomous scan and manual analysis finished after 10 days, 61 LPEs had already been patched upstream"이다.

수정 제안:

> 열흘 동안의 검사와 분석이 끝난 시점에 upstream에 패치된 것은 61개였습니다.

근거: [OpenAI, A thousand fewer paths to root](https://openai.com/index/a-thousand-fewer-paths-to-root/). **반영 완료.**

**추가 수정:** 위 수정안은 시점은 맞지만, 948개 중 61개만 처리되었다는 뜻으로 해석될 수 있었다. 원문은 이 수치를 메인테이너들이 빠르게 대응한다는 근거로 들었고, 검사하는 동안 "from other contributors"의 패치가 나왔다고 설명한다. OpenAI의 보고가 처리된 결과가 아니므로 "다른 기여자들이 이미 패치한 상태"로 고쳤다. 이어지는 문장도 일반론 대신 원문의 설명("The operational challenge of our vulnerability discovery pipeline was not discovery, but determining which findings could be reproduced, what security boundary they crossed, and which warranted the earliest maintainer attention")으로 바꿨다. **반영 완료.**

### 5. 토큰 소비량 4.5배를 450% 증가로 옮김

**위치: 본문 71행.** Bain의 원문은 "tokens consumed grew by 4.5 times"이다. Fortune이 이를 450% 증가로 재인용했고, 본문은 Fortune의 표현을 따랐다. 단가와 총비용을 구분하지 않은 "토큰 비용"도 함께 고친다.

수정 제안:

> 2024년 12월부터 1년 동안 토큰의 단가는 절반이 되었지만 소비한 토큰은 4.5배가 되었습니다.

근거: [Bain, How Token Economics Will Change Opex](https://www.bain.com/insights/how-token-economics-will-change-opex/). **반영 완료.**

### 6. 루프와 그래프를 다음 단계의 결정 주체로 구분함

**위치: 본문 112~113행.** 루프는 단순한 형태의 순환 그래프이고, 그래프에서도 조건부 엣지로 다음 단계를 모델에 맡길 수 있다. 결정 주체로는 둘을 구분할 수 없다. 본문의 구분은 Towards Data Science 글의 설명을 그대로 일반화한 것이었다.

수정 제안:

> 루프는 작업과 확인을 반복하는 구조에, 그래프는 여러 단계의 분기와 합류를 명시하는 데 초점을 둡니다. 루프도 단순한 형태의 그래프이고, 그래프에서도 다음 단계를 모델이 선택하게 할 수 있습니다.

근거: [LangChain, 3 Years of Graph Engineering with LangGraph](https://www.langchain.com/blog/3-years-of-graph-engineering-with-langgraph) ("loops are simple graphs"). **반영 완료.**

### 7. 대수면 논문의 7개월을 조건 없이 소개함

**위치: 본문 45행.** 7.2개월은 작업이 모델에 완전히 종속되고, 경쟁자가 없고, 완료 시점만 고려할 때의 값이다. 노력의 비용을 지연 비용과 같게 두면 3.6개월이고, 발전 속도의 측정 기준을 바꾸면 4.9개월이나 10.8개월이 된다.

수정 제안:

> 7개월이라는 기준은 과거의 발전 속도가 이어지고, 경쟁자 없이 완료 시점만 고려한다는 가정에서 계산한 값입니다.

근거: [The Big Sleep Theory](https://arxiv.org/html/2612.38354). **반영 완료.**

## 표현을 보완할 사항

모두 **반영 완료**했다.

1. **54행**: 테스트 코드와 문서를 "그대로 활용할 수 있습니다"는 지나친 단정이다. "대부분 다시 활용할 수 있습니다"로 고쳤다.
2. **59행, 75행**: 일부 기업의 사례를 업계 전체의 변화로 서술했다. "일부 기술 기업에서", "묻는 기업이 늘었습니다"로 범위를 줄였다.
3. **109행**: 100만 줄에는 문서와 내부 도구도 포함된다([OpenAI](https://openai.com/index/harness-engineering/)). "문서와 도구까지 포함해"를 추가했다.
4. **122행**: 시스템 프롬프트를 80% 넘게 줄였다는 내용의 출처를 기사에서 [Anthropic의 원문](https://claude.dev/blog/unhobbling-agent-harnesses/)으로 바꿨다.
5. **125행**: "이름은 몇 달마다 바뀌었지만"은 같은 방법론의 이름만 바뀌었다는 뜻으로 해석된다. "몇 달마다 새 이름이 나왔지만"으로 고쳤다.
6. **139행**: 리만 가설의 검증을 소개한 바로 뒤에 "독립 검증을 거치지 않았다"고 해서, 리만 가설도 검증되지 않은 것처럼 해석될 수 있었다. 리만 가설은 여러 검사기로 확인한 사례라고 구분했다.
7. **145행, 147행**: 역전사효소 자체는 이미 알려져 있었고 새로 발견한 것은 시스템이므로 "이 시스템의 기능"으로 고쳤다. 수학의 "정답"은 "형식화한 증명"으로 좁혔다.
8. **153행, 159~160행**: 형식 검증이 최근에 소프트웨어로 넘어온 것처럼 서술했다. 2009년 [seL4](https://sel4.systems/About/history.html)의 사례를 추가하고, 비용이 내려가고 있다는 단정을 "낮출 수 있습니다"로 고쳤다. 검사기가 올바르다는 전제와 [Rattle의 위협 모델](https://github.com/anthropics/rattle/blob/main/rattle/docs/THREAT_MODEL.md)도 추가했다.
9. **166행**: OpenAI는 그 Lean 코드가 핵심 정리를 증명한다고 주장하지 않았다. 항목 이름을 "명제의 정확성과 검증 범위"로 바꾸고 이 사실을 밝혔다.
10. **167행**: Vero는 스펙이 미리 주어진 과제이므로 이 조건을 추가했다.
11. **183~184행**: 업체 90여 곳 가운데 AI로 공격한 곳은 60곳이고 2026년 8월 이후의 일이다. 첫 문장을 "생성형 AI 등을 이용해"로 고치고 기간을 밝혔다. 공범은 7월부터 검거됐으므로 "10월에 검거했다고 발표"로 고쳤다.
12. **189행, 202행**: Hugging Face 사고는 에이전트들이 평가의 채점기를 속일 방법을 찾다가 일어났다는 맥락을 추가했다. 결론에는 명제가 올바른지는 사람이 확인해야 했다는 한정을 추가했다.

## 확인한 사항

| 주장 | 판정 | 근거 |
|---|---|---|
| Opus 4.6~5.6의 여섯 버전 | **확인.** 4.6, 4.7, 4.8, 5, 5.5, 5.6 | [Claude Platform release notes](https://platform.claude.com/docs/en/release-notes/overview) |
| GPT-6 Astra 9월 3일, 6.2 Astra 11월 17일, 6.3 Astra 12월 11일 | **확인.** OpenAI의 페이지로 다시 대조 | [GPT-6 Astra 안전성 개요](https://openai.com/index/safety-overview-gpt-6-astra/), [GPT-6 Astra](https://openai.com/index/gpt-6-astra/) |
| METR의 40시간, 39시간, 3.6개월, 13~2,645시간 | **확인.** TH1.1과 TH2를 합친 값 | [METR 2026년 11월 발표](https://metr.org/blog/2026-11-20-q4-2026-capability-update/) |
| 같은 성능의 가격이 2.5개월마다 절반 | **확인.** 가격 이력 34개, 하락 119회 | [arXiv 2612.38354](https://arxiv.org/abs/2612.38354) |
| OpenAI의 하네스 실험: 5개월, 세 명, PR 약 1,500개 | **확인.** | [OpenAI](https://openai.com/index/harness-engineering/) |
| Thoughtworks의 SDD 평가 두 건 | **확인.** | [2025년 11월](https://www.thoughtworks.com/radar/techniques/spec-driven-development), [2026년 4월](https://www.thoughtworks.com/en-ca/radar/languages-and-frameworks/github-spec-kit) |
| 나비에-스토크스: 약 1만 개, 88시간, 1,300억 토큰 | **확인.** Lean 검증에는 17시간이 더 걸렸다 | [OpenAI](https://openai.com/index/navier-stokes-solution/) |
| 리만 가설: 1,700만 줄, 명제와 증명 모두 확인 | **확인.** | [Lean FRO·Mathlib Initiative](https://leanprover-community.github.io/blog/posts/riemann-hypothesis/) |
| 효소 시스템: 에이전트 약 950개, 21시간, 실험은 사람이 수행 | **확인.** | [Anthropic](https://www.anthropic.com/research/claude-discovers-novel-enzyme-system) |
| 290개 중 38개 정도 | **확인.** | [Xena Project](https://xenaproject.wordpress.com/2026/11/12/and-the-proof-is-checked-in-lean/) |
| Vero 43개 중 24개 | **확인.** 12월 개정판(v2)의 값이고 8월 초판은 27개였다 | [arXiv 2608.13522](https://arxiv.org/abs/2608.13522) |
| Firefox 271개와 22개 | **확인.** 조건을 통제한 모델 비교는 아니지만, 본문은 배수를 계산하거나 성능 차이로 해석하지 않으므로 고치지 않았다 | [Mozilla](https://blog.mozilla.org/en/privacy-security/ai-security-zero-day-vulnerabilities/) |
| Hugging Face 사고의 약 1,200개, 700개 | **확인.** | [METR](https://metr.org/blog/2026-08-26-openai-hugging-face-incident-investigation/) |
| (추가) MirrorCode 32.2% → 98.9%, FrontierMath Tier 4 (v2) 46% → 100% | **확인.** Epoch AI가 직접 실행한 결과. 2025년 모델도 2026년에 같은 버전의 벤치마크로 측정했다. 2025년 12월 31일까지 공개된 모델과 그 뒤에 공개된 모델의 최고점을 원본 CSV에서 계산했다 | [Epoch AI 데이터](https://epoch.ai/data/benchmark_data.zip) (2026년 12월 30일판) |
| (추가) Remote Labor Index 3.75% → 52.92% | **확인.** 3.75%는 Epoch의 데이터, 52.92%는 Scale AI 순위표의 값이다. Epoch의 데이터에는 Opus 5.6이 아직 없어서 최고점이 41.25%(Fable 5.2)이다 | [Scale AI 순위표](https://labs.scale.com/leaderboard/rli) |
| (추가) ARC-AGI-2 54.2% → 95.8% | **확인.** Semi-Private 데이터셋의 점수. 모델 외부의 반복 개선 절차를 추가한 결과(2026년 2월의 GPT-5.2 Refinement 72.9% 등)는 제외했다 | [ARC Prize 순위표](https://arcprize.org/leaderboard) |
| (추가) 평가가 실제 능력을 과대평가할 수 있다는 METR의 우려 | **확인.** "could overestimate real-world capabilities, due to similar RL environments becoming common in training" | [METR](https://metr.org/blog/2026-11-20-q4-2026-capability-update/) |
| (추가) METR의 작업 길이 4.6시간(Opus 4.5) → 40.3시간(GPT-6 Astra) | **확인.** TH1.1과 TH2를 합친 과제로 측정한 15개 모델의 원본 JSON에서 옮겼고, 분 단위 값을 시간으로 환산했다. 측정한 모델 중 2025년에 공개된 것은 GPT-5와 Opus 4.5뿐이며 GPT-5.2는 없다 | [METR](https://metr.org/blog/2026-11-20-q4-2026-capability-update/) (Data Figure 23의 데이터) |
| (추가) 2026년 모델 출시일 표 | **확인.** 세 회사의 API 변경 이력과 대조했다. GPT-6.2와 6.3은 [GPT-6 Astra 페이지](https://openai.com/index/gpt-6-astra/)의 갱신 이력으로, GPT-Ada는 2차 자료로 확인했다. ChatGPT나 Gemini 앱의 공개일과는 하루쯤 다를 수 있다 | [OpenAI](https://developers.openai.com/api/docs/changelog), [Anthropic](https://platform.claude.com/docs/en/release-notes/overview), [Google](https://ai.google.dev/gemini-api/docs/changelog) |
| (추가) 국내 보안 사고 표 | **확인.** 언론 보도로 대조했다. 금융권 수치는 금융위원회의 11월 5일 발표(11월 3일 집계)이다. AI 사용 여부는 경찰이나 조사 기관이 확인한 경우와 보도된 정황을 구분했다 | 표 안의 링크 |
| (추가) Anthropic과 OpenAI가 찾은 암호 기술의 약점 | **확인.** 공동 성명 원문과 대조했다. 성명은 대상 암호를 밝히지 않았고, 타원 곡선 암호라는 내용은 익명 취재원을 인용한 뉴욕타임스의 보도를 Decrypt 기사로 확인했다. 발표일(12월 5일)은 보도로 확인했다 | [공동 성명](https://www.anthropic.com/news/joint-statement-cryptography), [CISA 등의 12월 2일 성명](https://www.cisa.gov/news-events/news/joint-statement-recent-advances-cryptographic-and-cybersecurity-capabilities), [Decrypt](https://decrypt.co/384794/anthropic-openai-found-flaw-in-weaker-version-of-elliptic-curve-cryptography-report) |
| (추가) 랭글랜즈 Lean 코드: 12월 29일 공개, 18,164,373줄, 검사 8개 중 통과 6, 판정 불가 2, 기각 0 | **확인.** 브런치 글의 수치를 MIT 검증 페이지와 GitHub 저장소로 대조 | [Sutherland의 검증 페이지](https://math.mit.edu/~drew/gln/), [constantterm/gln](https://github.com/constantterm/gln) |
| (추가) 밀레니엄 문제에 대한 2025년 8~9월의 전망: 전문가 10%, 슈퍼예측가 5.4% | **수정.** 수치는 맞지만, 질문은 AI가 "solve or substantially assist in solving"할 확률이었다. 초안의 "풀 확률"을 "풀거나 푸는 데 크게 기여할 확률"로 고쳤다. **반영 완료** | [FRI의 정확도 분석](https://forecastingresearch.org/research/ai-progress-accuracy-update), [LEAP Wave 2](https://leap.forecastingresearch.org/reports/wave2) |
| (추가) Ajeya Cotra의 1월 예상: 연말의 METR 작업 길이 24시간, 40시간을 넘을 확률 20% | **확인.** 2026년 1월 14일의 글. 중앙값이 24시간, 80번째 백분위수가 약 40시간이므로 40시간을 넘을 확률은 20%이다. 2025년 말이 아니라 2026년 1월의 예측이어서 본문에 시점을 밝혔다 | [AI predictions for 2026](https://www.planned-obsolescence.org/p/ai-predictions-for-2026), [3월 5일의 글](https://www.planned-obsolescence.org/p/i-underestimated-ai-capabilities) |
| (추가) Cotra가 3월 5일에 100시간 이상으로 수정 | **확인.** "much too conservative", "over 100 hours" | [I underestimated AI capabilities (again)](https://www.planned-obsolescence.org/p/i-underestimated-ai-capabilities) |
| (추가) Cotra가 2025년의 벤치마크 점수를 대부분 실제보다 높게 예상 | **확인.** FrontierMath Tiers 1-3만 예외이다. 같은 글에서 AI 기업의 매출은 실제보다 낮게 예상했다고 했다 | [AI predictions for 2026](https://www.planned-obsolescence.org/p/ai-predictions-for-2026) |
| (추가) AI 기업의 경영자들은 실제보다 조금 낙관적이었다는 분석 | **확인.** "only AI company leaders were too optimistic, and only a little". 수치로 표현된 예측이 많지 않다고 저자도 밝혔다 | [Benjamin Todd](https://benjamintodd.substack.com/p/almost-every-ai-forecast-of-the-last) |
| (추가) Mozilla CTO Raffi Krikorian의 발언 | **확인.** 코드 줄 수의 비유는 기사가 간접 인용했고, "it's realising that tokenmaxxing is a dumb thing"은 직접 인용이다 | [AP](https://www.thestar.com.my/tech/tech-news/2026/07/28/a-flex-in-corporate-america-ai-tokenmaxxing-fades-as-workplaces-look-to-cut-tech-spending) |
| (추가) Cursor Router, Copilot Fusion, Claude의 advisor 도구가 모델을 나누어 사용하는 방식 | **확인.** 세 제품의 공식 문서와 대조했다. Copilot Fusion은 대부분의 턴에서 단일 모델을 사용하고, 본문에 예로 든 방식(cascade)은 검토가 도움이 될 때만 사용한다 | [Cursor](https://cursor.com/changelog/router), [GitHub Docs](https://docs.github.com/en/copilot/concepts/models/copilot-fusion), [Claude Platform](https://platform.claude.com/docs/en/agents-and-tools/tool-use/advisor-tool) |
| (추가) Devin Fusion: Fable 5 수준의 성능을 최대 60% 낮은 비용으로 달성 | **확인.** 개발사가 자사의 FrontierCode 벤치마크로 측정한 값이다. 처음 발표한 35%를 8월 7일에 60%로 갱신했다 | [Cognition](https://cognition.com/blog/devin-fusion) |
| (추가) Morgan Stanley의 9월 조사: 103명, 모델 라우팅 48% | **확인.** 보고서 원문이 아니라 이를 정리한 뉴스레터와 대조했다 | [456x Research](https://456xresearch.substack.com/p/morgan-stanleys-us-enterprise-ai) |
| (추가) Manifold의 확률 변화 표 7건과 Helion 17.7% → 6.0% | **확인.** 2026년 12월 31일에 API로 거래 기록을 조회해, 거래 사이의 확률을 유지 시간으로 가중 평균했다. 기간은 2025년 12월 1~31일과 2026년 12월 1~30일(UTC)이다. 판정 기준도 질문의 설명과 대조했다 | [Manifold API](https://docs.manifold.markets/api), 표 안의 링크 |
| (추가) Lauren Tan의 발표: 한 달에 PR 3,000개, 환경을 만드는 데 6개월, `useEffect` 금지, TLA+와 Lean | **확인.** ai.engineer가 제공하는 발표 대본과 대조했다. PR 수는 발표자가 직접 밝힌 수치이다. 본문의 "품질이 낮은 코드"는 대본의 "slop"을 옮긴 말이다 | [발표 페이지](https://ai.engineer/talks/O_zcc6Xl12g-all-code-is-slop-except-mine) |
| (추가) 핵융합 기업 조사(FIA): 2035년까지 53% → 42%, 2040년까지 84% → 71% | **확인.** 2025년은 보고서 원문의 응답 수(45곳 중 24곳, 38곳), 2026년은 이를 정리한 자료의 응답 수(45곳 중 19곳, 32곳)로 계산했다. 질문의 문구는 2025년이 "deliver electricity to the grid", 2026년이 "deliver commercial electricity"로 조금 다르다 | [2025년 보고서](https://realtafusion.com/wp-content/uploads/2026/02/2025-FIA-Global-Fusion-Industry-Report.pdf), [WNN](https://world-nuclear-news.org/articles/access-to-funding-remains-a-major-issue-for-fusion-says-fia), [data.co](https://data.co/statistics/nuclear-fusion-progress), [arXiv 2612.19551](https://arxiv.org/abs/2612.19551) |
| (추가) 신경과학자 312명의 인간 뇌 에뮬레이션 예상 시기: 중앙값 2125년 | **확인.** 10%는 2075년, 90%는 2200년이다. 보기 중에서 가장 가까운 연도를 고르는 방식이라 본문에 "무렵"이라고 했다 | [PLOS One](https://journals.plos.org/plosone/article?id=10.1371/journal.pone.0326920) |
| (추가) LEAP의 AI로 인한 재앙 예측(2050년까지): 전문가 2% → 2%, 슈퍼예측가 0.88% → 1.6% | **확인.** 5~6월과 8~9월의 조사이다 | [Wave 9](https://leap.forecastingresearch.org/reports/wave9), [Wave 12](https://leap.forecastingresearch.org/reports/wave12) |
| (추가) 앤디 버넘 총리의 비축 발언과 영국 정부의 사흘 치 권고 | **확인.** The Telegraph의 인터뷰를 전재한 기사와 대조했다. 현금 인출을 권하지 않았다는 내용은 The Independent를 재인용한 기사로 확인했다 | [AOL](https://www.aol.co.uk/articles/burnham-m-stockpiling-dog-food-203115000.html), [Yorkshire Live](https://www.examinerlive.co.uk/news/uk-world-news/andy-burnham-stockpiling-two-items-35052254), [2oceansvibe](https://www.2oceansvibe.com/technology/british-ai-emergency-supplies-warning-december-2026/) |
| (추가) 김대식 교수와 Nikola Jurkovic의 발언 | **확인.** 기사로 대조했고, 원본 영상과 게시물은 직접 확인하지 않았다 | [뉴시스](https://news.nate.com/view/20261230n00047), [Vartha Bharati](https://english.varthabharati.in/latest-news/ai-researcher-warns-2027-could-be-more-disruptive-than-covid-urges-families-to-stock-up-food-cash-at-home-2294031) |
| (추가) Sam Altman의 2016년 발언 | **확인.** 원문과 대조했다. 두 문장 사이의 'Altman said'는 생략했다 | [The New Yorker](https://www.newyorker.com/magazine/2016/10/10/sam-altmans-manifest-destiny) |
| (추가) METR 소개: 첨단 AI의 능력과 위험을 측정해서 공개하는 비영리 연구 기관 | **확인.** 소개 페이지의 "nonprofit", "discover and publish evidence about the capabilities of advanced AI systems, the associated risks"를 요약했다 | [METR](https://metr.org/about) |
| (추가) Addy Osmani의 소속과 "하네스보다 한 층 위" | **확인.** "Loop engineering sits one floor above the harness"를 옮겼다. Anthropic은 2026년 12월 31일에 확인한 소속이고, 글을 쓴 6월의 소속은 확인하지 않았다 | [Osmani의 소개](https://addyosmani.com/), [Loop Engineering](https://addyosmani.com/blog/loop-engineering/) |
| (추가) 국내 사고 표에서 AI를 사용했는지 알려지지 않은 사고가 더 많다 | **확인.** 표의 9건 중 6건이 "알려지지 않음"이다. 1건은 확인, 1건은 일부에서 정황 확인, 1건은 보도되었으나 미확정이다 | 본문의 표 |
| (추가) LiveCodeBench Pro(Hard)의 전망: 2026년 말 14%, 2030년 말 33% → 조사 직후 GPT-5.2가 33%, 2026년 5월 53.8% | **확인.** 조사 기간은 2025년 11월 20일~12월 20일이다. FRI는 모델이 이전 분기의 문제로 다시 측정할 수 있다는 점을 일부 응답자가 이해하지 못했을 수 있다고 밝혔다 | [LEAP Wave 4](https://leap.forecastingresearch.org/reports/wave4), [FRI의 정확도 분석](https://forecastingresearch.org/research/ai-progress-accuracy-update) |
| (추가, 본문에서 삭제됨) 아모데이의 2025년 3월 예측(3~6개월 안에 90%)과 Anthropic의 2026년 5월 측정(80% 초과) | **확인.** 80%는 운영 코드베이스에 머지된 줄을 기준으로 한 보수적인 값이다. 아모데이는 2025년 10월에 [Anthropic의 대부분 팀에서 90%가 실현되었다](https://tech.yahoo.com/ai/claude/articles/anthropic-ceo-says-90-code-030401508.html)고 말했고, Anthropic은 이 수치가 스크립트와 실험용 코드를 포함한다고 설명한다. 본문은 머지된 코드의 비율임을 밝히고 아모데이의 반론도 함께 소개했다 | [CFR 대담](https://www.cfr.org/event/ceo-speaker-series-dario-amodei-anthropic), [Anthropic](https://www.anthropic.com/institute/recursive-self-improvement) |
| (추가) 카파시의 2025년 10월 평가("over-prediction going on in the industry", nanochat에서 에이전트는 "not net useful")와 12월의 변화(에이전트 20% → 80%) | **확인.** 대담의 대본과 대조했다. 비중은 본인이 자신의 작업 방식을 어림한 값이고, X의 원문이 아니라 이를 인용한 글 두 편으로 확인했다. 기한이 있는 수치 예측이 아니라 당시의 평가이다. "decade of agents"라는 전망은 아직 판정할 수 없어 인용하지 않았다 | [Dwarkesh Podcast](https://www.dwarkesh.com/p/andrej-karpathy), [The Decoder](https://the-decoder.com/former-tesla-ai-chief-andrej-karpathy-now-codes-mostly-in-english-just-three-months-after-calling-ai-agents-useless/), [Addy Osmani](https://addyosmani.com/blog/the-80-problem-in-agentic-coding/) |
| (추가) METR의 생산성 실험: 24% 단축 예상, 실제 19% 증가. 2026년 2월에는 신뢰할 만한 측정에 실패 | **확인.** 2026년의 추정치는 기존 참가자 -18%(신뢰 구간 -38%~+9%), 신규 참가자 -4%(-15%~+9%)로 모두 0을 포함한다. METR은 이 자료를 "unreliable signal"이라고 했다. 보수 인하와 여러 에이전트의 동시 사용도 원인으로 들었지만 본문에는 가장 큰 원인만 소개했다 | [2025년 실험](https://metr.org/blog/2025-07-10-early-2025-ai-experienced-os-dev-study/), [2026년 2월 갱신](https://metr.org/blog/2026-02-24-uplift-update/) |

브래드 스미스 Microsoft 사장이 "60일 안에 기반시설이 마비될 수 있다"고 경고했다는 국내 보도는 인용하지 않았다. [해외 보도](https://3news.com/tech/microsoft-brad-smith-ai-cyberattacks-congress)에 따르면 60일은 폭스뉴스 진행자의 질문에 나온 기간이고, 스미스의 답은 60일이나 6개월, 12개월 안에 가장 큰 위험은 악의적인 사람이 AI를 사용하는 것이라는 내용이었다.

Codex의 제안 가운데 절 사이의 연결 문장 추가, 결론에서 여섯 주제를 모두 다루기, Uber의 비용 분석 사례 추가는 사실 오류가 아니라 편집에 관한 의견이라 반영하지 않았다.

## 한계

- 펑지의 웨이보 원문은 직접 확인하지 못했다. 원문을 전한 중국 매체 두 곳의 기사로 대조했다.
- Uber의 월 1,500달러 한도는 Bloomberg의 보도를 재인용한 기사로만 확인했다. Uber의 기술 블로그는 자동 접근이 막혀 있었다.
- 국내 해킹 사건은 서울경찰청의 보도자료 원문을 찾지 못해 언론 보도로 확인했다.
- 버치-스위너턴다이어 추측의 발표는 언론 보도와 Clay의 공지로 확인했고, OpenAI의 저장소는 직접 대조하지 않았다. 12월 27일 이후의 검사 결과도 확인하지 못했다.
- 랭글랜즈 코드의 저자와 사용한 AI는 공개된 자료로 확정할 수 없다. 코드의 유사성을 분석한 글은 개인 블로그이다.
- 국내 보안 사고의 피해 규모는 조사가 끝나지 않은 것이 많아 이후에 바뀔 수 있다. 정부의 조사 결과 원문은 대조하지 못했다.
- "2025년 말에 올해의 변화를 정교하게 예측한 사람은 없었을 것 같습니다"는 추측으로 표시한 의견이며, 모든 예측을 조사한 결과가 아니다. FRI도 중앙값만 비교하면 더 정확했던 일부 예측이 가려질 수 있고, 중간 점검에서는 과소평가가 과대평가보다 쉽게 발견된다고 밝혔다.
- 나비에-스토크스 증명의 발표가 LEAP 질문의 판정 기준을 충족하는지는 확정되지 않았다. FRI도 "not completely clear"라고 했다. 본문은 예측이 틀렸다고 단정하지 않고 발표 시점만 비교했다.
- (본문에서 삭제됨) Manifold는 가상 화폐로 거래하는 예측 시장이고, 표의 질문은 참여자가 49~1,134명이다. 뇌 에뮬레이션과 핵융합로, 대형 재난은 한 달의 거래가 0~1건이어서 평균값도 마지막 거래 하나에 좌우된다. 같은 주제에서도 질문에 따라 변화가 다르다. 예를 들어 암의 정복은 기한이 2035년 전이면 22.3%에서 22.6%로, 2100년까지의 뇌 업로드는 65.8%에서 65.5%로 거의 변하지 않았다.
- 난제별로 2025년과 2026년을 같은 질문으로 비교한 전문가 설문은 찾지 못했다. 핵융합은 업계 기업의 응답으로 대신했고, 2026년 보고서의 원문은 파일이 열리지 않아 2차 자료로 확인했다. 기업의 응답이므로 독립적인 전문가의 예측으로 볼 수 없다.
- 발전소를 건설하는 시간은 가설과 증명을 만드는 속도만큼 줄어들지 않는다는 문장은 출처가 없는 해석이다.
- 수학과 과학 섹션의 끝에서 AI가 만든 결과물을 검증하고 해석하는 단계가 병목이 되었다고 한 것은 본문의 사례를 종합한 글쓴이의 해석이다. "가장 어려운 과정"이라는 표현은 비교한 자료를 확인하지 못해 본문에서 삭제했다.

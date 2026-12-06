# 코드와 소프트웨어의 가치와 비용이 0원에 가까워진다는 주장에 대하여 사실 관계 검증 (13차) — 2026-12-06

- 대상: [value-and-cost-of-code-and-software.adoc](../src/content/value-and-cost-of-code-and-software.adoc)
- 검토 기준 커밋: `fa341ecbab016514cc1a48af4d0a714509e4b2d0`
- 이전 기록: [2026-12-05 1차](value-and-cost-of-code-and-software-2026-12-05.md), [2차](value-and-cost-of-code-and-software-2026-12-05-2.md), [3차](value-and-cost-of-code-and-software-2026-12-05-3.md), [2026-12-06 1차](value-and-cost-of-code-and-software-2026-12-06.md), [2차](value-and-cost-of-code-and-software-2026-12-06-2.md), [3차](value-and-cost-of-code-and-software-2026-12-06-3.md), [4차](value-and-cost-of-code-and-software-2026-12-06-4.md), [5차](value-and-cost-of-code-and-software-2026-12-06-5.md), [6차](value-and-cost-of-code-and-software-2026-12-06-6.md), [7차](value-and-cost-of-code-and-software-2026-12-06-7.md), [8차](value-and-cost-of-code-and-software-2026-12-06-8.md), [9차](value-and-cost-of-code-and-software-2026-12-06-9.md), [10차](value-and-cost-of-code-and-software-2026-12-06-10.md), [11차](value-and-cost-of-code-and-software-2026-12-06-11.md), [12차](value-and-cost-of-code-and-software-2026-12-06-12.md)
- 범위: 글 전체(738행). 인용문, 수치, 날짜, 출처의 논지 요약과 절 사이의 논리 전개를 봤다. 12차 반영(`e4a90a6`)과 문단 분리(`fa341ec`)로 바뀐 문장도 함께 봤다.
- 방법: Codex 작업(`task`, 글 전체 대상)으로 의심 지점을 모은 뒤 Claude가 재검증했다. 이전 판정을 승계하지 않고, 본문이 링크한 출처 38건을 curl로 다시 받아 태그를 벗기고 인용문과 수치를 대조했다(Stratechery 1건은 HTTP 429). PDF(판결문, 하버드 워킹 페이퍼, Alpöge의 발표문)는 pdftotext로 풀었다. 영상은 yt-dlp로 받은 자막(Amodei 인터뷰, 탑건 장면, xAI 전체 회의)과 AI Engineer 사이트의 대본 API(Lauren Tan 발표)로 확인했다. 게임 사례는 게임 저장소의 `TECH_NOTE.md`, `web/src/main.js`, `tools/snapshots.mjs`와 커밋 이력을 봤다. 모두 소스 대조 판정이고, 실행으로 재현한 항목은 없다.
- 결과: **우선 수정할 사항 1건, 표현을 보완할 사항 1건.** 대조한 인용문·수치·날짜는 모두 원문과 맞는다. 수정 1은 게임 사례의 "테스트로 발견할 수 없습니다"라는 단정이고, 글쓴이의 게임 저장소에 반례가 있다. "코드 생성 비용이 내려가도 스펙 결정·검증·운영 비용이 따라서 0에 가까워지지는 않는다"는 결론(673행)은 본문의 사례로 뒷받침된다. 12차 기록에서 한계로 둔 Musk의 '더 효율적인 바이너리' 발언은 이번에 회의 영상의 자막으로 확인했다.
- 반영 상태: **2건 모두 반영했다(2026-12-06).** 글쓴이 요청으로 수정 1과 표현 보완 1을 제안 문장 그대로 본문에 넣었다. 수정 1에서 판단에 맡긴 둘째 문장(검사를 추가한 경험)은 넣지 않았다. 반영 뒤 `korean-tech-writing`의 `lint.py`(금지 0건)와 `./gradlew bake`로 확인했다. 두 문장 모두 한 행 안에서 고쳐서 행 번호는 그대로다. 본문 반영분은 이 기록을 추가하는 커밋에 함께 들어간다.
- 아래 행 번호는 위 커밋 기준이다.

## 우선 수정할 사항

### 1. 개발 장비에서만 테스트해도 다른 환경의 제약을 검사하는 테스트를 두면 문제를 발견할 수 있다

**위치: 본문 213행.** "제 장비에서는 이런 코드도 정상으로 동작하므로, 제 개발 장비에서만 테스트하는 AI 에이전트는 그 문제를 테스트로 발견할 수 없습니다."

개발 장비에서 재현되지 않는 것은 화면이 깨지는 증상이다. 셰이더가 텍스처를 16장 넘게 읽는다는 원인은 개발 장비에서도 셀 수 있다. 글쓴이의 게임 저장소가 그 반례다. `tools/snapshots.mjs`는 개발 장비에서 화면을 찍은 뒤 셰이더마다 읽는 텍스처 수를 세어 16장 이상이면 `texture units` 줄로 경고한다. `TECH_NOTE.md`도 "이 기계는 32장을 주어 넘어도 그려지므로" 이 검사를 두었다고 밝힌다. 이 검사는 Windows 제보를 받고 땅 셰이더를 고친 뒤(`04acea63`, 2026-11-11)에 추가됐다(`8e51c9c2`, 2026-11-29).

188행은 "그 환경과 기준을 따로 마련하지 않으면 에이전트가 실행하는 테스트에서 발견되지 않습니다"라고 조건을 붙였는데, 213행에는 그 조건이 없다. 조건을 붙이면 188행과 같은 주장이 되고, 215행("이런 오류를 미리 잡으려면 … 그 준비에는 많은 노력이 들어갑니다")으로도 그대로 이어진다. 213행은 5차 반영 때 Claude가 제안한 문장이다.

수정 제안:

> 제 장비에서는 이런 코드도 정상으로 동작하므로, 다른 환경의 제약을 검사하는 테스트를 따로 마련하지 않으면 제 개발 장비에서만 테스트하는 AI 에이전트는 그 문제를 발견할 수 없습니다.

글쓴이의 경험을 한 문장 더하면 "따로 마련한다"가 무엇인지 드러난다. 넣을지는 판단에 맡긴다.

> 저도 제보를 받고 원인을 찾은 뒤에야, 셰이더마다 읽는 텍스처 수를 세어 16장 이상이면 경고하는 검사를 추가했습니다.

그림자 사례(212행)에는 이런 검사가 없고, 저장소는 폰에서 그림자를 끄는 것으로 대응했다(`web/src/main.js` 266~268행). 그래서 둘째 문장은 텍스처 사례에만 해당한다.

근거: 게임 저장소 `TECH_NOTE.md` 544~549행, `tools/snapshots.mjs` 113~144행("Texture units per program: WebGL 2 promises 16, and 16 is all ANGLE D3D11 …", `if (n >= 16)`), 커밋 `04acea63`·`8e51c9c2`. Codex 지적을 재검증해 수용했다. Codex가 제안한 문장('개발 장비의 화면만 확인하는 테스트로는 이 증상을 재현할 수 없다')은 그림자 사례를 포함하지 못해서 188행의 조건을 가져오는 문장으로 바꿨다.

소스 대조 판정. 검사를 실행해 보지는 않았다.

**반영 완료.** 첫 번째 제안 문장 그대로다(213행, `5a2eb50`). 둘째 문장은 넣지 않았다. 그 뒤 글쓴이 요청으로 209행·212행과 겹치는 앞 절("제 장비에서는 이런 코드도 정상으로 동작하므로")을 빼고 "다른 환경의 제약을 검사하는 테스트가 없다면, 제 개발 장비에서만 테스트하는 AI 에이전트는 이런 문제를 발견할 수 없습니다."로 줄였다. 조건은 그대로다.

## 표현을 보완할 사항

### 1. 정리 절의 '검증 비용'은 본문이 나눈 두 종류 가운데 토큰으로 지불할 수 없는 쪽이다

**위치: 본문 653행.** "첫 번째 해석에서는 생산 비용에서 개발 비용으로 넘어가는 단계에 스펙을 결정하는 비용과 검증 비용이 빠졌습니다."

본문은 검증 비용을 둘로 나눴다. 에이전트가 개발 장비에서 테스트를 작성하는 비용은 "코드 생성 비용과 함께 내려갑니다"(174행)라고 했고, 571행은 C 컴파일러 실험의 2만 달러에 "에이전트가 테스트를 실행하고 오류를 고친 비용까지 들어 있어서"라고 해서 이 비용을 코드의 생산 비용에 넣었다. 생산 비용에 들어 있지 않은 것은 176행의 "토큰만으로는 지불할 수 없는 검증"과 572행의 "그 위에 추가"되는 비용이다.

653행은 한정 없이 "검증 비용이 빠졌습니다"라고 해서, 571행에서 생산 비용에 넣은 검증까지 다시 더하는 것으로 해석될 수 있다. 670~671행이 바로 뒤에서 두 종류를 다시 나누므로 논지가 틀어지지는 않는다. 176행의 표현을 가져오면 정리 절만 보는 독자에게도 구분이 유지된다. 판단에 맡긴다.

수정 제안:

> 첫 번째 해석에서는 생산 비용에서 개발 비용으로 넘어가는 단계에 스펙을 결정하는 비용과, 토큰만으로는 지불할 수 없는 검증 비용이 빠졌습니다.

근거: 본문 173~177행, 571~572행, 670~671행 대조. Codex 지적("코드 생산 비용에 검증을 넣었다 뺐다 한다")을 일부 수용했다. 654행의 "내려간 만큼"에 '같은 산출물·검증 범위·품질을 유지할 때'라는 조건을 붙이라는 부분은 기각했다. 654행은 생산 비용이 개발 비용의 한 항목이라는 산술을 양보로 밝힌 문장이고, 저렴해진 검증을 더 많이 하는 경우는 163~171행이 따로 다룬다.

**반영 완료.** 제안 문장 그대로다(653행).

## 확인한 사항

| 주장 | 판정 | 근거 |
|---|---|---|
| 14행: 2026년 10월 네이버 D2 기고, "공감하기 어렵다" | **확인.** 게시일 2026.10.27, 제목 일치, "저는 이런 주장들에 공감하기 어렵습니다" | [D2](https://d2.naver.com/helloworld/1975819) |
| 46~56행, 95행, 111~112행, 225행, 245~246행: InfoWorld 칼럼의 인용문, 네트워크 효과 결론, 사업 모델 하나, Photoshop 복제와 1~2주, 석 달, 오픈소스나 프롬프트, 1억 1번째 고객 | **확인.** 2026-10-14 게재. 인용문은 글자 단위로 같다. "There is only one business model left: aggregation", "I give it another week or two", "another model will three months from now", "your 100,000,001st customer", "The rest will be open source or prompts" | [InfoWorld](https://www.infoworld.com/article/4234704/the-value-of-software-is-approaching-zero.html) |
| 67~72행, 104~108행: 칼럼이 0달러에 가까워진다고 한 것은 가격, 세 가지 보충 | **확인.** Codex 지적(지불 의사와 시장 가격이 섞인다), 재검증 결과 기각. 67행이 "돈을 낼 이유"라고 밝혔고 69행은 "이 구분으로 보면"으로 범위를 한정했다. 칼럼이 macOS를 다시 생성하지 않을 이유로 드라이버·펌웨어 업데이트를 든다는 점을 108행에 밝히자는 지적은 2026-12-05 1차와 12-06 5차에서 제안했고 글쓴이가 본문에 넣지 않았으므로 다시 내지 않았다. 104행은 "보충"이라고 해서 칼럼이 놓쳤다고 단정하지 않는다 | 본문 대조, [InfoWorld](https://www.infoworld.com/article/4234704/the-value-of-software-is-approaching-zero.html) ("I can't be bothered to deal with the driver and firmware updates") |
| 58~65행, 70행, 102행: Leonis Capital 2025년 4월, 저자 3명, 인용문, 기업 가치 평가, 업무 통합·규제·독점 데이터 | **확인.** 2025-04-22. 인용문은 글자 단위로 같다. "the value of a foundation model or application collapses to zero", "Verticalized AI companies enjoy moats from deep workflow integration, regulation and compliance, and proprietary data advantages" | [Leonis Capital](https://www.leoniscap.com/research/zero-or-hero-a-technical-framework-for-valuing-ai-companies-(part-ii-ai-applications)) |
| 80행: 2022년 Azure 고객 컴퓨트 코어의 60% 초과가 Linux | **확인.** 2022-02-07. "more than 60 percent of Azure customer compute cores are Linux-based" | [Azure 블로그](https://azure.microsoft.com/en-us/blog/learn-how-open-source-plays-a-key-role-in-microsoft-s-cloud-strategy-with-inside-azure-for-it/) |
| 83~88행: HBS 2024 워킹 페이퍼 41억 5천만 달러, 8조 8천억 달러, 3.5배, 운영체제 제외, 줄 수를 인건비로 환산 | **확인.** 초록과 본문 PDF. "we argue that we underestimate the value since our data, e.g., does not include operating systems", COCOMO II와 임금 자료. Codex 지적('지금의 3.5배'에 기준 연도를 붙여야 한다), 기각. 논문도 "three and a half times what they currently spend"라고 표현한다. 산식은 2020년 기준 3.4조 달러에 8.8조 달러를 더한 12.2조 달러다 | [HBS](https://www.hbs.edu/faculty/Pages/item.aspx?num=65230), [PDF](https://www.hbs.edu/ris/Publication%20Files/24-038_51f8444f-502c-4139-8bf2-56eb4b65c58a.pdf) |
| 93행, 238~243행: TechCrunch 2026-03-01, F-Prime의 Abdirahman, One Way Ventures의 Lex Zhao, 645 Ventures의 Aaron Holiday, 공포가 일시적 | **확인.** "Even if they do not take the build route, this creates downward pressure on contracts that SaaS vendors can secure during renewals", "the build versus buy decision is shifting toward build", "believe such fears are only temporary", "enterprises will always need software that meets compliance regulations, supports audits, manages workflow, and offers durability" | [TechCrunch](https://techcrunch.com/2026/03/01/saas-in-saas-out-heres-whats-driving-the-saaspocalypse/) |
| 122~124행: Amodei, 2026년 다보스 WSJ 인터뷰, 거의 무료, 수백만 사용자 전제, 몇 센트 | **확인.** 2026-01-20 게시. 자막 5분 34초~5분 48초 "software is going to become cheap maybe essentially free the premise that you need to amortize a piece of software you build across millions of users that may start to be false like for this meeting it might cost a few cents" | [WSJ 영상](https://www.youtube.com/watch?v=K7F6ohcBJus) |
| 132~145행: Brooks 1987, North 2010(Ashley Johnson, 1/2~1/4, 무지), Brandolini 2017, 빠른 시제품 | **확인.** "The hardest single part of building a software system is deciding precisely what to build", "it is really impossible for a client, even working with a software engineer …", "Ignorance is the single greatest impediment to throughput"(2010-08-30), 94번 슬라이드 "Software development is a learning process Working code is a side effect"(Wayback Machine 보관본). Codex 지적(North의 수치는 요구사항 단계만 측정한 것이 아니고 132행의 '많은 부분'은 세 출처로 입증되지 않는다), 기각. 136행이 세 출처를 '어려움과 학습의 비중을 강조했다'는 근거로 소개했고 134행은 "저는 … 생각합니다"로 의견임을 밝혔다 | [No Silver Bullet](https://www.rbvi.ucsf.edu/Outreach/pc204/NoSilverBullet.html), [dannorth.net](https://dannorth.net/blog/introducing-deliberate-discovery/), [SlideShare](https://www.slideshare.net/slideshow/chasing-elephants-alberto-brandolini-codemotion-rome-2017/74316738) |
| 160~171행, 315행, 623~624행, 642행: Lauren Tan, SpaceXSI, 2026년 11월 AI Engineer CODE 2026, 지난달 PR 3,000개, 토큰 대부분이 검증, 런타임 검증·형식 검증·속성 기반 테스트, 인용문, lint 규칙, 정원 가꾸기 | **확인.** 발표일 2026-11-11, 영상 게시 2026-11-14. "last month and I shipped 3,000 [pull] requests to production", "most of my token usage goes to verification", 인용문은 대본과 글자 단위로 같다("we're entering"), "start with a lint rule to prevent new occurrences of anti-patterns and then clean up those old patterns", "the job of being a software engineer is kind of becoming like gardening" | [발표 페이지](https://ai.engineer/talks/O_zcc6Xl12g-all-code-is-slop-except-mine), [CODE 2026 발표 목록](https://ai.engineer/code/2026/talks/lauren-tan) |
| 173~177행: 황금기는 주로 토큰으로 지불하는 비용에 해당 | **확인.** Codex 지적(Tan이 말한 비용 절감에는 기법을 이해하고 유지하는 일도 들어가므로 본문 저자의 분류다), 기각. 175행이 "이 구분으로 보면 … 주로"로 본문의 분류임을 밝혔다 | 본문 대조 |
| 195행, 628행: 20×4×10=800가지, 15분은 30초의 30배 | **확인.** 계산 | |
| 209~212행: 텍스처 18장, Linux Chrome 32장, Windows D3D11 경로 16장, Android에서 GPU 프로세스 종료 | **확인.** 게임 저장소 기록과 ANGLE 소스(`GetMaximumPixelTextureUnits`가 Direct3D 11 기능 수준에서 `D3D11_COMMONSHADER_SAMPLER_SLOT_COUNT`를 반환). 213행의 단정은 수정 1 참고 | 게임 저장소 `TECH_NOTE.md` 544~549행, `web/src/main.js` 266~268행, [ANGLE](https://github.com/google/angle/blob/main/src/libANGLE/renderer/d3d/d3d11/renderer11_utils.cpp) |
| 227~232행: RHEL 구독(테스트를 거친 보안 패치, 업그레이드, 상품에 따라 기술 지원), Amazon RDS for PostgreSQL이 맡는 일 | **확인.** "delivering thoroughly tested patches throughout the product lifecycle", 서비스 수준 표의 Self-support(지원 채널 None)·Standard·Premium, "Patches Bug fixes Updates Upgrades", "manages … PostgreSQL software installation and upgrades, storage management, replication for high availability and read throughput, and backups for disaster recovery". 12차가 근거로 든 Red Hat 페이지(value-of-subscription)는 내용이 바뀌어 다른 두 페이지로 확인했다 | [RHEL 구독 안내](https://www.redhat.com/en/resources/red-hat-enterprise-linux-subscription-guide), [Red Hat 구독 FAQ](https://www.redhat.com/en/about/subscription-model-faq), [Amazon RDS](https://aws.amazon.com/rds/postgresql/) |
| 246~257행: 운영 비용을 나누는 이득, 직접 만들 수 있다는 압력만으로 내려가는 한도 | **확인.** Codex 지적(직접 구축 비용에서 계약 가격의 하한을 도출할 수 없고, 공급자의 원가 절감이 고객의 이득으로 전달되는 경로가 필요하다), 기각. 256행은 "그 압력만으로"라고 한정했고, 고객이 직접 만드는 비용보다 싼 가격에서는 직접 만들겠다는 압력이 작용하지 않는다. 257행은 그 아래로 내려가는 경우를 따로 밝힌다. 고객이 혼자라면 운영 비용 전부를 그 고객에게서 회수해야 하므로 칼럼의 기준(혼자일 때와 비교)으로는 249행의 이득이 성립한다 | 본문 대조 |
| 287~299행, 360~361행: spec-kit 인용문, 유지보수와 디버깅의 정의, 운영 병목이 비기능 요구 사항이 됨 | **확인.** 인용문은 글자 단위로 같다. "maintaining software means evolving specifications", "Debugging means fixing specifications and their implementation plans that generate incorrect code", "Performance bottlenecks become new non-functional requirements" | [spec-driven.md](https://github.com/github/spec-kit/blob/main/spec-driven.md) |
| 298행, 462~469행: Böckeler 2025, Tessl 비공개 베타, DO NOT EDIT 주석, spec-as-source, MDD와의 유사성, 일대일 대응, 비결정성 | **확인.** 2025-10-15. "(Still in private beta)", "only the spec is edited by the human, the human never touches the code", "it sits at an awkward abstraction level and just creates too much overhead and constraints", "the downsides of both MDD and LLMs: Inflexibility and non-determinism". Codex 지적(스펙을 기준으로 삼는 것, 코드를 고치지 않는 것, 코드를 보관하지 않는 것은 별개이고 Beck의 비판을 spec-kit의 필수 절차에 대한 반박으로 받아들이면 어긋난다), 기각. 299행이 검토 대상을 강한 형태로 한정했고 436행과 483행이 Beck의 비판 대상을 '자신이 본 SDD 설명들', '명세 전체를 확정하는 방식'으로 한정했다 | [Böckeler](https://martinfowler.com/articles/exploring-gen-ai/sdd-3-tools.html) |
| 304~311행: Musk, 2026년 2월 xAI 전체 회의, 인용문 | **확인.** 2026-02-12 기사. 인용문은 글자 단위로 같다. 회의 영상의 자막(11분 22초~11분 32초)과도 맞는다 | [Malay Mail(Reuters)](https://www.malaymail.com/news/money/2026/02/12/musk-overhauls-xai-leadership-after-spacex-merger-ahead-of-planned-megaipo/209006), [회의 영상](https://www.youtube.com/watch?v=HD_SiJDWPcQ&t=680s) |
| 315행: Musk가 이끄는 SpaceXSI | **확인.** SpaceXSI는 SpaceX가 xAI를 인수해 만든 AI 부문 SpaceXAI의 새 이름이고(2026년 10월), Musk는 SpaceX의 CEO다 | [Fox Business](https://www.foxbusiness.com/technology/elon-musk-rebrands-spacexai-following-trump-directive) |
| 316~317행, 325~326행: Cornwell 2026년 9월, 최적화 단계 선택, 중간 표현을 어셈블리로, 낮은 컴파일 성공률, Musk의 '더 효율적인 바이너리', 64% | **확인.** 2026-09-21. "it predicts optimization passes and lets the compiler apply them", "can emit assembly, but with low compilation success rates", "14 of 16 correct x86-64 programs beat clang -O3. Real progress, on tiny functions". 64%와 14/16은 원 논문의 초록과도 맞는다. Musk의 발언은 회의 영상의 자막(11분 32초~11분 39초 "the AI can create a much more efficient binary than can be done by any compiler")으로 확인해 12차의 한계를 해소했다. Codex 지적(원 논문의 지표는 정답 확인까지 포함하고 분모를 밝혀야 한다), 기각. 본문은 Cornwell의 요약을 전하는 문장이고 326행이 "x86-64에서"로 범위를 밝혔다 | [Cornwell](https://kevincornwell.com/blog/straight-to-binary-llms-machine-code/), [NeuComBack 초록](https://arxiv.org/abs/2511.01183), [회의 영상](https://www.youtube.com/watch?v=HD_SiJDWPcQ&t=680s) |
| 320~321행: nlc, 오류를 돌려주는 루프, 439바이트 HTTP 서버, 다섯 번 가운데 두 번 | **확인.** "If it fails, the error goes back to the model exactly as it came out … until the test passes or the attempts run out", "Five independent runs per case", HTTP server · Raw bytes 칸 2/5 | [nlc](https://github.com/lusob/nlc) |
| 357~358행: Design2Code, 화면 캡처 입력, 요소 재현과 레이아웃의 한계 | **확인.** "given the screenshots as input", "models mostly lag in recalling visual elements from the input webpages and generating correct layout designs", NAACL 2025 | [arXiv](https://arxiv.org/abs/2403.03163) |
| 382행: O'Connor v. Oakhurst Dairy, 2017, 쉼표, 모호하다는 판단 | **확인.** 2017-03-13. "For want of a comma, we have this case", "we conclude that the exemption's scope is actually not so clear", "Exemption F is ambiguous". Codex 지적(법원은 병렬 구조와 동명사도 검토했으므로 쉼표가 유일한 원인처럼 보인다), 기각. 판결문 첫 문장이 쉼표가 없어서 생긴 사건이라고 밝힌다 | [판결문](https://media.ca1.uscourts.gov/pdf.opinions/16-1901P-01A.pdf) |
| 385~388행, 395~404행: RFC 2119(1997)의 SHOULD와 6절, RFC 8174(2017), ABNF, RFC 6410의 승격 조건과 정오표, STE의 약 900 단어와 53개 규칙 | **확인.** 각 원문과 대조. "they must not be used to try to impose a particular method on implementors where the method is not required for interoperability", "at least two independent interoperating implementations with widespread deployment and successful operational experience", "approximately 900 words, each with one meaning and one part of speech", "53 writing rules". Codex 지적(RFC 2119 6절은 피해 제한도 든다), 기각. 397행의 요약은 6절의 예문과 맞다 | [RFC 2119](https://www.rfc-editor.org/rfc/rfc2119), [RFC 8174](https://www.rfc-editor.org/rfc/rfc8174), [RFC 6410](https://www.rfc-editor.org/rfc/rfc6410), [ASD-STE100](https://asd-ste100.org/about_STE.html) |
| 406~413행: Dijkstra EWD667, 1970년대 후반, 인용문 | **확인.** 인용문은 글자 단위로 같다. 본문에 "in 1977"을 과거로 언급한다 | [EWD667](https://www.cs.utexas.edu/~EWD/transcriptions/EWD06xx/EWD667.html) |
| 439~450행: Fowler 2004 MDA 인용문, 2008 MDSD | **확인.** 2004-02-02, 2008-07-14. 인용문은 글자 단위로 같다. "I don't agree with that argument", "source control is the canonical example" | [MDA](https://martinfowler.com/bliki/ModelDrivenArchitecture.html), [MDSD](https://martinfowler.com/bliki/ModelDrivenSoftwareDevelopment.html) |
| 453~459행: MDE 연구, IEEE Software, 450명·22명, 27% 손실~800% 향상, 20~30%, 교육 비용과 조직 변화, 인증 비용 8배 | **확인.** "surveyed 450 MDE practitioners and interviewed 22 more", "from a 27 percent loss to an 800 percent gain", "increased training costs and substantial organizational change that easily offset 20 to 30 percent of productivity increases", "code certification costs rose by a factor of eight" | [InfoQ 전재](https://www.infoq.com/articles/the-state-of-practice-in-model-driven-engineering) |
| 471~483행: Kent Beck의 LinkedIn 글, Fowler가 덧붙인 생각 | **확인.** 2026-01-08. 인용문은 글자 단위로 같고 링크가 LinkedIn 게시물을 가리킨다. "the learning loop of experimentation is essential to the model building that's at the heart of any kind of worthwhile specification" | [Fragments](https://martinfowler.com/fragments/2026-01-08.html) |
| 496~522행, 542행, 660행, 666행: 재생성한 코드의 판정 기준은 테스트, 가치의 비중이 테스트 코드로 이동 | **확인.** Codex 지적(660행이 판정 기준을 테스트 코드 하나로 좁혀 정책 담당자의 역할이 사라지고, 542·666행은 저자의 해석으로 두어야 한다), 기각. 660행은 자연어 문서와 테스트 코드를 대비한 요약이고 정책 담당자의 역할은 522행과 671행에 있다. 542행은 "~라고 생각합니다"로 의견임을 밝혔다 | 본문 대조 |
| 501~514행: Ed Burns(2008), Adrian Colyer, Andy Hunt, 번역서(김도균, 정보문화사, 2010) | **확인(서지).** 원서는 2008-03-18 출간. Goodreads 페이지가 첫 출간일을 2007-02-21로 표시하지만 같은 페이지의 저자 소개와 Open Library는 2008년이다. 번역서는 2010-02-16. 인용문과 쪽수는 한계 참고 | [Open Library](https://openlibrary.org/isbn/9780071490832), [알라딘](https://www.aladin.co.kr/shop/wproduct.aspx?ItemId=6348651) |
| 524~533행, 564~572행, 632~633행: Carlini 2026년 2월, 에이전트 16개, 10만 줄, 2만 달러 가까이, 인용문, 노력의 대부분, GCC torture test, GCC 비교, 대체할 수준이 아님, 1%·10% 옵션 | **확인.** 2026-02-05. 인용문은 글자 단위로 같다. "a total cost just under $20,000", "Most of my effort went into designing the environment around Claude", "use GCC as an online known-good compiler oracle", "It's not yet a drop-in replacement for a real compiler", "New features and bugfixes frequently broke existing functionality", "a default --fast option that runs a 1% or 10% random sample". Codex 지적(재생성할 때 최초 비용이 같은 수준으로 되풀이된다는 자료가 없고, 633행은 범위를 한정해야 한다), 기각. 571행은 "이런 비용이 다시 듭니다"라고 해서 금액이 같다고 하지 않았고 633행은 "그만큼 줄지 않습니다"로 한정했다 | [Anthropic](https://www.anthropic.com/research/building-c-compiler) |
| 548~557행: Optiver 2026년 7월, David Meyer, 다음 문장 | **확인.** 2026-07-08. "Three quotes from David Meyer, SVP of Product at Databricks", "Software still needs architecture, testing, governance and maintenance, of course." | [Optiver](https://www.optiver.com/in-exchange/beyond-ai-models-databricks-and-optiver-on-the-future-of-enterprise-ai/) |
| 579~586행: Fowler 2025 인용문 | **확인.** 2025-06-24. 인용문은 글자 단위로 같다 | [Fowler](https://martinfowler.com/articles/2025-nature-abstraction.html) |
| 591~599행: 컴파일과 LLM 생성의 비교, 0원으로 느끼는 컴파일 비용 | **확인.** Codex 지적(593행에는 같은 작업량을 측정한 자료가 없고 호스팅 빌드에는 요금이 있다), 기각. 본문이 인용한 C 컴파일러 실험이 10만 줄을 생성하는 데 2주와 출력 토큰 1억 4천만 개가 들었다고 밝힌다. 598행은 개발자의 체감을 말한다 | 본문 대조, [Anthropic](https://www.anthropic.com/research/building-c-compiler) ("Over nearly 2,000 Claude Code sessions across two weeks, Opus 4.6 consumed 2 billion input tokens and generated 140 million output tokens") |
| 36~40행, 561행, 669~676행: 현재의 비용과 미래의 전망 | **확인.** Codex 지적('현재 양수', '미래에 0으로 수렴', '모든 제품에 적용'은 다른 주장이다), 기각. 36행이 출처의 주장이 전망임을 밝혔고, 271행(Amodei의 앱은 잠깐 사용하고 버리는 프로그램)과 557행(Meyer 발언의 다음 문장)이 출처의 범위를 한정했다. 669~673행이 미래의 수렴을 따로 다룬다 | 본문 대조 |
| 678행: AI의 도움으로 작성한 리만 가설 증명, 검증 | **확인.** 링크한 공동 성명(2026-11-21)은 검증을 밝히고, AI의 도움은 Alpöge의 발표문에 있다("I believe I have, working with Claude, discovered a proof of the Riemann Hypothesis"). 발표문 링크를 걸자는 5차 제안은 글쓴이가 반영하지 않았으므로 다시 내지 않았다 | [공동 성명](https://leanprover-community.github.io/blog/posts/riemann-hypothesis/), [발표문](https://alpo.ge/remark.pdf) |
| 683~693행: 탑건: 매버릭(2022) 대사, 영상 | **확인.** 영상 자막과 글자 단위로 같다 | [YouTube](https://www.youtube.com/watch?v=JZ2Q1SmXCxY) |
| 참고 자료: Keon Kim(2026), CNBC-TV18(2026), Design2Code(Chenglei Si 외, NAACL 2025), HBS 저자 3명, RFC 저자와 연도, MDE 연구 저자 3명, Lean FRO·Mathlib Initiative | **확인.** 각 페이지의 제목·날짜·저자. Keon Kim 2026-02-13, CNBC-TV18 영상 2026-04-28 게시 | 각 링크 |

## 한계

- **번역서의 쪽수와 문구(504~514행):** 「세상을 뒤흔든 프로그래머들의 비밀」 67쪽과 327쪽의 인용문은 책을 구하지 못해 대조하지 못했다. 서지 정보만 확인했다. Codex도 저자 사이트와 서점 서지로는 문구와 쪽수를 확인하지 못했다고 밝혔다.
- **Stratechery(참고 자료):** HTTP 429로 받지 못했다. 2026-12-06 1차 기록의 확인에 기댄다.
- **CNBC-TV18 인터뷰(참고 자료):** 이번에는 제목과 게시일만 확인했고 자막은 받지 않았다. 참고 자료의 요약("코딩이라는 행위의 가치는 0으로 가지만 코드의 가치는 오히려 커진다")은 12차 기록의 자막 확인에 기댄다.
- **영상 자막:** Lauren Tan 발표의 대본과 xAI 회의 영상의 자막은 자동 자막 수준이다. xAI 회의 영상은 xAI가 X에 올린 원본이 아니라 다른 채널(Space SPAN)이 2026-02-11에 올린 영상으로 확인했다.
- **Codex가 든 근거 가운데 받지 않은 것:** Microsoft의 Direct3D 11 리소스 한도 문서, CompilerEval 논문, Kotlin 증분 컴파일 문서, GitHub Actions 과금 문서, Ed Burns의 사이트, MDE 연구의 저자본, D'Souza의 기고문. 이 출처에만 기대는 지적은 수용하지 않았고, 수용한 지적(수정 1, 표현 보완 1)은 게임 저장소와 본문 대조로 확인했다.
- **Claude의 판단:** 수정 1과 표현 보완 1의 수정 제안 문장, 표의 '기각' 사유는 출처가 직접 말한 내용이 아니라 본문과 저장소 대조에 따른 Claude의 판단이다. 수정 1의 대상 문장은 5차 검증에서 Claude가 제안한 문장이다.

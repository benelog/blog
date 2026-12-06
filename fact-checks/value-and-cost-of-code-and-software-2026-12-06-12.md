# 코드와 소프트웨어의 가치와 비용이 0원에 가까워진다는 주장에 대하여 사실 관계 검증 (12차) — 2026-12-06

- 대상: [value-and-cost-of-code-and-software.adoc](../src/content/value-and-cost-of-code-and-software.adoc)
- 검토 기준 커밋: `950dcf9ed13714c9dbd22c908435c7dda4447c32` (미커밋 변경 포함: 글쓴이가 검토 중에 42~43행의 도입 문장 둘을 하나로 합쳤다)
- 이전 기록: [2026-12-05 1차](value-and-cost-of-code-and-software-2026-12-05.md), [2차](value-and-cost-of-code-and-software-2026-12-05-2.md), [3차](value-and-cost-of-code-and-software-2026-12-05-3.md), [2026-12-06 1차](value-and-cost-of-code-and-software-2026-12-06.md), [2차](value-and-cost-of-code-and-software-2026-12-06-2.md), [3차](value-and-cost-of-code-and-software-2026-12-06-3.md), [4차](value-and-cost-of-code-and-software-2026-12-06-4.md), [5차](value-and-cost-of-code-and-software-2026-12-06-5.md), [6차](value-and-cost-of-code-and-software-2026-12-06-6.md), [7차](value-and-cost-of-code-and-software-2026-12-06-7.md), [8차](value-and-cost-of-code-and-software-2026-12-06-8.md), [9차](value-and-cost-of-code-and-software-2026-12-06-9.md), [10차](value-and-cost-of-code-and-software-2026-12-06-10.md), [11차](value-and-cost-of-code-and-software-2026-12-06-11.md)
- 범위: 글 전체. 인용문, 수치, 날짜, 출처의 논지 요약과 절 사이의 논리 전개를 봤다. 검토 중 글쓴이가 물은 두 가지(94행의 중복 여부, 90~92행 단락의 위치)도 함께 다뤘다.
- 방법: Codex 작업(`task`, 글 전체 대상)으로 의심 지점을 모은 뒤 Claude가 재검증했다. 이전 판정을 승계하지 않고, 본문이 링크한 출처 36건을 curl로 다시 받아 태그를 벗기고 인용문과 수치를 대조했다. PDF(판결문, 하버드 워킹 페이퍼, Alpöge의 발표문)는 pdftotext로 풀었다. 영상은 yt-dlp로 받은 자막(Amodei 인터뷰, 탑건 장면, CNBC-TV18 인터뷰)과 AI Engineer 사이트의 대본 API(Lauren Tan 발표)로 확인했다. 게임 사례는 게임 저장소의 `TECH_NOTE.md`와 `web/src/main.js`를 다시 봤다. 모두 소스 대조 판정이고, 실행으로 재현한 항목은 없다.
- 결과: **우선 수정할 사항 2건, 구성 2건(글쓴이 질문), 논리 보강 1건, 표현을 보완할 사항 5건.** 대조한 인용문·수치·날짜는 한 곳(166행의 축약형)을 빼고 원문과 맞는다. 수정 1은 Lauren Tan의 인용 직전 문맥을 잘못 소개한 문장이고, 수정 2는 정리 절이 '비용이 든다'에서 '가격은 0원까지 내려가지 않는다'로 넘어가면서 본문의 다른 문장(94행, 642행)과 충돌하는 곳이다. "코드 생성 비용이 내려가도 스펙 결정·검증·운영 비용이 따라서 0에 가까워지지는 않는다"는 결론(651행)은 본문의 사례로 뒷받침된다.
- 반영 상태: **10건 모두 반영했다(2026-12-06).** 글쓴이 요청으로 수정 2건, 구성 2건, 논리 보강 1건, 표현 보완 5건을 본문에 넣었다. 반영 뒤 `korean-tech-writing`의 `lint.py`(금지 0건)와 `./gradlew bake`로 확인했다. 반영 뒤의 행 번호는 항목마다 따로 밝혔다. 본문 반영분과 글쓴이가 고친 42행은 이 기록을 추가하는 커밋에 함께 들어간다.
- 아래 행 번호는 위 커밋에 미커밋 변경을 더한 작업 트리(716행) 기준이다. 커밋 `950dcf9`의 행 번호는 43행 이후로 1씩 크다.

## 우선 수정할 사항

### 1. Lauren Tan이 인용문 앞에서 소개한 것은 '다른 개발자'가 아니라 자신의 팀의 검증 방법이다

**위치: 본문 162행.** "Lauren Tan은 앞의 발표에서 다른 개발자가 에이전트의 작업을 검증하는 과정을 소개한 뒤 이렇게 말했습니다."

발표 대본에서 인용문 앞의 흐름은 다음과 같다. Tan은 자신의 팀이 사용하는 런타임 검증(에이전트가 코드를 직접 실행하고 Chrome DevTools 프로토콜 같은 디버깅 도구를 사용), 형식 검증(TLA+ 모델 체킹, Lean 증명), UI의 속성 기반 테스트를 차례로 소개한다(약 9분 40초~11분 50초). 그다음 Cindy라는 개발자의 트윗을 소개하는데, 내용은 검증 과정이 없어서 에이전트를 신뢰하지 못했고 6개월 뒤에는 하루 토큰의 70%가 검증에 들어간다는 것이다(11분 53초). 이어서 "And if you really look closely at **our** process, none of these things here are new or novel techniques"로 인용문이 시작된다(12분 23초).

인용문의 "these things"가 가리키는 것은 Tan의 팀이 사용하는 기법들이다. 다른 개발자에 관한 내용은 검증 과정이 아니라 토큰 비율을 밝힌 트윗이다. 5차 반영(`7a2f5bd`) 때 들어간 문장이고, 5차와 9차 기록은 자막을 받지 못해 이 문맥을 한계로 남겼다.

수정 제안:

> Lauren Tan은 앞의 발표에서 자신의 팀이 에이전트의 작업을 검증하는 방법으로 런타임 검증, 형식 검증, 속성 기반 테스트를 소개한 뒤 이렇게 말했습니다.

근거: [All Code Is Slop (Except Mine) 발표 페이지](https://ai.engineer/talks/O_zcc6Xl12g-all-code-is-slop-except-mine)의 대본("Verification is also a really big part of how we make our agents more autonomous … the most basic example of this is runtime verification … we've also started looking at formal verification … property based testing as well for UIs … I saw this tweet from Cindy … she says that 70% of her daily tokens go into verification. And I'd say that that tracks with what I see as well, that most of my token usage goes to verification. And if you really look closely at our process, none of these things here are new or novel techniques that we've never had before.").

소스 대조 판정. 대본은 자동 자막 수준이어서 고유명사 표기가 부정확하다(TLA+가 "TA plus"로 표기됨).

**반영 완료.** 제안 문장 그대로다(반영 뒤 162행).

### 2. '검증·운영 비용이 든다'에서 '가격은 0원까지 내려가지 않는다'는 결론이 나오지 않는다

**위치: 본문 638행.** "가치를 가격으로 받아들이더라도, 고객이 직접 만들든 다른 공급자가 제공하든 검증하고 운영하는 비용은 지출해야 하고 오랫동안 여러 환경에서 검증된 품질은 복제품이 곧바로 갖추지 못하므로, 가격은 0원까지 내려가지 않습니다."

공급자가 비용을 지출한다는 사실은 사용자가 내는 가격이 0원보다 크다는 결론으로 이어지지 않는다. 그 비용을 다른 곳에서 회수하는 경우가 있기 때문이다. 반례는 본문에 이미 있다.

* 77~80행의 Linux 커널은 가격이 0원이지만 개발하고 검증하는 비용은 기여하는 기업들이 부담한다.
* 101행은 데이터를 전달하는 소프트웨어가 광고로 수익을 낸다고 한다. 이때 사용자가 내는 가격은 0원이다.
* 94행은 "가격이 0원이 되는 소프트웨어가 늘어날 것이라고 저도 생각합니다", 642행은 "가격이 0원에 가까워지는 소프트웨어는 늘어날 것입니다"라고 한다. 638행은 한정 없이 "가격은 0원까지 내려가지 않습니다"라고 해서, 네 줄 뒤의 642행과 문장만으로는 충돌한다.

244~245행은 "그 압력만으로"라는 한정을 두고 경쟁사가 늘면 더 내려갈 수 있다고 밝혀서 문제가 없다. 9차와 10차 반영으로 정리 절의 근거가 '직접 만드는 비용'에서 '누가 제공하든 지출해야 하는 비용'으로 바뀌었는데, 결론의 범위는 그대로 '가격' 전체다. 본문의 논증에서 나오는 결론은 "검증과 운영을 맡기는 데 돈을 낼 이유가 있다"와 "모든 소프트웨어의 가격이 0원이 되지는 않는다"까지다.

수정 제안:

> 가치를 가격으로 받아들이더라도, 고객이 직접 만들든 다른 공급자가 제공하든 검증하고 운영하는 비용은 누군가 지출해야 하고 오랫동안 여러 환경에서 검증된 품질은 복제품이 곧바로 갖추지 못합니다. 그래서 검증과 운영을 맡기는 데 돈을 낼 이유는 사라지지 않고, 모든 소프트웨어의 가격이 0원까지 내려가지는 않습니다.

근거: 본문 77~80행, 94행, 101행, 244~245행, 642행 대조. Codex 지적을 재검증해 일부 수용했다. Codex는 244행도 "가격의 상한과 하한을 뒤바꿨다"고 했으나, 244행은 '직접 만들 수 있다는 압력만으로 내려가는 한도'를 말하고 245행이 그 아래로 내려가는 경우를 따로 밝히므로 그 부분은 기각했다. Codex가 근거로 든 Adobe 요금표는 403으로 받지 못해 근거에서 뺐다.

**반영 완료.** 제안 문장 그대로 두 문장으로 나눴다(반영 뒤 640~641행). 구성 1로 94행도 빠져서 "0원이 되는"과의 충돌이 함께 없어졌다.

## 구성 (글쓴이 질문)

### 1. 94행은 뒤 문장, 107행, 642행과 겹치고 표현의 강도도 맞지 않는다

**위치: 본문 94행.** "가격이 0원이 되는 소프트웨어가 늘어날 것이라고 저도 생각합니다."

같은 동의가 세 번 더 나온다. 바로 다음 95행("시장 가격이 크게 내려갈 것입니다"), 107행("가격이 내려간다는 전망에는 저도 동의하지만"), 642행("가격이 0원에 가까워지는 소프트웨어는 늘어날 것입니다")이다. 107행과 642행은 정리 문장이어서 반복이 자연스럽지만, 94행과 95행은 같은 문단 안에서 같은 말을 두 번 한다.

강도도 다르다. 94행은 "0원이 되는", 95행은 "크게 내려갈", 107행은 "내려간다는"이다. 가장 강한 94행이 수정 2에서 본 638행("0원까지 내려가지 않습니다")과 충돌한다. 94행을 빼면 이 충돌도 함께 줄어든다.

94행이 하던 일은 두 가지다. 동의한다는 표시("저도")와, 사용 가치에서 가격으로 화제를 옮기는 표시다. 앞의 것은 95행에 옮기면 된다.

수정 제안(94행 삭제, 95행):

> 요구 사항이 명확하고 시장에서 이미 답이 나와 있는 패키지 소프트웨어는 AI로 같은 기능을 다시 구현하기가 쉬워져서, 시장 가격이 크게 내려갈 것이라고 저도 생각합니다.

화제를 옮기는 표시는 구성 2의 단락 이동과 함께 해결된다.

**반영 완료.** 94행을 빼고 제안 문장을 넣었다(반영 뒤 90행).

### 2. 90~92행 단락은 절의 끝(117행 뒤)으로 옮기는 편이 낫다

**위치: 본문 90~92행.** "저는 널리 사용되는 오픈소스가 가치 있는 이유가 기능에만 있지 않다고 생각합니다. … 새로 생성한 코드는 그런 검증을 거치지 않았습니다."

지금 위치에도 이유는 있다. 87행이 "AI로 다시 작성하는 비용이 내려가면"이라고 했으므로, '그러면 다시 작성한 코드가 오픈소스를 대체하는가'라는 질문에 바로 답하는 자리다. 다만 옮기는 편이 나은 이유가 더 많다.

* 이 단락은 가격과 사용 가치의 구분(74~88행)에도, 가격 전망(94~97행)에도 속하지 않는다. 내용은 '새로 생성한 코드는 검증을 거치지 않았다'는 복제품 논거다. 그 사이에 끼어 있어서 88행의 "효용이 줄지는 않습니다"에서 94행의 가격으로 넘어가는 흐름을 끊는다. 94행이 화제 전환 문장으로 필요했던 것도 이 단락이 사이에 있기 때문이다.
* 같은 논거가 117행에 한 번 더 나온다("원래 제품이 오랜 기간 수많은 사용자의 환경에서 다듬어 온 부분까지 따라잡는 데 훨씬 오래 걸립니다"). 독자는 한 절에서 25행 간격으로 같은 주장을 두 번 만난다.
* 117행 뒤로 옮기면 그 일반론의 구체적인 사례가 된다. 절이 '검증'으로 끝나서 2절의 검증 비용 소절(151행~)과 209행("앞에서 널리 사용되는 오픈소스의 가치로 든 '오랫동안 폭넓게 검증되었다'는 점")으로 이어지기도 쉽다. 209행과 226행의 '앞에서'는 옮긴 뒤에도 맞다.

옮긴 뒤 88행과 95행은 "… 효용이 줄지는 않습니다." / "요구 사항이 명확하고 … 시장 가격이 크게 내려갈 것이라고 저도 생각합니다."로 이어진다. 효용과 가격이 바로 대비되므로 94행 같은 전환 문장이 없어도 된다.

수정 제안(90~92행을 117행 뒤로 이동, 첫 문장만 조정):

> 저는 널리 사용되는 오픈소스가 가치 있는 이유도 기능에만 있지 않다고 생각합니다.
> 수많은 사용자가 서로 다른 하드웨어, 운영체제, 데이터, 사용 방식에서 실행하면서 문제를 제보하고 고쳐 온, 오랫동안 폭넓게 검증된 소프트웨어이기 때문입니다.
> AI로 같은 기능의 코드를 생성할 수는 있어도, 새로 생성한 코드는 그런 검증을 거치지 않았습니다.

단락을 지금 자리에 두고 94행만 빼면 92행("그런 검증을 거치지 않았습니다")에서 95행("시장 가격이 크게 내려갈 것")으로 접속 없이 넘어가게 된다. 그 경우에는 94행을 두는 편이 낫다.

근거: 본문 87~97행, 113~117행, 209행, 226행 대조. 구성에 관한 Claude의 판단이다.

**반영 완료.** 단락을 절의 끝으로 옮기고 첫 문장의 "이유가"를 "이유도"로 바꿨다(반영 뒤 114~116행).

## 논리 보강

### 1. Musk가 직접 든 이득(컴파일러보다 효율적인 바이너리)에 답하지 않는다

**위치: 본문 312~314행.** "현황과 별개로, 소스 코드를 건너뛰어서 얻는 이득도 분명하지 않습니다. … 소스 코드를 건너뛰어서 줄어드는 것이 분명한 것은 컴파일 시간 정도이고"

본문이 304행에서 인용한 Cornwell의 글은 첫 문단에서 Musk의 발언을 하나 더 전한다. AI가 어떤 컴파일러보다 훨씬 효율적인 바이너리를 만들 수 있다는 것이다. 상대가 직접 든 이득이 실행 효율인데, 본문은 컴파일 시간만 다룬다. 308행의 nlc 실험도 결과로 내세우는 것은 실행 파일의 크기다(HTTP 서버 439바이트).

9차와 10차 기록은 이 발언의 원문을 확인하지 못해 한계로 남겼고, 10차 반영으로 "분명한 것은"이라는 한정이 들어갔다. 이번에 Cornwell의 글에서 발언을 확인했다. 같은 글에 답할 근거도 있다. LLM이 중간 표현을 어셈블리로 바꾼 연구(QiMeng-NeuComBack)에서 기능이 맞는 프로그램 16개 가운데 14개가 clang -O3의 결과보다 빨랐지만, 작은 함수 단위였고 기능이 맞는 비율은 x86-64에서 64%였다. nlc도 어셈블리로 만든 실행 파일이 8~9KB인 것은 대부분 링커가 넣는 정렬용 패딩 때문이라고 밝힌다.

수정 제안(312행 뒤에 추가):

> Musk는 같은 자리에서 AI가 어떤 컴파일러보다 효율적인 바이너리를 만들 수 있다고도 했습니다.
> Cornwell의 글이 소개한 연구 가운데에는 LLM이 생성한 어셈블리가 컴파일러의 최적화 결과보다 빨랐던 것도 있지만, 작은 함수 단위의 결과였고 기능이 맞게 생성된 비율은 64%였습니다.

근거: [Cornwell, Straight to Binary](https://kevincornwell.com/blog/straight-to-binary-llms-machine-code/) ("Elon Musk predicted that by the end of the year "you don't even bother doing coding," because the AI will produce the binary itself, and that "AI can create a much more efficient binary than can be done by any compiler."", "QiMeng-NeuComBack (NeurIPS 2025) has the model translate IR to assembly, acting as a compiler backend. It raised functional correctness from 44% to 64% on x86-64 and 36% to 58% on aarch64, and 14 of 16 correct x86-64 programs beat clang -O3. Real progress, on tiny functions, not whole programs."), [nlc README](https://github.com/lusob/nlc) ("The 8-9 KB of the assembly versions is mostly the padding `ld` adds to align to 4 KB pages").

소스 대조 판정. Musk의 발언은 Cornwell의 글을 거친 2차 인용이고, xAI가 X에 올린 회의 영상은 확인하지 못했다. 본문이 링크한 Reuters 기사에는 이 발언이 없다.

**반영 완료.** 본문이 링크한 Reuters 기사에는 이 발언이 없으므로 첫 문장을 "Cornwell의 글에 따르면 Musk는 같은 자리에서 …"로, 둘째 문장을 "같은 글이 소개한 연구 가운데에는 …"로 시작하게 했다. 원문이 "beat clang -O3"라고만 해서 "빨랐던"을 "앞선"으로, 64%가 x86-64의 수치라서 "x86-64에서 64%"로 고쳐 넣었다(반영 뒤 313~314행).

## 표현을 보완할 사항

### 1. '콘텐츠와 모델은 다른 고객의 데이터나 활동과 무관하다'는 범위가 넓다

**위치: 본문 104행.** "그러나 콘텐츠와 모델은 다른 고객의 데이터나 활동과 무관한데도, 코드를 복제해서는 얻을 수 없습니다."

사용자가 콘텐츠를 만드는 플랫폼에서는 콘텐츠가 다른 사용자의 활동이고, 사용자의 대화를 학습에 사용하는 모델도 있다. Roblox는 창작자 커뮤니티가 콘텐츠를 만들고, OpenAI는 개인용 서비스의 대화를 모델 학습에 사용할 수 있다고 밝힌다. 이 둘은 오히려 칼럼이 말한 aggregation에 가깝다. 논증에 필요한 범위는 '제작사가 만든 콘텐츠'와 '비공개 모델의 가중치'까지다. 11차 반영 때 Claude가 제안한 문장이다.

수정 제안:

> 그러나 제작사가 만든 콘텐츠와 비공개 모델의 가중치는 다른 고객의 활동이 없어도 가치가 있고, 코드를 복제해서는 얻을 수 없습니다.

근거: [Roblox 회사 소개](https://corp.roblox.com/) ("Join a thriving community of creators!"), [OpenAI 도움말: How your data is used to improve model performance](https://help.openai.com/en/articles/5722486-how-your-data-is-used-to-improve-model-performance) ("When you use our services for individuals (Free, Plus, Pro), we may use your content to train our models."). Codex 지적을 재검증해 수용했다. Codex가 근거로 든 Roblox 연차보고서(SEC)와 Meta 블로그는 403·400으로 받지 못해 다른 출처로 확인했다.

**반영 완료.** 제안 문장 그대로다(반영 뒤 99행).

### 2. '오픈소스는 … 이미 폭넓게 검증된 코드'는 모든 오픈소스에 해당하지 않는다

**위치: 본문 226행.** "오픈소스는 코드가 0원일 뿐 아니라 이미 폭넓게 검증된 코드인데도 그렇습니다."

폭넓게 검증된 것은 Linux와 PostgreSQL처럼 널리 사용되는 프로젝트다. 90행은 "널리 사용되는 오픈소스"로 한정했는데 226행에는 그 한정이 없다.

수정 제안:

> Linux와 PostgreSQL은 코드가 0원일 뿐 아니라 이미 폭넓게 검증된 코드인데도 그렇습니다.

근거: 본문 90행 대조. Codex 지적을 수용했다.

**반영 완료.** 제안 문장 그대로다(반영 뒤 226행).

### 3. 복제품에도 원래 제품의 동작을 확인해서 맞추는 비용은 든다

**위치: 본문 147행.** "그런데 복제품의 개발 비용에는 무엇을 만들어야 하는지를 찾는 비용이 들어 있지 않습니다."

원래 제품이 덜어 주는 것은 무엇을 만들지 처음 찾아내는 비용이다. 원래 제품이 문서로 밝히지 않은 세부 동작을 확인해서 맞추는 비용은 복제품에도 든다. 본문도 117행(따라잡는 데 걸리는 시간)과 552행(GCC를 정답을 아는 비교 대상으로 사용)에서 그 작업을 인정한다. ReactOS는 Windows 호환을 확인하려고 테스트를 Windows Server 2003부터 Windows 10까지 여러 버전에서 실행한다. 8차 반영 때 Claude가 제안한 문장이다.

수정 제안:

> 그런데 복제품의 개발 비용에는 무엇을 만들어야 하는지를 처음 찾아내는 비용이 들어 있지 않습니다.
> 원래 제품이 이미 찾아냈기 때문입니다.
> 복제품을 만드는 쪽은 원래 제품의 동작을 확인해서 맞추면 됩니다.

근거: [ReactOS, Progress update: fixing the ReactOS test suite](https://reactos.org/blogs/cbialorucki-tests-2/) ("These fixes were tested against the latest versions of Windows Server 2003, Windows Vista, Windows 7, Windows 8.1, and Windows 10 build 1607"), 본문 117행, 552행. Codex 지적을 재검증해 수용했다. Brooks와 North가 요구사항 분석의 비용 비중을 측정한 것은 아니라는 Codex의 지적은 131~135행이 "저는 … 생각합니다"로 의견임을 밝혔으므로 기각했다.

**반영 완료.** 제안 문장 그대로다(반영 뒤 146~148행).

### 4. 판정 기준을 '프로그래밍 언어로 작성한 테스트'로 한정하면 실행 가능한 명세가 빠진다

**위치: 본문 505행.** "그 판정 기준은 자연어 문서가 아니라 프로그래밍 언어로 작성한 테스트입니다."

Cucumber의 Gherkin은 기대 결과를 구조화한 자연어(`Then`)로 기록하고, 프로그래밍 언어로 작성한 step definition이 실제 결과와 비교한다. 기대 결과가 기록된 곳은 사람이 읽는 문서다. 본문의 논지에 필요한 것은 '프로그래밍 언어'가 아니라 '실행해서 비교할 수 있다'는 조건이다. 502행도 "실행 가능한 형태로 정의한 테스트"라고 표현한다. 482행("그 기준이 테스트 코드입니다")과 639행("판정하는 기준이 자연어 문서가 아니라 테스트 코드")은 '테스트 코드'라는 말이 step definition까지 포함하므로 그대로 두어도 된다.

수정 제안:

> 그 판정 기준은 사람마다 다르게 해석할 수 있는 자연어 문서가 아니라, 기대 결과를 실행해서 비교할 수 있게 기록한 테스트입니다.

근거: [Cucumber Gherkin Reference](https://cucumber.io/docs/gherkin/reference/) ("Then steps are used to describe an expected outcome, or result. The step definition of a Then step should use an assertion to compare the actual outcome … to the expected outcome", "As a whole, your examples are an executable specification of the system."), [Step definitions](https://cucumber.io/docs/cucumber/step-definitions/) ("A Step Definition is a method with an expression that links it to one or more Gherkin steps."). Codex 지적을 일부 수용했다. 논지를 바꾸는 지적은 아니므로 판단에 맡긴다.

**반영 완료.** 제안 문장 그대로다(반영 뒤 507행).

### 5. 인용문의 "we are entering"은 대본에서 "we're entering"이다

**위치: 본문 166행.** 인용문은 "And really, we are entering a golden age"인데, AI Engineer 사이트의 대본은 "And really, we're entering a golden age"다. 나머지는 글자 단위로 같다. 대본이 자동 자막 수준이어서 어느 쪽이 실제 발음인지는 확정하지 못했다. 영상을 듣고 옮긴 것이 아니라면 대본에 맞춘다.

근거: [All Code Is Slop (Except Mine) 발표 페이지](https://ai.engineer/talks/O_zcc6Xl12g-all-code-is-slop-except-mine)의 대본 12분 23초~12분 55초.

**반영 완료.** 대본에 맞춰 "we're entering"으로 고쳤다(반영 뒤 166행). 실제 발음은 확인하지 못했으므로, 글쓴이가 영상을 듣고 옮긴 문장이었다면 되돌린다.

## 확인한 사항

| 주장 | 판정 | 근거 |
|---|---|---|
| 14행: 2026년 10월 네이버 D2 기고, "공감하기 어렵다" | **확인.** 게시일 2026.10.27, "저는 이런 주장들에 공감하기 어렵습니다" | [D2](https://d2.naver.com/helloworld/1975819) |
| 46~56행, 99행, 114~115행, 218행, 236~237행: InfoWorld 칼럼의 인용문, 네트워크 효과 결론, 사업 모델 하나, Photoshop 복제와 1~2주, 석 달, 오픈소스나 프롬프트, 1억 1번째 고객 | **확인.** 2026-10-14 게재. 인용문은 글자 단위로 같다. "I give it another week or two", "another model will three months from now", "your 100,000,001st customer", "The rest will be open source or prompts" | [InfoWorld](https://www.infoworld.com/article/4234704/the-value-of-software-is-approaching-zero.html) |
| 58~65행, 70행, 105행: Leonis Capital 2025년 4월, 저자 3명, 인용문, 기업 가치 평가, 업무 통합·규제·독점 데이터 | **확인.** 2025-04-22. "Verticalized AI companies enjoy moats from deep workflow integration, regulation and compliance, and proprietary data advantages" | [Leonis Capital](https://www.leoniscap.com/research/zero-or-hero-a-technical-framework-for-valuing-ai-companies-(part-ii-ai-applications)) |
| 67~72행: 칼럼이 0달러에 가까워진다고 한 것은 가격 | **확인.** Codex 지적(가격이 아니라 지불 의사), 재검증 결과 기각. 67행이 "돈을 낼 이유"라고 밝혔고 69행은 "이 구분으로 보면"으로 범위를 한정했다 | 본문 대조 |
| 80행: 2022년 Azure 고객 컴퓨트 코어의 60% 초과가 Linux | **확인.** 2022-02-07. "more than 60 percent of Azure customer compute cores are Linux-based" | [Azure 블로그](https://azure.microsoft.com/en-us/blog/learn-how-open-source-plays-a-key-role-in-microsoft-s-cloud-strategy-with-inside-azure-for-it/) |
| 83~87행: HBS 워킹 페이퍼 41억 5천만 달러, 8조 8천억 달러, 3.5배, 운영체제 제외, 줄 수를 인건비로 환산 | **확인.** 초록과 본문 PDF. "does not include operating systems", COCOMO II와 임금 자료. Codex 지적(COCOMO 가정을 고정하면 추정치가 그대로), 기각. "같은 방식"은 대체 비용으로 추정하는 방식이라는 뜻이고 2차·6차·9차 기록에서 다룬 문장이다 | [HBS](https://www.hbs.edu/faculty/Pages/item.aspx?num=65230) |
| 97행, 229~234행: TechCrunch 2026-03-01, Abdirahman, Lex Zhao, Aaron Holiday, 2월 초 급락 | **확인.** "Even if they do not take the build route, this creates downward pressure on contracts", "the build versus buy decision is shifting toward build", "enterprises will always need software that meets compliance regulations, supports audits, manages workflow, and offers durability" | [TechCrunch](https://techcrunch.com/2026/03/01/saas-in-saas-out-heres-whats-driving-the-saaspocalypse/) |
| 121~123행: Amodei, 2026년 다보스 WSJ 인터뷰, 거의 무료, 수백만 사용자 전제, 몇 센트 | **확인.** 2026-01-20 게시. 자막 5분 32초~5분 54초 | [WSJ 영상](https://www.youtube.com/watch?v=K7F6ohcBJus) |
| 137행, 142행: Brooks 1987, 가장 어려운 부분, 요구사항을 끌어내고 다듬는 일, 빠른 시제품 | **확인.** "The hardest single part …", "it is really impossible for a client, even working with a software engineer, to specify completely, precisely, and correctly …" | [No Silver Bullet](https://www.rbvi.ucsf.edu/Outreach/pc204/NoSilverBullet.html) |
| 138행: Dan North 2010, Ashley Johnson, 1/2~1/4, 무지 | **확인.** 2010-08-30. "Ignorance is the single greatest impediment to throughput" | [dannorth.net](https://dannorth.net/blog/introducing-deliberate-discovery/) |
| 139행: Brandolini 2017 Codemotion Rome | **확인.** 94번 슬라이드 "Software development is a learning process Working code is a side effect". SlideShare가 직접 요청을 막아 Wayback Machine 보관본으로 봤다 | [SlideShare](https://www.slideshare.net/slideshow/chasing-elephants-alberto-brandolini-codemotion-rome-2017/74316738) |
| 158~159행, 303행, 607~608행, 624행: Lauren Tan, SpaceXSI, 지난달 PR 3,000개, 토큰 대부분이 검증, lint 규칙, 정원 가꾸기 | **확인.** 영상 게시 2026-11-14. "I shipped 3,000 pull requests to production", "most of my token usage goes to verification", "start with a lint rule to prevent new occurrences of anti-patterns and then clean up those old patterns", "the job of being a software engineer is kind of becoming like gardening". 70%는 Cindy의 수치이고 본문은 Tan 자신의 "대부분"만 인용했다(5차·9차 기록의 한계 해소) | [발표 페이지](https://ai.engineer/talks/O_zcc6Xl12g-all-code-is-slop-except-mine) |
| 190행, 612행: 20×4×10=800가지, 15분은 30초의 30배 | **확인.** 계산 | |
| 202~205행: 텍스처 18장, Linux Chrome 32장, Windows D3D11 경로 16장, Android에서 GPU 프로세스 종료 | **확인.** 게임 저장소 기록과 ANGLE 소스(`D3D11_COMMONSHADER_SAMPLER_SLOT_COUNT`). Codex 지적(프래그먼트 단계의 한도라고 밝혀야 한다), 기각. 204행이 "셰이더 하나가"로 한정했고 203행은 원인을 추정으로 표현했다 | 게임 저장소 `TECH_NOTE.md` 544~549행, `web/src/main.js` 266~267행, [ANGLE](https://github.com/google/angle/blob/main/src/libANGLE/renderer/d3d/d3d11/renderer11_utils.cpp) |
| 220~224행: RHEL 구독, Amazon RDS for PostgreSQL이 맡는 일 | **확인.** "manages … PostgreSQL software installation and upgrades, storage management, replication for high availability and read throughput, and backups for disaster recovery" | [Amazon RDS](https://aws.amazon.com/rds/postgresql/), [Red Hat](https://www.redhat.com/en/about/value-of-subscription) |
| 238~241행: 운영 비용을 나누는 이득이 칼럼의 기준을 통과 | **확인.** Codex 지적(규모의 경제가 고객의 이득으로 자동 전환되지 않는다), 기각. 고객이 혼자라면 운영 비용 전부를 그 고객에게서 회수해야 하므로 칼럼의 기준(혼자일 때와 비교)으로는 이득이 성립한다 | 본문 대조 |
| 244~245행: 직접 만들 수 있다는 압력만으로 내려가는 한도 | **확인.** Codex 지적(상한과 하한을 뒤바꿨다), 기각. 수정 2 참고 | 본문 대조 |
| 275~286행, 346~347행: spec-kit 인용문, 유지보수와 디버깅의 정의, 운영 병목이 비기능 요구 사항이 됨 | **확인.** 인용문은 글자 단위로 같다. "maintaining software means evolving specifications", "Performance bottlenecks become new non-functional requirements" | [spec-driven.md](https://github.com/github/spec-kit/blob/main/spec-driven.md) |
| 286행, 447~454행: Böckeler 2025, Tessl 비공개 베타, DO NOT EDIT 주석, MDD와의 유사성, 일대일 대응, 비결정성 | **확인.** 2025-10-15. Codex 지적(스펙을 기준으로 삼는 것, 코드를 고치지 않는 것, 코드를 보관하지 않는 것은 별개), 기각. 287행이 검토 대상을 강한 형태로 한정했고 572행이 생성 결과를 저장하는 경우를 따로 다룬다 | [Böckeler](https://martinfowler.com/articles/exploring-gen-ai/sdd-3-tools.html) |
| 292~298행: Musk, 2026년 2월 xAI 전체 회의, 인용문 | **확인.** 2026-02-12 기사. 인용문은 글자 단위로 같다 | [Malay Mail(Reuters)](https://www.malaymail.com/news/money/2026/02/12/musk-overhauls-xai-leadership-after-spacex-merger-ahead-of-planned-megaipo/209006) |
| 304~305행: Cornwell 2026년 9월, 최적화 단계 선택, 중간 표현을 어셈블리로, 낮은 컴파일 성공률 | **확인.** 2026-09-21. "it predicts optimization passes and lets the compiler apply them", "can emit assembly, but with low compilation success rates". Codex 지적(원 논문의 지표는 정답 검증까지 포함한 success@1), 기각. 본문은 Cornwell의 요약을 전하는 문장이다 | [Cornwell](https://kevincornwell.com/blog/straight-to-binary-llms-machine-code/) |
| 308~309행: nlc, 439바이트 HTTP 서버, 다섯 번 가운데 두 번 | **확인.** 표의 HTTP server · Raw bytes 칸 2/5 | [nlc](https://github.com/lusob/nlc) |
| 343~344행: Design2Code, 정적 화면, 요소 재현과 레이아웃의 한계 | **확인.** "models mostly lag in recalling visual elements from the input webpages and generating correct layout designs", NAACL 2025 | [arXiv](https://arxiv.org/abs/2403.03163) |
| 349행: 성능 테스트는 운영 환경과 같은 데이터 분포가 있어야 의미가 있다 | **확인.** Codex 지적('같은'은 과하다), 기각. PostgreSQL 문서도 "Use real data for experimentation"이라고 한다. '같은'을 '비슷한'으로 바꾸면 더 정확하다 | [PostgreSQL 18: Examining Index Usage](https://www.postgresql.org/docs/18/indexes-examine.html) |
| 368행: O'Connor v. Oakhurst Dairy, 2017, 모호하다는 판단 | **확인.** 2017-03-13. "we conclude that the exemption's scope is actually not so clear" | [판결문](https://media.ca1.uscourts.gov/pdf.opinions/16-1901P-01A.pdf) |
| 371~374행, 381~389행: RFC 2119(1997)의 SHOULD와 6절, RFC 8174(2017), ABNF, RFC 6410의 승격 조건, STE의 약 900 단어와 53개 규칙 | **확인.** 각 원문과 대조. Codex 지적(RFC 2119 6절은 피해 제한도 든다, 390행에도 '주고받은 범위' 단서가 필요하다), 기각. 383행의 요약은 6절의 문장과 맞고 388행에 단서가 있다 | [RFC 2119](https://www.rfc-editor.org/rfc/rfc2119), [RFC 8174](https://www.rfc-editor.org/rfc/rfc8174), [RFC 6410](https://www.rfc-editor.org/rfc/rfc6410), [ASD-STE100](https://asd-ste100.org/about_STE.html) |
| 392~398행: Dijkstra EWD667, 1970년대 후반, 인용문 | **확인.** 인용문은 글자 단위로 같다. EWD 목록에서 1978년 4월의 EWD665 바로 뒤다 | [EWD667](https://www.cs.utexas.edu/~EWD/transcriptions/EWD06xx/EWD667.html) |
| 425~436행: Fowler 2004 MDA 인용문, 2008 MDSD | **확인.** 2004-02-02, 2008-07-14. 인용문은 글자 단위로 같다. "I don't agree with that argument", "source control is the canonical example" | [MDA](https://martinfowler.com/bliki/ModelDrivenArchitecture.html), [MDSD](https://martinfowler.com/bliki/ModelDrivenSoftwareDevelopment.html) |
| 439~444행: MDE 연구, 450명·22명, 27% 손실~800% 향상, 20~30%, 인증 비용 8배 | **확인.** "code certification costs rose by a factor of eight" | [InfoQ 전재](https://www.infoq.com/articles/the-state-of-practice-in-model-driven-engineering) |
| 456~468행: Kent Beck의 LinkedIn 글, Fowler가 덧붙인 생각 | **확인.** 2026-01-08. 인용문은 글자 단위로 같고 링크가 LinkedIn 게시물을 가리킨다 | [Fragments](https://martinfowler.com/fragments/2026-01-08.html) |
| 469행: 배움이 가장 먼저 기록되는 곳은 코드 | **확인.** Codex 지적(언제나 코드에 먼저 기록되지는 않는다), 기각. 7차·10차 기록에서 다룬 문장이고, "구현하는 동안 배우는 것"이라는 조건이 붙어 있다 | 본문 대조 |
| 509~517행, 549~556행, 615행: Carlini 2026년 2월, 에이전트 16개, 10만 줄, 2만 달러 가까이, 인용문, GCC torture test, GCC 비교, 1%·10% 옵션 | **확인.** 2026-02-05. 인용문은 글자 단위로 같다. "a total cost just under $20,000", "use GCC as an online known-good compiler oracle", "a default --fast option that runs a 1% or 10% random sample" | [Anthropic](https://www.anthropic.com/research/building-c-compiler) |
| 533~542행: Optiver 2026년 7월, David Meyer, 다음 문장 | **확인.** 2026-07-08. "Software still needs architecture, testing, governance and maintenance, of course." | [Optiver](https://www.optiver.com/in-exchange/beyond-ai-models-databricks-and-optiver-on-the-future-of-enterprise-ai/) |
| 563~569행: Fowler 2025 인용문 | **확인.** 2025-06-24. 인용문은 글자 단위로 같다 | [Fowler](https://martinfowler.com/articles/2025-nature-abstraction.html) |
| 573~586행: 컴파일과 LLM 생성의 비교 | **확인.** Codex 지적(미지정 평가 순서, 재현 가능한 빌드, 호스팅 빌드 요금), 기각. 573행이 "언어 사양이 정의한 동작"으로 한정했고 582행은 개발자의 체감을 말한다 | 본문 대조 |
| 635~650행: 생산 비용이 내려간 만큼 개발 비용도 내려간다, 모델이 좋아져도 같은 속도로 줄지 않는 비용 | **확인.** Codex 지적(비용의 단위가 섞였다, 어떤 비용이 얼마나 줄지 단정할 근거가 부족하다), 기각. 본문은 "같은 속도로 줄지 않는", "그만큼 줄지 않습니다"로 한정했다 | 본문 대조 |
| 656행: AI의 도움으로 작성한 리만 가설 증명, 검증 | **확인.** 링크한 공동 성명은 검증만 밝히고, AI의 도움은 Alpöge의 발표문에 있다("I believe I have, working with Claude, discovered a proof of the Riemann Hypothesis"). 발표문 링크를 걸자는 5차 제안은 글쓴이가 반영하지 않았으므로 다시 내지 않았다 | [공동 성명](https://leanprover-community.github.io/blog/posts/riemann-hypothesis/), [발표문](https://alpo.ge/remark.pdf) |
| 661~667행: 탑건: 매버릭(2022) 대사, 영상 | **확인.** 영상 자막과 글자 단위로 같다 | [YouTube](https://www.youtube.com/watch?v=JZ2Q1SmXCxY) |
| 참고 자료: Keon Kim(2026), CNBC-TV18(2026), Design2Code(Chenglei Si 외), RFC 저자와 연도, Ed Burns(2008), 번역서(김도균, 정보문화사, 2010), nlc(2026) | **확인.** 각 페이지의 제목·날짜·저자. CNBC-TV18 영상은 2026-04-28 게시, "The value of code has never been higher". nlc 저장소는 2026-10-02 생성 | 각 링크 |

## 한계

- **번역서의 쪽수와 문구(491행, 498행):** 「세상을 뒤흔든 프로그래머들의 비밀」 67쪽과 327쪽의 인용문은 책을 구하지 못해 대조하지 못했다. 서지 정보만 확인했다. Codex도 원서 미리보기로는 확인하지 못했다고 밝혔다.
- **Stratechery(참고 자료):** HTTP 429로 받지 못했다. 2026-12-06 1차 기록의 확인에 기댄다.
- **Lauren Tan 발표의 자막:** YouTube 자막은 HTTP 429로 받지 못했고 AI Engineer 사이트의 대본으로 확인했다. 이 대본은 자동 자막 수준이어서 표현 보완 5의 "we're"가 실제 발음인지는 확정하지 못했다.
- **Musk의 '더 효율적인 바이너리' 발언:** Cornwell의 글을 거친 2차 인용으로만 확인했다.
- **Codex가 든 근거 가운데 받지 못한 것:** Adobe 요금표(403), Roblox 연차보고서(403), Meta 블로그(400), Varian의 논문과 METR·Copilot 실험(받지 않음). 이 출처에만 기대는 지적은 수용하지 않았고, 수용한 지적은 본문 대조나 다른 출처로 확인했다.
- **Claude의 판단:** 구성 1과 2, 수정 2의 수정 제안 문장, 표의 '기각' 사유는 출처가 직접 말한 내용이 아니라 본문 대조에 따른 Claude의 판단이다. 표현 보완 1과 3의 대상 문장은 이전 검증에서 Claude가 제안한 문장이다.

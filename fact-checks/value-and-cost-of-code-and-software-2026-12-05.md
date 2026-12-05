# 코드와 소프트웨어의 가치와 비용: '0원이 된다'는 네 가지 주장 사실 관계 검증 — 2026-12-05

- 대상: [value-and-cost-of-code-and-software.adoc](../src/content/value-and-cost-of-code-and-software.adoc). 검증 당시의 제목은 "코드 생산 비용과 소프트웨어의 가치", 파일명은 `cost-of-code-and-value-of-software.adoc`였다.
- 검토 기준 커밋: `a810d6903cc806efc775d37bcd4c76a781525357` (미커밋 변경 포함. 대상 글은 아직 커밋되지 않은 새 파일이다)
- 이전 기록: 없음
- 범위: 글 전체. 영어 인용문 다섯 개(Optiver, Leonis Capital, Dijkstra, Anthropic, 영화 대사), 번역서 인용 두 개, 수치(오픈소스 가치 추정, WebGL 2 텍스처 유닛 최소치, 이미지 토큰, C 컴파일러 실험의 비용), 판결과 서지 정보, 게임 개발 사례의 사실 관계, 논리 전개를 봤다.
- 방법: Codex 작업(`task`, 글 전체 대상)으로 의심 지점을 모은 뒤, Claude가 원문을 curl로 받아 태그를 벗기고 인용문을 글자 단위로 대조했다. PDF(판결문, 하버드 워킹 페이퍼, OpenGL ES 3.0 규격)는 pdftotext로 풀었다. 게임 사례는 게임 저장소의 `TECH_NOTE.md`, 소스 주석, 커밋 메시지, 이슈 #190·#227과 대조했다. 실행 재현은 하지 않았다(소스 대조 판정).
- 결과: **우선 수정할 사항 4건, 표현을 보완할 사항 16건.** 영어 인용문은 모두 원문과 맞는다. 네 가지 주장을 나눠 반박하는 구성과 "가격과 가치는 다르다", "검증 비용은 남는다"는 중심 논지는 타당하다. 고칠 곳은 게임 사례에서 기록보다 넓게 쓴 문장, Leonis 글의 요약, 오픈소스 가치 추정에 운영체제가 빠져 있다는 단서였다.
- 반영 상태: **20건 모두 본문에 반영함.** 글이 처음 커밋될 때 반영한 본문과 이 기록을 같은 커밋에 담았다. 항목마다 반영한 문장을 적었다. 검증 뒤에 글쓴이 요청으로 추가된 내용은 맨 아래 "검증 뒤 추가된 내용"에 따로 정리했다.
- 행 번호: 항목 제목의 "검토 판본 N행"은 Codex와 Claude가 검토한 204행 판본 기준이고, "현재 N행"은 반영과 추가를 마친 245행 판본(커밋 `f21b41e`) 기준이다. 그 뒤 "추가 조사"의 내용이 들어가면서 지금 파일의 행 번호는 이와 다르다.

## 우선 수정할 사항

### 1. Android 폰의 그림자 문제를 기록보다 넓게, 다른 증상으로 서술함

**위치: 검토 판본 79행, 현재 95행.** "실시간 그림자를 그리는 단계에서 일부 폰의 GPU 드라이버가 죽어 화면이 멈췄습니다"라고 썼다.

게임 저장소의 기록은 한 기종에서 확인된 일이고 증상도 다르다. `web/src/main.js`의 주석은 Pixel 10(PowerVR)에서 그림자 패스가 드라이버 함수의 SIGSEGV로 Chrome의 GPU 프로세스를 죽이고, WebGL 컨텍스트를 잃어 흰 화면이 된다고 적는다. "일부 폰"은 확인된 범위보다 넓고, "화면이 멈췄다"는 증상과 다르다.

근거: 게임 저장소 `web/src/main.js` 266~268행 주석("On a Pixel 10 (PowerVR DXT) the shadow pass crashes Chrome's GPU process (SIGSEGV in the driver's LoadTextureState -> WebGL context lost -> white screen)"), `web/src/bakedshadow.js` 6행, 커밋 `696f7f4c`.

소스 대조 판정. Claude가 찾았고 Codex 지적 3번도 같은 내용이다.

**반영 완료.**

> 테스트용 Pixel 폰에서 실시간 그림자를 그리는 단계가 GPU 드라이버 안에서 오류를 일으켜 Chrome의 GPU 프로세스가 죽었고, 화면이 하얗게 변했습니다. 그래서 폰에서는 실시간 그림자를 끄고 미리 계산해 둔 그림자 이미지를 적용합니다.

### 2. Leonis Capital 글이 가치의 소멸을 말하지 않는다고 요약함

**위치: 검토 판본 51행, 현재 53행.** "두 글 모두 소프트웨어의 가치가 없어진다고 말하지는 않습니다"라고 썼다.

Leonis 글은 부제가 "Why Vertical AI Apps Will Survive (But Horizontal Ones Might Collapse to Zero)"이고, 본문에서 1편의 "zero-value threshold"를 가리켜 그 선을 넘으면 기반 모델이나 애플리케이션의 가치가 0으로 떨어진다고 쓴다. 소프트웨어 전체의 효용이 사라진다는 주장은 아니지만, 특정 애플리케이션의 가치가 0이 될 수 있다는 말은 한다.

근거: [Leonis Capital, Zero or hero (Part II)](https://www.leoniscap.com/research/zero-or-hero-a-technical-framework-for-valuing-ai-companies-(part-ii-ai-applications)) ("we introduced the "zero-value threshold" principle, where if crossed, the value of a foundation model or application collapses to zero").

소스 대조 판정. Claude가 찾았고 Codex도 같은 지적을 했다.

**반영 완료.**

> Optiver의 글은 소프트웨어의 가치가 없어진다고 말하지 않습니다. Leonis Capital의 글은 기반 모델에 기능을 흡수당하는 AI 애플리케이션의 가치가 0으로 떨어질 수 있다고 분석하지만, 이는 경쟁 우위를 잃은 회사의 기업 가치를 평가한 것이고 소프트웨어를 사용해서 얻는 효용이 사라진다는 뜻은 아닙니다.

### 3. 오픈소스 가치 추정에 운영체제가 빠져 있다는 단서가 없음

**위치: 검토 판본 59행, 현재 61행.** Linux 사례 바로 뒤에 "오픈소스 전체로 넓혀서 그 가치를 추정한 연구"로 하버드 워킹 페이퍼의 수치를 소개했다.

세 수치(41억 5천만 달러, 8조 8천억 달러, 3.5배)는 초록과 맞다. 그런데 연구진은 데이터에 운영체제가 들어 있지 않아서 가치를 낮게 추정했다고 밝힌다. 단서 없이 Linux 사례 뒤에 두면 이 수치가 Linux 커널의 가치를 포함한 것으로 읽힌다. 3.5배는 2020년 소프트웨어 지출 추정액 3.4조 달러에 8.8조 달러를 더한 12.2조 달러와 비교한 값이다.

근거: [The Value of Open Source Software (HBS Working Paper 24-038)](https://www.hbs.edu/ris/Publication%20Files/24-038_51f8444f-502c-4139-8bf2-56eb4b65c58a.pdf) ("we underestimate the value since our data, e.g., does not include operating systems, which are a substantial omitted category of OSS").

소스 대조 판정. Codex 지적을 Claude가 PDF에서 재검증해 채택했다.

**반영 완료.** 첫 문장을 "널리 사용되는 오픈소스 소프트웨어의 가치를 추정한 연구도 있습니다."로 바꾸고 다음 문장을 덧붙였다.

> 이 추정의 표본에는 운영체제가 빠져 있어서 Linux 커널의 가치는 포함되지 않았고, 연구진은 그만큼 실제 가치보다 낮게 추정했다고 밝힙니다.

### 4. 텍스처 수 문제를 "Windows에서만"으로 쓰고 원인을 단정함

**위치: 검토 판본 73행(절 제목)·77행, 현재 89행·93행.** 절 제목이 "Windows와 Android의 Chrome에서만 나타난 문제"였고, 본문은 "이 증상과 맞는 원인은 텍스처 수였습니다"라고 썼다.

게임 저장소의 커밋 `8e51c9c2`와 `TECH_NOTE.md`는 텍스처를 16장까지만 허용하는 환경으로 Windows의 ANGLE D3D11 외에 Metal과 Android 다수를 함께 든다. Windows에서만 생기는 문제가 아니다. 또 Windows 제보는 "이 모습과 맞습니다"라고만 적혀 있고, 글쓴이에게 Windows 장비가 없어 재현하지 못했다(커밋 `261a036c`). 제보한 PC의 한도 조회값이나 링크 오류 로그도 없다. 원인은 유력한 추정이다.

재검증 과정에서 본문을 보강할 근거도 확인했다. ANGLE의 D3D11 렌더러는 프래그먼트 셰이더의 텍스처 유닛 수를 `D3D11_COMMONSHADER_SAMPLER_SLOT_COUNT`로 정하고, 이 값은 16이다. 그래픽 카드 성능과 관계없이 16장이므로 RTX 4090에서도 생길 수 있다.

근거: [OpenGL ES 3.0 규격 표 6.31~6.33](https://registry.khronos.org/OpenGL/specs/es/3.0/es_spec_3.0.pdf)(`MAX_TEXTURE_IMAGE_UNITS` 최소 16, `MAX_COMBINED_TEXTURE_IMAGE_UNITS` 최소 32), [ANGLE renderer11_utils.cpp](https://github.com/google/angle/blob/main/src/libANGLE/renderer/d3d/d3d11/renderer11_utils.cpp)(`GetMaximumPixelTextureUnits`), [Direct3D 11 리소스 한도](https://learn.microsoft.com/en-us/windows/win32/direct3d11/overviews-direct3d-11-resources-limits)(sampler slots 16), [ANGLE README](https://github.com/google/angle/blob/main/README.md)("default WebGL backend for both Google Chrome and Mozilla Firefox on Windows platforms"). 게임 저장소 이슈 #227, 커밋 `04acea63`(데스크톱 18 → 15장, 폰 17 → 14장).

소스 대조 판정.

**반영 완료.** 절 제목을 "개발 장비에서는 드러나지 않은 Windows와 Android Chrome의 문제"로 바꾸고 문단을 다음과 같이 고쳤다.

> 제가 원인으로 판단한 것은 셰이더가 읽는 텍스처의 수입니다. 땅을 그리는 셰이더가 텍스처를 18장 읽었는데, WebGL 2가 프래그먼트 셰이더에 보장하는 최소치는 16장입니다. Windows의 Chrome은 WebGL을 Direct3D 11로 변환해 실행하고, 이 경로는 그래픽 카드의 성능과 관계없이 16장까지만 허용합니다. (중략) 저에게는 Windows 장비가 없어서 직접 재현하지는 못했고, 제보된 증상이 이 원인으로 설명된다는 점을 근거로 판단했습니다.

## 표현을 보완할 사항

### 1. 헤드리스 측정과 폰 측정의 지표를 구분하지 않음

**위치: 검토 판본 79행, 현재 95행.** "그리기 호출 수를 줄인 변경이 PC의 헤드리스 브라우저에서는 개선으로 측정됐는데"라고 썼다.

이슈 #190의 기록은 "헤드리스에서는 draw call 이 줄고 화면이 같아 좋아 보였지만, 폰에서는 출발 자리 · 정문이 30 → 22 fps 로 느려졌습니다"이다. 헤드리스에서 확인한 것은 그리기 호출 수의 감소이고, 폰에서 잰 것은 프레임률이다. 원인은 변경 두 가지였고 둘 다 되돌렸다(커밋 `316fe10f`, `f4967e90`). 30 → 22fps 수치는 기록과 맞다.

**반영 완료.**

> 그리기 호출(draw call) 수를 줄이는 변경 두 가지는 PC의 헤드리스 브라우저에서 호출 수가 줄고 화면도 같아서 개선으로 보였습니다. 그런데 실제 폰에서 변경 전후의 빌드를 번갈아 재 보니 초당 30프레임이 22프레임으로 떨어져서 두 변경을 되돌렸습니다.

### 2. 저장소 기록으로 뒷받침할 수 없는 시간 비교

**위치: 검토 판본 81행, 현재 97행.** "고치는 코드를 쓰는 일보다 문제가 있다는 사실을 알아내고 고친 결과를 그 환경에서 다시 확인하는 일에 시간이 더 들었습니다"는 Claude가 초안에서 쓴 요약이고, 기록으로 비교할 수 없다. 기록에 있는 사실(폰의 측정값이 온도에 따라 달라져 번갈아 재야 했다는 것)로 바꿨다. 이슈 #190 댓글에 배터리 온도와 번갈아 잰 순서가 적혀 있다.

**반영 완료.**

> 폰의 측정값은 기기 온도에 따라서도 달라져서, 변경 전후의 빌드를 번갈아 여러 번 잰 값끼리 비교해야 했습니다.

### 3. "클라우드 서버의 다수"에 출처가 없음

**위치: 검토 판본 57행, 현재 59행.** Android의 커널이 Linux LTS 커널을 기반으로 한다는 것은 AOSP 문서로 확인했다. "클라우드 서버의 다수"는 사업자, 시점, 분모가 없는 표현이었다. Codex가 제시한 Microsoft의 수치를 원문에서 확인해 그 수치로 바꿨다.

근거: [Android 커널 문서](https://source.android.com/docs/core/architecture/kernel)("The Android kernel is based on an upstream Linux Long Term Supported (LTS) kernel"), [Microsoft Azure 블로그, 2022-02-07](https://azure.microsoft.com/en-us/blog/learn-how-open-source-plays-a-key-role-in-microsoft-s-cloud-strategy-with-inside-azure-for-it/)("more than 60 percent of Azure customer compute cores are Linux-based"), [Linux 커널 라이선스 규칙](https://www.kernel.org/doc/html/latest/process/license-rules.html)(GPL-2.0).

**반영 완료.**

> 가격이 0원인 이 커널을 기반으로 Android의 커널이 만들어졌습니다. Microsoft는 2022년에 Azure 고객이 사용하는 컴퓨트 코어의 60% 이상이 Linux 기반이라고 밝혔습니다.

### 4. RHEL 구독의 대가를 기술 지원으로 일괄 설명함

**위치: 검토 판본 61행, 현재 63행.** Red Hat의 구독 안내에는 기술 지원이 없는 self-support 상품이 있다. 구독으로 얻는 것은 "technical support, security patches, product upgrades"와 파트너 생태계로 나열된다.

근거: [Red Hat Enterprise Linux subscription guide](https://www.redhat.com/en/resources/red-hat-enterprise-linux-subscription-guide)("Self-support subscriptions: Do not include Red Hat customer support").

**반영 완료.** Codex 지적, 재검증 후 채택.

> 구독에는 테스트를 거친 보안 패치와 제품 업그레이드가 들어 있고, 상품에 따라 기술 지원이 더해집니다.

### 5. 인용은 "0으로 간다"인데 표와 결론은 "0이다"

**위치: 검토 판본 16~33행과 결론, 현재 33행(신설).** 인용한 발언은 전망이고, 지금 토큰과 시간이 든다는 사실만으로는 전망을 반박할 수 없다. 글이 무엇을 반박하는지 밝히는 문단을 넣었다. 4절에서 코드 생성 비용과 검증 비용을 다시 섞지 않도록 현재 191행도 "여기까지는 코드를 생성하는 데만 드는 비용이고, 운영 환경에서 잘 돌아가는 코드를 얻으려면 앞에서 본 검증 비용이 그 위에 더해집니다."로 고쳤다.

**반영 완료.** Codex 지적을 채택했다.

> 실제 발언도 '0으로 간다', '0으로 수렴한다'처럼 전망의 형태가 많습니다. 이 글은 먼 미래의 전망이 틀렸다고 주장하지 않습니다. 지금 그 값을 0원으로 취급해도 되는지를 사례와 수치로 확인합니다.

### 6. 확인한 범위보다 넓은 "대부분"과 전파 경위

**위치: 검토 판본 12·33·51행, 현재 12·35·53행.** "출처를 확인할 수 있는 발언은 대부분"은 글쓴이가 모은 자료 안에서만 성립한다. "이 말이 옮겨지면서 … 범위가 넓어진 주장도 들립니다"도 전파 경위를 보인 자료가 없다.

**반영 완료.** "제가 출처를 확인한 발언은", "범위가 더 넓은 주장도 접하게 됩니다", "말을 자주 접합니다"로 바꿨다.

### 7. 가격 하락을 Leonis의 분석처럼 서술함

**위치: 검토 판본 55행, 현재 57행.** Leonis 글이 말한 것은 기능을 따라잡기 쉬워지고 단일 기능으로 경쟁 우위를 쌓기 어려워진다는 데까지다. 가격 하락은 거기서 한 걸음 더 나간 추론이다.

**반영 완료.** Codex 지적, 채택.

> Leonis Capital의 분석대로 코드를 만드는 비용이 내려가면 비슷한 기능의 소프트웨어가 많아집니다. 그러면 경쟁 때문에 가격도 내려갈 수 있습니다.

### 8. 800가지의 전제와 사람이 정해야 하는 것

**위치: 검토 판본 69~71행, 현재 85~87행.** 20 × 4 × 10 = 800은 세 종류에서 하나씩 적용될 때만 맞다. 사람의 판단이 필요한 곳도 조합마다의 기대 금액 자체보다 할인 순서와 중복 허용 같은 정책이다.

**반영 완료.** Codex 지적, 채택.

> 가령 쿠폰 정책 20가지, 멤버십 등급 4가지, 카드 프로모션 10가지에서 하나씩 적용되는 경우만 세어도 800가지입니다.
>
> 테스트 코드도 AI가 작성해 주지만, 할인을 어떤 순서로 적용하고 어떤 할인끼리 중복을 허용하는지는 정책을 아는 사람이 확정해야 합니다. 그래야 조합마다 기대하는 결제 금액을 계산할 수 있습니다.

### 9. 혼자 쓰는 프로그램의 예외

**위치: 검토 판본 85행, 현재 107행.** 혼자 쓰더라도 파일을 지우거나 백업하는 프로그램은 오류의 피해가 크다. 검증 비용은 사용자 수뿐 아니라 실패의 영향과 복구 가능성에 달려 있다.

**반영 완료.** "대체로"를 넣고 예외 문장을 덧붙였다. 현재 73행의 "AI가 크게 줄여 준 것은"도 "AI가 주로 줄여 주는 것은"으로 완화했다.

### 10. SQL hint 예시의 문법과 단정

**위치: 검토 판본 95~105행, 현재 117~127행.** 예시는 Oracle 문법의 `INDEX` hint다. hint가 없어도 옵티마이저가 같은 인덱스를 고를 수 있으므로 "튜닝 결과가 사라집니다"는 단정이었다. "코드에 담긴 결정이 모두 스펙에 있어야"도 같은 구현을 되살릴 때의 조건이다.

**반영 완료.** "Oracle 문법으로", "다시 만들 때도 지켜야 하는 것이 모두", "hint가 빠질 수 있고, 그러면"으로 고쳤다. 절 제목도 자연어 명세 전체가 코드만큼 길어진다는 뜻으로 읽히지 않게 "구현 세부 사항을 담은 자연어 명세의 길이"로 바꿨다.

### 11. 이미지 토큰 수의 범위

**위치: 검토 판본 117행, 현재 139행.** "화면 캡처 한 장은 해상도에 따라 수백에서 수천 토큰"은 제공사와 설정에 따라 반례가 있다. 출처 하나의 구체적인 수치로 바꿨다. 버튼 속성 두 개와 화면 전체 캡처는 정보량이 다르다는 단서도 넣었다.

근거: [Claude 문서, Vision](https://platform.claude.com/docs/en/build-with-claude/vision)(이미지는 28 × 28픽셀 조각 단위로 계산, 1920 × 1080 이미지는 표준 등급 1,560토큰, 고해상도 등급 2,691토큰), [Gemini 문서](https://ai.google.dev/gemini-api/docs/image-understanding)(384픽셀 이하 258토큰, 그보다 크면 768 × 768 타일마다 258토큰).

**반영 완료.**

> 위의 CSS는 수십 토큰 정도이지만, Claude의 문서에 따르면 1920×1080 크기의 화면 캡처 한 장은 모델에 따라 1,560토큰 또는 2,691토큰으로 계산됩니다. 캡처에는 버튼 하나가 아니라 화면 전체가 담기므로 같은 정보량을 비교한 것은 아닙니다.

### 12. 현재 법문과 혼동할 수 있는 판결 서술

**위치: 검토 판본 121행, 현재 143행.** 메인주는 판결이 난 2017년에 해당 조항을 "packing for shipment; or distributing"으로 고쳤다. "당시 초과근무 수당 면제 조항"으로 바꿨다.

근거: [제1순회 항소법원 판결문](https://media.ca1.uscourts.gov/pdf.opinions/16-1901P-01A.pdf)(2017-03-13, "For want of a comma, we have this case", "We conclude, however, that Exemption F is ambiguous"), [메인주 개정법 PL 2017 c.219](https://legislature.maine.gov/legis/bills/bills_128th/chapters/PUBLIC219.asp).

**반영 완료.** Codex 지적, 채택.

### 13. "코드는 가장 정밀한 명세"

**위치: 검토 판본 132·183행, 현재 154·223행.** 코드는 시스템이 실제로 하는 일을 상세히 담지만 버그도 함께 담는다. 해야 하는 일의 명세로는 형식 명세가 더 직접적일 수 있다.

**반영 완료.** Codex 지적, 채택.

> 코드는 시스템이 실제로 하는 일을 사람과 기계가 함께 읽을 수 있게 담은 가장 상세한 기록입니다.

### 14. 테스트가 판정하는 범위와 "비중이 옮겨 간 것입니다"

**위치: 검토 판본 136·152행, 현재 158·187행.** 테스트는 기록해 둔 사례만 판정한다. Colyer와 Hunt의 인터뷰는 테스트를 보존할 이유로는 적합하지만 가치의 비중이 이미 옮겨 갔다는 단정을 입증하지는 않는다.

**반영 완료.** "테스트가 검사하지 않는 입력이나 성능까지 보장하지는 못하지만, 기록해 둔 사례만큼은 자동으로 판정합니다."를 넣고, 끝 문장을 "…비중이 옮겨 가는 것이라고 생각합니다."로 바꿨다.

### 15. 재생성과 컴파일 비교의 단정

**위치: 검토 판본 160~168행, 현재 195~205행.** "같은 결과가 나오지도 않습니다"는 바로 뒤의 "달라질 수 있어서"보다 강하다. "그런 컴파일보다 느립니다"는 조건 없는 순위 비교였다. "두 조건 모두 충족되지 않았습니다"는 의견이다.

**반영 완료.** "같은 결과가 나온다는 보장도 없습니다"로 바꾸고, 속도 비교에는 C 컴파일러 실험의 수치(10만 줄을 처음부터 생성하는 데 2주)를 근거로 붙였다. 의견 문장은 글쓴이가 뒤에 새 문단으로 바꿨다(현재 205행).

근거: [Anthropic 용어집](https://platform.claude.com/docs/en/about-claude/glossary)("Even with temperature set to 0, the results will not be fully deterministic"), [Kotlin 증분 컴파일 문서](https://kotlinlang.org/docs/gradle-compilation-and-caches.html).

### 16. 서지와 링크 표기

**위치: 검토 판본 33·123·138·191~199행.**

- Optiver 글의 주소는 `/insights/technology-blog/…`에서 `/in-exchange/…`로 리다이렉트된다. 현재 주소로 바꿨다. Codex는 원래 주소가 열리지 않는다고 했으나 Claude가 확인했을 때는 리다이렉트로 열렸다.
- Dijkstra 글의 제목은 원문이 큰따옴표를 쓴다. `'natural language programming'`을 `“natural language programming”`으로 바꿨다.
- 번역서의 쪽수를 찾을 수 있도록 "번역서 '세상을 뒤흔든 프로그래머들의 비밀'(김도균 옮김, 정보문화사, 2010)"을 밝혔다. 원서는 2008년 McGraw-Hill 출간이다([알라딘 서지](https://www.aladin.co.kr/search/wsearchresult.aspx?SearchWord=%EC%84%B8%EC%83%81%EC%9D%84+%EB%92%A4%ED%9D%94%EB%93%A0+%ED%94%84%EB%A1%9C%EA%B7%B8%EB%9E%98%EB%A8%B8), [Open Library](https://openlibrary.org/search?title=Secrets+of+the+Rock+Star+Programmers)).
- devnote 두 페이지의 실제 제목은 "ai productivity", "test quote"다. 링크 문구를 Claude가 지어낸 제목에서 "devnote의 ai productivity 노트", "devnote의 test quote 노트"로 바꿨다.

**반영 완료.**

## 확인한 사항

| 주장 | 판정 | 근거 |
|---|---|---|
| D2 글이 2026년 10월에 실렸고 "공감하기 어렵다"는 반론이 있음 | **확인.** 등록일 2026-10-27, 글쓴이 정상혁. 반론은 세 문단 | [네이버 D2](https://d2.naver.com/helloworld/1975819) |
| "The cost of code is going to zero." (David Meyer, Databricks SVP of Product) | **확인.** 글자 단위 일치. 글의 셋째 소제목으로 실린 인용이고, 글은 세 인용이 모두 Meyer의 말이라고 밝힘. 게시일 2026-07-08 | [Optiver](https://www.optiver.com/in-exchange/beyond-ai-models-databricks-and-optiver-on-the-future-of-enterprise-ai/) |
| Optiver 글이 바로 다음 문장에서 아키텍처·테스트·거버넌스·유지보수가 필요하다고 덧붙임 | **확인.** "Software still needs architecture, testing, governance and maintenance, of course." | 위와 같음 |
| "As the cost of code goes to zero, …" (Leonis Capital) | **확인.** 글자 단위 일치. 저자 Jenny Xiao, Liang Wu, Jay Zhao, 2025-04-22 | [Leonis Capital](https://www.leoniscap.com/research/zero-or-hero-a-technical-framework-for-valuing-ai-companies-(part-ii-ai-applications)) |
| Leonis 글이 경쟁 우위의 원천으로 업무 통합, 규제 대응, 독점 데이터를 듦 | **확인.** "moats from deep workflow integration, regulation and compliance, and proprietary data advantages" | 위와 같음 |
| 오픈소스 가치 41억 5천만 달러, 8조 8천억 달러, 3.5배 | **확인.** 초록과 일치. 3.5배의 산식은 본문에 있음 | [HBS Working Paper 24-038](https://www.hbs.edu/faculty/Pages/item.aspx?num=65230) |
| WebGL 2가 프래그먼트 셰이더에 보장하는 텍스처 유닛은 16 | **확인.** WebGL 2는 OpenGL ES 3.0을 따르고, ES 3.0의 `MAX_TEXTURE_IMAGE_UNITS` 최소치는 16 | [OpenGL ES 3.0 규격](https://registry.khronos.org/OpenGL/specs/es/3.0/es_spec_3.0.pdf) |
| 땅 셰이더 18장 → 15장, 16장 이상이면 경고, RTX 4090 제보, Windows 장비 없음 | **확인.** 소스 대조 | 게임 저장소 `TECH_NOTE.md`, 이슈 #227, 커밋 `04acea63`·`8e51c9c2`·`261a036c` |
| 20 × 4 × 10 = 800 | **확인.** 산술 | 해당 없음 |
| O'Connor v. Oakhurst Dairy, 2017년 연방 항소법원이 조항이 모호하다고 판단 | **확인.** | [판결문](https://media.ca1.uscourts.gov/pdf.opinions/16-1901P-01A.pdf) |
| Dijkstra의 "The virtue of formal texts …" 인용 | **확인.** 글자 단위 일치 | [EWD667 전사본](https://www.cs.utexas.edu/~EWD/transcriptions/EWD06xx/EWD667.html) |
| Dijkstra가 이 글을 1970년대 후반에 작성 | **확인.** 본문이 1977년에 나온 기술 보고서의 서문을 언급하고, EWD 목록에서 1978년 4월 11~30일 출장 보고(EWD665) 뒤에 놓임 | [EWD 6xx 목록](https://www.cs.utexas.edu/~EWD/index06xx.html) |
| Adrian Colyer가 AspectJ 프로젝트의 리더였음 | **확인.** 2차 출처 | [Wikipedia: AspectJ](https://en.wikipedia.org/wiki/AspectJ) |
| Spec-Driven Development는 스펙을 먼저 쓰고 코드를 생성하게 하는 방식 | **확인.** spec-kit 문서가 코드를 "continuously regenerated output"으로 설명 | [spec-kit: spec-driven.md](https://github.com/github/spec-kit/blob/main/spec-driven.md) |
| Kotlin, Swift, Rust가 컴파일이 느리다는 평가를 받음 | **확인.** Rust는 2024년 설문에서 생산성을 막는 요인 1위가 느린 컴파일 | [2024 State of Rust Survey](https://blog.rust-lang.org/2025/02/13/2024-State-Of-Rust-Survey-results/), [Kotlin 블로그](https://blog.jetbrains.com/kotlin/2020/09/the-dark-secrets-of-fast-compilation-for-kotlin/), [Swift CompilerPerformance.md](https://github.com/swiftlang/swift/blob/main/docs/CompilerPerformance.md) |
| Anthropic C 컴파일러 실험: 에이전트 16개, 약 2,000세션, 10만 줄, 2주, 입력 20억·출력 1억 4천만 토큰, 2만 달러 미만 | **확인.** "Over nearly 2,000 Claude Code sessions across two weeks, Opus 4.6 consumed 2 billion input tokens and generated 140 million output tokens, a total cost just under $20,000." 글쓴이 Nicholas Carlini, 2026-02-05 | [Building a C compiler with a team of parallel Claudes](https://www.anthropic.com/research/building-c-compiler) |
| "Claude will work autonomously … solve the wrong problem." | **확인.** 글자 단위 일치. "Write extremely high-quality tests" 절의 첫 두 문장 | 위와 같음 |
| 글쓴이의 노력 대부분이 테스트·피드백 등 환경 설계에 들어감, GCC를 정답 판정에 사용 | **확인.** "Most of my effort went into designing the environment around Claude", "use GCC as an online known-good compiler oracle" | 위와 같음 |
| 영화 대사 "The end is inevitable, Maverick. … Maybe so, sir. But not today." | **확인.** 영화 대사 기준. Codex는 공개 각본의 문구가 다르다고 지적했으나, 본문은 영화 장면을 인용하므로 기각 | [Wikiquote: Top Gun: Maverick](https://en.wikiquote.org/wiki/Top_Gun:_Maverick) |

## 한계

- 번역서 인용문 두 개(Colyer 67쪽, Hunt 327쪽)는 인쇄본과 대조하지 못했다. 본문은 글쓴이의 devnote 메모를 옮긴 것이고, 메모의 오타로 보이는 세 곳("생각하면 살수록", "본다는 그것이", "specficiation")을 "할수록", "본다면", "specification"으로 고쳐 넣었다. 번역서의 해당 쪽과 대조가 필요하다.
- Windows 제보의 원인은 재현하지 못했다. 제보한 PC의 Chrome이 실제로 Direct3D 11 백엔드를 썼는지, 한도 조회값이 16이었는지는 확인되지 않았다.
- "위의 CSS는 수십 토큰 정도"는 Codex가 OpenAI 토크나이저로 22토큰이라고 보고한 것을 받아들였다. Claude가 직접 세지는 않았다. OpenAI의 이미지 토큰 문서도 Claude는 받지 못했다.
- Codex는 EWD667 육필 원고 끝에 1978년 6월이라고 적혀 있다고 했다. 스캔 PDF의 마지막 쪽을 OCR로 읽었으나 날짜를 찾지 못했다. 본문은 "1970년대 후반"으로 두었다.
- 하버드 연구는 동료 심사를 거치기 전의 워킹 페이퍼다.
- 삽입한 영상(YouTube `ow2XziL0JyE`, 제목 "But not today", 채널 movie hunters)은 영화사가 아닌 제3자가 올린 클립이라 삭제될 수 있다. 영상을 재생해 대사를 대조하지는 않았다.
- Codex가 반례로 든 사례(자연어 명세만 배포하는 StrongDM, 디자인 토큰, TLA+, CI 빌드 과금, 로컬 모델)는 본문에 넣지 않았다. 해당 문장의 범위를 좁히는 것으로 반영했다.

## 검증 뒤 추가된 내용

검증을 마친 뒤 글쓴이 요청으로 아래 내용이 들어갔다. 사실에 해당하는 부분은 위 표에서 확인했고, 나머지는 글쓴이의 의견과 전망이라 검증 대상이 아니다.

- 현재 65~69행: 패키지 소프트웨어의 시장 가격이 0원에 가까워질 것이라는 전망, 수익 모델, 차별화된 데이터·지적 자산·지능·거래가 없는 소프트웨어의 가격 전망. 데이터 이용료·광고·거래 수수료는 Claude가 든 예시다.
- 현재 99~103행: 운영과 유지보수 비용. 운영 데이터 조회와 구성 변경 권한을 AI에 바로 허용하지 않는다는 서술은 글쓴이의 관찰이고, 그 이유(개인정보와 거래 내역, 구성 변경의 장애 위험)와 AI 활용 예시(장애 원인 추정, 느린 쿼리 개선안)는 Claude가 덧붙였다. 출처는 붙이지 않았다.
- 현재 75~81행: 무엇을 만들지 정하는 비용과 복제. "AI로 기존 소프트웨어와 같은 기능을 짧은 기간에 다시 만든 사례를 두고 개발 비용이 0원에 가까워졌다고 말하기도 합니다"는 출처를 붙이지 않은 서술이다.
- 현재 176~185행: Anthropic C 컴파일러 글 인용.
- 현재 197행: 느린 컴파일의 예시에 Rust 추가.
- 현재 205행: 검증 데이터와 환경이 갖춰지고 로컬 모델로 버그 없는 코드를 만드는 날이 올 것이라는 전망.
- 현재 217행: 영화 장면 영상 삽입.
- 표기: 본문에서 비용, 가격, 가치를 말하는 '0'을 '0원'으로 바꿨다(제목 포함 34곳). 영어 인용문의 번역("코드의 비용은 0으로 가고 있다" 등), Leonis 글을 요약한 문장, 원래 발언의 형태를 옮긴 '0으로 간다', '0으로 수렴한다'는 원문에 단위가 없어 그대로 두었다. 이 기록의 항목 제목과 설명에 남은 "0이다"는 검증 당시의 표기다.
- 참고 자료: Colyer와 Hunt 인용의 출처로 걸었던 devnote의 test quote 노트를 원서와 번역서로 바꿨다. 번역서의 서지는 [알라딘](https://www.aladin.co.kr/shop/wproduct.aspx?ItemId=6348651)에서 확인했다(에드 번즈 지음, 김도균 옮김, 정보문화사, 2010-02-16, 407쪽, ISBN 9788956744919). 인용문과 쪽수를 인쇄본과 대조하지 못했다는 한계는 그대로다.
- 참고 자료: devnote의 ai productivity 노트 링크를 그 노트에 걸려 있던 글의 링크로 바꿨다. 넣은 것은 [The Cost of Code Is Going to Zero](https://keon.kim/writing/cost-of-code-is-going-to-zero/)(Keon Kim, 2026-02-13), [Microsoft and Software Survival](https://stratechery.com/2026/microsoft-and-software-survival/)(Ben Thompson, 2026-02-03), [CNBC-TV18의 Francisco D'Souza 인터뷰 영상](https://www.youtube.com/watch?v=kv9bXtroCgE)이다. 두 글은 제목과 게시일을 원문 페이지에서, 영상은 제목과 채널을 YouTube oEmbed로 확인했다. 영상은 재생하지 않았다. 본문은 이 세 자료를 인용하지 않는다.
- 참고 자료에 넣지 않은 링크: 노트가 "BG2 Pod 인터뷰"로 건 영상(`b4PhtbjZL30`)은 제목이 "SaaS is changing forever - Reaction to Microsoft CEO Satya Nadella | Ep. 236", 채널이 Nyedis인 반응 영상이라 뺐다. Karpathy의 Software 2.0은 Medium이 403을 돌려줘 확인하지 못했고, 노트도 비용 0 주장의 직접 근거가 아니라고 적고 있어 뺐다. Gemini 공유 대화도 넣지 않았다.
- 네 가지 주장 표: 칸의 문구를 "0원이다"에서 "0원에 가까워지고 있다"로 바꿔 인용한 발언의 전망 형태와 맞췄다. 그래서 표현 보완 5번에서 넣었던 "표에서는 주장을 '0이다'로 줄였지만"이라는 단서는 뺐다.

## 추가 조사: 실제 주장 사례와 MDD 관련 인용

글쓴이 요청으로 같은 날 두 가지를 조사해 본문에 넣었다. 소프트웨어의 가치나 개발 비용이 0에 가까워진다는 주장이 실제로 있는지, 그리고 명세에서 코드를 생성하려던 과거 시도(MDD)에 관한 Martin Fowler와 Kent Beck의 글이다. Codex 리뷰는 거치지 않았고, Claude가 WebSearch로 찾은 뒤 원문을 curl로 받아 인용문을 글자 단위로 대조했다.

| 주장 | 판정 | 근거 |
|---|---|---|
| InfoWorld 칼럼이 소프트웨어의 가치가 0달러에 가까워지고 있다고 주장함 | **확인.** 제목 "The value of software is approaching zero", Andrew C. Oliver, 2026-10-14. 본문에 "software is approaching the value of $0" | [InfoWorld](https://www.infoworld.com/article/4234704/the-value-of-software-is-approaching-zero.html) |
| "If I can feed specs into a frontier model … subscriptions?" | **확인.** 글자 단위 일치 | 위와 같음 |
| Dario Amodei가 다보스 포럼의 WSJ 인터뷰에서 소프트웨어가 싸지고 거의 무료가 될 수 있다고 말함 | **확인(대본 기준).** 영상 제목 "Watch: Anthropic CEO Dario Amodei From World Economic Forum \| WSJ", 채널 The Wall Street Journal. 제3자가 올린 대본에 "software is going to become cheap maybe essentially free the premise that you need to amortize a piece of software you build across millions of users that may start to be false" | [WSJ 영상](https://www.youtube.com/watch?v=K7F6ohcBJus), [대본을 실은 글](https://www.ernestchiang.com/en/notes/ai/anthropic-ceo-dario-amodei-from-world-economic-forum-wsj/) |
| Fowler가 CASE 도구의 실패 이유를 일관된 프로그래밍 환경의 부재로 설명함 | **확인.** "they couldn't come up with a coherent programming environment that would allow people to build general enterprise applications more effectively than the alternatives", 2004-02-02 | [Model Driven Architecture](https://martinfowler.com/bliki/ModelDrivenArchitecture.html) |
| "As an example, consider behavioral logic. … execute and test them." | **확인.** 글자 단위 일치 | 위와 같음 |
| Fowler가 모델이 그 자체로 더 높은 추상화라는 전제에 동의하지 않고, 도구의 소스 관리 문제를 듦 | **확인.** "models are ipso facto a higher level abstraction than programming languages. I don't agree with that argument", "source control is the canonical example", 2008-07-14 | [Model Driven Software Development](https://martinfowler.com/bliki/ModelDrivenSoftwareDevelopment.html) |
| MDE 실증 연구: 450명 설문과 22명 인터뷰, 시스템 전체 생성은 드묾, 생산성 27% 손실~800% 향상, 경영진 주도 도입은 어려움 | **확인.** IEEE Software 게재 글의 InfoQ 전재본에서 네 문장을 모두 찾음. 저자 Jon Whittle, John Hutchinson, Mark Rouncefield | [InfoQ 전재본](https://www.infoq.com/articles/the-state-of-practice-in-model-driven-engineering) |
| Böckeler가 spec-as-source를 MDD와 비교하고, MDD가 정착하지 못한 이유와 두 단점의 결합을 우려함 | **확인.** "Ultimately, MDD never took off for business applications, it sits at an awkward abstraction level and just creates too much overhead and constraints.", "Inflexibility and non-determinism", 2025-10-15 | [Understanding Spec-Driven-Development](https://martinfowler.com/articles/exploring-gen-ai/sdd-3-tools.html) |
| Kent Beck의 "The descriptions of Spec-Driven development … change the specification." | **확인(재인용).** Fowler의 글에 인용 블록으로 실려 있고 LinkedIn 원글 링크가 붙어 있다. 글자 단위 일치 | [Fragments: January 8](https://martinfowler.com/fragments/2026-01-08.html) |
| Fowler가 실험하며 배우는 과정이 명세에 필요하다고 덧붙임 | **확인.** "the learning loop of experimentation is essential to the model building that's at the heart of any kind of worthwhile specification" | 위와 같음 |
| "When I wrote a Fortran function, … same behavior each time." | **확인.** 글자 단위 일치, 2025-06-24 | [LLMs bring new nature of abstraction](https://martinfowler.com/articles/2025-nature-abstraction.html) |

추가 조사의 한계는 다음과 같다.

- Amodei의 발언은 WSJ 영상을 재생해 확인하지 않았고, 제3자가 올린 대본으로 확인했다. 그래서 본문에는 인용 블록 없이 요지만 옮겼다. 인터뷰 시점은 2026년 1월 다보스 포럼으로 보도되지만 일부 매체는 5월로 썼다.
- Kent Beck의 LinkedIn 원글은 로그인이 필요해 직접 확인하지 못했다. Fowler의 재인용을 출처로 밝혔다.
- InfoWorld 칼럼은 Satya Nadella도 같은 말을 해 왔다고 썼지만, Nadella의 해당 발언은 확인하지 않았고 본문에도 넣지 않았다.
- Replit의 CEO Amjad Masad가 2025년 6월 Y Combinator AI Startup School에서 모든 애플리케이션 소프트웨어의 가치가 0으로 간다고 말했다는 보도가 있으나, 2차 출처뿐이라 본문에 넣지 않았다.
- IEEE Software 원문(DOI 10.1109/MS.2013.65)이 아니라 InfoQ 전재본으로 확인했다.
- "자연어 명세는 소통을 돕는 표현 계층이다", "자연어와 코드의 동기화를 AI가 자동으로 해 준다", "서로 대체하려는 시도는 실용적이지 않다"는 글쓴이의 의견이다. "예전에는 문서가 코드와 어긋난 채 남기 쉬웠다"는 문장과 할인 순서 예시는 Claude가 덧붙였다.

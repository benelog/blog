# 증명이라는 새로운 검증 레이어 글 사실 관계 검증 — 2026-12-25

- 대상: [proof-as-verification-layer.adoc](../src/content/proof-as-verification-layer.adoc)
- 검토 기준 커밋: `f16548c0bf7401e192b3174c134bc304dfbcc9a0` (미커밋 변경 포함. 글이 아직 커밋되지 않은 초안이며, 검토한 내용의 git blob 해시는 `a636d08af2f228bded24c74487a0f165859192a8`이다)
- 이전 기록: 없음
- 범위: 글 전체. Keratine과 Rattle의 증명 범위, 저장소 수치, Rust 관련 통계, 빌드 시간, GC의 버전 정보, 영화 흥행 수치를 봤다. GC 언어와 JVM의 전망, 영화 흥행의 원인처럼 글쓴이의 의견으로 표시된 문장은 판정하지 않았다.
- 방법: Codex 리뷰(`task`, 글 전체 대상) 후 Claude가 로컬의 Keratine(`47f4ef8`)과 Rattle(`3237c14`) 소스, curl로 받은 1차 출처로 재검증했다. 저장소 수치는 명령을 실행해 다시 셌다.
- 결과: **우선 수정할 사항 4건, 표현을 보완할 사항 10건.** 인용한 수치는 출처와 맞고 중심 논지도 유지된다. 고칠 곳은 대부분 계약이 실제로 보장하는 범위보다 넓게 서술한 문장이다. Codex 지적 12건은 모두 채택했고, 2건은 Claude가 추가로 찾았다.
- 반영 상태: **14건 모두 본문에 반영함(미커밋).**
- 아래 행 번호는 위 blob 기준이다.

## 우선 수정할 사항

### 1. SQLite에 대한 가정이 호출 부분에만 영향을 준다고 서술함

**위치: 본문 102행.** 외부 함수의 계약은 공리로 취급되고, 하나라도 거짓이면 메모리 안전성을 포함한 모든 보장이 무효가 된다. 가정의 영향은 호출하는 부분이 아니라 SQLite를 연결한 프로그램 전체에 미친다.

수정 제안:

> 다만 C로 만든 SQLite를 연결한 프로그램은 C 함수가 안전하다는 가정 위에서 증명됩니다. 이 가정이 틀리면 SQLite를 호출하는 부분만이 아니라 프로그램 전체의 보장이 사라집니다.

근거: [Rattle Threat model, With foreign code](https://github.com/anthropics/rattle/blob/main/rattle/docs/THREAT_MODEL.md) ("one false axiom voids every guarantee, including memory safety"), [Keratine README, What the prover's verdicts say](https://github.com/benelog/keratine#what-the-provers-verdicts-say).

소스 대조 판정. **반영 완료.**

### 2. `one_framing`, `one_host` 계약을 요청 원문에 대한 보장으로 서술함

**위치: 본문 67~69행.** 두 계약은 반환한 `head.fields`에 대한 조건이다. `parse_fields`의 계약도 각 필드의 형식(`AllFields`)만 말하고, 원문의 헤더가 모두 결과에 들어 있다고 말하지 않는다. 두 번째 `Host`를 버리는 구현도 이 계약을 만족한다. 현재 구현은 실제로 400으로 거부한다.

수정 제안: 두 계약의 대상을 "성공으로 반환한 헤더 목록"으로 바꾸고 다음 문장을 더한다.

> 다만 이 계약은 반환한 결과에 대한 조건입니다. 요청의 원문에 있던 헤더가 결과에 빠짐없이 들어 있다는 것까지 선언하지는 않았으므로, 그 부분은 구현 코드와 테스트로 확인해야 합니다.

근거: [head.rt](https://github.com/benelog/keratine/blob/main/keratine-core/src/head.rt), [Head.antt](https://github.com/benelog/keratine/blob/main/keratine-core/specs/Head.antt).

소스 대조 판정. **반영 완료.**

### 3. 응답 헤더 추가 방지를 증명했다고 서술함

**위치: 본문 108행.** `head_bytes`의 계약은 `ensures { spec.Section result }`이다. 출력이 CR, LF, NUL이 없는 줄들과 빈 줄로 이루어진다는 뜻이고, 입력 한 줄이 출력 한 줄에 대응한다는 조건은 없다. Keratine의 README와 `proofs.md`도 "no header value can add a header"라고 요약하지만 계약 자체는 그보다 약하다.

수정 제안:

> '응답 헤더의 한 줄에 줄바꿈 문자가 섞여 나갈 수 없다'

근거: [wire.rt](https://github.com/benelog/keratine/blob/main/keratine-core/src/wire.rt), [Wire.antt](https://github.com/benelog/keratine/blob/main/keratine-core/specs/Wire.antt).

소스 대조 판정. **반영 완료.**

### 4. JSON 파서도 모든 바이트열에 대해 증명했다고 서술함

**위치: 본문 105행.** `kera-json`의 진입점은 `parse(text: &str)`이므로 입력은 UTF-8 문자열이다. 바이트열이 UTF-8인지는 Rust 방언 코드인 `Request::body_text`가 검사한다.

수정 제안:

> HTTP, multipart, MySQL의 파서는 모든 바이트열이, JSON 파서는 모든 UTF-8 문자열이 그 입력입니다.

근거: [parse.rt](https://github.com/benelog/keratine/blob/main/kera-json/src/parse.rt), [request.rs](https://github.com/benelog/keratine/blob/main/keratine-core/src/request.rs).

소스 대조 판정. **반영 완료.**

## 표현을 보완할 사항

모두 반영 완료했다. 반영한 문장은 본문에 있다.

1. **20행, 53행: 계약의 전제 조건.** `ensures`는 `requires`를 만족하는 호출에 대해서만 성립한다. "전제 조건을 만족하는 모든 입력"으로 한정한다. 근거: [Rattle Guide의 계약 표](https://github.com/anthropics/rattle/blob/main/rattle/docs/GUIDE.md).
2. **93~96행: 증명 리뷰가 필요 없다는 단정.** Rattle의 설계 의도이고, 위협 모델 문서는 거짓인 계약이 검증을 통과한 사례를 알려진 결함으로 기술한다. 설계 의도임을 밝히고 알려진 결함을 언급한다. 근거: [Known holes](https://github.com/anthropics/rattle/blob/main/rattle/docs/THREAT_MODEL.md).
3. **107행: JSON 왕복 증명의 제외 조건.** 부동소수점 외에 128단계를 넘는 중첩도 제외된다(`Readable 128`). 근거: [proofs.md, What is proved about JSON](https://github.com/benelog/keratine/blob/main/notes/decisions/proofs.md).
4. **251행: 런타임의 일을 빌드 타임으로 옮겼다는 결론.** 라우트 등록과 중복 검사는 프로그램이 시작할 때 `assert!`로 한다. 컴파일러가 확인하는 것은 연결하는 객체의 타입이다. 근거: [router.rs](https://github.com/benelog/keratine/blob/main/keratine-core/src/router.rs).
5. **197~198행: 증명을 생략한 빌드에서 사라지는 보장.** 계약뿐 아니라 메모리 안전성도 보장하지 않는다. 근거: [Rattle Threat model](https://github.com/anthropics/rattle/blob/main/rattle/docs/THREAT_MODEL.md) ("even safe code can corrupt memory").
6. **28행: 인터프리터와 동적 타입의 혼동.** 실행 방식과 타입 검사 시점은 별개이고 CPython도 바이트코드로 컴파일한다. 동적 타입 언어로 한정한다. 근거: [Python Glossary: bytecode](https://docs.python.org/3/glossary.html#term-bytecode).
7. **30행: JVM 프레임워크 전체로 일반화.** Dagger는 컴파일 타임에 의존성을 연결한다. "Spring과 같은"으로 한정한다. 근거: [Dagger](https://dagger.dev/).
8. **154행: 1.7%의 분모.** 전체 컴파일 오류가 아니라 검증 명령의 결과에서 수집한 rustc 오류 코드 8,678건이다. 근거: [GitHub Blog](https://github.blog/ai-and-ml/generative-ai/migrating-the-github-copilot-runtime-to-rust-using-copilot/).
9. **141행: "Rust가 먼저"(Claude 추가).** 최초라고 단정할 근거가 없다. "Rust가 널리 알렸습니다"로 바꾼다.
10. **121행, 151행: 한정어 누락(Claude 추가).** 처음의 `parse_head` 계약에는 `Host` 외의 조건도 여럿 있었으므로 "``Host``에 대해서는"을 넣는다. 65.9%와 20.7%는 어려운 과제를 고른 실험의 값이므로 그 조건을 밝힌다. 근거: Keratine 커밋 `745ff2e`, [arXiv 2607.13921](https://arxiv.org/abs/2607.13921) 초록과 7.2절.

## 확인한 사항

| 주장 | 판정 | 근거 |
|---|---|---|
| 첫 커밋 2026-12-19, 커밋 239개, 테스트 함수 약 1,100개(1,102개) | **확인.** 명령 실행 | Keratine `47f4ef8` |
| `kera-json` 구현 795줄, 스펙 498줄, 증명 3,040줄 | **확인.** 명령 실행 | Keratine `47f4ef8` |
| 증명을 통과한 파서가 `Host` 두 개를 받아들였음 | **확인.** 소스 대조 | [#115](https://github.com/benelog/keratine/issues/115), 커밋 `de06ac5` |
| 한글 주석으로 시작하는 SQL에서 패닉 | **확인.** 수정 전 코드가 문자열을 바이트 위치로 자른다. 소스 대조 | [#109](https://github.com/benelog/keratine/issues/109), 커밋 `5d082c5` |
| MySQL의 JSON 칼럼이 Blob으로 변환됨 | **확인.** MySQL 8.4.11에서 관찰했다는 이슈 기록 대조 | [#113](https://github.com/benelog/keratine/issues/113) |
| Kubernetes 배포 중 실패한 요청 수를 측정함 | **확인.** 소스 대조 | [stopping.md](https://github.com/benelog/keratine/blob/main/notes/decisions/stopping.md) |
| Rattle의 공개일, 운영 환경 사용 금지 안내, 10배와 100ms 목표 | **확인.** | [Rattle README](https://github.com/anthropics/rattle) |
| Rattle의 백엔드, 단형화, 링커, red-green 알고리즘, 병렬 컴파일 | **확인.** 소스 대조 | Rattle `3237c14`의 `compiler/backend`, `compiler/engine` |
| rustc의 단형화 비용과 red-green 알고리즘 | **확인.** | [Monomorphization](https://rustc-dev-guide.rust-lang.org/backend/monomorph.html), [Incremental compilation](https://rustc-dev-guide.rust-lang.org/queries/incremental-compilation.html) |
| 67줄 예제의 빌드 0.04~0.15초 | **확인.** 2026-12-25에 다섯 번 실행. 시스템 부하 평균이 약 43인 상태였다 | 로컬 실행 |
| 증명 포함 15.6초, 생략 약 0.5초, 첫 빌드 10~15분 | **확인.** 기록 대조. 다시 실행하지 않음 | [building.md](https://github.com/benelog/keratine/blob/main/notes/decisions/building.md), Keratine README |
| Rust 설문의 3,700건, 55%, 45% | **확인.** 원문 대조 | [Rust Blog](https://blog.rust-lang.org/2025/09/10/rust-compiler-performance-survey-2025-results) |
| Octoverse의 Rust 증가율과 상위 세 언어의 증가 인원 | **확인.** 원문 대조 | [Octoverse 2026](https://github.blog/news-insights/octoverse/octoverse-commits-pushes-reach-new-highs-in-2026-as-developers-build-with-agents/) |
| Rust 비율 5.3%와 10.5% | **확인.** 표 6 대조(5.28%, 10.53%) | [arXiv 2606.07448](https://arxiv.org/abs/2606.07448) |
| 컴파일 오류 비율 65.9%와 20.7% | **확인.** 원문 대조 | [arXiv 2607.13921](https://arxiv.org/abs/2607.13921) |
| Copilot 런타임 80만 줄, 84%, 회귀 오류가 모두 컴파일을 통과함 | **확인.** 원문 대조 | [GitHub Blog](https://github.blog/ai-and-ml/generative-ai/migrating-the-github-copilot-runtime-to-rust-using-copilot/) |
| JDK 9에서 G1이 서버 기본 GC, JDK 14에서 CMS 제거 | **확인.** 원문 대조 | [JEP 248](https://openjdk.org/jeps/248), [JEP 363](https://openjdk.org/jeps/363) |
| `CMSInitiatingOccupancyFraction`과 concurrent mode failure | **확인.** | [Java SE 8 GC Tuning Guide](https://docs.oracle.com/javase/8/docs/technotes/guides/vm/gctuning/cms.html) |
| 영화 네 편의 흥행 수입, '한 솔로'가 시리즈 첫 흥행 실패작 | **확인.** 흥행 실패는 Wikipedia 서술 기준 | Box Office Mojo, [Wikipedia](https://en.wikipedia.org/wiki/Solo:_A_Star_Wars_Story) |

## 한계

- Rattle의 디버그 빌드가 Rust보다 10배 빠르다는 목표가 달성되었는지는 확인하지 않았다. 본문도 목표로만 소개한다.
- Rust 사용의 증가가 AI 코딩 에이전트 때문인지는 확정할 수 없다. 인용한 자료는 상관관계만 보여 준다.
- 스타워즈 속편의 흥행 감소가 이전 시리즈를 존중하지 못한 탓이라는 문장은 글쓴이의 의견으로 두었다.

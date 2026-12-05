# 코드와 소프트웨어의 가치와 비용: '0원이 된다'는 네 가지 주장 사실 관계 검증 (4차) — 2026-12-06

- 대상: [value-and-cost-of-code-and-software.adoc](../src/content/value-and-cost-of-code-and-software.adoc)
- 검토 기준 커밋: `26729af90c99131df8b3091f125b3a7572bf0397` (미커밋 변경 포함)
- 이전 기록: [2026-12-05 1차](value-and-cost-of-code-and-software-2026-12-05.md), [2차](value-and-cost-of-code-and-software-2026-12-05-2.md), [3차(논리)](value-and-cost-of-code-and-software-2026-12-05-3.md), [2026-12-06 1차](value-and-cost-of-code-and-software-2026-12-06.md), [2차](value-and-cost-of-code-and-software-2026-12-06-2.md), [3차](value-and-cost-of-code-and-software-2026-12-06-3.md). 이전 기록은 이번에 새로 작성한 문장을 다루지 않았다.
- 범위: '자연어 명세의 한계' 절에서 화면 캡처 예시를 바꾼 두 단락(290~295행). 색상·크기 대신 캡처에 담기지 않는 동작을 예로 든 문장과 Design2Code 벤치마크 요약.
- 방법: Codex 작업(`task`) 후 Claude가 1차 출처로 재검증. Design2Code 논문은 arXiv 초록 페이지와 PDF(v3, 2025-02-09)를 curl로 받아 pdftotext로 검색했다. Codex는 단락을 줄이기 전의 원고(Design2Code 한계 절 인용 블록과 `<script>` 제거 설명이 있던 판)를 검토했고, 아래 판정은 줄인 뒤의 최종 문장에 맞춰 다시 정리했다. 실행 재현은 없다(소스 대조 판정).
- 결과: **우선 수정할 사항 없음, 표현을 보완할 사항 2건.** Design2Code에 관한 두 문장은 논문과 맞다. 다만 291행의 '색상과 크기를 읽어 낸다'는 범위가 넓고, 292행의 예시는 '캡처에 나타나지 않는다'보다 '조건이 바뀔 때의 규칙은 한 장으로 알 수 없다'가 정확하다.
- 반영 상태: **미반영.**
- 아래 행 번호는 기록 작성 시점의 작업 트리(위 커밋 + 미커밋 변경) 기준이다.

## 표현을 보완할 사항

### 1. 캡처에서 읽어 내는 것은 보이는 색상과 크기이지 CSS 값이 아니다

**위치: 본문 291행.** "색상과 크기는 AI가 캡처에서 읽어 낼 수 있지만, 한 장의 캡처에는 한 순간, 한 화면 너비의 모습만 담깁니다."

바로 앞(280~287행)이 `width: 320px`, `background-color: #1a73e8` CSS 예제라서, 이 문장은 AI가 캡처에서 그 값까지 복원할 수 있다는 뜻으로 읽힐 수 있다. 그러나 캡처에 담기는 것은 렌더링된 결과다. 부모 요소의 너비가 640px이면 `width: 50%`도 `width: 320px`과 똑같이 보인다. Design2Code의 평가도 CSS 값을 대조하지 않는다. 색상 점수는 대응하는 텍스트 블록 사이의 지각적 색차(CIEDE2000)이고, 위치 점수는 블록 중심 좌표의 차이다. 색상 점수도 최고 모델(GPT-4o 직접 프롬프팅)이 84.1점이어서 완벽하게 재현하지는 못했다. 글의 논지(색상·크기보다 동작이 더 큰 문제다)는 그대로 두고, 범위만 좁히면 된다.

수정 제안:

> 화면에 보이는 색상과 크기는 AI가 캡처에서 추정할 수 있지만, 한 장의 캡처에는 한 순간, 한 화면 너비의 모습만 담깁니다.

근거: [Design2Code 논문 §2.3 Automatic Metrics](https://arxiv.org/html/2403.03163v3#S2.SS3)(Color는 CIEDE2000 색차, Position은 블록 중심 좌표), 같은 논문 Table 1(GPT-4o Direct의 Color 84.1), [CSS Sizing Level 3의 width](https://www.w3.org/TR/css-sizing-3/#preferred-size-properties).

Codex 지적, 재검증 결과 확인.

### 2. 예시 중 둘은 캡처에 찍힐 수도 있다. 알 수 없는 것은 조건이 바뀔 때의 규칙이다

**위치: 본문 292행.** "결제 버튼을 누른 뒤 응답을 기다리는 동안 버튼을 비활성화해서 중복 결제를 막는지, 긴 상품명을 줄 바꿈하는지 말줄임표로 자르는지, 모바일 화면에서 버튼이 어디로 옮겨 가는지는 캡처에 나타나지 않습니다."

긴 상품명이 잘린 화면을 캡처하면 말줄임표가 보이고, 모바일 너비로 캡처하면 그 너비에서의 버튼 위치가 보인다. 그러니 "캡처에 나타나지 않는다"는 단정에는 반례가 있다. 한 장으로 알 수 없는 것은 상품명이 길어지거나 화면이 좁아질 때 어떤 규칙이 적용되는지다. 291행이 이미 '한 장의 캡처'를 말하고 있으므로 예시를 조건문으로 고치면 논지가 정확해진다. 중복 결제 방지는 클릭과 응답 사이의 동작이라 원래 문장으로도 맞다.

수정 제안:

> 결제 버튼을 누른 뒤 응답을 기다리는 동안 버튼을 비활성화해서 중복 결제를 막는지, 상품명이 길어지면 줄을 바꾸는지 말줄임표로 자르는지, 화면이 좁아지면 버튼이 어디로 옮겨 가는지는 캡처에 나타나지 않습니다.

근거: [CSS Overflow Level 3의 text-overflow](https://www.w3.org/TR/css-overflow-3/#text-overflow), [Media Queries Level 4의 width](https://www.w3.org/TR/mediaqueries-4/#width). 말줄임표와 화면 너비별 배치는 조건에 따라 적용되는 CSS 규칙이다.

Codex 지적, 재검증 결과 확인.

## 확인한 사항

| 주장 | 판정 | 근거 |
|---|---|---|
| Design2Code는 웹 페이지의 캡처를 주고 코드를 생성하게 한 벤치마크다(294행) | **확인.** 초록 "given the screenshots as input", 484개의 실제 웹 페이지 | [arXiv 2403.03163 초록](https://arxiv.org/abs/2403.03163) |
| Design2Code 벤치마크도 정적인 화면만 평가했다(294행) | **확인.** 부록 B에서 페이지를 독립 실행할 수 있도록 모든 `<script>` 태그를 제거했고, 평가는 기준 화면과 생성 화면의 시각적 유사도로 한다. 한계 절 4번이 "Extending from static webpages to also include dynamic webpages"를 향후 과제로 들고, 결론도 "generate UIs that support dynamic user interactions"를 향후 방향으로 든다 | [논문 부록 B](https://arxiv.org/html/2403.03163v3#A2), [§2.3](https://arxiv.org/html/2403.03163v3#S2.SS3), 같은 논문 Limitations 4·Conclusion |
| 이 과제에서도 모델들은 화면의 요소를 빠짐없이 재현하고 레이아웃을 맞추는 데 한계를 보였다(295행) | **확인.** 초록 "models mostly lag in recalling visual elements from the input webpages and generating correct layout designs". §4.4 그림 7에 누락 요소와 배치 오류를 self-revision으로 고친 사례가 있다 | [arXiv 2403.03163 초록](https://arxiv.org/abs/2403.03163), [§4.4](https://arxiv.org/html/2403.03163v3#S4.SS4) |
| 참고 자료의 Design2Code 서지(Chenglei Si 외, NAACL 2025) | **확인.** arXiv v3 저자 목록과 대조. 학회 표기는 이전 기록에서 확인한 값을 다시 대조하지 않았다 | [arXiv 2403.03163](https://arxiv.org/abs/2403.03163) |

## 한계

- 검토 도중 사용자 요청으로 단락이 두 번 줄었다(한계 절 인용 블록 삭제 → `<script>` 제거 설명 삭제). Codex가 확인한 인용문 일치(163자)와 `<script>` 제거 사실은 최종 원고에 더는 직접 나오지 않지만, 294행 '정적인 화면만 평가했다'의 근거로 위 표에 남겼다.
- Design2Code 논문에는 v1(2024-03)~v3(2025-02)이 있고, 이번 대조는 v3 기준이다. 초록 문구는 판마다 조금씩 다르다.

# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

Korean-language static blog ("개발수양록") by 정상혁, built with JBake 2.6.7 (via the `org.jbake.site` Gradle plugin 5.5.0). Deployed via Netlify.

## Build Commands

```bash
# Build the site (generates into output/)
./gradlew bake

# Clean and rebuild
./gradlew clean bake
```

Requires JDK 25 (configured via `.sdkmanrc` as `25-tem`). Use `sdk env` if using SDKMAN.

## Architecture

- **Content**: `src/content/` — AsciiDoc (`.adoc`) files. 2 types: `post` and `page`.
- **Templates**: `src/templates/` — FreeMarker (`.ftl`). Theme is "Future Imperfect" (ported from HTML5 UP by manikmagar).
- **Assets**: `src/assets/` — CSS, JS, fonts, images served as-is.
- **Config**: `src/jbake.properties` — site metadata, menu items, sidebar config, social links, rendering options.
- **Output**: `output/` (gitignored).
- **Fact checks**: `fact-checks/` — 글별 사실 관계 검증 기록(`<slug>-<YYYY-MM-DD>.md`). `/fact-check` 스킬이 작성한다.

## Commit Conventions

커밋 메시지 제목(첫 줄)은 공백을 포함해 50자 이내로 쓴다. Git 공식 문서(`git commit` 매뉴얼의 DISCUSSION)가 권하는 길이이고, 이 저장소 커밋 제목의 중간값(48자)에도 맞는다. 한글은 터미널에서 2칸을 차지하므로 `git log --oneline`에서 잘리지 않게 하려면 이 한도 안에서도 짧을수록 좋다.

제목에는 무엇을 바꿨는지만 적고, 바꾼 이유나 세부 항목은 빈 줄 뒤 본문에 적는다. 본문은 항목이 여러 개면 문단이나 목록으로 나눈다.

## Content Conventions

New posts go in `src/content/` as `.adoc` files with this header format:

```adoc
= Post Title
정상혁
2026-02-18
:jbake-type: post
:jbake-status: published
:jbake-tags: tag1, tag2
:description: Brief description
:idprefix:
```

`:jbake-last_updated:`처럼 게시 후 수정할 때만 넣는 필드와 필드별 규칙은 `create-post` 스킬에 있다.

Post images go in `src/content/img/<topic-slug>/`.

### 단어 선택

글을 쓰거나 교열할 때 아래 단어 선호를 따른다. 초안을 쓴 뒤 해당 단어를 grep으로 뽑아 한 건씩 문맥에 맞게 바꾼다.

**여러 뜻으로 돌려 쓰는 동사는 구체적인 동사로 바꾼다.** '적다', '쓰다', '따지다', '읽다·읽히다', '정하다'는 AI가 쓴 초안에 특히 자주 나오고, 무엇을 어떻게 한다는 것인지 드러나지 않는다.

| 피할 표현 | 문맥에 따라 고를 표현 |
|---|---|
| 글·코드·스펙을 쓰다, 적다 | 작성하다, 생성하다, 기술하다 |
| ~라고 적다, 쓰다 | 명시하다, 지정하다, 밝히다, 설명하다 |
| 도구·소프트웨어를 쓰다 | 사용하다 |
| 돈·토큰·전기를 쓰다 | 지출하다, 소비하다 |
| 주장을 따지다, 따져 보다 | 반박하다, 반론을 제시하다, 사례와 수치로 확인하다 |
| 문장·주장이 ~로 읽히다, ~로 읽을 수 있다 | 해석되다, 해석될 수도 있다, 이해되다, 받아들여지다 |
| 의도·흐름·맥락을 읽다 | 파악하다, 해석하다, 추론하다 |
| 무엇을 할지·정책을 정하다 | 결정하다, 확정하다 |
| 값·횟수·시간을 정하다, 정해진 값 | 설정하다, 지정하다 |
| 스펙·규칙이 ~을 정하다 | 규정하다, 명시하다 |
| 무엇이 비용·시간을 정하다 | 좌우하다 |

파일·코드·로그를 실제로 읽는 동작(예: 'AI가 관련 파일을 읽는다', '사람이 읽지 않는 바이너리')은 구체적인 뜻이므로 그대로 둔다.
'정하다'는 `grep -nP '(?<![가-힣])정(하|한|할|했|해|합)'`으로 뽑으면 결정·지정·확정 같은 단어가 섞이지 않는다.

"사정이 다릅니다", "차이가 드러납니다"처럼 내용이 없는 서술도 무엇이 어떻게 다른지를 직접 말하는 문장으로 바꾼다.

**DB 용어는 순화하지 않는다.** 데이터베이스 table은 '표'가 아니라 '테이블', SQL statement는 '문장'이 아니라 'SQL 구문'(문맥상 SQL이 분명하면 '구문')으로 쓴다. '표'는 문서의 비교 표와, '문장'은 일반 문장과 구분되지 않기 때문이다. '표현식'(expression)이나 문서의 비교 표처럼 다른 뜻으로 쓴 자리는 그대로 둔다.

### 파일명을 바꿀 때의 redirect

글의 파일명이 곧 주소(`/<slug>.html`)이므로, 이미 게시된 글의 파일명을 바꾸면 `src/assets/_redirects`에 옛 주소를 새 주소로 넘기는 301 규칙을 추가한다.
Netlify는 확장자 없는 주소(`/<slug>`)로도 페이지를 열어 주므로, 규칙은 `.html` 주소와 확장자 없는 주소 두 줄을 한 쌍으로 넣는다.

```
/old-slug.html /new-slug.html 301
/old-slug /new-slug.html 301
```

배포 후 `curl -sI https://blog.benelog.net/old-slug`로 두 주소 모두 301과 새 `location`이 오는지 확인한다.

## Template Structure

Key layout chain: `header.ftl` → `menu.ftl` → page-specific template → `commons/sidebar.ftl` → `footer.ftl`

- `post.ftl` / `page.ftl` — main content layouts
- `index.ftl` — homepage with pagination (3 posts per page)
- `post/` subdirectory — post-specific partials (header, content, prev/next navigation)
- `commons/` subdirectory — shared components (sidebar, disqus, analytics, social links, share buttons)

## Key Config Notes

- Site menu items are defined in `jbake.properties` as `site.menus.main` entries
- Disqus comments (`blog-benelog`) and Google Analytics are configured in properties and rendered by templates in `commons/`
- Pagination is set to 3 posts per page via `index.posts_per_page=3`

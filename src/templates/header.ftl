<!DOCTYPE html>
<html lang="ko">
  <head>
    <meta charset="utf-8"/>
    <title><#if (content.title)??><#escape x as x?xml>${content.title}</#escape> - </#if>${config.site_title}</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <#-- description이 없는 글은 본문의 첫 문단들을 150자로 잘라 대신 사용한다 -->
    <#assign pageDesc = (content.description)!"">
    <#if !pageDesc?has_content && (content.body)?? && (content.type)?? && (content.type == 'post' || content.type == 'page')>
      <#list content.body?matches(r'<div class="paragraph">\s*<p>(.*?)</p>', 's') as m>
        <#assign pageDesc = pageDesc + " " + m?groups[1]?replace(r'<[^>]+>', '', 'r')?trim>
        <#if pageDesc?trim?length gt 300><#break></#if>
      </#list>
      <#assign pageDesc = pageDesc?replace('&#8216;', '‘')?replace('&#8217;', '’')?replace('&#8220;', '“')?replace('&#8221;', '”')?replace('&#8230;', '…')?replace('&#8212;', '—')?replace('&lt;', '<')?replace('&gt;', '>')?replace('&quot;', '"')?replace('&amp;', '&')?replace(r'&#[0-9]+;|&[a-z]+;', '', 'r')?replace(r'\s+', ' ', 'r')?trim>
      <#if pageDesc?length gt 150><#assign pageDesc = pageDesc[0..<150]?trim + "…"></#if>
    </#if>
    <#if !pageDesc?has_content><#assign pageDesc = config.sidebar_intro_summary></#if>
    <meta name="description" content="<#escape x as x?xml>${pageDesc}</#escape>">
    <meta name="author" content="${content.author!config.site_author}">
    <meta name="keywords" content="<#if content.tags?has_content><#list content.tags as tag>${tag}<#sep>, </#list></#if>">
    <meta name="generator" content="JBake">
    <meta property="og:url" content="${config.site_host}${((content.uri)!"")?remove_ending('.html')}"/>
    <meta property="og:type" content="<#if (content.type)?? && content.type == 'post'>article<#else>website</#if>"/>
    <meta property="og:title" content="<#escape x as x?xml><#if (content.title)??>${content.title} - </#if>${config.site_title}</#escape>"/>
    <meta property="og:description" content="<#escape x as x?xml>${pageDesc}</#escape>"/>
    <meta property="og:image" content="${config.site_host}<#if (content.og)??>${content.og.image}<#else>${config.sidebar_intro_pic_src}</#if>"/>
    <#if (content.type)?? && content.type == 'post'>
    <meta property="article:author" content="<#escape x as x?xml>${content.author!config.site_author}</#escape>"/>
    </#if>

    <link rel="stylesheet" href="<#if (content.rootpath)??>${content.rootpath}<#else></#if>css/google-font.css" />
    <link rel="stylesheet" href="<#if (content.rootpath)??>${content.rootpath}<#else></#if>css/font-awesome.min.css" />
    <link rel="stylesheet" href="<#if (content.rootpath)??>${content.rootpath}<#else></#if>css/main.css" />
    <link rel="stylesheet" href="<#if (content.rootpath)??>${content.rootpath}<#else></#if>css/add-on.css" />
    <link rel="stylesheet" href="<#if (content.rootpath)??>${content.rootpath}<#else></#if>css/monokai-sublime.css">

    <link rel="icon" type="image/svg+xml" href="<#if (content.rootpath)??>${content.rootpath}<#else></#if>img/favicon/favicon.svg">
    <link rel="shortcut icon" href="<#if (content.rootpath)??>${content.rootpath}<#else></#if>img/favicon/favicon.png">
  </head>
  <body>

<!DOCTYPE html>

<#include init />

<html class="${root_css_class}" dir="<@liferay.language key="lang.dir" />" lang="${w3c_language_id}">

<head>
	<title>${the_title}</title>

	<@liferay_util["include"] page=top_head_include />
</head>

<script type="text/javascript">
	alepoColor50 = '${alepoColor50}';
	alepoColor100 = '${alepoColor100}';
	alepoColor200 = '${alepoColor200}';
	alepoColor300 = '${alepoColor300}';
	alepoColor400 = '${alepoColor400}';
	alepoColor500 = '${alepoColor500}';
	alepoColor600 = '${alepoColor600}';
	alepoColor700 = '${alepoColor700}';
	alepoColor800 = '${alepoColor800}';
	alepoColor900 = '${alepoColor900}';
	alepoColor950 = '${alepoColor950}';
	$(document).ready(function(){
		document.documentElement.style.setProperty('--alepo-color50', alepoColor50);
		document.documentElement.style.setProperty('--alepo-color100', alepoColor100);
		document.documentElement.style.setProperty('--alepo-color200', alepoColor200);
		document.documentElement.style.setProperty('--alepo-color300', alepoColor300);
		document.documentElement.style.setProperty('--alepo-color400', alepoColor400);
		document.documentElement.style.setProperty('--alepo-color500', alepoColor500);
		document.documentElement.style.setProperty('--alepo-color600', alepoColor600);
		document.documentElement.style.setProperty('--alepo-color700', alepoColor700);
		document.documentElement.style.setProperty('--alepo-color800', alepoColor800);
		document.documentElement.style.setProperty('--alepo-color900', alepoColor900);
		document.documentElement.style.setProperty('--alepo-color950', alepoColor950);
	});
</script>

<body class="portal-popup ${css_class}">

<@liferay_util["include"] page=content_include />

<@liferay_util["include"] page=bottom_ext_include />

</body>

</html>
<!DOCTYPE html>

<#include init />

<html class="${root_css_class}" dir="<@liferay.language key="lang.dir" />" lang="${w3c_language_id}">

<head>
	<title>${the_title}</title>

	<@liferay_util["include"] page=top_head_include />
</head>

<script type="text/javascript">
    globalDateFormat = "dd-MMM-yyyy";
    globalTimeFormat = "HH:mm:ss";
    globalServerDateTime = null;
    calendarDateFormat = "dd-M-yy";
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
	alepoColorWhite='#ffffff';
	alepoColorBlack='#1b1e21';
	<#if globalDateFormat??>
        globalDateFormat = '${globalDateFormat!"dd-MMM-yyyy"}';
        globalTimeFormat = '${globalTimeFormat!"HH:mm:ss"}';
        globalServerDateTime = '${globalServerDateTime!""}';
        calendarDateFormat = '${calendarDateFormat!"dd-M-yy"}';
    </#if>
	$(document).ready(function(){
		var isDarkTheme = localStorage.getItem('darkTheme');
		if (isDarkTheme === 'true') {
			applyColor('moon'); 
		}else{
			applyColor('sun');
		}
	});
</script>

<body class="portal-popup ${css_class}">
<div id="ajaxLoaderBackdrop" style="display: none;">
    <div class="loader"></div>
</div>
<@liferay_util["include"] page=content_include />

<@liferay_util["include"] page=bottom_ext_include />

</body>

</html>
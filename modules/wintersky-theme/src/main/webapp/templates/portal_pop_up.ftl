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
	alepoColorWhite='#ffffff';
	alepoColorBlack='#1b1e21';
	$(document).ready(function(){
		var isDarkTheme = localStorage.getItem('darkTheme');
		if (isDarkTheme === 'true') {
			applyColor('moon'); 
		}else{
			applyColor('sun');
		}
	function applyColor(colorTheme){
			if(colorTheme==='moon')
			{
				$('body.default').addClass('moon').removeClass('sun');
				jQuery('.modal-header').addClass('bg-dark');
				document.documentElement.style.setProperty('--alepo-color950', alepoColor50);
				document.documentElement.style.setProperty('--alepo-color900', alepoColor100);
				document.documentElement.style.setProperty('--alepo-color800', alepoColor200);
				document.documentElement.style.setProperty('--alepo-color700', alepoColor300);
				document.documentElement.style.setProperty('--alepo-color600', alepoColor400);
				document.documentElement.style.setProperty('--alepo-color500', alepoColor500);
				document.documentElement.style.setProperty('--alepo-color400', alepoColor600);
				document.documentElement.style.setProperty('--alepo-color300', alepoColor700);
				document.documentElement.style.setProperty('--alepo-color200', alepoColor800);
				document.documentElement.style.setProperty('--alepo-color100', alepoColor900);
				document.documentElement.style.setProperty('--alepo-color50', alepoColor950);
				document.documentElement.style.setProperty('--nav-text-color', '#fff');
				document.documentElement.style.setProperty('--alepo-color-black',alepoColorWhite);
				document.documentElement.style.setProperty('--alepo-color-white',alepoColorBlack);
				document.documentElement.style.setProperty('--alepo-color0', alepoColorWhite);
				document.documentElement.style.setProperty('--alepo-color1000',alepoColorBlack);
				document.documentElement.style.setProperty('--alepo-color0',alepoColorBlack);
				document.documentElement.style.setProperty('--alepo-color1000',alepoColorWhite);
			}else {
				$('body.default').addClass('sun').removeClass('moon');
				jQuery('.modal-header').removeClass('bg-dark');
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
				document.documentElement.style.setProperty('--alepo-color-black', alepoColorBlack);
				document.documentElement.style.setProperty('--alepo-color-white',alepoColorWhite);
				document.documentElement.style.setProperty('--alepo-background', alepoColor50);
				document.documentElement.style.setProperty('--alepo-color0', alepoColorWhite);
				document.documentElement.style.setProperty('--alepo-color1000',alepoColorBlack);
			}
		}
	});
</script>

<body class="portal-popup ${css_class}">

<@liferay_util["include"] page=content_include />

<@liferay_util["include"] page=bottom_ext_include />

</body>

</html>
<!DOCTYPE html>

<#include init />

<html class="${root_css_class}" dir="<@liferay.language key="lang.dir" />" lang="${w3c_language_id}">

<head>
	<title>${html_title}</title>

	<meta content="initial-scale=1.0, width=device-width" name="viewport" />

	<@liferay_util["include"] page=top_head_include />
</head>

<body class="${css_class}">

<@liferay_ui["quick-access"] contentId="#main-content" />

<@liferay_util["include"] page=body_top_include />

<script type="text/javascript">
	globalDateFormat = "dd-MMM-yyyy";
	globalTimeFormat = "HH:mm:ss";
	globalServerDateTime = null;
	calendarDateFormat = "dd-M-yy";
	toastTimeProperty = '${toastTimeProperty}';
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
	var logoLightPath = '${logo_light_path}';
    var logoDarkPath = '${logo_dark_path}';
    var defaultLightLogo = '${themeDisplay.getPathThemeImages()}/logo/logo-light.png';
    var defaultDarkLogo = '${themeDisplay.getPathThemeImages()}/logo/logo-dark.png';
    var initialIsDark = ${is_dark_theme?string};

	<#if globalDateFormat??>
		globalDateFormat = '${globalDateFormat}';
		globalTimeFormat = '${globalTimeFormat}';
		globalServerDateTime = '${globalServerDateTime}';
		calendarDateFormat = '${calendarDateFormat}';
	</#if>
		function loadLogo(isDark) {
		var logoPath = isDark ? logoDarkPath : logoLightPath;
				var fallbackPath = isDark ? defaultDarkLogo : defaultLightLogo;

				var img = new Image();
				img.onload = function() {
		$('#adminLogo').attr('src', logoPath);
		};
				img.onerror = function() {
		$('#adminLogo').attr('src', fallbackPath);
		};
				img.src = logoPath;
			}

			function updateTheme(isDark) {
		if (isDark) {
		$("#toggle-color use").attr("href", "/o/wintersky-theme/images/clay/icons.svg#sun");
		applyColor('moon');
		} else {
		$("#toggle-color use").attr("href", "/o/wintersky-theme/images/clay/icons.svg#moon");
		applyColor('sun');
		}
				loadLogo(isDark);
				document.cookie = "darkTheme=" + isDark + ";path=/;";
			}

	$(document).ready(function(){
		$('[data-toggle="popover"]').popover();
		var isDarkTheme = initialIsDark;

		updateTheme(isDarkTheme);

		$("#toggle-color").click(function() {
		isDarkTheme = !isDarkTheme;
		updateTheme(isDarkTheme);
		});
    });
</script>

<div class="d-flex flex-column min-vh-100">
	<#if show_control_menu>
        <@liferay.control_menu />
    </#if>

	<div class="d-flex flex-column flex-fill" id="wrapper">
		<#if show_header>
			<header id="banner">
				<div class="navbar navbar-classic navbar-top py-3 px-0" id="header-wrapper">
					<div class="container-fluid user-personal-bar nav_ht">
						<div class="align-items-center autofit-row">
							<a class="${logo_css_class} align-items-center d-md-inline-flex d-sm-none d-none logo-md" href="${themeDisplay.getPortalURL()}/group/admin" title="<@liferay.language_format arguments="" key="go-to-x" />">
								<img id="adminLogo" alt="${logo_description}" class="mr-2" height="40" src="${initial_logo_path}" />

								<#if show_site_name>
									<h2 class="font-weight-bold h2 mb-0 text-dark" role="heading" aria-level="1">${site_name}</h2>
								</#if>
							</a>

							<#assign preferences = freeMarkerPortletPreferences.getPreferences({"portletSetupPortletDecoratorId": "barebone", "destination": "/search"}) />

							<div class="autofit-col autofit-col-expand">
								
							</div>
							<div class="autofit-col pl-2 mr-2 lang_ht">
								<a><svg class="lexicon-icon lexicon-icon-moon" role="presentation" id="toggle-color"><use href="/o/wintersky-theme/images/clay/icons.svg#moon"></use></svg></a>
							</div>
							<div class="autofit-col pl-2 mr-2 vertical-bar ">
								<@liferay_portlet["runtime"]
												defaultPreferences=default_preferences
												portletProviderAction=portletProviderAction.VIEW
												portletProviderClassName="com.liferay.portal.kernel.servlet.taglib.ui.LanguageEntry"/>
							</div>
							<div class="autofit-col pl-1">
								<@liferay.user_personal_bar />
							</div>
							<div class="autofit-col pl-1">
								<a title="${user_first_name+' '+user_last_name}<br><br><h6>${user_roles}</h6>" data-toggle="popover" data-html="true" data-trigger="hover" data-placement="bottom" data-content="<b><@liferay.language key="last.login.time" /> : </b><br> ${last_login_time}">
								<label>${user_first_name+' '+user_last_name}</label>
								</a>
							</div>
						</div>
					</div>
				</div>

				<div class="navbar navbar-classic navbar-expand-md navbar-light pb-3 px-0" id="navbar-wrapper" >
					<div class="container-fluid px-0">
						<a class="${logo_css_class} align-items-center d-inline-flex d-md-none logo-xs" href="${site_default_url}" rel="nofollow">
							<img alt="${logo_description}" class="mr-2" height="56" src="${site_logo}" />

							<#if show_site_name>
								<h2 class="font-weight-bold h2 mb-0 text-dark">${site_name}</h2>
							</#if>
						</a>

						<#include "${full_templates_path}/navigation.ftl" />
					</div>
				</div>
			</header>
		</#if>

		<section class="${portal_content_css_class} flex-fill" id="content">
			<h2 class="sr-only" role="heading" aria-level="1">${the_title}</h2>

			<#if selectable>
				<@liferay_util["include"] page=content_include />
			<#else>
				${portletDisplay.recycle()}

				${portletDisplay.setTitle(the_title)}

				<@liferay_theme["wrap-portlet"] page="portlet.ftl">
					<@liferay_util["include"] page=content_include />
				</@>
			</#if>
		</section>

		<#if show_footer>
			<footer id="footer" role="contentinfo">
				<div class="container-fluid p-3">
					<div class="row px-2">
						<div class="col-4 text-center text-md-left">
							<@liferay.language key="footer-copyright" />
							<a class="footer-text-color" target="_blank" href="<@liferay.language key="footer.company.url" />" rel="external"><@liferay.language key="footer.company" /></a>&nbsp;<@liferay.language key="footer.year" />&nbsp;
							| &nbsp;<a class="footer-text-color" href="/o/alepo-theme/html/agreement.html" target="popup" 
  									onclick="window.open('/o/alepo-theme/html/agreement.html','popup','width=600,height=600'); return false;"><@liferay.language key="footer.company.agreement" /></a> 
						</div>
						<div class="col text-center text-md-left">
						<marquee class="license_expiration_message"> ${license_expiration_message} </marquee>
						</div>
					</div>
				</div>
			</footer>
		</#if>
	</div>
</div>

<@liferay_util["include"] page=body_bottom_include />

<@liferay_util["include"] page=bottom_include />

</body>

</html>
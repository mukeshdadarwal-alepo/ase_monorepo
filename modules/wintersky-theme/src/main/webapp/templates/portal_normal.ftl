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
        <#if globalDateFormat??>
            globalDateFormat = '${globalDateFormat}';
        globalTimeFormat = '${globalTimeFormat}';
        globalServerDateTime = '${globalServerDateTime}';
        calendarDateFormat = '${calendarDateFormat}';
		</#if>
            $(document).ready(function(){
                $('[data-toggle="popover"]').popover();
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
                                <img alt="${logo_description}" class="mr-2" height="40" src="${site_logo}" />

                                <#if show_site_name>
                                    <h2 class="font-weight-bold h2 mb-0 text-dark" role="heading" aria-level="1">${site_name}</h2>
                                </#if>
                                </a>

                                <#assign preferences = freeMarkerPortletPreferences.getPreferences({"portletSetupPortletDecoratorId": "barebone", "destination": "/search"}) />

							<div class="autofit-col autofit-col-expand">
								
							</div>
							
							<div class="autofit-col p-1 vertical-bar">
								<span class="inline-item">
								<a class="alepo-theme-color url-font" title="${user_name}<br><br><h6>${user_roles}</h6>" data-toggle="popover" data-html="true" data-trigger="hover" data-placement="bottom" data-content="<b><@liferay.language key="last.login.time" /> : </b><br> ${last_login_time}">${user_name}</a>
								</span>
							</div>

							<div class="autofit-col p-1 vertical-bar">
								<span class="inline-item">
									<a class="alepo-theme-color url-font" href="${sign_out_url}"><@liferay.language key="custom_sign-out" /></a>
								</span>
							</div>
							<div class="autofit-col p-1">
                                <span class="inline-item">
                                    (<a class="alepo-theme-color url-font pr-1 pl-1"  href="/c/portal/update_language?p_l_id=${layout.getPlid()}&amp;redirect=${current_url}&amp;languageId=en_US" target="_self"
                                        id="_com_liferay_site_navigation_language_web_portlet_SiteNavigationLanguagePortlet_kldx______menu__english_2d_united_2d_states__1">
                                        EN</a> | 
                                    <a class="alepo-theme-color url-font pr-1 pl-1"  href="/c/portal/update_language?p_l_id=${layout.getPlid()}&amp;redirect=${current_url}&amp;languageId=ar_SA" target="_self"
                                        id="_com_liferay_site_navigation_language_web_portlet_SiteNavigationLanguagePortlet_kldx______menu___2d___1">
                                        AR</a>)
                                </span>
							</div>
						</div>
					</div>
				</div>

                    <div class="navbar navbar-classic navbar-expand-md navbar-light pb-3 px-0" id="navbar-wrapper">
                        <div class="container-fluid px-0">
                            <a class="${logo_css_class} align-items-center d-inline-flex d-md-none logo-xs"
                                href="${site_default_url}" rel="nofollow">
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
                    <div class="container">
                        <div class="row px-2">
                            <div class="col-md-5 text-center text-md-left">
                                <@liferay.language key="footer-copyright" />
                                <a class="footer-text-color" target="_blank" href="<@liferay.language key="footer.company.url" />" rel="external">
                                <@liferay.language key="footer.company" /></a>&nbsp;
                                <@liferay.language key="footer.year" />&nbsp;| &nbsp;<a class="footer-text-color" href="/o/alepo-theme/html/agreement.html"
                                    target="popup"
                                    onclick="window.open('/o/alepo-theme/html/agreement.html','popup','width=600,height=600'); return false;">
                                    <@liferay.language key="footer.company.agreement" />
                                </a>
                            </div>
                            <div class="col-md-7 text-center text-md-left">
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
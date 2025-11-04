<!DOCTYPE html>

<#include init />

<html class="${root_css_class}" dir="<@liferay.language key="lang.dir" />" lang="${w3c_language_id}">

<head>
	<title><@liferay.language key="demo" /> ${html_title}</title>

	<meta content="initial-scale=1.0, width=device-width" name="viewport" />

	<@liferay_util["include"] page=top_head_include />
<style>
  #ai-sidebar-container {
    position: fixed;
    top: 0;
    right: 0;
    height: 100vh;
    width: 20vw;
    min-width: 300px;
    transform: translateX(100%);
    transition: transform 0.3s ease;
    z-index: 99999;
    background: white;
    box-shadow: -2px 0 10px rgba(0,0,0,0.1);
  }

  #ai-sidebar-container.dragging {
    transition: none;
  }

  #ai-sidebar-container.expanded {
    transform: translateX(0);
  }

  #sidebar-toggle {
    position: fixed;
    right: 0;
    top: 50%;
    transform: translateY(-50%);
    width: 25px;
    height: 50px;
    background: #007bff;
    display: flex;
    align-items: center;
    justify-content: center;
    cursor: pointer;
    border-radius: 6px 0 0 6px;
    box-shadow: -2px 0 5px rgba(0,0,0,0.2);
    transition: right 0.3s ease;
    z-index: 100001;
    user-select: none;
  }

  #sidebar-toggle.dragging {
    transition: none;
  }

  body:has(#ai-sidebar-container.expanded) #sidebar-toggle {
    transform: translateY(-50%) translateX(calc(-1 * var(--sidebar-width, 20vw)));
  }

  #sidebar-toggle:hover {
    background: #0056b3;
  }

  #drag-handle {
    position: absolute;
    left: 0;
    top: 0;
    width: 4px;
    height: 100%;
    cursor: ew-resize;
    background: transparent;
    z-index: 100002;
  }

  #drag-handle:hover {
    background: rgba(0, 123, 255, 0.4);
    width: 6px;
  }

  #toggle-arrow {
    color: white;
    font-size: 20px;
    font-weight: bold;
  }

  #sidebar-content {
    width: 100%;
    height: 100%;
    background: white;
    overflow: hidden;
    position: relative;
  }

  #sidebar-content #sidebar-div-wrapper {
    width: 100% !important;
    height: 100% !important;
    position: relative !important;
    right: 0 !important;
  }

  #sidebar-content iframe {
    width: 100% !important;
    height: 100% !important;
    border: none !important;
    pointer-events: auto;
  }

  #sidebar-content.dragging iframe {
    pointer-events: none;
  }

  #content {
    transition: margin-right 0.3s ease;
    margin-right: 0 !important;
  }

  body:has(#ai-sidebar-container.expanded) #content {
    margin-right: var(--sidebar-width, 20vw) !important;
  }

  body {
    margin: 0 !important;
    padding: 0 !important;
    overflow-x: hidden;
  }

  @media (max-width: 768px) {
    #ai-sidebar-container {
      width: 100%;
      min-width: unset;
      right: -100%;
    }
    
    #ai-sidebar-container.expanded {
      right: 0;
    }
    
    #sidebar-toggle {
      width: 35px;
      height: 60px;
    }
    
    #ai-sidebar-container.expanded ~ #sidebar-toggle {
      right: calc(100% - 35px);
    }

    #drag-handle {
      display: none;
    }

    body:has(#ai-sidebar-container.expanded) #content {
      margin-right: 0 !important;
    }
  }
</style>
</head>

<body class="${css_class}">

<@liferay_ui["quick-access"] contentId="#main-content" />

<@liferay_util["include"] page=body_top_include />

<script type="text/javascript">
	globalDateFormat = "dd-MMM-yyyy";
	globalTimeFormat = "HH:mm:ss";
	globalServerDateTime = null;
	calendarDateFormat = "dd-M-yy";
	toastTimeProperty = '${toastTimeProperty!""}';
	alepoColor50 = '${alepoColor50!"#fff0f1"}';
	alepoColor100 = '${alepoColor100!"#ffe2e4"}';
	alepoColor200 = '${alepoColor200!"#ffc9cf"}';
	alepoColor300 = '${alepoColor300!"#ff9da9"}';
	alepoColor400 = '${alepoColor400!"#ff667b"}';
	alepoColor500 = '${alepoColor500!"#ff3152"}';
	alepoColor600 = '${alepoColor600!"#f00e3c"}';
	alepoColor700 = '${alepoColor700!"#e10538"}';
	alepoColor800 = '${alepoColor800!"#aa0732"}';
	alepoColor900 = '${alepoColor900!"#910a31"}';
	alepoColor950 = '${alepoColor950!"#520016"}';
	alepoColorWhite='#ffffff';
	alepoColorBlack='#1b1e21';
	var logoLightPath = '${logo_light_path!""}';
    var logoDarkPath = '${logo_dark_path!""}';
															 
														   
    var defaultLightLogo = '${themeDisplay.getPathThemeImages()}/logo/logo-light.png';
    var defaultDarkLogo = '${themeDisplay.getPathThemeImages()}/logo/logo-dark.png';
    var initialIsDark = ${(is_dark_theme!false)?string};

	<#if globalDateFormat??>
		globalDateFormat = '${globalDateFormat!"dd-MMM-yyyy"}';
		globalTimeFormat = '${globalTimeFormat!"HH:mm:ss"}';
		globalServerDateTime = '${globalServerDateTime!""}';
		calendarDateFormat = '${calendarDateFormat!"dd-M-yy"}';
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
	<#if show_control_menu!false>
        <@liferay.control_menu />
    </#if>

	<div class="d-flex flex-column flex-fill" id="wrapper">
		<#if show_header!false>
			<header id="banner">
				<div class="navbar navbar-classic navbar-expand-md navbar-light pb-3 px-0" id="navbar-wrapper" >
					<div class="container-fluid px-0">
						<a class="${logo_css_class!""} align-items-center d-inline-flex d-md-none logo-xs" href="${site_default_url!""}" rel="nofollow">
							<img alt="${logo_description!""}" class="mr-2" height="56" src="${site_logo!""}" />

							<#if show_site_name!false>
								<h2 class="font-weight-bold h2 mb-0 text-dark">${site_name!""}</h2>
							</#if>
						</a>

						<#include "${full_templates_path}/navigation.ftl" />
					</div>
				</div>
			</header>
		</#if>

		<section class="${portal_content_css_class!""} flex-fill" id="content">
			<h2 class="sr-only" role="heading" aria-level="1">${the_title!""}</h2>

			<#if selectable!false>
				<@liferay_util["include"] page=content_include />
			<#else>
				${portletDisplay.recycle()}

				${portletDisplay.setTitle(the_title!"")}

				<@liferay_theme["wrap-portlet"] page="portlet.ftl">
					<@liferay_util["include"] page=content_include />
				</@>
			</#if>
		</section>

		<#if show_footer!false>
			<footer id="footer" role="contentinfo">
				<div class="container-fluid p-3">
					<div class="row px-2">
						<div class="col-4 text-center text-md-left">
							<@liferay.language key="footer-copyright" />
							<a class="footer-text-color" target="_blank" href="<@liferay.language key="footer.company.url" />" rel="external"><@liferay.language key="footer.company" /></a>&nbsp;<@liferay.language key="footer.year" />&nbsp;
																																					   
																																																																																	 
						</div>
						<div class="col text-center text-md-left">
						<marquee class="license_expiration_message"> ${license_expiration_message!""} </marquee>
						</div>
					</div>
				</div>
			</footer>
		</#if>
	</div>
</div>

<@liferay_util["include"] page=body_bottom_include />

<@liferay_util["include"] page=bottom_include />


<#if is_signed_in && (is_aiAgentAssist_enabled!false)>
<div id="sidebar-toggle">
  <span id="toggle-arrow">&lt;</span>
</div>

<div id="ai-sidebar-container">
  <div id="drag-handle"></div>
  <div id="sidebar-content"></div>
</div>

<script>
  function initializeAiSidebar() {
    var container = document.getElementById('ai-sidebar-container');
    if (!container || container.dataset.aiSidebarInitialized) {
      return;
    }
    container.dataset.aiSidebarInitialized = 'true';

    var toggleBtn = document.getElementById('sidebar-toggle'),
        arrow = document.getElementById('toggle-arrow'),
        dragHandle = document.getElementById('drag-handle'),
        content = document.getElementById('sidebar-content'),
        main = document.querySelector('#content');

    var expanded = container.classList.contains('expanded'),
        dragging = false,
        startX = 0;
    
    window.aiSidebarWidgetLoaded = window.aiSidebarWidgetLoaded || false;

    function setWidth(px) {
      var w = Math.max(300, Math.min(window.innerWidth * 0.9, px));
      document.documentElement.style.setProperty('--sidebar-width', w + 'px');
      if(container) container.style.width = w + 'px';
      if (expanded && main) main.style.marginRight = w + 'px';
    }

    function ensureContentIsPresent() {
      setTimeout(function check() {
        var w = document.getElementById('sidebar-div-wrapper');
        if (w && content) {
          content.appendChild(w);
          w.style.cssText = 'position:relative;right:0;width:100%;height:100%;display:block';
        } else if (window.aiSidebarWidgetLoaded) {
          setTimeout(check, 500);
        }
      }, 500);
    }

    if (toggleBtn) {
      toggleBtn.onclick = function() {
        expanded = !container.classList.contains('expanded');
        if (expanded) {
          container.classList.add('expanded');
          if (arrow) arrow.innerHTML = '&gt;';
          setWidth(window.innerWidth * 0.3);

          var widgetWrapper = document.getElementById('sidebar-div-wrapper');
          if (window.aiSidebarWidgetLoaded && !widgetWrapper) {
            window.aiSidebarWidgetLoaded = false;
            var scriptTag = document.querySelector('script[src*="/widget/frame.js"]');
            if (scriptTag) {
              scriptTag.remove();
            }
          }

          if (!window.aiSidebarWidgetLoaded) {
            window.aiSidebarWidgetLoaded = true;
            window.chatArgsFrame = {
            	slug: "${ai_assistant_slug!''}",
            	domain: "${ai_assistant_domain!''}",
            	userData: {
            		authToken: "${authToken!''}",
            		companyDomain: "${company_domain!''}",
            		port: "${server_port!''}"
            		}
            	};
            var s = document.createElement('script');
            s.src = "${ai_assistant_domain!''}/widget/frame.js";
            s.crossOrigin = 'anonymous';
            s.onload = ensureContentIsPresent;
            document.body.appendChild(s);
          } else {
            ensureContentIsPresent();
          }
        } else {
          container.classList.remove('expanded');
          if (arrow) arrow.innerHTML = '&lt;';
          if (main) main.style.marginRight = '0';
        }
      };
    }

    if(dragHandle) {
        dragHandle.onmousedown = dragHandle.ontouchstart = function(e) {
            if (!container.classList.contains('expanded')) return;
            dragging = true;
            startX = e.clientX || e.touches[0].clientX;
            if(container) container.classList.add('dragging');
            if(toggleBtn) toggleBtn.classList.add('dragging');
            if(content) content.classList.add('dragging');
            if (main) main.style.transition = 'none';
            document.body.style.cssText += 'cursor:ew-resize;user-select:none';
            e.preventDefault();
        };
    }

    document.onmousemove = document.ontouchmove = function(e) {
      if (!dragging) return;
      var x = e.clientX || e.touches[0].clientX;
      if(container) setWidth(container.offsetWidth + (startX - x));
      startX = x;
      e.preventDefault();
    };

    document.onmouseup = document.ontouchend = function() {
      if (!dragging) return;
      dragging = false;
      if(container) container.classList.remove('dragging');
      if(toggleBtn) toggleBtn.classList.remove('dragging');
      if(content) content.classList.remove('dragging');
      if (main) main.style.transition = 'margin-right 0.3s ease';
      document.body.style.cssText = document.body.style.cssText.replace(/cursor:[^;]+;?/g,'').replace(/user-select:[^;]+;?/g,'');
    };
    
    window.onresize = function() {
        if (container && container.classList.contains('expanded')) setWidth(container.offsetWidth);
    };
  }

  if (typeof Liferay !== 'undefined') {
    Liferay.on('endNavigate', initializeAiSidebar);
  }

  if (document.readyState === 'loading') {
    document.addEventListener('DOMContentLoaded', initializeAiSidebar);
  } else {
    initializeAiSidebar();
  }
</script>
</#if>
<script>
document.body.style.cssText = 'margin: auto; width: auto !important;';
document.addEventListener('DOMContentLoaded', function() {
    new MutationObserver(function() {
        if (document.body.style.marginRight && document.body.style.marginRight !== 'auto') {
            document.body.style.margin = 'auto';
        }
    }).observe(document.body, {attributes: true, attributeFilter: ['style']});
});
</script>
</body>

</html>
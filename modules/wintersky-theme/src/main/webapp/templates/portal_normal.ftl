<!DOCTYPE html>

<#include init />

<html class="${root_css_class}" dir="<@liferay.language key="lang.dir" />" lang="${w3c_language_id}">

<head>
	<title><@liferay.language key="demo" /> ${html_title}</title>

	<meta content="initial-scale=1.0, width=device-width" name="viewport" />

	<@liferay_util["include"] page=top_head_include />
<style>
  /* AI Sidebar Container - Completely hidden when collapsed */
  #ai-sidebar-container {
    position: fixed;
    top: 0;
    right: -650px; /* Completely off-screen when collapsed */
    height: 100vh;
    width: 650px;
    transition: right 0.3s ease;
    z-index: 99999;
    background: white;
    box-shadow: -2px 0 10px rgba(0,0,0,0.1);
  }

  /* Expanded state - slide in from right */
  #ai-sidebar-container.expanded {
    right: 0; /* Slide into view */
  }

  /* Toggle button - Always visible, flush against right edge */
  #sidebar-toggle {
    position: fixed;
    right: 0; /* Flush against right edge */
    top: 300px;
    width: 20px;
    height: 60px;
    background: #007bff;
    display: flex;
    align-items: center;
    justify-content: center;
    cursor: pointer;
    border-radius: 8px 0 0 8px;
    box-shadow: -2px 0 5px rgba(0,0,0,0.2);
    transition: all 0.3s ease;
    z-index: 100001; /* Higher than sidebar */
  }

  /* Move arrow with sidebar when expanded */
  #ai-sidebar-container.expanded ~ #sidebar-toggle,
  body:has(#ai-sidebar-container.expanded) #sidebar-toggle {
    right: 650px; /* Move to the left edge of expanded sidebar */
  }

  #sidebar-toggle:hover {
    background: #0056b3;
    padding-left: 5px;
  }

  /* Arrow styling */
  #toggle-arrow {
    color: white;
    font-size: 20px;
    font-weight: bold;
  }

  /* Sidebar content area */
  #sidebar-content {
    width: 100%;
    height: 100%;
    background: white;
    overflow: hidden;
  }

  /* Ensure iframe fills the content area */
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
  }

  /* Main content - no margin by default */
  #content {
    transition: margin-right 0.3s ease;
    margin-right: 0 !important; /* No margin when sidebar is collapsed */
  }

  /* Content adjustment when sidebar is expanded */
  body:has(#ai-sidebar-container.expanded) #content,
  #ai-sidebar-container.expanded ~ * #content {
    margin-right: 650px !important;
  }

  /* Remove any body margin overrides */
  body {
    margin: 0 !important;
    padding: 0 !important;
    overflow-x: hidden;
  }

  /* Mobile responsive */
  @media (max-width: 768px) {
    #ai-sidebar-container {
      width: 100%;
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
  }

  /* Hide old elements */
  #chat-toggle-btn,
  #sidebar-close-btn,
  #sidebar-overlay {
    display: none !important;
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
<!-- Toggle arrow outside of container so it's always visible -->
<div id="sidebar-toggle" onclick="toggleSidebar()">
  <span id="toggle-arrow">&lt;</span>
</div>

<!-- AI Assistant Sidebar -->
<div id="ai-sidebar-container">
  <!-- Toggle arrow that floats on top -->
  <div id="sidebar-toggle" onclick="toggleSidebar()">
    <span id="toggle-arrow">&lt;</span>
  </div>
  
  <!-- The actual sidebar content -->
  <div id="sidebar-content">
    <!-- Widget will be loaded here -->
  </div>
</div>

<script>
(function() {
  // Check if already initialized to prevent duplicate execution
  if (window.aiSidebarInitialized) {
    return;
  }
  window.aiSidebarInitialized = true;

  // Use window properties instead of let to avoid redeclaration
  window.sidebarExpanded = false;
  window.widgetInitialized = false;

  window.toggleSidebar = function() {
    const container = document.getElementById('ai-sidebar-container');
    const arrow = document.getElementById('toggle-arrow');
    const mainContent = document.querySelector('#content');
    
    if (!window.sidebarExpanded) {
      // Expand sidebar
      container.classList.add('expanded');
      arrow.innerHTML = '&gt;';
      window.sidebarExpanded = true;
      
      // Initialize widget on first expansion
      if (!window.widgetInitialized) {
        initializeWidget();
        window.widgetInitialized = true;
      }
      
      // Adjust main content
      if (mainContent) {
        mainContent.style.marginRight = '650px';
        mainContent.style.transition = 'margin-right 0.3s ease';
      }
    } else {
      // Collapse sidebar
      container.classList.remove('expanded');
      arrow.innerHTML = '&lt;';
      window.sidebarExpanded = false;
      
      // Reset main content
      if (mainContent) {
        mainContent.style.marginRight = '0';
      }
    }
  }

  function initializeWidget() {
    window.chatArgsFrame = {
      slug: "${ai_assistant_slug!''}",
      domain: "${ai_assistant_domain!''}",
    };
    
    var s = document.createElement('script');
    s.setAttribute('src', '${ai_assistant_domain!''}/widget/frame.js');
    s.setAttribute('crossorigin', 'anonymous');
    
    s.onload = function() {
      setTimeout(function() {
        var wrapper = document.getElementById('sidebar-div-wrapper');
        var sidebarContent = document.getElementById('sidebar-content');
        
        if (wrapper && sidebarContent) {
          sidebarContent.appendChild(wrapper);
          wrapper.style.position = 'relative';
          wrapper.style.right = '0';
          wrapper.style.width = '100%';
          wrapper.style.display = 'block';
        }
      }, 500);
    };
    
    document.body.appendChild(s);
  }

  // Clean up any existing observers before creating new ones
  if (window.aiSidebarObserver) {
    window.aiSidebarObserver.disconnect();
  }

  // Use DOMContentLoaded or immediate execution if DOM is ready
  function setupObserver() {
    window.aiSidebarObserver = new MutationObserver(() => {
      if (document.body.style.marginRight && document.body.style.marginRight !== 'auto') {
        document.body.style.margin = '0';
      }
    });
    
    window.aiSidebarObserver.observe(document.body, {
      attributes: true,
      attributeFilter: ['style']
    });
  }

  if (document.readyState === 'loading') {
    document.addEventListener('DOMContentLoaded', setupObserver);
  } else {
    setupObserver();
  }
})();
</script>
</#if>
<script>
    // Place this at the end of your body or wrap in DOMContentLoaded
    document.body.style.cssText = 'margin: auto; width: auto !important;';
</script>
<script>
document.addEventListener('DOMContentLoaded', function() {
    const observer = new MutationObserver(() => {
        if (document.body.style.marginRight && document.body.style.marginRight !== 'auto') {
            document.body.style.margin = 'auto';
        }
    });
    
    observer.observe(document.body, {
        attributes: true,
        attributeFilter: ['style']
    });
});
</script>
</body>

</html>
<%@ include file="/init.jsp" %>
<%@ page import="com.liferay.portal.kernel.util.GetterUtil" %>
<%@ page import="com.liferay.portal.kernel.util.CookieKeys" %>
<%@ page import="com.liferay.portal.kernel.util.Validator" %>

<%
// Default paths
String defaultLightPath = "/o/wintersky-theme/images/infographics/infographics-light.svg";
String defaultDarkPath = "/o/wintersky-theme/images/infographics/infographics-dark.svg";

// Get paths from request attributes
String infographicsLightPath = (String)request.getAttribute("infographics_light_path");
if (Validator.isNull(infographicsLightPath)) {
    infographicsLightPath = defaultLightPath;
}

String infographicsDarkPath = (String)request.getAttribute("infographics_dark_path");
if (Validator.isNull(infographicsDarkPath)) {
    infographicsDarkPath = defaultDarkPath;
}

boolean initialIsDark = GetterUtil.getBoolean(CookieKeys.getCookie(request, "darkTheme"), false);

%>

<div class="infographics-portlet">
    <div class="infographics-container">
        <img id="themeInfographics"
             class="infographics-image"
             alt="Alepo Infographics"
             src="<%= initialIsDark ? infographicsDarkPath : infographicsLightPath %>" />
    </div>
</div>

<style>

.flex-fill {
    margin-top: 0px !important;
}
</style>

<aui:script>

    function loadInfographics(isDark) {
        var currentPath = isDark ? infographicsDarkPath : infographicsLightPath;
        $('#themeInfographics').attr('src', currentPath);
    }

    $(document).ready(function() {
        // Initial load
        loadInfographics(<%= initialIsDark %>);
        // Listen for theme toggle
        $(document).on('click', '#toggle-color', function() {
            setTimeout(function() {
                var isDark = document.cookie.split(';')
                    .some(cookie => cookie.trim() === 'darkTheme=true');
                loadInfographics(isDark);
            }, 100);
        });
    });
</aui:script>

<%
// Debug code to see all available attributes
java.util.Enumeration<String> attrs = request.getAttributeNames();
while (attrs.hasMoreElements()) {
    String attrName = attrs.nextElement();
    Object attrValue = request.getAttribute(attrName);
    if (attrName.contains("infographics")) {
        System.out.println("Request Attribute: " + attrName + " = " + attrValue);
    }
}
%>
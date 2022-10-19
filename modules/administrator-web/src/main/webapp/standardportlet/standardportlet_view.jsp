<%@page import="com.liferay.portal.kernel.theme.ThemeDisplay"%>
<%@page import="com.liferay.portal.kernel.util.WebKeys"%>
<%@ taglib uri="http://liferay.com/tld/ui" prefix="liferay-ui" %>

<%
ThemeDisplay themeDisplay = (ThemeDisplay) request.getAttribute(WebKeys.THEME_DISPLAY);
String title = themeDisplay.getLayout().getName(themeDisplay.getLocale());
%>
<br/><br/><br/><br/><br/><br/><br/><br/><br/><br/>
<div align="center">
<span><font size="4" color="black"><liferay-ui:message key="DEFAULT_MESSAGE"/> "<%=title %>"</font></span>
</div>
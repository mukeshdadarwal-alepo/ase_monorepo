<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.theme.ThemeDisplay"%>

<%
ThemeDisplay themeDisplay1 = (ThemeDisplay) request.getAttribute(WebKeys.THEME_DISPLAY);
String title = themeDisplay.getLayout().getName(themeDisplay.getLocale());
%>
<br/><br/><br/><br/><br/><br/><br/><br/><br/><br/>
<div align="center">
<span><font size="4" color="black"><liferay-ui:message key="DEFAULT_MESSAGE"/> "<%=title %>"</font></span>
</div>
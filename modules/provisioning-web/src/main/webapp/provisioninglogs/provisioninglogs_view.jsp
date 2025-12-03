<%@ include file="../init.jsp" %>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.kernel.util.PropsUtil"%>

<%-- Include the appropriate JSP based on legacy condition --%>
<% if (GetterUtil.getBoolean(PropsUtil.get("legacy.application"), false) || GetterUtil.getBoolean(PropsUtil.get("provisioning.legacy.application"), true)) { %>
    <jsp:include page="/provisioninglogs/provisioninglogs_list.jsp" />
<% } else { %>
    <jsp:include page="/webhooklogs/webhooklogs_list.jsp" />
<% } %>
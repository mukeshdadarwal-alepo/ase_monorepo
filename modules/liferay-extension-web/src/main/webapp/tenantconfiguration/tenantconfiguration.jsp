<%@page import="com.liferay.portal.kernel.security.auth.CompanyThreadLocal"%>
<%@page import="com.liferay.portal.kernel.util.ParamUtil"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>

<%
    request.setAttribute("formTenantConfiguration", true);
%>

<!-- Include the existing tenant form -->
<%@ include file="../tenant/tenant_form.jsp"%>

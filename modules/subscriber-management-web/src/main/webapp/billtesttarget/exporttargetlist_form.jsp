<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<jsp:directive.page isELIgnored="false" />
<%
    actionURL.setParameter("struts_action", "/ase/billtesttarget_view");
    actionURL.setParameter("CMD", "importUserList");
    actionURL.setParameter("input", request.getParameter("input"));
    boolean isNewList = request.getParameter("command").equals("add") ? true : false;
    request.setAttribute("isNewList", isNewList);
    actionURL.setParameter("isNewList", String.valueOf(isNewList));
%>
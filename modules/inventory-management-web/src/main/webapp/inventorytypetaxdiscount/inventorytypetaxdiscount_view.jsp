<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@ page import="com.alepo.product.ase.model.TroubleTickets"%>
<%
	Log logger = LogFactoryUtil.getLog(TroubleTickets.class);
    String struts_path = "/ase/troubleticket_action";
    PortletURL searchURL = renderResponse.createRenderURL();
    searchURL.setParameter("struts_action", struts_path);
    searchURL.setParameter("CMD", "search");
    PortletURL addURL = renderResponse.createRenderURL();
    addURL.setParameter("struts_action", struts_path);
    addURL.setParameter("CMD", "form");
%>
<alepo-core:help name="ticketActions-guide"/>
<div id="inventorytypetaxdiscount-content-panel">
		<jsp:include page="inventorytypetaxdiscount_list.jsp"></jsp:include>
</div>	
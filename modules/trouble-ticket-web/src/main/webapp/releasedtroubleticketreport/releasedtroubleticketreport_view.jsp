<%@ include file="../init.jsp"%>
<%@ page import="com.alepo.se.crm.tt.model.TroubleTickets"%>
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
<div id="ticketrelease-content-panel">
		<jsp:include page="releasedtroubleticketreport_list.jsp"></jsp:include>
</div>	
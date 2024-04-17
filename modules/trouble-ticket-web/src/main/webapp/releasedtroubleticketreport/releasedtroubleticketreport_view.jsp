<%@ include file="../init.jsp"%>
<%@ page import="com.alepo.se.crm.tt.model.TroubleTickets"%>
<%
	Log logger = LogFactoryUtil.getLog(TroubleTickets.class);
    String struts_path = "/ase/troubleticket_action";
    PortletURL searchURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    searchURL.setParameter("mvcPath", "/troubleticket/troubleticket_search.jsp");
    searchURL.setParameter("CMD", "search");
    PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    addURL.setParameter("mvcPath", "/troubleticket/troubleticket_form.jsp");
    addURL.setParameter("CMD", "form");
%>
<div id="ticketrelease-content-panel">
		<jsp:include page="releasedtroubleticketreport_list.jsp"></jsp:include>
</div>	
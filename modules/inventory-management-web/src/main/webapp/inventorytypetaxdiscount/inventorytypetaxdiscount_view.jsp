<%@ include file="../init.jsp"%>


<%@ page import="com.alepo.product.ase.model.TroubleTickets"%>
<%
	Log logger = LogFactoryUtil.getLog(TroubleTickets.class);
    String struts_path = "/ase/troubleticket_action";
    PortletURL searchURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    searchURL.setParameter("mvcPath", struts_path);
    searchURL.setParameter("CMD", "search");
    PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    addURL.setParameter("mvcPath", struts_path);
    addURL.setParameter("CMD", "form");
%>

<div id="inventorytypetaxdiscount-content-panel">
		<jsp:include page="inventorytypetaxdiscount_list.jsp"></jsp:include>
</div>	
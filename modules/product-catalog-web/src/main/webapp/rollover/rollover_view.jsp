<%@ include file="../init.jsp"%>


<%@ page import="com.alepo.se.crm.pc.model.RolloverPolicies"%>
<%
	Log logger = LogFactoryUtil.getLog(RolloverPolicies.class);
    String struts_path = "/ase/rollover_action";
    PortletURL searchURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    searchURL.setParameter("mvcPath", struts_path);
    searchURL.setParameter("CMD", "search");
    PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    addURL.setParameter("mvcPath", struts_path);
    addURL.setParameter("CMD", "form");
%>

<div id="rollover-content-panel">
		<jsp:include page="rollover_list.jsp"></jsp:include>
</div>	
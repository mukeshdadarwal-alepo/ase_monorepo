<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@ page import="com.alepo.product.ase.model.RolloverPolicies"%>
<%
	Log logger = LogFactoryUtil.getLog(RolloverPolicies.class);
    String struts_path = "/ase/rollover_action";
    PortletURL searchURL = renderResponse.createRenderURL();
    searchURL.setParameter("struts_action", struts_path);
    searchURL.setParameter("CMD", "search");
    PortletURL addURL = renderResponse.createRenderURL();
    addURL.setParameter("struts_action", struts_path);
    addURL.setParameter("CMD", "form");
%>

<div id="rollover-content-panel">
		<jsp:include page="rollover_list.jsp"></jsp:include>
</div>	
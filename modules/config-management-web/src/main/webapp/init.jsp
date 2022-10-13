<%@page import="javax.portlet.PortletMode"%>
<%@page import="javax.portlet.WindowState"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="javax.portlet.ResourceURL"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>

<%@ taglib uri="http://java.sun.com/portlet_2_0" prefix="portlet" %>

<%@ taglib uri="http://liferay.com/tld/aui" prefix="aui" %>
<%@ taglib uri="http://liferay.com/tld/portlet" prefix="liferay-portlet" %>
<%@ taglib uri="http://liferay.com/tld/theme" prefix="liferay-theme" %>
<%@ taglib uri="http://liferay.com/tld/ui" prefix="liferay-ui" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.alepo.com/core" prefix="alepo-core"%>
<%@ taglib uri="http://www.alepo.com/alepodatatable" prefix="alepo-datatable"%>
<%@ taglib uri="http://www.alepo.com/customfields" prefix="customfields" %>
<liferay-theme:defineObjects />
<portlet:defineObjects />
<!-- Liferay Dependancies -->
<%@page import="com.liferay.portal.kernel.log.*"%>
<%@page import="com.liferay.portal.kernel.util.*"%>
<%@page import="com.liferay.portal.kernel.dao.orm.*"%>
<%@page import="com.liferay.portal.kernel.portlet.*"%>
<%@page import="com.liferay.portal.kernel.service.*"%>
<%@page import="com.liferay.portal.service.*"%>
<%@page import="com.liferay.portlet.*"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="com.liferay.portal.kernel.json.JSONArray"%>
<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>
<!-- %@page import="org.hibernate.criterion.Projections"% -->
<!-- Java Dependancies -->
<%@page import="java.util.*"%>
<%@page import="java.text.DateFormat"%>
<!-- 3rd Party Dependancies -->
<%@page import="org.apache.commons.lang.*"%>
<!-- Application Dependancies -->
<%@page import="com.alepo.se.config.management.model.*"%>
<%@page import="com.alepo.se.config.management.service.persistence.*"%>
<%@page import="com.alepo.se.config.management.service.*"%>
<%@page import="com.alepo.se.workflow.utils.*"%>
<%@page import="com.alepo.se.administrator.model.*"%>
<%@page import="com.alepo.se.administrator.service.persistence.*"%>
<%@page import="com.alepo.se.administrator.service.*"%>
<%@page import="com.alepo.se.administrator.processor.list.*"%>
<%@page import="com.alepo.se.administrator.datatable.list.*"%>
<%@page import="com.liferay.portal.kernel.theme.PortletDisplay"%>
<%@ include file="init_RoleBasedAccess.jsp" %>
<%
	String ctxPath = request.getContextPath();
	if (ctxPath != null && ctxPath.length()==1) {
		ctxPath = "";
	}

	PortletURL renderURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderURL.setWindowState(LiferayWindowState.NORMAL);
	
	PortletURL actionURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	actionURL.setWindowState(WindowState.NORMAL);

	PortletURL actionURL2 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	actionURL2.setWindowState(LiferayWindowState.NORMAL);
	
	PortletURL resourceURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);

	String plns = "";
	if (renderRequest != null) {
		plns = renderResponse.getNamespace();
	}
%>

<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/custom.js?4"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/jquery.cookie.js?2"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/jquery.treeview.js?2122222"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/jquery.jscrollpane.js?212222112"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/jquery.mousewheel.js?212211222"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/codemirror.js?212211222"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/lua.js?212211222"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/properties.js?212211222"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/clike.js?212211222"></script>
<style type="text/css">		
@import "<%=ctxPath%>/css/custom.css?4111112112122111111222";
@import "<%=ctxPath%>/css/jquery.treeview.css?1221211112";
@import "<%=ctxPath%>/css/jquery.jscrollpane.css?122121211112";
@import "<%=ctxPath%>/css/codemirror.css?122121211112";
@import "<%=ctxPath%>/css/jquery.splitter.css?122121211112";
</style>


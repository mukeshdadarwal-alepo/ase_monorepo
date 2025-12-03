<%@page import="javax.portlet.WindowState"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="javax.portlet.ResourceURL"%>
<%@ taglib uri="http://java.sun.com/portlet_2_0" prefix="portlet" %>

<%@ taglib uri="http://liferay.com/tld/aui" prefix="aui" %>
<%@ taglib uri="http://liferay.com/tld/portlet" prefix="liferay-portlet" %>
<%@ taglib uri="http://liferay.com/tld/theme" prefix="liferay-theme" %>
<%@ taglib uri="http://liferay.com/tld/ui" prefix="liferay-ui" %>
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
<!-- Java Dependancies -->
<%@page import="java.util.*"%>
<%@page import="java.text.*"%>
<!-- 3rd Party Dependancies -->
<%@page import="org.apache.commons.lang.*"%>
<!-- Application Dependancies -->
<%@page import="com.alepo.se.administrator.model.*"%>
<%@page import="com.alepo.se.administrator.service.persistence.*"%>
<%@page import="com.alepo.se.administrator.service.*"%>
<%@page import="com.alepo.se.administrator.conf.*"%>
<%@page import="com.alepo.se.workflow.utils.*"%>
<%@page import="com.alepo.se.administrator.processor.list.*"%>
<%@page import="com.alepo.se.administrator.datatable.list.*"%>
<%@page import="com.alepo.se.taglib.datatable.*"%>
<%@page import="com.alepo.se.taglib.util.*"%>
<%@page import="com.alepo.se.extension.service.*"%>
<%@page import="com.alepo.se.extension.model.*"%>
<%@page import="com.alepo.se.administrator.utils.*"%>
<%@ include file="init_RoleBasedAccess.jsp" %>
<%
	String ctxPath = request.getContextPath();
	if (ctxPath != null && ctxPath.length()==1) {
		ctxPath = "";
	}

	PortletURL renderURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
			themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderURL.setWindowState(LiferayWindowState.NORMAL);

	PortletURL actionURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	actionURL.setWindowState(WindowState.NORMAL);

	PortletURL actionURL2 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	actionURL2.setWindowState(WindowState.NORMAL);

	String plns = "";
	if (renderRequest != null) {
		plns = renderResponse.getNamespace();
	}
	
	CustomSession sessionInstance = SessionManager.getInstance().getSession();
	if(sessionInstance == null)
	{
	    sessionInstance = LiferayExtensionHelper.restoreSession();  
	}
%>
<%@page import="javax.portlet.WindowState"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="javax.portlet.MimeResponse.Copy"%>
<%@page import="javax.portlet.ResourceURL"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="javax.portlet.MimeResponse.Copy"%>
<%@ taglib uri="http://java.sun.com/portlet_2_0" prefix="portlet" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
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
<%@page import="com.liferay.portal.kernel.exception.*"%>
<%@page import="com.liferay.portal.kernel.log.*"%>
<%@page import="com.liferay.portal.kernel.util.*"%>
<%@page import="com.liferay.portal.kernel.dao.orm.*"%>
<%@page import="com.liferay.portal.kernel.portlet.*"%>
<%@page import="com.liferay.portal.kernel.service.*"%>
<%@page import="javax.portlet.PortletRequest"%>
<!-- Java Dependancies -->
<%@page import="java.util.*"%>
<%@page import="java.util.concurrent.ConcurrentHashMap"%>
<%@page import="org.springframework.util.CollectionUtils"%>
<!-- 3rd Party Dependancies -->
<%@page import="org.apache.commons.lang.*"%>
<%@page import="org.apache.commons.lang.time.DateUtils"%>
<!-- Applicatin Dependancies -->
<%@page import="com.alepo.se.crm.subscriber.model.*"%>
<%@page import="com.alepo.se.crm.subscriber.service.persistence.*"%>
<%@page import="com.alepo.se.crm.subscriber.service.*"%>
<%@page import="com.alepo.se.administrator.conf.*"%>
<%@page import="com.alepo.se.administrator.utils.CommonUtils" %>
<%@page import="com.alepo.se.workflow.utils.*"%>
<%@page import="com.alepo.se.administrator.processor.list.*"%>
<%@page import="com.alepo.se.administrator.datatable.list.*"%>
<%@page import="com.alepo.se.administrator.service.*"%>
<%@page import="com.alepo.se.taglib.util.*"%>
<%@page import="com.alepo.se.taglib.datatable.*"%>
<%@page import="com.alepo.se.extension.constants.*"%>
<%@page import="com.alepo.se.administrator.model.*"%>
<%@page import="com.alepo.se.crm.reseller.model.*"%>
<%@page import="com.alepo.se.crm.reseller.service.*"%>
<%@page import="com.alepo.se.crm.billing.model.*"%>
<%@page import="com.alepo.se.crm.pc.service.*"%>
<%@page import="com.alepo.stateful.context.StateFullContext"%>
<%@page import="com.alepo.se.crm.pc.model.*"%>
<%@page import="com.alepo.se.workflow.handler.*"%>
<%@page import="com.alepo.se.crm.subscriber.activity.processor.voucher.ListOfferFacade"%>
<%@page import="com.alepo.se.administrator.service.CustomQueryLocalServiceUtil"%>
<%@page import="com.alepo.se.administrator.utils.*"%>
<%@ include file="init_RoleBasedAccess.jsp" %>
<%@ include file="/js/portlet_js.jsp" %>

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
	actionURL.setWindowState(WindowState.NORMAL);
	
	PortletRequest portletRequest=  (PortletRequest) request.getAttribute("javax.portlet.request");
	PortletURL cleanResourceURL = PortletURLFactoryUtil.create(portletRequest, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE, Copy.NONE);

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
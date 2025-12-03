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
<%@page import="javax.portlet.PortletRequest"%>
<!-- Java Dependancies -->
<%@page import="java.util.*"%>
<!-- 3rd Party Dependancies -->
<%@page import="org.apache.commons.lang.*"%>
<!-- Applicatin Dependancies -->
<%@page import="com.alepo.se.administrator.model.*"%>
<%@page import="com.alepo.se.administrator.conf.*"%>
<%@page import="com.alepo.se.administrator.service.*"%>
<%@page import="com.alepo.se.notification.model.*"%>
<%@page import="com.alepo.se.notification.service.persistence.*"%>
<%@page import="com.alepo.se.notification.service.*"%>
<%@page import="com.alepo.se.workflow.utils.*"%>
<%@page import="com.alepo.se.administrator.processor.list.*"%>
<%@page import="com.alepo.se.administrator.datatable.list.*"%>
<%@page import="com.alepo.notification.processors.vo.*"%>
<%@page import="com.alepo.se.notification.model.*"%>
<%@page import="com.alepo.se.notification.processors.factory.*"%>
<%@page import="java.util.Map.Entry"%>
<%@page import="java.util.Map"%>
<%@page import="com.alepo.se.taglib.datatable.SearchCriteriasHelper"%>
<%@page import="com.alepo.se.notification.processors.intf.EventProducerIntf"%>
<%@page import="com.alepo.se.notification.utils.*"%>
<%@page import="com.alepo.se.notification.processors.impl.*"%>
<%@page import="com.alepo.se.extension.service.*"%>
<%@page import="com.alepo.se.extension.model.*"%>
<%@page import="com.alepo.se.taglib.util.*"%>
<%@page import="java.util.concurrent.ConcurrentHashMap"%>
<%@ include file="init_RoleBasedAccess.jsp" %>
<%
	String ctxPath = request.getContextPath();
	if (ctxPath != null && ctxPath.length()==1) {
		ctxPath = "";
	}
	
	PortletURL renderURL = renderResponse.createRenderURL();
	renderURL.setWindowState(WindowState.NORMAL);

	PortletURL actionURL = renderResponse.createActionURL();
	actionURL.setWindowState(WindowState.NORMAL);

	PortletURL actionURL2 = renderResponse.createActionURL();
	actionURL2.setWindowState(WindowState.NORMAL);

	String plns = "";
	if (renderRequest != null) {
		plns = renderResponse.getNamespace();
	}
%>
<%@ include file="js/portlet_js.jsp" %>
<%@ include file="css/portlet_css.jsp" %>

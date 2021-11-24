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
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<!-- Java Dependancies -->
<%@page import="java.util.*"%>
<!-- 3rd Party Dependancies -->
<%@page import="org.apache.commons.lang.StringUtils"%>
<!-- Applicatin Dependancies -->
<%@page import="com.alepo.se.administrator.model.*"%>
<%@page import="com.alepo.se.administrator.service.persistence.*"%>
<%@page import="com.alepo.se.administrator.service.*"%>
<%@page import="com.alepo.se.administrator.conf.*"%>
<%@page import="com.alepo.se.workflow.utils.*"%>
<portlet:renderURL var="renderURL" windowState="<%=LiferayWindowState.NORMAL.toString()%>"/>
<portlet:actionURL var="actionURL" windowState="<%=LiferayWindowState.NORMAL.toString()%>"/>
<portlet:actionURL var="actionURL1" windowState="<%=LiferayWindowState.NORMAL.toString()%>"/>

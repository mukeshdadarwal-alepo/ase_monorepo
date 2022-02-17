<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ include file="../init.jsp"%>
<%
PortletURL treePaneUrl = renderResponse.createRenderURL();
treePaneUrl.setWindowState(LiferayWindowState.EXCLUSIVE);
treePaneUrl.setParameter("CMD", "treeview");
int count =  0;//SystemConfigurationsLocalServiceUtil.getSystemConfigurationsesCount();
%>
Count .......: <%=count %>

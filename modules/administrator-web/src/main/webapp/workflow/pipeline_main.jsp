<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ include file="../init.jsp" %>	
<%
	PortletURL url =  renderResponse.createRenderURL();
	url.setParameter("mvcPath", "/workflow/pipeline_view.jsp"); 
	url.setWindowState(LiferayWindowState.POP_UP);
%>
<iframe src="<%=url%>"  width="100%" scrolling="no" class="auto-height" height="590px" frameborder="0"></iframe>

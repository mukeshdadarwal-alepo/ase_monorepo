%@page import="com.liferay.portal.kernel.model.Layout"%>
<%@page import="com.liferay.portal.kernel.service.*"%>
<%@page import="javax.portlet.*"%>
<%@page import="com.liferay.portal.kernel.portlet.*"%>
<%@page import="javax.servlet.http.*"%>
<%@page import="com.liferay.portal.kernel.util.*"%>
<div class="customtabs">
	<div id="tabs">
		<ul>	        
			<% 
            for(int tab =1;tab<=2;tab++){
			PortletURL portletURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
			        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
			portletURL.setWindowState(LiferayWindowState.POP_UP);
			//portletURL.setParameter("recId","recId_value");
			if(tab==1){
             portletURL.setParameter("mvcPath","/usergroup/includes/usergroup_assignmembers.jsp"); %>			
			<li><a id='tab-1' href="<%=portletURL%>"><liferay-ui:message key="USERGROUPASSIGNMEMBERS"/></a></li>
			<%} 
			else if(tab==2){
			portletURL.setParameter("mvcPath","/usergroup/includes/usergroup_members.jsp"); %>	
			<li><a id='tab-2' href="<%=portletURL%>"><liferay-ui:message key="USERGROUPMEMBERS"/></a></li>
			<%} 
			}%>
		</ul>
	</div>
</div>

<%@page import="com.liferay.portal.kernel.model.Portlet"%>
<%@ include file="../init.jsp"%>
test

<%
Map<String, String[]> parameterMap = request.getParameterMap();
for (Map.Entry<String, String[]> entry : parameterMap.entrySet()) {
    String paramName = entry.getKey();
    String[] paramValues = entry.getValue();
    %>
    param name: <%= paramName %>, values: 
    <% 
    for (String value : paramValues) { 
    %>
        <%= value %>
    <%
    } 
    %>
    <br/>
    <%
}
%>


<%
PortletURL renderManageRBA2 = PortalUtil.getControlPanelPortletURL(request, "managerba_WAR_liferayextension", PortletRequest.RENDER_PHASE);
renderManageRBA2.setWindowState(LiferayWindowState.POP_UP);
renderManageRBA2.setParameter("portletResource", "customerview_WAR_subscribermanagement");
%>
<script type="text/javascript">
	$(document).ready(function() {
		// Add event listener for opening and closing details
		displayPage('<%=renderManageRBA2%>','manage-rba-permissions-panel-test');
	});
</script>
<div id="manage-rba-permissions-panel-test"></div>

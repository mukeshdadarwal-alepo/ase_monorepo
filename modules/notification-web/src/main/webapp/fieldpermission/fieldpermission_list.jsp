
<%@ include file="../init.jsp"%>
<%
PortletURL renderManageRBA2 = PortalUtil.getControlPanelPortletURL(request, "managerba_WAR_liferayextension", PortletRequest.RENDER_PHASE);
renderManageRBA2.setWindowState(LiferayWindowState.EXCLUSIVE);
renderManageRBA2.setParameter("portletResource", request.getParameter("portletResource"));
%>
<script type="text/javascript">
	$(document).ready(function() {
		// Add event listener for opening and closing details
		displayPage('<%=renderManageRBA2%>','manage-rba-permissions-panel');
	});
</script>
<div id="manage-rba-permissions-panel"></div>

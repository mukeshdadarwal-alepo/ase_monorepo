<jsp:directive.include file="../init.jsp" />
<%
PortletURL portletURLctrl = PortalUtil.getControlPanelPortletURL(request, PortletKeys.USERS_ADMIN, PortletRequest.RENDER_PHASE);
portletURLctrl.setWindowState(LiferayWindowState.POP_UP);
%>

<script type="text/javascript">
	$(document).ready(function() {
		// Add event listener for opening and closing details
		displayPage('<%=portletURLctrl%>','liferay-users-panel');
	});
</script>
<div id="liferay-users-panel">
<%@ include file="../init.jsp"%>
<%
	PortletURL clearQueries = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	clearQueries.setParameter("CMD", "clearQueries");
	
	PortletURL reloadLicense = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	reloadLicense.setParameter("CMD", "reloadLicense");
%>
<script type="text/javascript">
	function reloadLicense(){
		submitAjaxAction('<%=reloadLicense.toString()%>', 'administration-form',true);
	}
	
	function reloadLicense(){
		submitAjaxAction('<%=reloadLicense.toString()%>', 'administration-form',true);
	}
	
	onSuccessExecute(data){
		console.log('onSuccessExecute(data)',data);
	}
</script>
<form id="administration-form" name="administration-form">
<input type="button" class="save-button" onclick="return clearQueries()" value="Clear Queries" />
<input type="button" class="save-button" onclick="return reloadLicense()" value="Reload License" />
</form>
<%@ include file="../init.jsp" %>
<%
  		HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest); 
		String accountHistoryPortlet= "accounthistory_WAR_administrator5231";
		long accountHistory = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), accountHistoryPortlet);
		PortletURL accountHistoryURL = PortletURLFactoryUtil.create(httpRequest ,accountHistoryPortlet, accountHistory ,PortletRequest.RENDER_PHASE);
		accountHistoryURL.setParameter("p_p_state","exclusive");
		accountHistoryURL.setParameter("CMD","view");
		String recId2 = (String) request.getParameter("recId");
		accountHistoryURL.setParameter("recId",recId2);
		accountHistoryURL.setParameter("isFromCust360","true");
		if (request.getParameter("displayActive")!= null){
		    accountHistoryURL.setParameter("displayActive", request.getParameter("displayActive")) ;
		}
		if (request.getParameter("displayDeleted")!= null){
		    accountHistoryURL.setParameter("displayDeleted", request.getParameter("displayDeleted")) ;
		}
		accountHistoryURL.setParameter("recId",recId2);
		
%>
<script>
$(document).ready(function() { 	
		jQuery.get('<%=accountHistoryURL%>',function(data){
			jQuery("#account-history-portlet").html(data);				
		});
});
</script>
<div id="account-history-portlet">
	<div style="padding:50px 0px;margin:0 auto;text-align:center">
		<img src="/wintersky-theme/images/ase/ajax-loader.gif" />
	</div>
</div>

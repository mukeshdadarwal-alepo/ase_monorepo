<%@ include file="../../init.jsp"%>

<%
	String mode = (String) request.getParameter("mode");
	String suspendUserId=request.getParameter("recId");
	String suspendUserIndex=request.getParameter("userIndex");
	String blcokUnBlockMessage = "";
	
	if(mode.equals("Block")){
		blcokUnBlockMessage="Are you sure you want to Block customer account?";
		actionURL.setParameter("CMD","BlockSubscriber");
	}else{
	     blcokUnBlockMessage="Are you sure you want to unBlock customer account?";
		 actionURL.setParameter("CMD","UnBlockSubscriber");
	}
	actionURL.setParameter("subscriberId",suspendUserId);
	actionURL.setParameter("subscriberIndex",suspendUserIndex);
%>
<script type="text/javascript">
	 jQuery(document).ready(function() {
		 makeAjaxSubmit('alepo-suspendandunsuspend-fm', true, true);
	 });
	function onSuccessExecute(data){
		parent.$('#reload-account-summary').click();
		$('#update-button').css('display','none');
		$('#comment').hide();
	}	
</script>
<alepo-core:div class="container-fluid">
<form id="alepo-suspendandunsuspend-fm" name="<portlet:namespace/>fm"
	action="<%=actionURL%>" method="POST">
	<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER)%>"/>
	<alepo-core:div class="taglib-search-iterator row px-4">
					<alepo-core:div class="col-md-12 pb-2" id="comment">
						
						<alepo-core:div class="row">
							<%=blcokUnBlockMessage%>
						</alepo-core:div>
					</alepo-core:div>					
					<alepo-core:div class="col-md-12 pb-2">
						<alepo-core:div class="row">
							<label><liferay-ui:message key="Comments" /><font color="red">*</font></label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<textarea name="<portlet:namespace/>operationComment" class=" w-100 required" maxchars="750"></textarea>
						</alepo-core:div>
					</alepo-core:div>
	</alepo-core:div>

	<alepo-core:div class="actions alepo-card-footer p-3 mx-2">	
			
	<button id="update-button" type="submit"><i class="fa-solid fa-ban btn-icon"></i> 
		<%=mode%>
	</button>
	<button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
	</button>
	</alepo-core:div>
</form>
</alepo-core:div>
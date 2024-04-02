<%@ include file="../init.jsp"%>
<%
	String mode = (String) request.getParameter("mode");
	String serviceName = ParamUtil.getString(request, "Name");
	String serviceOptionName = ParamUtil.getString(request, "OptionName");
	String serviceTransactionIndex = ParamUtil.getString(request, "serviceTransactionIndex");
	String blockUnBlockMessage = "";
	
	if("block".equals(mode)){
		
		actionURL.setParameter("CMD","blockSubscriberService");
		mode = "Block";
	}else if("unblock".equals(mode)){
	    
		 actionURL.setParameter("CMD","unblockSubscriberService");
		 mode = "Unblock";
	}

	actionURL.setParameter("subscriberIndex",String.valueOf(request.getParameter("subscriberIndex")));
	actionURL.setParameter("serviceTransactionIndex",String.valueOf(request.getParameter("serviceTransactionIndex")));
	actionURL.setParameter("serviceOptionIndex",String.valueOf(request.getParameter("serviceOptionIndex")));
%>

<script type="text/javascript">
	 jQuery(document).ready(function() {
		 makeAjaxSubmit('alepo-suspendandunsuspend-fm', true, true);
	 });
	function onSuccessExecute(data){
		$('#reload-account-summary').click();
		$('#update-button').css('display','none');
		$('#comment').hide();
	}

	function onSuccessExecute(data){
		$('.save-button').hide();
		$('#reload-account-summary').click();
		oTableManageAddonServices.draw(true);
		oTableAddonServices.draw(true);
	}	
</script>

<fieldset>

         
<div class="card">
<form id="alepo-suspendandunsuspend-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
	<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER)%>"/>
	<input type="hidden"  name="serviceName" value="<%=serviceName%>"> 
	<div class="taglib-search-iterator row px-4">
			<div class="col-md-6 pb-2">
				<div class="row"><label><liferay-ui:message key="SERVICE_NAME" /></label></div>
				<div class="row"><b> <%=serviceName%> </b>
				
			</div>
			<div class="col-md-6 pb-2">
				<div class="row"><label><liferay-ui:message key="Service Option Name" /></label></div>
				<div class="row"><b> <%=serviceOptionName%> </b>
					<input type="hidden" name="serviceOptionName" value="<%=serviceOptionName%>"> 
					<input type="hidden" name="serviceTransactionIndex" value="<%=serviceTransactionIndex%>">	
				</div>		
			</div>

								
					<div class="col-md-6 pb-2">
						<div class="row">
							<label><liferay-ui:message key="Comments" /><font color="red">*</font></label>
						</div>
						<div class="row">
							<textarea name="<portlet:namespace/>operationComment" class="required" maxchars="750"></textarea>
						</div>
					</div>

	</div>
	<br>
	<hr>
	<br>
	<div class="alepo-card-body">
		<div class="actions alepo-card-footer p-3 mx-2"> 
			
			<input id="update-button" type="submit" value="<liferay-ui:message key="SAVE"/>">
			
			<input type="button" class="cancel-button" onclick="Liferay.Popup.close(this);" value="<liferay-ui:message key="CANCEL"/>" />
	    </div>
    </div>
</form>
</div>

</fieldset>
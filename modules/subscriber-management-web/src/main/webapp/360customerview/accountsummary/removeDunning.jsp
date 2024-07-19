<%@ include file="../../init.jsp"%>

<%


	actionURL.setParameter("CMD", "removeDunning");
	actionURL.setParameter("callMethod", "removeDunning");
	actionURL.setParameter("source", "CM");
	actionURL.setParameter("performedBy",LiferayExtensionHelper.getLoggedInUserScreenName());
	String subscriberId=request.getParameter("recId");
	actionURL.setParameter("subscriberId",subscriberId);
	actionURL.setParameter("ENTITY", Subscriber.class.getName());
	actionURL.setParameter("accountStatus","0");
%>
<script type="text/javascript">
	 jQuery(document).ready(function() {
		 makeAjaxSubmit('alepo-removeDunning-fm', true, true);
	 });
	function onSuccessExecute(data){
		$('#reload-account-summary').click();
		$('#update-button').css('display','none');
	}	
	function validateForm()
	{
		var validate = true;
		if( isEmpty($('#comment').val())){
			
			$('#displayError').html('Please enter comments');
			validate = false;
		}
		return validate;
	}
	function isEmpty(val){

		return (val === undefined || val == null || val.length <= 0) ? true : false;
	}
</script>
 

<alepo-core:div class="container-fluid">
<form id="alepo-removeDunning-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
	<label id="displayError" generated="true" class="error manualCheck" />
	<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER)%>"/>
	<alepo-core:div class="taglib-search-iterator row px-4">
		<alepo-core:div class="col-md-6 pb-2">
			<alepo-core:div class="row">
				<label><liferay-ui:message key="Comments" /><font color="red">*</font></label>
			</alepo-core:div>
			<alepo-core:div class="row">
				<textarea name="operationComment" id="comment" maxchars="750"></textarea>
			</alepo-core:div>
		</alepo-core:div>
	</alepo-core:div>

	<alepo-core:div class="alepo-card-body">
		<h4 class="alepo-card-header generic-text-color"></h4>
		<alepo-core:div class="actions alepo-card-footer p-3 mx-2"> 
			<button id="update-button" type="submit"  onclick="return validateForm();">
				<i class="fa-solid fa-circle-check btn-icon"></i> <liferay-ui:message key="SUBMIT"/>
			</button>
			<button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);">
				<i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL"/>
			</button>			
	</alepo-core:div>
	</alepo-core:div>
</form>
</alepo-core:div>

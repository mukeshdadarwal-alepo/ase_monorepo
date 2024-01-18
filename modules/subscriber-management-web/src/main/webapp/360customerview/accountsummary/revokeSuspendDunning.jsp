<%@ include file="../../init.jsp"%>

<%
	

	String strutsPath = "/ase/dunningAction";
	
	actionURL.setParameter("ENTITY", Subscriber.class.getName());
	actionURL.setParameter("overridePrimaryKeyWith", "subscriberIndex");
	actionURL.setParameter("CMD", "revokeSuspendDunning");
	actionURL.setParameter("source", "CM");
	actionURL.setParameter("performedBy",LiferayExtensionHelper.getLoggedInUserScreenName());
	String subscriberId=request.getParameter("recId");
	actionURL.setParameter("subscriberId",subscriberId);
%>
<script type="text/javascript">
jQuery(document).ready(function() {
     	
		
		$( "#suspendDate" ).datepicker({
			showButtonPanel: true,
			showOn: "both",
			changeMonth: true,
			changeYear: true,
	        buttonImage: "/wintersky-theme/images/ase/calendar.png",
	        dateFormat: "MM dd, yy",
	        buttonImageOnly: true,
	        onSelect: function(selectedDate) {	
	        	 if(selectedDate != '') {
	            	$(this).val(displayDateFormat.format(new Date(selectedDate + " 00:00:00")));
	            	$("#"+$(this).attr("id")+"_Field").val(searchDateFormat.format(new Date(selectedDate + " 00:00:00")));
	        	 }
	        	 else
	        	 {
	        		 $("#"+$(this).attr("id")+"_Field").val("");
	        	 }
	         }
			 
		});
		

    });
	 jQuery(document).ready(function() {
		 makeAjaxSubmit('alepo-revokeSuspendDunning-fm', true, true);
	 });
	function onSuccessExecute(data){
		$('#reload-account-summary').click();
		$('#update-button').css('display','none');
		$('#displayError').css('display','none');
	}
	function enableSuspendTill(){

		if($('#suspendDunning').is(':checked'))
		{
			$("#suspendDate").datepicker('enable');
		}
		else
		{
			$("#suspendDate").datepicker('disable');
		}
	}
	function validateForm()
	{
		var validate = true;
		if(!($('#suspendDunning').is(':checked') || $('#revokeDunning').is(':checked'))){
			$('#displayError').html('Please select some action : Revoke/Suspend');
			validate = false;
		}
		else if($('#suspendDunning').is(':checked') && isEmpty($('#suspendDate').val())){
			$('#displayError').html('Please select suspend till date');
			validate = false;
		}
		else if( isEmpty($('#comment').val())){
			
			$('#displayError').html('Please enter comments');
			validate = false;
		}
		return validate;
	}
	function isEmpty(val){

		return (val === undefined || val == null || val.length <= 0) ? true : false;
	}
</script>
<fieldset>

 

<div class="card">
<h4 class="alepo-card-header generic-text-color">Dunning</h4>
<div class="alepo-card-body">
<form id="alepo-revokeSuspendDunning-fm" name="fm" action="<%=actionURL%>" method="POST">
	<label id="displayError" generated="true" class="error manualCheck" />
	<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=session.getAttribute("loggedInUser")%>"/>
	<div class="taglib-search-iterator row px-4">
		<div class="col-md-6 pb-2">
			<div class="row">
				<div class="taglib-search-iterator row px-4">
					<alepo-core:div dependson="revokeDunning" class="col-md-6 pb-2">					
						<alepo-core:div class="row">
							<label>
								<alepo-core:check id="revokeDunning" name="revokeDunning" checked="true"  />
							</label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<label>
								<alepo-core:message key="REVOKE_DUNNING" />
							</label>
						</alepo-core:div>
					</alepo-core:div>
					<alepo-core:div dependson="suspendDunning" class="col-md-6 pb-2">
						<alepo-core:div class="row">
							<label>
								<alepo-core:check id="suspendDunning" name="suspendDunning" checked="true" onclick="enableSuspendTill()" class="dp-disabled" />
							</label>
						</alepo-core:div>
						<alepo-core:div class="row" >
							<label>
								<alepo-core:message key="SUSPEND_DUNNING" />
							</label>
						</alepo-core:div>
						
					</alepo-core:div>
				</div>
				<div class="taglib-search-iterator row px-4">
					<alepo-core:div class="col-md-6 pb-2">		
						<alepo-core:div dependson="suspendTill" class="row" >
							<label><liferay-ui:message key="SUSPEND_TILL"/></label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<alepo-core:input name="suspendTillDate" id="suspendDate"
								readonly="readonly" class="search sqlDate datePicker notPastDate" />
						</alepo-core:div>
					</alepo-core:div>
									
					<alepo-core:div class="col-md-6 pb-2">
						<alepo-core:div dependson="comment" class="row">
							<label><liferay-ui:message key="Comment" /></label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<textarea name="operationComment" id="comment" maxchars="750"></textarea
						</alepo-core:div>
					</alepo-core:div>
				</div>
			</div>
		</div>
	</div>

	<div class="actions alepo-card-footer p-3 mx-2"> 
		<input id="update-button" type="submit" value="<liferay-ui:message key="SUBMIT"/>" onclick="return validateForm()">		
		<input type="button" class="cancel-button" onclick="Liferay.Popup.close(this);" value="<liferay-ui:message key="CANCEL"/>" />
	</div>
</form>
</div>
</div>
</fieldset>
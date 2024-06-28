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
			changeMonth: true,
			changeYear: true,
			yearRange: "1900:2100",
	        dateFormat: "MM dd, yy",
	        buttonImageOnly: true,
	        onSelect: function(selectedDate) {	
	        	 if(selectedDate != '') {
	        		 $(this).val(getDisplayDateFormat().format(new Date(selectedDate + " 00:00:00")));
	            	$("#"+$(this).attr("id")+"_Field").val(getSearchDateFormat().format(new Date(selectedDate)));
					if("toDate" == $(this).attr("id"))
					{
						var today = new Date();
						hour = today.getHours();
						minuts = today.getMinutes();
						second = today.getSeconds();
						var currentTime = hour + ":" + minuts + ":" + second;
						$("#"+$(this).attr("id")+"_Field").val(getDisplayDateFormat().format(new Date(selectedDate)) + " " + currentTime);
					}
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

 

<alepo-core:div class="container-fluid">
<form id="alepo-revokeSuspendDunning-fm" name="fm" action="<%=actionURL%>" method="POST">
	<label id="displayError" generated="true" class="error manualCheck" />
	<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER)%>"/>
	<alepo-core:div class="taglib-search-iterator row px-4">
					<alepo-core:div dependson="revokeDunning" class="col-md-6 pb-2">					
						<alepo-core:div class="row">
							<label>
								<alepo-core:check id="revokeDunning" name="revokeDunning" checked="true"  />
							</label>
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
							<label>
								<alepo-core:message key="SUSPEND_DUNNING" />
							</label>
						</alepo-core:div>						
					</alepo-core:div>
					<alepo-core:div class="col-md-6 pb-2">		
						<alepo-core:div dependson="suspendTill" class="row" >
							<label><liferay-ui:message key="SUSPEND_TILL"/></label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<alepo-core:input name="suspendTillDate" id="suspendDate" class="datePicker"/>
								<input type="hidden" name="<portlet:namespace/>suspendTill" id="suspendDate" readonly="readonly" class="datePicker form-control dateTime suspendDate hasDatepicker datetimepicker valid" />							
						</alepo-core:div>
					</alepo-core:div>
									
					<alepo-core:div class="col-md-6 pb-2">
						<alepo-core:div dependson="comment" class="row">
							<label><liferay-ui:message key="Comment" /></label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<textarea name="operationComment" id="comment" maxchars="750"></textarea>						</alepo-core:div>
					</alepo-core:div>
	</alepo-core:div>

	<alepo-core:div class="actions alepo-card-footer p-3 mx-2"> 
		<button id="update-button" type="submit" onclick="return validateForm()"><i class="fa-solid fa-circle-check btn-icon"></i> <liferay-ui:message key="SUBMIT"/>
		</button>		
		<button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
		</button>
	</alepo-core:div>
</form>
</alepo-core:div>

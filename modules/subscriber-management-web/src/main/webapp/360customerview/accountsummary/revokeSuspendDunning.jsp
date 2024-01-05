<%@ include file="../../init.jsp"%>

<%
	

	String strutsPath = "/ase/dunningAction";
	actionURL.setParameter("struts_action", strutsPath);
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

<form id="alepo-revokeSuspendDunning-fm" name="<portlet:namespace/>fm"
	action="<%=actionURL%>" method="POST">
	<label style="padding-bottom: 3px;display: inline;" id="displayError" generated="true" class="error manualCheck" />
	<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=session.getAttribute("loggedInUser")%>"/>
	<table class="taglib-search-iterator" width="90%">
		<tr valign="top">
			<td>
				<table class="taglib-search-iterator">
					<alepo-core:tr  dependson="revokeDunning">					
						<alepo-core:td width="5%">
							<label style="padding-bottom: 3px;">
								<alepo-core:check id="revokeDunning" name="revokeDunning" checked="true"  />
							</label>
						</alepo-core:td>
						<alepo-core:td>
							<label style="text-align:left">
								<alepo-core:message key="REVOKE_DUNNING" />
							</label>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr  dependson="suspendDunning">
						<alepo-core:td width="5%">
							<label style="padding-bottom: 3px;">
								<alepo-core:check id="suspendDunning" name="suspendDunning" checked="true" onclick="enableSuspendTill()" class="dp-disabled" />
							</label>
						</alepo-core:td>
						<alepo-core:td >
							<label style="text-align:left">
								<alepo-core:message key="SUSPEND_DUNNING" />
							</label>
						</alepo-core:td>
						
					</alepo-core:tr>
				</table>
				<table class="taglib-search-iterator" width="90%">
					<alepo-core:tr  >		
						<alepo-core:td dependson="suspendTill" >
							<label style="text-align:left"><liferay-ui:message key="SUSPEND_TILL"/></label>
						</alepo-core:td>
						<alepo-core:td >
							<alepo-core:input name="suspendTillDate" id="suspendDate"
								readonly="readonly" class="search sqlDate datePicker notPastDate" />
						</alepo-core:td>
					</alepo-core:tr>
									
					<alepo-core:tr>
						<alepo-core:td dependson="comment">
							<label style="text-align:left"><liferay-ui:message key="Comment" /></label>
						</alepo-core:td>
						<alepo-core:td>
							<textarea name="<portlet:namespace/>operationComment" id="comment" maxchars="750"></textarea
						</alepo-core:td>
					</alepo-core:tr>
				</table>
			</td>
		</tr>
	</table>
	<br>
	<hr>
	<br>
	<div class="actions"> 
			
			<input id="update-button" type="submit" value="<liferay-ui:message key="SUBMIT"/>" onclick="return validateForm()">		
			<input type="button" class="cancel-button" onclick="Liferay.Popup.close(this);" value="<liferay-ui:message key="CANCEL"/>" />
	</div>
</form>
</fieldset>
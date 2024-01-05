<%@ include file="../../init.jsp"%>

<%

actionURL.setParameter("struts_action", "/ase/openPageOn360Action");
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
<fieldset>
<form id="alepo-removeDunning-fm" name="<portlet:namespace/>fm"
	action="<%=actionURL%>" method="POST">
	<label style="padding-bottom: 3px;display: inline;" id="displayError" generated="true" class="error manualCheck" />
	<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=session.getAttribute("loggedInUser")%>"/>
	<table class="taglib-search-iterator" width="90%">
		<tr valign="top">
			<td>
				<table class="taglib-search-iterator">			
					<tr>
						<td>
							<label><liferay-ui:message key="Comments" /><font color="red">*</font></label>
						</td>
						<td>
							<textarea name="operationComment" id="comment" maxchars="750"></textarea>
						</td>
					</tr>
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
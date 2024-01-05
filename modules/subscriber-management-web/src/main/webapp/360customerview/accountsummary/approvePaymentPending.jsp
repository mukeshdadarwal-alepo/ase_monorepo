<%@ include file="../../init.jsp"%>

<%
	

	String strutsPath = "/ase/user_autoapprove_action";
	actionURL.setParameter("struts_action", strutsPath);
	actionURL.setParameter("CMD", "approvePaymentPending");
	actionURL.setParameter("ENTITY", Subscriber.class.getName());
	actionURL.setParameter("overridePrimaryKeyWith", "subscriberIndex");
	String suspendUserId=request.getParameter("recId");
	actionURL.setParameter("subscriberId",suspendUserId);
%>
<script type="text/javascript">
	 jQuery(document).ready(function() {
		 makeAjaxSubmit('alepo-approveAccount-fm', true, true);
	 });
	function onSuccessExecute(data){
		$('#reload-account-summary').click();
		$('#update-button').css('display','none');
		$('#comment').hide();
	}	
</script>
<fieldset>

<form id="alepo-approveAccount-fm" name="<portlet:namespace/>fm"
	action="<%=actionURL%>" method="POST">
	<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=session.getAttribute("loggedInUser")%>"/>
	<table class="taglib-search-iterator" width="90%">
		<tr valign="top">
			<td>
				<table class="taglib-search-iterator">
					<tr id="comment">
						
						<td colspan="2"><liferay-ui:message key="APPROVE_PAYMENT_PENDING"/></td>
						
					</tr>					
					<tr>
						<td>
							<label><liferay-ui:message key="Comments" /><font color="red">*</font></label>
						</td>
						<td>
							<textarea name="<portlet:namespace/>operationComment" class="required" maxchars="750"></textarea>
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
			
			<input id="update-button" type="submit" value="Approve">
			
			<input type="button" class="cancel-button" onclick="Liferay.Popup.close(this);" value="<liferay-ui:message key="CANCEL"/>" />
	</div>
</form>
</fieldset>
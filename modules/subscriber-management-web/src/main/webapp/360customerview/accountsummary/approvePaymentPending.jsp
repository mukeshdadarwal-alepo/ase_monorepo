<%@ include file="../../init.jsp"%>

<%
	

	String strutsPath = "/ase/user_autoapprove_action";
	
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

 <div class="card"><form id="alepo-approveAccount-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
	<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=session.getAttribute("loggedInUser")%>"/>
	<div class="taglib-search-iterator row px-4">
		<div valign="top" class="col-md-6 pb-2">
			<div class="row">
				<div class="taglib-search-iterator row px-4">
					<div id="comment" class="col-md-6 pb-2">
						<div colspan="2" class="row"><liferay-ui:message key="APPROVE_PAYMENT_PENDING"/></div>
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
			</div>
		</div>
	</div>
	<br>
	<hr>
	<br>
	<div class="alepo-card-body">
		<div class="actions alepo-card-footer p-3 mx-2"> 
			<input id="update-button" type="submit" value="Approve">
			<input type="button" class="cancel-button" onclick="Liferay.Popup.close(this);" value="<liferay-ui:message key="CANCEL"/>" />
		</div>
	</div>
</form></div>
</fieldset>
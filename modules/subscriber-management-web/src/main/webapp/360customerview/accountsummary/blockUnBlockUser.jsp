<%@ include file="../../init.jsp"%>

<%
	String mode = (String) request.getParameter("mode");
	String suspendUserId=request.getParameter("recId");
	String suspendUserIndex=request.getParameter("userIndex");
	String blcokUnBlockMessage = "";
	actionURL.setParameter("struts_action", "/ase/customerview_action");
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
		$('#reload-account-summary').click();
		$('#update-button').css('display','none');
		$('#comment').hide();
	}	
</script>
<fieldset>
<form id="alepo-suspendandunsuspend-fm" name="<portlet:namespace/>fm"
	action="<%=actionURL%>" method="POST">
	<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=session.getAttribute("loggedInUser")%>"/>
	<table class="taglib-search-iterator" width="90%">
		<tr valign="top">
			<td>
				<table class="taglib-search-iterator">
					<tr id="comment">
						
						<td colspan="2"><%=blcokUnBlockMessage%></td>
						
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
			
			<input id="update-button" type="submit" value="<%=mode%>">
			
			<input type="button" class="cancel-button" onclick="Liferay.Popup.close(this);" value="<liferay-ui:message key="CANCEL"/>" />
	</div>
</form>
</fieldset>
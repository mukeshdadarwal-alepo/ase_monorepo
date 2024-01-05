<%@ include file="../init.jsp"%>
<%
	String mode = (String) request.getParameter("mode");
	String serviceName = ParamUtil.getString(request, "Name");
	String serviceOptionName = ParamUtil.getString(request, "OptionName");
	String serviceTransactionIndex = ParamUtil.getString(request, "serviceTransactionIndex");
	String blockUnBlockMessage = "";
	actionURL.setParameter("struts_action", "/ase/managedaddonservices_action");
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
		oTableManageAddonServices.fnDraw(true);
		oTableAddonServices.fnDraw(true);
	}	
</script>

<fieldset>
<form id="alepo-suspendandunsuspend-fm" name="<portlet:namespace/>fm"
	action="<%=actionURL%>" method="POST">
	<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=session.getAttribute("loggedInUser")%>"/>
	<input type="hidden"  name="serviceName" value="<%=serviceName%>"> </td>	
	<table class="taglib-search-iterator" width="90%">
			<tr>
				<td><label><liferay-ui:message key="SERVICE_NAME" /></label></td>
				<td><b> <%=serviceName%> </b>
				
			</tr>
			<tr>
				<td><label><liferay-ui:message key="Service Option Name" /></label></td>
				<td><b> <%=serviceOptionName%> </b>
					<input type="hidden" name="serviceOptionName" value="<%=serviceOptionName%>"> 
					<input type="hidden" name="serviceTransactionIndex" value="<%=serviceTransactionIndex%>">	
				</td>		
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
	<br>
	<hr>
	<br>
	<div class="actions"> 
			
			<input id="update-button" type="submit" value="<liferay-ui:message key="SAVE"/>">
			
			<input type="button" class="cancel-button" onclick="Liferay.Popup.close(this);" value="<liferay-ui:message key="CANCEL"/>" />
	</div>
</form>
</fieldset>

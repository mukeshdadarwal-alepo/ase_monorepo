<%@ include file="../init.jsp"%>
<%
	String smsPname = "smsportlet_WAR_subscribermanagement";
	long smsplidValADD = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,smsPname );
	PortletURL smsActionUrl = PortletURLFactoryUtil.create(request, smsPname, smsplidValADD, PortletRequest.ACTION_PHASE);
    smsActionUrl.setParameter("CMD", "sendbulksms");
    smsActionUrl.setParameter("ENTITY", Subscriber.class.getName());
    boolean isIndividualSMS = GetterUtil.getBoolean(request.getParameter("isFromCustomerList"));
    boolean isFromCust360 = GetterUtil.getBoolean(request.getParameter("isFromCust360"),false);
    String userIndexes = GetterUtil.getString(request.getParameter("userIndex"));
    String selectUserIds = null;
    String formAppend = "" + isIndividualSMS;
    if (isIndividualSMS)
    {
        String[] users = userIndexes.split(",");
        Long[] data = new Long[users.length];
        for (int i = 0; i < users.length; i++)
        {
            data[i] = Long.valueOf(users[i]);
        }
        StringBuilder sendUserNames = new StringBuilder();
        DynamicQuery query1 = SubscriberLocalServiceUtil.dynamicQuery().add(
                PropertyFactoryUtil.forName("subscriberIndex").in(data));
        List selectedUsers = SubscriberLocalServiceUtil.dynamicQuery(query1);
        for (Object obj : selectedUsers)
        {
            sendUserNames.append(((Subscriber) obj).getSubscriberId());
            sendUserNames.append(", ");
        }
        selectUserIds = sendUserNames.substring(0, sendUserNames.length() - 2);
        smsActionUrl.setParameter("eventType", "sendindividualsms");

    }
    else
    {
        smsActionUrl.setParameter("eventType", "sendbulksms");
    }
%>
<script type="text/javascript"><!--
$(document).ready(function(){
	jQuery.validator.addMethod("multipleMobiles", function(toVal, element) {
		if(toVal!=''){
			var noArray = new Array();
			var newToVal = toVal.replace(";",",");
			noArray = newToVal.split(",");		
			for(var i=0;i<noArray.length;i++){
				retVal = ValidateMobileNo(noArray[i]);
				if(retVal==false){
					return false;
				}
			}			
		}else {
				return true;
		}
		return true;
	}, "");
	<%if (!isIndividualSMS)
            {%>
	$("#sms_fm<%=formAppend%> [name=sendtype]").change(function(){
		var val = $(this).val();		
		showHideToField(val);
	});
	<%}%>
	$("#sms_fm<%=formAppend%>").validate({});
	showHideToField($("#sms_fm<%=formAppend%> [name=sendtype]").val());
	
	var actionHTML;
	
	$('#sms_fm<%=formAppend%>').ajaxForm({
		dataType: 'json',		
		beforeSubmit: function(){			
				$('.response').remove();		
				if($('#sms_fm<%=formAppend%>').valid()){	
					actionHTML = $('#sms_fm<%=formAppend%> .actions').html();
					$('#sms_fm<%=formAppend%> .actions').html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
					return true;				
				}
				return false;
				
		}, 
	    success:  function(data) {	
	    	$('#sms_fm<%=formAppend%> .actions').html(actionHTML);
	    	$("#sms_fm<%=formAppend%> [name=confirmed]").val("false");
	    	if(isSucceeded(data.statusCode)){
				//$('.sms-button').css('display','none');
	    		showHideToField($("#sms_fm<%=formAppend%> [name=sendtype]").val());
	    		$("#sms_fm<%=formAppend%> [name=body]").val("");
				//$("#sms_fm<%=formAppend%>").before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
				showSuccessAlert("#sms_fm<%=formAppend%>",data.statusText );
	    	}else if(data.statusCode==2){
	    		if(confirm("You are about to send SMS to "+data.statusText+" recipients. Are you sure you want to continue?")){
	    			$("#sms_fm<%=formAppend%> [name=confirmed]").val("true");
	    			$('#sms_fm<%=formAppend%>').submit();
	    		}else{	    			
	    			//$("#sms_fm<%=formAppend%> [name=body]").val("");
	    			//resetForm("sms_fm<%=formAppend%>");	 
					showHideToField($("#sms_fm<%=formAppend%> [name=sendtype]").val());
	    		}
	    	}else{    		
	    		//$('#sms_fm<%=formAppend%>').before('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
	    		showErrorAlert("#sms_fm<%=formAppend%>",data.statusText );
	    	}
	    	//$('.response').fadeOut(10000);
		},
		error: function(data)
		{
			$('#sms_fm<%=formAppend%> .actions').html(actionHTML);
			//$('#sms_fm<%=formAppend%>').before('<span class="response portlet-msg-error"> Failed to Process Request </span>');
			showErrorAlert("#sms_fm<%=formAppend%>", "Failed to Process Request");
			//$('.response').fadeOut(10000);
		}
	});
});
function ValidateMobileNo(toVal)
{	
	if(isNaN(toVal)|| toVal.indexOf(" ")!=-1){
		return false; 
	}
	return true;
}
function showHideToField(val){

	if(val == 'user'){
		$(".tofield").hide();
		$(".filefield").hide();
		if ($('#tomobile').length > 0){
			$('#tomobile').rules("remove");
		}
		if ($('#fileupload').lenght > 0){
			$('#fileupload').rules("remove");
		}
	}else if(val == 'file' || val=='csv-sms-userindices'){
		$(".tofield").hide();
		$(".filefield").show();
		if($('#tomobile').length > 0){
			$('#tomobile').rules("remove");
		}
		if ($('#fileupload').lenght > 0){
			$('#fileupload').rules("add", {
		 				required: true,
		 				messages: {
						   required: "This field is required."
						   }
			});
		}
	}
	else{
		$(".filefield").hide();
		if($("#fileupload").length > 0){
			$("#fileupload").rules("remove");
		}
		$(".tofield").show();
		if($("#tomobile").length > 0){
			$('#tomobile').rules("add", {
	 				required: true,
	 				multipleMobiles : true,
					 messages: {
					   required: "This field is required.",
					   multipleMobiles : "Invalid Mobile Number(s)"
					 }
			});
		}
	}		
			
} 
function populateSearch(){
	var  output = getSearchCriteria('searchCustomerDetails');
	$("input[name=searchColumns]").val(output['SEARCH_COLUMNS']);
	$("input[name=searchValues]").val(output['SEARCH_VALUES'] );
	$("input[name=searchConditions]").val(output['SEARCH_CONDITIONS']);
}

</script>
<alepo-core:div>
	<h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="SMS"/></h4>
	<form id="sms_fm<%=formAppend%>" enctype="multipart/form-data"
		name="sms_fm<%=formAppend%>"
		action="<%=smsActionUrl%>" method="POST">	
		<alepo-core:div class=" pt-2 taglib-search-iterator">
			<%
			    if (!isIndividualSMS)
			    {
			%>
	
			<alepo-core:div class="col-md-12 pb-2">
				<alepo-core:div class="row px-4">
					<alepo-core:div class="col-md-12 pb-2">
						<label><liferay-ui:message key="SEND_TYPE" /> <font	color="red">*</font></label>
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="row px-4">
					<alepo-core:div class="col-md-12 pb-2">
						<select name="sendtype" style="max-width: 100%;">
							<option value="mobile">Enter Manually</option>
							<option value="user">Search Results</option>
							<option value="file">From CSV File - Mobile No.</option>
							<option value="csv-sms-userindices">From CSV File - UserIndex</option>
						</select>
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
	
			<alepo-core:div class="col-md-12 pb-2 filefield" >
				<alepo-core:div class="row px-4">
					<alepo-core:div class="col-md-12 pb-2">	
						<label><liferay-ui:message key="UPLOAD" /> <font color="red">*</font></label>
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="row px-4">
					<alepo-core:div class="col-md-12 pb-2">
						<input id="fileupload" style="display:none;" type="file" name="smsfile" class="dataInputFile" size="65" maxlength="75" />
		                 <button type="button" class="btn btn-primary chooseButton required" onclick="document.getElementById('fileupload').click();" name="smsfile">
		                 <i class="fa-solid fa-file btn-icon"></i><liferay-ui:message key="CHOOSE_FILE" />
		                 </button>
		                <span class="file-name pt-1" id="fileName"><liferay-ui:message key="NO_FILE_CHOSEN" /></span>
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
			
			<alepo-core:div class="col-md-12 pb-2 tofield" >
				<alepo-core:div class="row px-4">
					<alepo-core:div class="col-md-12 pb-2">
						<label><liferay-ui:message key="CUSTOMER_DETAILS_SMS_TO" />
						<font color="red">*</font></label>
					</alepo-core:div>
				</alepo-core:div>	
			</alepo-core:div>
			
	<%-- 		<alepo-core:div class="col-md-12 pb-2 tofield" style="display: <%= isFromCust360 ?'none':'' %>" > --%>
			<alepo-core:div class="col-md-12 pb-2 tofield">
				<alepo-core:div class="row px-4">
					<alepo-core:div class="col-md-12 pb-2">
						<input type="text" id="tomobile" name="toMobile" size="65" maxlength="10000" class="required" />
					</alepo-core:div>	
				</alepo-core:div>
			</alepo-core:div>
		
			<%
			    }
			    else
			    {
			%>
			<alepo-core:div class="col-md-12 pb-0 pt-1">
				<alepo-core:div class="row px-4">
					<alepo-core:div class="col-md-12 pb-2">
						<label><liferay-ui:message	key="CUSTOMER_DETAILS_SMS_TO_USER" /> <font color="red">*</font></label></alepo-core:div>
					</alepo-core:div>
				</alepo-core:div>
			<alepo-core:div class="col-md-12 pb-2">
				<alepo-core:div class="row px-4">
					<alepo-core:div class="col-md-12 pb-2">
						<textarea readOnly="readOnly" rows="2" cols="100"><%=selectUserIds%></textarea> 
						<input type="hidden" value="individualsms"	name="sendtype" /></alepo-core:div>
					</alepo-core:div>	
			</alepo-core:div>
			<%
			    }
			%>
			<alepo-core:div class="col-md-12 pb-0 pt-1">
				<alepo-core:div class="row px-4">
					<alepo-core:div class="col-md-12 pb-2">
						<label><liferay-ui:message key="CUSTOMER_DETAILS_SMS_BODY" /> <font color="red">*</font></label>
					</alepo-core:div>	
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="col-md-12 pb-2">
				<alepo-core:div class="row px-4">
					<alepo-core:div class="col-md-12 pb-2">	
						<textarea rows="20" cols="100" name="body" class="required"></textarea>
					</alepo-core:div>	
				</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>
		
		<div class="actions alepo-card-footer mx-2">
			<%
	   		 if (!isIndividualSMS)
		    {
			%> 
			<button type="submit" class="sms-button save-button" onclick="populateSearch('searchCustomerDetails')">
				<i class="fa-solid fa-comment-sms btn-icon"></i> <liferay-ui:message key="SEND"/>
			</button>
			<button id="reset-button" type="reset" onclick="resetForm('sms_fm<%=formAppend%>');">
				<i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET"/>
			</button><%			
	     	}else{	%>
				<button type="submit" class="sms-button save-button">
					<i class="fa-solid fa-comment-sms btn-icon"></i> <liferay-ui:message key="SEND"/>
				</button>				 
			
			 <%
	     	}
	 		%>
		 </div>
		<input type="hidden" name="searchColumns" value="" />
		<input type="hidden" name="searchValues" value="" />
		<input type="hidden" name="searchConditions"value="" />
		<input type="hidden" name="sColumns" value="table.UserDetails.userIndex,table.UserDetails.mobile" /> 
		<input	type="hidden" name="queryId" value="customer.query" /> 
		<input type="hidden" name="sleepTime" value="4000" /> 
		<input	type="hidden" name="userIndexes" value="<%=userIndexes%>" />
		<input	type="hidden" name="confirmed" value="false" />
	</form>
</alepo-core:div>
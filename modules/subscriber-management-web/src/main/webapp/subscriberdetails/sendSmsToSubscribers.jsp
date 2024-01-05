<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.product.ase.model.Subscriber" %>
<%@page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil" %>
<%@ include file="../init.jsp"%>


<%
    actionURL.setParameter("struts_action", "/ase/processSms_action");
    actionURL.setParameter("CMD", "sendbulksms");
    actionURL.setParameter("ENTITY", Subscriber.class.getName());
    boolean isIndividualSMS = GetterUtil.getBoolean(request.getParameter("isFromCustomerList"));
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
        DynamicQuery query1 = DynamicQueryFactoryUtil.forClass(Subscriber.class).add(
                PropertyFactoryUtil.forName("subscriberIndex").in(data));
        List selectedUsers = SubscriberLocalServiceUtil.dynamicQuery(query1);
        for (Object obj : selectedUsers)
        {
            sendUserNames.append(((Subscriber) obj).getSubscriberId());
            sendUserNames.append(", ");
        }
        selectUserIds = sendUserNames.substring(0, sendUserNames.length() - 2);
        actionURL.setParameter("eventType", "sendindividualsms");

    }
    else
    {
        actionURL.setParameter("eventType", "sendbulksms");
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
	$("#sms_fm<%=formAppend%> [name=<portlet:namespace/>sendtype]").change(function(){
		var val = $(this).val();		
		showHideToField(val);
	});
	<%}%>
	$("#sms_fm<%=formAppend%>").validate({});
	showHideToField($("#sms_fm<%=formAppend%> [name=<portlet:namespace/>sendtype]").val());
	
	var actionHTML;
	
	$('#sms_fm<%=formAppend%>').ajaxForm({
		dataType: 'json',		
		beforeSubmit: function(){			
				$('.response').remove();		
				if($('#sms_fm<%=formAppend%>').valid()){	
					actionHTML = $('#sms_fm<%=formAppend%> .actions').html();
					$('#sms_fm<%=formAppend%> .actions').html('<span class="processing">&nbsp;</span>');
					return true;				
				}
				return false;
				
		}, 
	    success:  function(data) {	
	    	$('#sms_fm<%=formAppend%> .actions').html(actionHTML);
	    	$("#sms_fm<%=formAppend%> [name=<portlet:namespace/>confirmed]").val("false");
	    	if(data.statusCode == 0){
				//$('.sms-button').css('display','none');
	    		showHideToField($("#sms_fm<%=formAppend%> [name=<portlet:namespace/>sendtype]").val());
	    		$("#sms_fm<%=formAppend%> [name=<portlet:namespace/>body]").val("");
				$("#sms_fm<%=formAppend%>").before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
	    	}else if(data.statusCode==2){
	    		if(confirm("You are about to send SMS to "+data.statusText+" recipients. Are you sure you want to continue?")){
	    			$("#sms_fm<%=formAppend%> [name=<portlet:namespace/>confirmed]").val("true");
	    			$('#sms_fm<%=formAppend%>').submit();
	    		}else{	    			
	    			//$("#sms_fm<%=formAppend%> [name=<portlet:namespace/>body]").val("");
	    			//resetForm("sms_fm<%=formAppend%>");	 
					showHideToField($("#sms_fm<%=formAppend%> [name=<portlet:namespace/>sendtype]").val());
	    		}
	    	}else{    		
	    		$('#sms_fm<%=formAppend%>').before('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
	    	}
	    	//$('.response').fadeOut(10000);
		},
		error: function(data)
		{
			$('#sms_fm<%=formAppend%> .actions').html(actionHTML);
			$('#sms_fm<%=formAppend%>').before('<span class="response portlet-msg-error"> Failed to Process Request </span>');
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
						   required: "Required input"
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
					   required: "Required input",
					   multipleMobiles : "Invalid Mobile Number(s)"
					 }
			});
		}
	}		
			
} 
function populateSearch(){
	var  output = getSearchCriteria('searchCustomerDetails');
	$("input[name=<portlet:namespace/>searchColumns]").val(output['SEARCH_COLUMNS']);
	$("input[name=<portlet:namespace/>searchValues]").val(output['SEARCH_VALUES'] );
	$("input[name=<portlet:namespace/>searchConditions]").val(output['SEARCH_CONDITIONS']);
}

</script>

<fieldset>
<legend><liferay-ui:message key="SMS"/></legend>
<form id="sms_fm<%=formAppend%>"
	name="<portlet:namespace/>sms_fm<%=formAppend%>"
	action="<%=actionURL%>" method="POST">
	<table class="taglib-search-iterator" width="80%">
		<%
		    if (!isIndividualSMS)
		    {
		%>

		<tr >
			<td width="5%"><label><liferay-ui:message key="SEND_TYPE" /> <font
				color="red">*</font></label></td>
			<td><select name="<portlet:namespace/>sendtype">
					
					<option value="mobile">Enter Manually</option>
					
					
					<option value="user">Search Results</option>
					
					
					<option value="file">From CSV File - Mobile No.</option>
				
				
					<option value="csv-sms-userindices">From CSV File - UserIndex</option>
					
					
			</select></td>
		</tr>


		<tr class="filefield">
			<td><label><liferay-ui:message key="UPLOAD" /> <font color="red">*</font></label>
			</td>
			<td><input id="fileupload" type="file"
				name="<portlet:namespace/>smsfile" size="65" maxlength="75" />
			</td>
		</tr>

		<tr class="tofield">
			<td colspan=2><label><liferay-ui:message key="CUSTOMER_DETAILS_SMS_TO" />
				<font color="red">*</font></label></td>
		</tr>
		<tr class="tofield">
			<td colspan=2><input type="text" id="tomobile"
				name="<portlet:namespace/>toMobile" style="width: 100%"
				 size="65" maxlength="10000" />
			</td>
		</tr>
		<%
		    }
		    else
		    {
		%>
		<tr>
			<td colspan=2><label><liferay-ui:message
					key="CUSTOMER_DETAILS_SMS_TO_USER" /> <font color="red">*</font></label></td>
		</tr>
		<tr>

			<td colspan=2><textarea style="width: 100%;height:20px;" readOnly="readOnly"
					rows="2" cols="100"><%=selectUserIds%></textarea> <input
				type="hidden" value="individualsms"
				name="<portlet:namespace/>sendtype" /></td>
		</tr>
		<%
		    }
		%>
		<tr>
			<td colspan=2><label><liferay-ui:message
					key="CUSTOMER_DETAILS_SMS_BODY" /> <font color="red">*</font></label></td>
		</tr>
		<tr>
			<td colspan=2><textarea rows="20" cols="100"
					name="<portlet:namespace/>body" class="required"></textarea>
			</td>
		</tr>
	</table>
	<br/>
	<hr/>
	<br/>
	<div class="actions">
		<%
   		 if (!isIndividualSMS)
	    {
		%> 
		<input type="SUBMIT" class="sms-button" value="<liferay-ui:message key="SEND"/>" onclick="populateSearch('searchCustomerDetails')" />
		<input id="reset-button" type="reset"  value="<liferay-ui:message key="RESET"/>" onclick="resetForm('sms_fm<%=formAppend%>');"> <%
     	}else{	%>
		 <input type="SUBMIT" class="sms-button" value="<liferay-ui:message key="SEND"/>" /> 
		
		 <%
     	}
 		%>
	 </div>
	<input type="hidden" name="<portlet:namespace/>searchColumns" value="" />
	<input type="hidden" name="<portlet:namespace/>searchValues" value="" />
	<input type="hidden" name="<portlet:namespace/>searchConditions"value="" />
	<input type="hidden" name="<portlet:namespace/>sColumns" value="table.UserDetails.userIndex,table.UserDetails.mobile" /> 
	<input	type="hidden" name="<portlet:namespace/>queryId" value="customer.query" /> 
	<input type="hidden" name="<portlet:namespace/>sleepTime" value="4000" /> 
	<input	type="hidden" name="<portlet:namespace/>userIndexes" value="<%=userIndexes%>" />
	<input	type="hidden" name="<portlet:namespace/>confirmed" value="false" />
</form>
</fieldset>

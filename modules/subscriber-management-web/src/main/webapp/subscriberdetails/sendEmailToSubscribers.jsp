<%@ include file="../init.jsp"%>

<script type="text/javascript" src="<%=ctxPath %>/js/ckeditor/ckeditor.js?t=122"></script>

<%
	Map<String,String>confMap = ConfUtil.getInstance().getKeyValues("Email","rbs.conf");
	String BillSource = "";
    String LocalDomain = "";
    String SysopEmail = "";
	if(confMap != null){
		BillSource = confMap.get("BillSource"); 
		LocalDomain = confMap.get("LocalDomain");
		SysopEmail = confMap.get("SysopEmail");
	}

	String emailUrlPname = "emailportlet_WAR_subscribermanagement";
	long emailPlidValADD = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,emailUrlPname );
	PortletURL emailActionUrl = PortletURLFactoryUtil.create(request, emailUrlPname, emailPlidValADD, PortletRequest.ACTION_PHASE);
	emailActionUrl.setParameter("CMD", "sendemail");	
	emailActionUrl.setParameter("ENTITY", Subscriber.class.getName());
	
	boolean isIndividualEmail = GetterUtil.getBoolean(request.getParameter("isFromCustomerList"));
	boolean isFromCust360 = GetterUtil.getBoolean(request.getParameter("isFromCust360"),false);
	String userIndexes = GetterUtil.getString(request.getParameter("userIndex"));
	String selectUserIds = null;
	String formAppend = "" + isIndividualEmail;
	if (isIndividualEmail)
	{
		String[] users = userIndexes.split(",");
	    Long[] data = new Long[users.length];
	    for (int i = 0; i < users.length; i++)
	    {
	    	data[i] = Long.valueOf(users[i]);
		}
	    StringBuilder sendUserNames = new StringBuilder();
	    DynamicQuery query1 = SubscriberLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("subscriberIndex").in(data));
		List selectedUsers = SubscriberLocalServiceUtil.dynamicQuery(query1);
	    for (Object obj : selectedUsers)
	    {
	    	sendUserNames.append(((Subscriber) obj).getSubscriberId());
	    	sendUserNames.append(", ");
	    }
	    selectUserIds = sendUserNames.substring(0, sendUserNames.length() - 2);
	    emailActionUrl.setParameter("eventType", "sendindividualemail");
    }
	else
	{
		emailActionUrl.setParameter("eventType", "sendbulkemail");
	}
	
	long loggedInUserIndex = 0;
	if (null != sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSERINDEX))
    {
	    loggedInUserIndex = GetterUtil.getLong(sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSERINDEX)+"");
    }
	
    String emailId = GetterUtil.getString(confMap.get("OtherSource"),"");
	if(loggedInUserIndex != 0 && StringUtils.isEmpty(emailId)){
		emailId = user.getEmailAddress();
	}
 %>


<script type="text/javascript">
	function enableDisableOtherField(value){
		$('#send-email-fm<%=formAppend%> #toOneId').val(value); 
	}
	$(document).ready(function(){
		
		jQuery.validator.addMethod("multipleEmails", function(ccVal, element) {			
			if(ccVal!=''){
				var ccValArray = new Array();
				ccVal = ccVal.replace(";",",");
				ccValArray = ccVal.split(",");
				var retVal;
				for(var i=0;i<ccValArray.length;i++){
					retVal = validateEmail(jQuery.trim(ccValArray[i]));
					if(retVal==false){
						return false;
					}
				}
				return true;
			}else{
				return true;
			}
		}, "");
		
		$("#send-email-fm<%=formAppend%> [name=type]").change(function(){
			var val = $(this).val();
			showHideToFieldEmail<%=formAppend%>(val);
		});
		
		$("#send-email-fm<%=formAppend%>").validate({});
		showHideToFieldEmail<%=formAppend%>($("#send-email-fm<%=formAppend%> [name=type]").val());
		fromFieldShowHide($('#send-email-fm<%=formAppend%> #fromSelect').val());
		
		var actionHTML;
		
		$('#send-email-fm<%=formAppend%>').ajaxForm({
			dataType: 'json',
			beforeSubmit: function(){				
					$('.response').remove();				
					if($('#send-email-fm<%=formAppend%>').valid()){
						actionHTML = $('#send-email-fm<%=formAppend%>  .actions').html();
						$('#send-email-fm<%=formAppend%> .actions').html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
						return true;				
					}
					return false;
			}, 
		    success: function(data) { 
		    	$('#send-email-fm<%=formAppend%> .actions').html(actionHTML);
		    	$("#send-email-fm<%=formAppend%> [name=confirmed]").val("false");
		    	if(data.statusCode == 0){
					//$('.email-button').css('display','none');
		    		//resetForm("send-email-fm<%=formAppend%>");	   	    		
		    		showHideToFieldEmail<%=formAppend%>($("#send-email-fm<%=formAppend%> [name=type]").val());
		    		// $("#send-email-fm<%=formAppend%>").before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
		    		showSuccessAlert("#send-email-fm<%=formAppend%>",data.statusText );
		    	}else if(data.statusCode==2){
		    		if(confirm("You are about to send Email(s) to "+data.statusText+" recipients. Are you sure you want to continue?")){
		    			$("#send-email-fm<%=formAppend%> [name=confirmed]").val("true");
		    			$('#send-email-fm<%=formAppend%>').submit();
		    		}else{
		    			//resetForm("send-email-fm<%=formAppend%>");	 
		    			showHideToFieldEmail<%=formAppend%>($("#send-email-fm<%=formAppend%> [name=type]").val());
		    		}
		    	}else{
		    	
		    		showErrorAlert("#send-email-fm<%=formAppend%>",data.statusText );
		    	}  	
			},
			error: function(data)
			{
				$('#send-email-fm<%=formAppend%> .actions').html(actionHTML);
				//$('#send-email-fm<%=formAppend%>').before('<span class="response portlet-msg-error"> Failed to Process Request </span>');
				showErrorAlert("#send-email-fm<%=formAppend%>","Failed to Process Request");
			}
		});
	});
	
	function enableDisableOtherField(value)
	{
		$('#send-email-fm<%=formAppend%> #toOneId').val(value); 
	}
	
	function fromFieldShowHide(val)
	{	
		if(val=='Other' || val=='other')
		{
			$('#send-email-fm<%=formAppend%> #toOneId').rules("add", {
				required: true,
				email :true			 
			});
			$('#send-email-fm<%=formAppend%> #toOneId').removeAttr('readonly');
			$('#send-email-fm<%=formAppend%> #toOneId').show();
		}
		else
		{		
			$('#send-email-fm<%=formAppend%> #toOneId').attr('readonly', 'readonly');	
			$('#send-email-fm<%=formAppend%> #toOneId').hide();
			$('#send-email-fm<%=formAppend%> #toOneId').rules("remove");
		}
	}
	
	function validateEmail(txtEmail)
	{
	   var filter = /^[a-zA-Z0-9]+[a-zA-Z0-9_.-]+[a-zA-Z0-9_-]+@[a-zA-Z0-9]+[a-zA-Z0-9.-]+[a-zA-Z0-9]+.[a-z]{2,4}$/;
	    if(filter.test(txtEmail))
		{
			return true;
	    }
	    else
		{
			return false;
	    }
	}
	
	function showHideToFieldEmail<%=formAppend%>(val)
	{
		if(val == 'user')
		{
			$("#send-email-fm<%=formAppend%> .toemailfield").hide();
			$("#send-email-fm<%=formAppend%> .filefield").hide();
			$('#send-email-fm<%=formAppend%> .fileupload').removeClass('required');
			$('#send-email-fm<%=formAppend%> .multiemail').each(function(){
				$(this).rules("remove");
			});
			$('#send-email-fm<%=formAppend%> #tofield').removeClass('required');
			$('#send-email-fm<%=formAppend%> #tofield').rules("remove");	
			$('#send-email-fm<%=formAppend%> .fileupload').rules("remove");	
			
		}
		else if(val == 'file' || val == 'csv-email-userindices')
		{
			$('#send-email-fm<%=formAppend%> #tofield').rules("remove");	
			$('#send-email-fm<%=formAppend%> #tofield').removeClass('required');
			$("#send-email-fm<%=formAppend%> .toemailfield").hide();
			$("#send-email-fm<%=formAppend%> .filefield").show();
			if(!$('#send-email-fm<%=formAppend%> .fileupload').hasClass('required')){
				$('#send-email-fm<%=formAppend%> .fileupload').addClass('required');
			}
		}
		else
		{
			$("#send-email-fm<%=formAppend%> .filefield").hide();
			$('#send-email-fm<%=formAppend%> .fileupload').removeClass('required');
			$("#send-email-fm<%=formAppend%> .toemailfield").show();
			<% if(!isIndividualEmail){ %>
			$('#send-email-fm<%=formAppend%> #tofield').rules("add", {
				required: true,
				 multipleEmails: true,
				 messages: {
						   multipleEmails: "Invalid Email Address(es)"
				}
			});
			$('#send-email-fm<%=formAppend%> .multiemail').each(function(){
				$(this).rules("add", {
		 				 multipleEmails: true,
						 messages: {
						   multipleEmails: "Invalid Email Addresse(es)"
						 }
				});
			});
			<% } %>
		}
	}
	function populateSearch(){
		var  output = getSearchCriteria('searchCustomerDetails');
		$("input[name=searchColumns]").val(output['SEARCH_COLUMNS']);
		$("input[name=searchValues]").val(output['SEARCH_VALUES'] );
		$("input[name=searchConditions]").val(output['SEARCH_CONDITIONS']);
	}	
</script>
<style>
 textarea.form-control{
    height:35px ;
	overflow-y:auto;
 }
 .moon .cke_skin_kama .cke_contents iframe {
    background-color: var(--alepo-dark950) !important;
 }   	
</style>


<alepo-core:div class="card">
	<h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="CUSTOMER_DETAILS_EMAIL_COMPOSER"/></h4>
	<form id="send-email-fm<%=formAppend%>" name="fm" enctype="multipart/form-data"
		action="<%=emailActionUrl%>" method="POST">
		<alepo-core:div class=" pt-2 taglib-search-iterator">
			<%
			    if (!isIndividualEmail) {
			%>
			<alepo-core:div class="col-md-12 pb-2">
				<alepo-core:div class="row px-4">
					<alepo-core:div class="col-md-12 pb-2">
					<label><liferay-ui:message key="SEND_TYPE" /> <font color="red">*</font></label></alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="row px-4">
					<alepo-core:div class="col-md-12 pb-2">
						<select name="type"  style="max-width: 100%;">

						<option value="email">Enter Manually</option>
						<option value="user">Search Results</option>
						<option value="file">From CSV File - email</option>
						<option value="csv-email-userindices">From CSV File - userIndex</option>
				</select>
			</alepo-core:div>
			</alepo-core:div></alepo-core:div>
			<%
			    } else {
			%>
			<alepo-core:div class="col-md-12 pb-2 pl-4 pt-2">
				<alepo-core:div class="row px-4 mr-1">
					<label><liferay-ui:message key="CUSTOMER_DETAILS_EMAIL_TO_USER" /> <font color="red">*</font></label>
					<br/>
					<textarea class="w-100" readOnly="readOnly" rows="1" cols="100"><%=selectUserIds%></textarea>
					<input type="hidden" value="individualemail" name="type"/>
				</alepo-core:div>
			</alepo-core:div>
			<%
			    }
			%>
			<alepo-core:div class="col-md-12 pb-2">
				<alepo-core:div class="row px-4">		
					<alepo-core:div class="col-md-6 pb-0 mt-2">
						<label><liferay-ui:message key="FROM_ONE" /><font color="red">*</font></label>
					</alepo-core:div>
				</alepo-core:div>				
				<alepo-core:div class="row pl-4 pr-3 pb-2">
				<alepo-core:div class="col-md-6 pb-2 pr-4">
						 <select	name="from" id="fromSelect" style="max-width: 100%;" onchange="enableDisableOtherField(this.value);">
						<%	Map<String, String> confMap1 = ConfUtil.getInstance().getKeyValues("EmailGroup", "rbs.conf");
									Iterator<Map.Entry<String, String>> itr = confMap1.entrySet().iterator();
									while (itr.hasNext())
									{
										Map.Entry<String, String> e = itr.next();
						%>
						<option value="<%=e.getValue()%>"><%=e.getKey()%></option>
						<%	}	%>
						<option value="Other" selected="selected"><liferay-ui:message key="Default" /></option>
				</select>
			</alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2 pr-4">
					<input type="text" name="other" id="toOneId" class="required" value="<%=emailId%>" />
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="col-md-12 pb-2 filefield">
				<alepo-core:div class="row px-4">
					<label><liferay-ui:message key="UPLOAD" />
						<font color="red">*</font></label> <br />
						<input class=" dataInputFile fileupload" style="display:none;" type="file" id="fileUpload" name="file" size="65" maxlength="75" /></alepo-core:div>
						<button type="button" class="btn btn-primary chooseButton" onclick="$('#fileUpload').click();" name="file">
                        <i class="fa-solid fa-file btn-icon"></i><liferay-ui:message key="CHOOSE_FILE" />
                        </button>
                        <span class="file-name pt-1" id="fileName"><liferay-ui:message key="NO_FILE_CHOSEN" /></span>
			</alepo-core:div>
			<%
			    if (!isIndividualEmail) {
			%>
			<alepo-core:div class="col-md-12 pb-2 toemailfield">
				<alepo-core:div class="row px-4"><label><liferay-ui:message key="TO" />
						<font color="red">*</font> </label> <br /> 
						<input id="tofield" type="text" name="to" size="65" class="required" maxlength="75" />
					</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="col-md-12 pb-2 toemailfield">
				<alepo-core:div class="row px-4"><label><liferay-ui:message key="CC_TO" />
				</label> <br /> <input type="text" id="cc" 
					class="multiemail" name="cc" size="65" /></alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="col-md-12 pb-2 toemailfield">
				<alepo-core:div class="row px-4"><label><liferay-ui:message key="BCC_TO" /></label>
					<br /> <input type="text" id="bcc" 
					class="multiemail" name="bcc" size="65" /></alepo-core:div>
			</alepo-core:div>
			<%
			    }
			%>
			<alepo-core:div class="col-md-12 pb-2">
				<alepo-core:div class="row px-4 pb-2"><label><liferay-ui:message
							key="SUBJECT" /> <font color="red">*</font></label> <br /> <input
					type="text" id="subject" 
					name="subject" class="required" size="65" />
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="col-md-12 pb-2">
				<alepo-core:div class="row px-4">
				    <label> <liferay-ui:message key="BODY" /></label>
				</alepo-core:div>
				<alepo-core:div class="row px-4">
				    <textarea name="body" id="editor<%=formAppend%>" cols="50" rows="5"></textarea>
				</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>
	</alepo-core:div>	
		<alepo-core:div class="actions alepo-card-footer mx-2">
			<%
			    if (!isIndividualEmail) {
			%>
			<button type="submit" class="sms-button save-button btn btn-primary" onclick="populateSearch('searchCustomerDetails')">
				<i class="fa-regular fa-envelope btn-icon"></i> <liferay-ui:message key="SEND"/>
			</button>
			<button id="reset-button" type="reset"onclick="resetForm('#send-email-fm<%=formAppend%>')"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET"/>
           </button>
			<%
			    } else {
			%>
			<button type="submit" class="submitButton email-button save-button"><i class="fa-regular fa-envelope btn-icon"></i> <liferay-ui:message key="SEND"/>
			</button>
			<%
			    }
			%>
		</alepo-core:div>
		<input type="hidden" name="searchColumns" value="" />
		<input type="hidden" name="searchValues" value="" />
		<input type="hidden" name="searchConditions" value="" />
		<input type="hidden" name="sColumns" value="table.UserDetails.userIndex,table.UserDetails.email" /> 
		<input type="hidden" name="queryId" value="customer.query" /> 
		<input type="hidden" name="sleepTime" value="4000" /> 
		<input type="hidden" name="userIndexes" value="<%=userIndexes%>" /> 
		<input type="hidden" name="confirmed" value="false" />
	</form>
</alepo-core:div>
<script type="text/javascript">
	var name = 'editor<%=formAppend%>';
	jQuery(document).ready(function(){
		try
		{
			var editor = CKEDITOR.instances[name];
			if (editor) 
			{ 
				editor.destroy(true); 
			}
			
			CKEDITOR.replace(name);   
			jQuery("#send-email-fm<%=formAppend%> .submitButton").click(function() {
				try 
				{
					$("#"+name).val("");
					CKEDITOR.instances[name].updateElement();
					var editorText = CKEDITOR.instances[name].getData();
					$("#"+name).val(editorText);
				}
				catch (err) {}
			});
		}
		catch (error) 
		{
			alert(error);
		}
	});
	
	function populateSearch(){
		var output = getSearchCriteria('searchCustomerDetails');
		$("input[name=<portlet:namespace/>searchColumns]").val(output['SEARCH_COLUMNS']);
		$("input[name=<portlet:namespace/>searchValues]").val(output['SEARCH_VALUES'] );
		$("input[name=<portlet:namespace/>searchConditions]").val(output['SEARCH_CONDITIONS']);
		var editorText = CKEDITOR.instances[name].getData();
		$("#"+name).val(editorText);
	}
</script>

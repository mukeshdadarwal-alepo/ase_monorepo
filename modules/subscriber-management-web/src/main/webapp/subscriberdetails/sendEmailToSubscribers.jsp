<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.kernel.mail.MailMessage"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.alepo.product.ase.model.Subscriber"%>
<%@page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.constant.RoleBasedAccessConstants"%>
<%@page import="org.apache.commons.lang.StringUtils"%>

<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>

<%@ include file="../init.jsp"%>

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
	actionURL.setParameter("struts_action", "/ase/processemail_action");
	actionURL.setParameter("CMD", "sendemail");	
	actionURL.setParameter("ENTITY", Subscriber.class.getName());
	
	boolean isIndividualEmail = GetterUtil.getBoolean(request.getParameter("isFromCustomerList"));
	boolean from360 = GetterUtil.getBoolean(request.getParameter("from360"));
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
	    DynamicQuery query1 = DynamicQueryFactoryUtil.forClass(Subscriber.class).add(PropertyFactoryUtil.forName("subscriberIndex").in(data));
		List selectedUsers = SubscriberLocalServiceUtil.dynamicQuery(query1);
	    for (Object obj : selectedUsers)
	    {
	    	sendUserNames.append(((Subscriber) obj).getSubscriberId());
	    	sendUserNames.append(", ");
	    }
	    selectUserIds = sendUserNames.substring(0, sendUserNames.length() - 2);
	    actionURL.setParameter("eventType", "sendindividualemail");
    }
	else
	{
		actionURL.setParameter("eventType", "sendbulkemail");
	}
	
	long loggedInUserIndex = 0;
	if (null != session.getAttribute(RoleBasedAccessConstants.LOGGEDINUSERINDEX))
    {
	    loggedInUserIndex = GetterUtil.getLong(session.getAttribute(RoleBasedAccessConstants.LOGGEDINUSERINDEX)+"");
    }
	
    String emailId = GetterUtil.getString(confMap.get("OtherSource"),"");
	if(loggedInUserIndex != 0 && StringUtils.isEmpty(emailId))
	{
		emailId = user.getEmailAddress();
	}
 %>


<script type="text/javascript">
	$(document).ready(function(){
		jQuery.validator.addMethod("multipleEmails", function(ccVal, element) {
			if(ccVal != '')
			{
				var ccValArray = new Array();
				ccVal = ccVal.replace(";", ",");
				ccValArray = ccVal.split(",");
				var retVal;
				for(var i = 0; i < ccValArray.length; i++)
				{
					retVal = validateEmail(jQuery.trim(ccValArray[i]));
					if(retVal == false)
					{
						return false;
					}
				}
				return true;
			}
			else
			{
				return true;
			}
		}, "");
		
		$("#send-email-fm<%=formAppend%> [name=<portlet:namespace/>type]").change(function(){
			var val = $(this).val();
			showHideToFieldEmail<%=formAppend%>(val);
		});
		
		$("#send-email-fm<%=formAppend%>").validate({});
		showHideToFieldEmail<%=formAppend%>($("#send-email-fm<%=formAppend%> [name=<portlet:namespace/>type]").val());
		fromFieldShowHide($('#send-email-fm<%=formAppend%> #fromSelect').val());
		
		var actionHTML;
		
		$('#send-email-fm<%=formAppend%>').ajaxForm({
			dataType: 'json',
			beforeSubmit: function(){
				$('.response').remove();
				if($('#send-email-fm<%=formAppend%>').valid())
				{
					actionHTML = $('#send-email-fm<%=formAppend%>  .actions').html();
					$('#send-email-fm<%=formAppend%> .actions').html('<span class="processing">&nbsp;</span>');
					return true;
				}
				return false;
			}, 
		    success: function(data) { 
		    	$('#send-email-fm<%=formAppend%> .actions').html(actionHTML);
		    	$("#send-email-fm<%=formAppend%> [name=<portlet:namespace/>confirmed]").val("false");
		    	if(data.statusCode == 0)
				{
					//$('.email-button').css('display','none');
		    		//resetForm("send-email-fm<%=formAppend%>");
		    		showHideToFieldEmail<%=formAppend%>($("#send-email-fm<%=formAppend%> [name=<portlet:namespace/>type]").val());
		    		$("#send-email-fm<%=formAppend%>").before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
		    	}
				else if(data.statusCode == 2)
				{
		    		if(confirm("You are about to send Email(s) to "+data.statusText+" recipients. Are you sure you want to continue?"))
					{
		    			$("#send-email-fm<%=formAppend%> [name=<portlet:namespace/>confirmed]").val("true");
		    			$('#send-email-fm<%=formAppend%>').submit();
		    		}
					else
					{
		    			//resetForm("send-email-fm<%=formAppend%>");
		    			showHideToFieldEmail<%=formAppend%>($("#send-email-fm<%=formAppend%> [name=<portlet:namespace/>type]").val());
		    		}
		    	}
				else
				{
		    		$('#send-email-fm<%=formAppend%>').before('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
		    	}  	
			},
			error: function(data)
			{
				$('#send-email-fm<%=formAppend%> .actions').html(actionHTML);
				$('#send-email-fm<%=formAppend%>').before('<span class="response portlet-msg-error"> Failed to Process Request </span>');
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
</script>

<fieldset>
	<legend>
		<liferay-ui:message key="CUSTOMER_DETAILS_EMAIL_COMPOSER" />
	</legend>
	<form id="send-email-fm<%=formAppend%>" name="fm" action="<%=actionURL%>" method="POST">
		<table class="taglib-search-iterator" width="90%">
		<%	if (!isIndividualEmail) {	%>
			<tr>
				<td width="5%">
					<label><liferay-ui:message key="SEND_TYPE" /> <font color="red">*</font></label>
				</td>
				<td>
					<select name="<portlet:namespace/>type">
						<option value="email">Enter Manually</option>
						<option value="user">Search Results</option>
						<option value="file">From CSV File - email</option>
						<option value="csv-email-userindices">From CSV File - userIndex</option>
					</select>
				</td>
			</tr>
		<%	} else { %>
			<tr>
				<td colspan="2">
					<label><liferay-ui:message key="CUSTOMER_DETAILS_EMAIL_TO_USER" /> <font color="red">*</font></label>
					<br/>
					<textarea style="width: 100%; height: 20px;" readOnly="readOnly" rows="2" cols="100"><%=selectUserIds%></textarea>
					<input type="hidden" value="individualemail" name="<portlet:namespace/>type"/>
				</td>
			</tr>
		<%	}	%>
			<tr>
				<td>
					<label><liferay-ui:message key="FROM_ONE" /><font color="red">*</font></label>
					<br/>
					<select style="width: 100%; max-width: 100%;" name="<portlet:namespace/>from" id="fromSelect" onchange="enableDisableOtherField(this.value);">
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
				</td>
				<td valign="bottom">
					<input type="text" style="width: 99%" name="<portlet:namespace/>other" id="toOneId" class="required" value="<%=emailId%>"/>
				</td>
			</tr>
			<tr class="filefield">
				<td colspan="2">
					<label><liferay-ui:message key="UPLOAD" /><font color="red">*</font></label>
					<br/>
					<input class="fileupload" style="width: 99%" type="file" name="<portlet:namespace/>file" size="65" maxlength="75"/>
				</td>
			</tr>
		<%	if (!isIndividualEmail) { %>
			<tr class="toemailfield">
				<td colspan="2">
					<label><liferay-ui:message key="TO" /> <font color="red">*</font></label>
					<br/>
					<input id="tofield" type="text" style="width: 99%" name="<portlet:namespace/>to" size="65" class="required" maxlength="75"/>
				</td>
			</tr>
			<tr class="toemailfield">
				<td colspan="2">
					<label><liferay-ui:message key="CC_TO" /> </label>
					<br/>
					<input type="text" id="cc" style="width: 99%" class="multiemail" name="<portlet:namespace/>cc" size="65"/>
				</td>
			</tr>
			<tr class="toemailfield">
				<td colspan="2">
					<label><liferay-ui:message key="BCC_TO" /></label>
					<br/>
					<input type="text" id="bcc" style="width: 99%" class="multiemail" name="<portlet:namespace/>bcc" size="65"/>
				</td>
			</tr>
		<%	}	%>
			<tr>
				<td colspan="2">
					<label><liferay-ui:message key="SUBJECT" /><font color="red">*</font></label>
					<br/>
					<input type="text" id="subject" style="width: 99%" name="<portlet:namespace/>subject" class="required" size="65"/>
				</td>
			</tr>
			<tr>
				<td colspan="2">
					<label> <liferay-ui:message key="BODY" /></label>
					<br/>
					<textarea name="<portlet:namespace/>body" id="editor<%=formAppend%>" cols="50" rows="5"></textarea>
				</td>
			</tr>
		</table>
		<br/>
		<hr/>
		<br/>
		<div class="actions">
		<%	if (!isIndividualEmail) { %>
				<input type="SUBMIT" value="<liferay-ui:message key="SEND"/>" class="submitButton email-button" onclick="populateSearch()"/>
				<input id="reset-button" type="reset" id="reset-button" onclick="resetForm('#send-email-fm<%=formAppend%>')" value="<liferay-ui:message key="RESET"/>">
		<%	} else { %>
				<input type="SUBMIT" class="submitButton email-button" value="<liferay-ui:message  key="SEND"/>" /> 
		<%	}	%>
		</div>
		<input type="hidden" name="<portlet:namespace/>searchColumns" value="" />
		<input type="hidden" name="<portlet:namespace/>searchValues" value="" />
		<input type="hidden" name="<portlet:namespace/>searchConditions" value="" />
		<input type="hidden" name="<portlet:namespace/>sColumns" value="table.UserDetails.userIndex,table.UserDetails.email" />
		<input type="hidden" name="<portlet:namespace/>queryId" value="customer.query" />
		<input type="hidden" name="<portlet:namespace/>sleepTime" value="4000" />
		<input type="hidden" name="<portlet:namespace/>userIndexes" value="<%=userIndexes%>" />
		<input type="hidden" name="<portlet:namespace/>confirmed" value="false" />
	</form>
</fieldset>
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
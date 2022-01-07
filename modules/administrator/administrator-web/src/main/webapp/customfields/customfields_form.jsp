<%@page import="com.liferay.petra.string.StringPool"%>
<%@ page isELIgnored ="false" %>
<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.administrator.service.persistence.CustomFieldsEntityPK"%>
<%
	String strutsActionPath = "/ase/customfields_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	actionURL.setParameter("ENTITY", CustomFieldsEntity.class.getName());
	actionURL.setParameter("CMD", "edit");

	String []recVal = StringUtils.split(ParamUtil.getString(request,"recId",StringPool.BLANK),StringPool.COMMA);
	String entityName = recVal[0];
	String fieldName = recVal[1];
	CustomFieldsEntity record = CustomFieldsEntityLocalServiceUtil.getCustomFieldsEntity(new CustomFieldsEntityPK(entityName,fieldName));
	request.setAttribute("record",record);
%>
<script>
jQuery(document).ready(function() {	
	makeAjaxSubmit('customfields-form',false,true);
	showHideValidations('${record.fieldtype}');
	showHideExpression('${record.validation}');
	$("[name=<portlet:namespace/>validation]").change(function(){
		showHideExpression($(this).val());		
	});
	$("[name=<portlet:namespace/>fieldtype]").change(function(){
		showHideValidations($(this).val());		
	});
	
});	
function populateCheckboxs(){
	$("[type=checkbox]",$("#customfields-form")).each(function(){		
		if($(this).is(":checked")){
			$("[name=<portlet:namespace/>"+$(this).attr("fieldId")+"]").val("true");	
		}else{
			$("[name=<portlet:namespace/>"+$(this).attr("fieldId")+"]").val("false");
		}
	});
	return true;
}
function showHideExpression(val){
	if(val =='regex'){
		$("#expression").show();
		$("[name=<portlet:namespace/>expression]").addClass("required");
	}else{
		$("#expression").hide();
		$("[name=<portlet:namespace/>expression]").removeClass("required");
	}
}
function showHideValidations(val){
	if(val =='text' || val =='textarea' || val==""){
		$("#validationTD").show();			
	}else{
		$("#validationTD").hide();
		$("[name=<portlet:namespace/>validation]").val("");
	}
	if(val=='select'){
		$("#values").show();
		$("[name=<portlet:namespace/>fieldvalues]").addClass("required");
	}else{
		$("#values").hide();
		$("[name=<portlet:namespace/>fieldvalues]").removeClass("required");
	}
}

</script>

<fieldset>
	<legend><liferay-ui:message key="CUSTOMFIELDS_FORM" /> </legend>
	<form id="customfields-form" action="<%= actionURL %>" method="POST">
		<table class="taglib-search-iterator" width="90%">
			<tr align="left" valign="top">				
				<td><label><liferay-ui:message key="CUSTOMFIELDS_FIELDNAME" /></label>	</td>
				<td><input type="text" name="<portlet:namespace/>fieldName"  value="${record.fieldName}" size="30" readonly="readonly" class="required" /></td>
				<td><label><liferay-ui:message key="CUSTOMFIELDS_ENABLED" /></label>
					<input type="hidden" name="<portlet:namespace/>enabled"  value="${record.enabled}" />
					<input type="hidden" name="<portlet:namespace/>entityName"  value="${record.entityName}" />
				</td>
				<td><input type="checkbox" name="enabledCheck" fieldId="enabled" <%=record.isEnabled()?"checked=checked":"" %> /> </td>
			</tr>
			<tr align="left" valign="top">				
				<td><label><liferay-ui:message key="CUSTOMFIELDS_FIELDLABEL" /><font color="red">*</font></label></td>
				<td> <input type="text" name="<portlet:namespace/>fieldlabel"   value="${record.fieldlabel}" size="30" class="required" /> </td>
				<td><label><liferay-ui:message key="CUSTOMFIELDS_FIELDTYPE" /></label></td>
				<td><select name="<portlet:namespace/>fieldtype">
						<option value="text" <%=GetterUtil.getString(record.getFieldtype()).equals("text")?"selected='selected'":""  %>>Text Field</option>
						<option value="textarea" <%=GetterUtil.getString(record.getFieldtype()).equals("textarea")?"selected='selected'":""  %>>Text Area</option>
						<option value="select" <%=GetterUtil.getString(record.getFieldtype()).equals("select")?"selected='selected'":""  %>>Dropdown</option>
						<% if(!record.getIsnumeric()){ %>
						<option value="date" <%=GetterUtil.getString(record.getFieldtype()).equals("date")?"selected='selected'":""  %>>Date & Time</option>
						<% } %>
					</select>
				</td>							
			</tr>
			<tr>
				<td>					
					<label><liferay-ui:message key="CUSTOMFIELDS_FIELDLENGTH" /></label><br />
				</td>	
				<td>					
					<input type="text" name="<portlet:namespace/>fieldLength"  class="digits" max="250" min="0" value="<%=record.getFieldLength()==0?250:record.getFieldLength() %>" />
				</td>	
			</tr>
			<tr align="left" valign="top" id="validationTD">
				<td><label><liferay-ui:message key="CUSTOMFIELDS_VALIDATIONS" /></label></td>						
				<td>
					<div style="padding-bottom:5px;">
						<input type="checkbox" name="<portlet:namespace/>requiredCheck" fieldId="required"  value="true"  <%=record.getRequired()==true?"checked='checked'":""  %> /> Is Required Field
						<input type="hidden" name="<portlet:namespace/>required" value="<%=record.getRequired() %>" />	
					</div>
					<div style="padding-bottom:5px;">
						<input type="checkbox" name="<portlet:namespace/>readonlyCheck" fieldId="readonly"  value="false"  <%=record.getRequired()==true?"checked='checked'":""  %> /> Is Readonly
						<input type="hidden" name="<portlet:namespace/>readonly" value="<%=record.isReadonly() %>" />	
					</div>
					<input type="radio" name="<portlet:namespace/>validation" <%=GetterUtil.getString(record.getValidation()).equals("")?"checked='checed'":""  %> value="" />	None  <br />					
					<input type="radio" name="<portlet:namespace/>validation" <%=GetterUtil.getString(record.getValidation()).equals("digits")?"checked='checed'":""  %> value="digits" />	Digits  <br />					
					<input type="radio" name="<portlet:namespace/>validation" <%=GetterUtil.getString(record.getValidation()).equals("number")?"checked='checed'":""  %> value="number" />	Number<br />
					<% if(!record.getIsnumeric()){ %>					
					<input type="radio" name="<portlet:namespace/>validation" <%=GetterUtil.getString(record.getValidation()).equals("email")?"checked='checed'":""  %> value="email" />	Email<br />					
					<input type="radio" name="<portlet:namespace/>validation" <%=GetterUtil.getString(record.getValidation()).equals("ipAddress")?"checked='checed'":""  %> value="ipAddress" /> IP Address<br />						
					<input type="radio" name="<portlet:namespace/>validation" <%=GetterUtil.getString(record.getValidation()).equals("regex")?"checked='checed'":""  %> value="regex" />	Regular Expression					
					<% } %>
					<div id="expression">
						<label><liferay-ui:message key="CUSTOMFIELDS_EXPRESSION" /><font color="red">*</font></label><br />					
						<input id="expression" name="<portlet:namespace/>expression" type="text" value="${record.expression}"  />
					</div>
					
				</td>	
			</tr>
					
			<tr align="left" valign="top" id="values">				
				<td colspan="3"><label><liferay-ui:message key="CUSTOMFIELDS_VALUES" /><font color="red">*</font></label><br />
					<textarea  name="<portlet:namespace/>fieldvalues">${record.fieldvalues}</textarea>
					<div style="font-weight:bold"><liferay-ui:message key="CUSTOMFIELDS_VALUESMESSAGE" /></div>
				</td>			
			</tr>	
		</table>
		<br/>
		<hr/>
		<br/>
		<div class="actions">
			<input class="save-button" type="submit" value="Save" onclick="return populateCheckboxs()"/>	
			<input class="cancel-button" type="button" value="Cancel"  onclick="Liferay.Popup.close(this);" />
		</div>		
	</form>
</fieldset>

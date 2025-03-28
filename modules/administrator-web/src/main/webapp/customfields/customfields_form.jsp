<%@page import="com.liferay.portal.kernel.security.auth.CompanyThreadLocal"%>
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
	CustomFieldsEntity record = CustomFieldsEntityLocalServiceUtil.getCustomFieldsEntity(new CustomFieldsEntityPK(CompanyThreadLocal.getCompanyId(),entityName,fieldName));
	request.setAttribute("record",record);
%>
<script>

jQuery(document).ready(function() {
	makeAjaxSubmit('customfields-form', false, true);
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

<div class="container-fluid">
<form id="customfields-form" action="<%= actionURL %>" method="POST">
	<div class="row px-4">
		<div class="col-sm-6 pb-2" >
			<div class="row">
				<label><liferay-ui:message key="CUSTOMFIELDS_FIELDNAME" /></label>
			</div>
			<div class="row">
				<input type="text" name="<portlet:namespace/>fieldName"  value="${record.fieldName}" size="30" readonly="readonly" class="required" />
			</div>
		</div>
		<div class="col-sm-6 pb-2" >
			<div class="row">
				<label><liferay-ui:message key="CUSTOMFIELDS_FIELDLABEL" /><font color="red">*</font></label>
			</div>
			<div class="row">
				<input type="text" name="<portlet:namespace/>fieldlabel"   value="${record.fieldlabel}" size="30" class="required" />
			</div>
		</div>
		<div class="col-sm-6 pb-2" >
			<div class="row">
				<label><liferay-ui:message key="CUSTOMFIELDS_FIELDTYPE" /></label>
			</div>
			<div class="row">
				<select name="<portlet:namespace/>fieldtype">
					<option value="text" <%=GetterUtil.getString(record.getFieldtype()).equals("text")?"selected='selected'":""  %>>Text Field</option>
					<option value="textarea" <%=GetterUtil.getString(record.getFieldtype()).equals("textarea")?"selected='selected'":""  %>>Text Area</option>
					<option value="select" <%=GetterUtil.getString(record.getFieldtype()).equals("select")?"selected='selected'":""  %>>Dropdown</option>
					<% if(!record.getIsnumeric()){ %>
					<option value="date" <%=GetterUtil.getString(record.getFieldtype()).equals("date")?"selected='selected'":""  %>>Date & Time</option>
					<% } %>
				</select>
			</div>
		</div>
		<div class="col-sm-6 pb-2" >
			<div class="row">
				<label><liferay-ui:message key="CUSTOMFIELDS_FIELDLENGTH" /></label>
			</div>
			<div class="row">
				<input type="text" name="<portlet:namespace/>fieldLength"  class="digits" max="250" min="0" value="<%=record.getFieldLength()==0?250:record.getFieldLength() %>" />
			</div>
		</div>
		<div class="col-sm-6 pb-2 pt-4" >
			<div class="row">
				<label><liferay-ui:message key="CUSTOMFIELDS_ENABLED" />
				<input type="hidden" name="<portlet:namespace/>enabled"  value="${record.enabled}" />
				<input type="hidden" name="<portlet:namespace/>entityName"  value="${record.entityName}" />
				<input type="checkbox" name="enabledCheck" fieldId="enabled" <%=record.isEnabled()?"checked=checked":"" %> />
			</div>
		</div>
	</div>
	<div class="row px-4" id="validationTD">
		<fieldset class="col-md-12 px-0">
			<legend class="mr-2"><label><liferay-ui:message key="CUSTOMFIELDS_VALIDATIONS" /></label></legend>
		<div class="row px-4">
		<div class="col-sm-6 pb-4 px-3" >
			<div class="row">
				<input type="checkbox" name="<portlet:namespace/>requiredCheck" fieldId="required"  value="true"  <%=record.getRequired()==true?"checked='checked'":""  %> /><label> Is Required Field </label> 
				<input type="hidden" name="<portlet:namespace/>required" value="<%=record.getRequired() %>" />
			</div>
		</div>
		<div class="col-sm-6 pb-4 px-3" >
			<div class="row">
				<input type="checkbox" name="<portlet:namespace/>readonlyCheck" fieldId="readonly"  value="false"  <%=record.getRequired()==true?"checked='checked'":""  %> /><label> Is Readonly </label>
				<input type="hidden" name="<portlet:namespace/>readonly" value="<%=record.isReadonly() %>" />
			</div>
		</div>
		<div class="col-sm-1 pb-2" >
			<div class="row">
				<input type="radio" name="<portlet:namespace/>validation" <%=GetterUtil.getString(record.getValidation()).equals("")?"checked='checed'":""  %> value="" /><label> None </label>
			</div>
		</div>
		<div class="col-sm-2 pb-2" >
			<div class="row">
					<input type="radio" name="<portlet:namespace/>validation" <%=GetterUtil.getString(record.getValidation()).equals("digits")?"checked='checed'":""  %> value="digits" /><label> Digits</label>
			</div>
		</div>
		<div class="col-sm-2 pb-2" >
			<div class="row">
				<input type="radio" name="<portlet:namespace/>validation" <%=GetterUtil.getString(record.getValidation()).equals("number")?"checked='checed'":""  %> value="number" /><label> Number</label>
			</div>
		</div>
		<% if(!record.getIsnumeric()){ %>
		<div class="col-sm-2 pb-2" >
			<div class="row">
				<input type="radio" name="<portlet:namespace/>validation" <%=GetterUtil.getString(record.getValidation()).equals("email")?"checked='checed'":""  %> value="email" /><label> Email</label>
			</div>
		</div>
		<div class="col-sm-2 pb-2" >
			<div class="row">
				<input type="radio" name="<portlet:namespace/>validation" <%=GetterUtil.getString(record.getValidation()).equals("ipAddress")?"checked='checed'":""  %> value="ipAddress" /> <label> IP Address</label>
			</div>
		</div>
		<div class="col-sm-3 pb-2" >
			<div class="row">
				<input type="radio" name="<portlet:namespace/>validation" <%=GetterUtil.getString(record.getValidation()).equals("regex")?"checked='checed'":""  %> value="regex" /><label> Regular Expression</label>
			</div>
		</div>
		<% } %>
		<div id="expression" class="col-sm-12 pb-2" >
			<label><liferay-ui:message key="CUSTOMFIELDS_EXPRESSION" /><font color="red">*</font></label><br />					
			<input id="expression" name="<portlet:namespace/>expression" type="text" value="${record.expression}"  />
		</div>
		</div>
		</fieldset>
	</div>
	<div class="row px-4" id="values">
		<label><liferay-ui:message key="CUSTOMFIELDS_VALUES" /><font color="red">*</font></label><br />
		<textarea  name="<portlet:namespace/>fieldvalues" class="txtarea_fullpage">${record.fieldvalues}</textarea>
		<div style="font-weight:bold"><liferay-ui:message key="CUSTOMFIELDS_VALUESMESSAGE" /></div>
	</div>
	<div class="actions alepo-card-footer mr-0 pr-0">
		<button type="submit" class="save-button" onclick="return populateCheckboxs()"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="SAVE" />
		</button>
		<button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL" />
		</button>
	</div>
</form>
</div>

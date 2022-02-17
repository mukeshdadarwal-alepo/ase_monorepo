<%@page import="com.alepo.product.ase.service.ConfOperationsLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ConfOperations"%>
<%@ include file="../init.jsp"%>
<%
	
	//added ajax specific code
	String strutsActionPath = "/ase/confmanage_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	actionURL.setParameter("CMD", "createoperation");
	actionURL.setParameter("nodeType", request.getParameter("nodeType"));
	actionURL.setParameter("ENTITY", ConfOperations.class.getName());	
	actionURL.setParameter("global", request.getParameter("global"));	
	
	ConfOperations record = ConfOperationsLocalServiceUtil.createConfOperations(0);
	String operation = "";
	if(request.getParameter("recId")!=null){
		int recId = Integer.parseInt(request.getParameter("recId"));
		record = ConfOperationsLocalServiceUtil.getConfOperations(recId);
		operation = "edit";
	}
%>	

<script type="text/javascript">
	// Ajax function for duplicacy check
	
	
	jQuery(document).ready(function() {
		makeAjaxSubmit('command_fm',false,true);
	});	
	
	
	function checkExtension(){
		var val = jQuery("input[name=<portlet:namespace/>dataFile]").val();
		var ext = val.substring(val.lastIndexOf('.') + 1).toLowerCase();
		if(val!=""){
			if(jQuery("[name=<portlet:namespace/>type]").val()=='java'){
				if(ext != 'bsh'){alert('Only .bsh files allowed');return false;}
			}else{
				if(ext != 'sh'){alert('Only .sh files allowed');return false;}
			}
		}
		var val1 = jQuery("input[name=<portlet:namespace/>operationName]").val();
		if(val1 !="" && !isLetter(val1)){
			jQuery("input[name=<portlet:namespace/>operationName]").focus();
			alert("Only alphabets are allowed in operation name field.");
			return false;
		}
		return true;
	}
	function isLetter(s)
	{
	  return s.match("^[a-zA-Z\(\)]+$");    
	}
	
</script> 

<form id="command_fm" name="<portlet:namespace/>command_fm" action="<%= actionURL %>" method="POST" >
&nbsp;
<input type="hidden"  name="<portlet:namespace/>OPERATION" value="<%=operation%>" />
<fieldset>
			<legend class="colapsable expand">
			<label><liferay-ui:message key="NODETYPES_CREATE_OPERATION" /></label>
		</legend>
		<div class="colapse-section">
	<table class="taglib-search-iterator" width="90%">
		<tr >
			<td > <label><liferay-ui:message key="NODETYPES_OPERATION_NAME" /><font color="red">*</font> </label> </td>
			<td><input type="text" name="<portlet:namespace/>operationName" id="operationName" size="40" class="required" value="<%=record.getOperationName() %>"/><input type="hidden"  name="<portlet:namespace/>uniqueCheckColumns" value="operationName" /></td>
				
		</tr>
		<tr >
			<td ><label><liferay-ui:message key="NODETYPES_OPERATION_DESCRIPTION" /></label></td>
			<td><textarea rows="10" cols="35" name="<portlet:namespace/>operationDesc" ><%=record.getOperationDescription()%></textarea></td>
		</tr>
		
		<tr>
			<td> <label><liferay-ui:message key="NODETYPES_TYPE" /><font color="red">*</font> </label></td>
			<td>
				<% if(record.getRecId()==0) {%>
				<select name="<portlet:namespace/>type" class="required">					
					<option value="java" <% if(record.getOperationType().equals("java")){ %>selected<%} %>>Java Bean Shell</option>
					<option value="shell" <% if(record.getOperationType().equals("shell")){ %>selected<%} %>>Shell Script</option>
				</select>
				<%}else {%>
				<input type="hidden" name="<portlet:namespace/>type" value="<%=record.getOperationType() %>" />
				<%=record.getOperationType() %>
				<%}%>			
			</td>
		</tr>
		
		<tr >
			<td ><label><liferay-ui:message key="NODETYPES_UPLOAD_FILE" /> <% if(record.getRecId()==0) {%><font color="red">*</font><%} %></label> </td>
			<td><input type="file" name="<portlet:namespace/>dataFile" value="Upload" class="<% if(record.getRecId()==0) {%>required<%} %>"  size="35" value="<%=record.getFilePath()%>"/>
			<% if(record.getRecId()!=0) {%><br /> <label><liferay-ui:message key="NODETYPES_UPLOAD" /></label><font color="green"><%=record.getFilePath() %></font> <%} %>				
			</td>
		</tr>			
		<tr>
			<td> <label><liferay-ui:message key="NODETYPES_ASYNCHRONOUS_OPERATION" /></label></td>
			<td>
				<input type="radio" name="<portlet:namespace/>isAsync" value="1" <% if(record.getIsAsync()==1) {%>checked<%} %>/> Yes &nbsp;&nbsp;	
				<input type="radio" name="<portlet:namespace/>isAsync" value="0" <% if(record.getIsAsync()==0) {%>checked<%} %>/> No
			</td>
		</tr>		
	</table>
	</div>		

		</fieldset>	

	<table class="form-table-nostyle" width="200">
		<tr>
			<td><input type="submit" value="Save" id="save-button" onclick="return checkExtension();"></td>
			<td><input type="button" value="Cancel" id="cancel-button" onClick="Liferay.Popup.close(this);"></td>
			<td><input type="reset" value="Reset" id="reset-button">
			<input type="hidden" name="<portlet:namespace/>recId" value="<%=record.getRecId()%>" />	
			</td>
		</tr>
	</table>
		
		
</form>

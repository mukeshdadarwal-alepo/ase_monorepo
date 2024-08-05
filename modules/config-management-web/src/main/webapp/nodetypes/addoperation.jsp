<%@ include file="../init.jsp"%>
<%
	
	//added ajax specific code
	String strutsActionPath = "/ase/confmanage_action";
	actionURL.setParameter("mvcPath", "/nodetypes/addoperation.jsp");
	actionURL.setParameter("CMD", "createoperation");
	actionURL.setParameter("nodeType", request.getParameter("nodeType"));
	actionURL.setParameter("ENTITY", ConfOperations.class.getName());	
	actionURL.setParameter("global", request.getParameter("global"));	
	
	ConfOperations record = ConfOperationsLocalServiceUtil.createConfOperations(0);
	String operation = "";
	if(request.getParameter("recId")!=null){
		int recId = Integer.parseInt(request.getParameter("recId"));
		record = ConfOperationsLocalServiceUtil.getConfOperations(recId);
		operation = "editnode";
		//actionURL.setParameter("CMD", "editnode");	
		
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
	 function onSuccessExecute(data){
		 oTableNodeList.draw(true);
	 }
	
	
</script> 

<div class="container-fluid">
<form id="command_fm" name="<portlet:namespace/>command_fm" action="<%= actionURL %>" method="POST" >
	<input type="hidden"  name="<portlet:namespace/>OPERATION" value="<%=operation%>" />
	<div class="row px-4 taglib-search-iterator">
		<div class="col-sm-6 pb-2" >
			<div class="row">
				<label><liferay-ui:message key="NODETYPES_OPERATION_NAME" /><font color="red">*</font> </label>
			</div>
			<div class="row">
				<input type="text" name="<portlet:namespace/>operationName" id="operationName" size="40" class="required" value="<%=record.getOperationName() %>"/><input type="hidden"  name="<portlet:namespace/>uniqueCheckColumns" value="operationName" />
			</div>
		</div>
		<div class="col-sm-6 pb-2" >
			<div class="row">
				<label><liferay-ui:message key="NODETYPES_OPERATION_DESCRIPTION" /></label>
			</div>
			<div class="row">
				<textarea rows="10" cols="35" name="<portlet:namespace/>operationDesc" ><%=record.getOperationDescription()%></textarea>
			</div>
		</div>
		<div class="col-sm-12 pb-2" >
			<div class="row">
				<label><liferay-ui:message key="NODETYPES_TYPE" /><font color="red">*</font> </label>
			</div>
			<div class="row">
				<% if(record.getRecId()==0) {%>
				<select name="<portlet:namespace/>type" class="w-100 mr-3 required">
					<option value="java" <% if(record.getOperationType().equals("java")){ %>selected<%} %>>Java Bean Shell</option>
					<option value="shell" <% if(record.getOperationType().equals("shell")){ %>selected<%} %>>Shell Script</option>
				</select>
				<%}else {%>
				<input type="hidden" name="<portlet:namespace/>type" value="<%=record.getOperationType() %>" />
				<%=record.getOperationType() %>
				<%}%>
			</div>
		</div>
		<div class="col-sm-12 pb-2" >
			<div class="row">
				<label><liferay-ui:message key="NODETYPES_UPLOAD_FILE" /> <% if(record.getRecId()==0) {%><font color="red">*</font><%} %></label>
				<input type="file" name="<portlet:namespace/>dataFile" value="Upload" class="<% if(record.getRecId()==0) {%>required<%} %> dataInputFile" id="addoperations" style="display:none;"  size="35" value="<%=record.getFilePath()%>"/>
				<button type ="button" class="btn btn-primary chooseButton required" onclick="$('#addoperations').click();" name="<portlet:namespace/>dataFile"><i class="fa-solid fa-file btn-icon"></i><liferay-ui:message key="CHOOSE_FILE" /></button>
                <span class="file-name pt-1" id="fileName"><liferay-ui:message key="NO_FILE_CHOSEN" /></span>
			<% if(record.getRecId()!=0) {%><br /> <label><liferay-ui:message key="NODETYPES_UPLOAD" /></label><font color="green"><%=record.getFilePath() %></font> <%} %>	
			</div>
		</div>
		<div class="col-sm-12 pb-2" >
			<div class="row">
				 <label><liferay-ui:message key="NODETYPES_ASYNCHRONOUS_OPERATION" /></label>
				<input type="radio" name="<portlet:namespace/>isAsync" value="1" <% if(record.getIsAsync()==1) {%>checked<%} %>/> <label> &nbsp;&nbsp;Yes</label>	
				<input type="radio" name="<portlet:namespace/>isAsync" value="0" <% if(record.getIsAsync()==0) {%>checked<%} %>/><label> &nbsp;&nbsp;No</label>
			</div>
		</div>
	</div>
	<div class="actions alepo-card-footer pt-3 mr-0 pr-0">
		<button id="save-button" type="submit" onclick="return checkExtension();"><i class="fa-solid fa-floppy-disk btn-icon"></i> <alepo-core:message key="SAVE" />
		</button>
		<button id="reset-button" type="reset"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><alepo-core:message key="RESET" />
		</button>
		<button id="cancel-button" type="button" onclick="javascript:  Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><alepo-core:message key="CANCEL" />
		</button>
		<input type="hidden" name="<portlet:namespace/>recId" value="<%=record.getRecId()%>" />	
	</div>
</form>
</div>
<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.administrator.conf.ConfUtil" %>
<%@page import="com.alepo.se.config.management.model.*" %>
<%@page import="com.alepo.se.config.management.service.*" %>

<%
	//added ajax specific code
	String strutsActionPath = "/ase/confmanage_action";
	actionURL.setParameter("CMD", "createtraceentity");
	actionURL.setParameter("nodeType", request.getParameter("nodeType"));
	actionURL.setParameter("ENTITY", TraceConfigurations.class.getName());	
	actionURL.setParameter("global", request.getParameter("global"));	
	
	TraceConfigurations record = TraceConfigurationsLocalServiceUtil.createTraceConfigurations(0);
	String traceentity = "";
	if(request.getParameter("recId")!=null){
		int recId = Integer.parseInt(request.getParameter("recId"));
		record = TraceConfigurationsLocalServiceUtil.getTraceConfigurations(recId);
		traceentity = "edit";
	}
%>	
<%	
	Map<String, String> _configProperties = (Map<String, String>) ConfUtil.getConfiguration("admin", "", "Tracelogs");

	String[] colNames1 = StringUtils.split(_configProperties.get("TraceLogAttributes"), ",");
	Map<String, String> dataArr1 = new HashMap<String, String>();
	Map<String,String> requestfieldMap = new HashMap<String, String>();
	
	for(int i = 0; i < colNames1.length; i++) {
		String[] columnArray = colNames1[i].trim().split(":");
		String columnName = columnArray[0].trim();
		String dataType = columnArray[1].trim();
		
		requestfieldMap.put(""+i,dataType);
		dataArr1.put(""+i,columnName);
	}
%>	

<script type="text/javascript">
	// Ajax function for duplicacy check
	
	
	jQuery(document).ready(function() {
		makeAjaxSubmit('command_fm',false,true);
	});	
	
	
	
	function checkExtension(){
		return true;
	}	
	
	function EnableTrace() {
    	//alert("Called");
    	var attrname=$('#attributeName').val();
    	var attrvalue=$('#attributeValue').val();
    	var attrtype1 = $('#attributeName option:selected').attr("attrtype");
    				
		//alert(attrname+" " +attrvalue+" " + attrtype1);		 	
		
		// check type of attr
		if(attrtype1 == "ipaddr"){
			alert("Inside if");
		 	var ipformat = /^([0-9]|[1-9][0-9]|1([0-9][0-9])|2([0-4][0-9]|5[0-5]))\.([0-9]|[1-9][0-9]|1([0-9][0-9])|2([0-4][0-9]|5[0-5]))\.([0-9]|[1-9][0-9]|1([0-9][0-9])|2([0-4][0-9]|5[0-5]))\.([0-9]|[1-9][0-9]|1([0-9][0-9])|2([0-4][0-9]|5[0-5]))$/;  
			 if(ipformat.test(attrvalue))  
			 {  
		 		//document.form1.text1.focus(); 
		 		return true;  
		 	 }  
			 else  
		 	 {  
		 		alert("You have entered an invalid IP address!");  
		 		//document.form1.text1.focus();<br>
		 		return false;  
		 	} 
		} 
		else if(attrtype1 == "integer"){
		 	if (isNaN(attrvalue)) {
		 		alert("Not a valid integer value");
		 		return false;
		 	}
		 	else {
		 			//alert("number");
		 			return true;
		 	} 
		 	
		} 
		return true;
	}
	function onSuccessExecute(data){
		oTableTraceConfigurationsList.draw(true);
	 }
	
</script> 

<form id="command_fm" name="<portlet:namespace/>command_fm" action="<%= actionURL %>" method="POST" >
&nbsp;
<input type="hidden"  name="<portlet:namespace/>OPERATION" value="<%=traceentity%>" />
<fieldset>
		<legend class="colapsable expand">
			<label><liferay-ui:message key="TRACELOGS_CREATE_ENTITY" /></label>
		</legend>
		<div class="colapse-section">
	<table class="taglib-search-iterator" width="90%">
		<tr >
			<td width="50%">
				<table>
					<tr>
					<td> <label><liferay-ui:message key="TRACELOGS_ATTRIBUTE_NAME" /><font color="red">*</font></label> </td>
					<%if(request.getParameter("recId")!=null){ %>
					<td><select name="<portlet:namespace/>attributeName" id="attributeName" style="width:130px;"
										class="<%=getRequiredClass("chargingMode")%>  required"
									<%=getDisabled("chargingMode")%> style="max-width: 100px; width:80px;" >
									<!--<option value="<%=record.getAttributeName()%>"selected="selected" ><%=record.getAttributeName()%></option> -->									
									<%for(int j = 0; j < dataArr1.size(); j++) {%>
									<%if(dataArr1.get(""+j).equals(record.getAttributeName())){ %>
									<option value="<%=dataArr1.get(""+j)%>"  attrType="<%=requestfieldMap.get(""+j)%>" selected><%=dataArr1.get(""+j)%></option>
									<%}else{%>
									<option value="<%=dataArr1.get(""+j)%>" attrType="<%=requestfieldMap.get(""+j)%>" ><%=dataArr1.get(""+j)%></option>
									<%}}%>
								
					</select></td>
					<%}else{%>
					<td><select name="<portlet:namespace/>attributeName" id="attributeName" style="width:130px;"
										class="<%=getRequiredClass("chargingMode")%>  required"
									<%=getDisabled("chargingMode")%> style="max-width: 100px; width:80px;" >
									<%for(int j = 0; j < dataArr1.size(); j++) {%>
										<option value="<%=dataArr1.get(""+j)%>"   attrType="<%=requestfieldMap.get(""+j)%>"><%=dataArr1.get(""+j)%></option>
									<%}%>	
					</select></td>									
					<%}%>
					<td><input type="hidden"  name="<portlet:namespace/>uniqueCheckColumns" value="attributeName" /></td>
					</tr>	
					<tr >
						<td > <label><liferay-ui:message key="TRACELOGS_ATTRIBUTE_VALUE" /><font color="red">*</font></label></td>
						<td><input type="text" name="<portlet:namespace/>attributeValue" id="attributeValue" size="16" class="required" value="<%=record.getAttributeValue() %>"/></td>
					</tr>
					<!--  <tr>
						<td > <label><liferay-ui:message key="TRACELOGS_FILE_NAME" /><font color="red">*</font></label></td>
						<%if(request.getParameter("recId")!=null){ %>
						<td><input type="text" name="<portlet:namespace/>fileName" id="fileName" size="20" class="required" readonly="readonly" value="<%=record.getFileName() %>"/></td>
					<% }else{ %>
						<td><input type="text" name="<portlet:namespace/>fileName" id="fileName" size="20" class="required" value="<%=record.getFileName() %>"/></td>
					<%}%>
					</tr>-->
					
				</table>
			</td>		
		</tr>
				
	</table>
	</div>		

		</fieldset>	

	<table class="form-table-nostyle" width="200">
		<tr>
			<td><input type="submit" value="Save" id="save-button" onclick="return EnableTrace();"></td>
			<td><input type="button" value="Close" id="cancel-button" onClick="Liferay.Popup.close(this);"></td>
			<td><input type="reset" value="Reset" id="reset-button">
			<input type="hidden" name="<portlet:namespace/>recId" value="<%=record.getRecId()%>" />
				<input type="hidden" name="<portlet:namespace/>nodeType" value="<%=request.getParameter("nodeType") %>" />
			<input type="hidden" name="<portlet:namespace/>commandName" value="EnableTrace" />	
			</td>
		</tr>
	</table>
		
		
</form>

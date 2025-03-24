<%@ include file="../init.jsp" %>
<%
    long provisioningTargetIdx=GetterUtil.getLong(request.getAttribute("provisioningTargetIndex"),0);
    String pushVariables = "appFilter=table.PROVISIONINGSCRIPTS.provisioningTargetIndex:" + provisioningTargetIdx;
    
%>

<alepo-datatable:datatable tableIdentifier="oTableProvisioningScript"	
	datatableColumns="
		checkbox,
		table.PROVISIONINGSCRIPTS.scriptIndex,
		table.PROVISIONINGSCRIPTS.scriptName,
		[d]table.PROVISIONINGSCRIPTS.createDate,
		[d]table.PROVISIONINGSCRIPTS.modifiedDate,
		table.PROVISIONINGSCRIPTS.provisioningTargetIndex"
	queryId="PROVISIONINGSCRIPT.LIST" 
	sAjaxSource="<%=cleanResourceURL.toString()%>"
	languageKeyPrefix="PROVISIONINGSCRIPT"
	entityClass="<%=ProvisioningScripts.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hiddenColumnsIndex="1,5"
	deleteKeyColumnIndex="1" 
	sortedColumnIndex="2"
	aaSorting="[[ 2, 'asc' ]]"
	addVisible="true"
	linkColumnIndex="2"
	addMvcPath="/provisioningscript/provisioningscript_form.jsp?provisioningTargetIndex=<%=provisioningTargetIdx%>"
	updateMvcPath="/provisioningscript/provisioningscript_form.jsp" 
	pushVariables="<%=pushVariables%>"
	deleteCMD="deleteProvisioningScripts"
	deleteVisible="true" 
	showUpdateLink="true" 
	addUpdateWithPopup="true">
</alepo-datatable:datatable>
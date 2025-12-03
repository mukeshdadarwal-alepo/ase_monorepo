<%@ include file="../init.jsp" %>
<%
    PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(),
            themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    editURL.setParameter("mvcPath", "/provisioningscript/provisioningscript_form.jsp");
    editURL.setParameter("CMD", "form");
    editURL.setParameter("recId", "recId_value");
    cleanResourceURL.setParameter("BLOCK_MODE", "true");
%>

<alepo-datatable:datatable tableIdentifier="oTableProvisioningScript"	
	datatableColumns="
		checkbox,
		table.PROVISIONINGSCRIPT.scriptIndex,
		table.PROVISIONINGSCRIPT.scriptName,
		[d]table.PROVISIONINGSCRIPT.createDate,
		[d]table.PROVISIONINGSCRIPT.modifiedDate"
	searchColumns="
		table.PROVISIONINGSCRIPT.scriptName"
	queryId="PROVISIONINGSCRIPT.LIST" 
	sAjaxSource="<%=cleanResourceURL.toString()%>"
	languageKeyPrefix="PROVISIONINGSCRIPT"
	entityClass="<%=ProvisioningScript.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hiddenColumnsIndex="1"
	deleteKeyColumnIndex="1" 
	sortedColumnIndex="2"
	aaSorting="[[ 2, 'asc' ]]"
	addVisible="true"
	linkColumnIndex="2"
	addMvcPath="/provisioningscript/provisioningscript_form.jsp"
	updateMvcPath="/provisioningscript/provisioningscript_form.jsp" 
	deleteCMD="deleteProvisioningScripts"
	deleteVisible="true" 
	showUpdateLink="true" 
	addUpdateWithPopup="false">
</alepo-datatable:datatable>
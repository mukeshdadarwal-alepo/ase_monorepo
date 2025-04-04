<%@ include file="../init.jsp"%>

<alepo-datatable:datatable tableIdentifier="oTablePortletFieldsTable"	
	datatableColumns="
		table.p.id,
		table.p.portletName,
		table.p.controllName,
		table.p.controllType,
		table.p.controllKey,
		table.p.mandatory,
		table.p.systemMandatory"
	searchColumns="
		table.p.portletName,
		table.p.controllName,
		table.p.controllKey"
	queryId="fieldstable.list" 	
	languageKeyPrefix="PORTLET_FIELDS_TABLE"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	entityClass="<%=PortletFieldsPermission.class.getName()%>"
	hiddenColumnsIndex="0,7"
	sortedColumnIndex="1,2"
	addVisible="true"
	addMvcPath="/permissions/permissions_form.jsp"
	updateMvcPath="/permissions/permissions_form.jsp"
	deleteVisible="false" showUpdateLink="true" 
	addUpdateWithPopup="false">
</alepo-datatable:datatable>

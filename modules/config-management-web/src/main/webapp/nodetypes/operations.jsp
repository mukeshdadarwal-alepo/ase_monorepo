<%@ include file="../init.jsp"%>
<alepo-datatable:datatable tableIdentifier="oTableNodeList"
	datatableColumns="table.ConfOperations.recId,
		table.ConfOperations.operationName,
		table.ConfOperations.operationType,
		checkBox"
	sDom="<\\\"alptabletop\\\"lf>r<\\\"alptablewrapper\\\"t>ip<\\\"alptablebottom\\\">"
	sAjaxSource="<%=resourceURL.toString() %>"
	queryId="ConfOperations.list"
	languageKeyPrefix="NODETYPES_MANAGE_OPERATIONS"
	entityClass="<%=ConfNode.class.getName() %>"
	hidddenColumnsIndex="0"
	addVisible="true"
	addMvcPath="/nodetypes/addnodetype.jsp"
	updateMvcPath="/nodetypes/addnodetype.jsp"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="true" showUpdateLink="true" 
	addUpdateWithPopup="true"
	linkColumnIndex="1">
	<fnrender columnIndex="3">
		return 'status';
	</fnrender>
</alepo-datatable:datatable>
<%@ include file="../init.jsp"%>
<alepo-datatable:datatable tableIdentifier="oTableTraceConfigurationsList"
	datatableColumns="table.TraceConfigurations.recId,
		table.TraceConfigurations.attributeName,
		table.TraceConfigurations.attributeValue,
		view,
		table.TraceConfigurations.fileName,
		trace,
		table.TraceConfigurations.TraceFlag,
		table.TraceConfigurations.attributeName,
		checkBox"
	sDom="<\\\"alptabletop\\\"lf>r<\\\"alptablewrapper\\\"t>ip<\\\"alptablebottom\\\">"
	sAjaxSource="<%=resourceURL.toString() %>"
	queryId="TraceConfigurations.list"
	languageKeyPrefix="NODETYPES_TRACE_LOGS"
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
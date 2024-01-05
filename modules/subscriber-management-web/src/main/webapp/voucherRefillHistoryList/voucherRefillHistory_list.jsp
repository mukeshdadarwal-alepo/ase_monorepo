


<jsp:directive.include file="../init.jsp" />
<alepo-datatable:datatable tableIdentifier="oTableOperationsHistory"	
	datatableColumns="
		table.OperationsHistory.operationsEventIndex,
		table.users.userId,
		[d]table.OperationsHistory.EVENTDATE,
		table.operationshistory.UPDATESUMMARY,
		table.operationshistory.SOURCE,
		[ip]table.OperationsHistory.SOURCEIP"
	searchColumns="
		table.users.userId,
		[d]table.OperationsHistory.eventDate"
	queryId="REFILL.LIST" 	
	languageKeyPrefix="OPERATIONSHISTORY"
	entityClass="<%=OperationsHistory.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
	hidddenColumnsIndex="0" 
	addVisible="true" 
	deleteVisible="false" showUpdateLink="true" addUpdateWithPopup="false">
	<fnrender columnIndex="3">
		return row[3].substring(row[3].indexOf('{') + 1,row[3].indexOf('}') -1);
	</fnrender>	
</alepo-datatable:datatable>





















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
	sortedColumnIndex="1"
	aaSorting="[[1,'asc']]"
	deleteVisible="false" showUpdateLink="true" addUpdateWithPopup="false">
	<fnrender columnIndex="3">
		return row['UPDATESUMMARY'].substring(row['UPDATESUMMARY'].indexOf('{') + 1,row['UPDATESUMMARY'].indexOf('}') -1);
	</fnrender>	
</alepo-datatable:datatable>
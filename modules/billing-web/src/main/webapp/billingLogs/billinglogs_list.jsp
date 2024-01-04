<jsp:directive. include file="../init.jsp" />

<alepo-datatable:datatable tableIdentifier="oTableBillingLogs"	
	datatableColumns="
		table.systemactionhistory.actionType,
		[d]table.systemactionhistory.actionDate,
		[d]table.systemactionhistory.startTime, 
		[d]table.systemactionhistory.endTime,
		table.systemactionhistory.status"
	searchColumns="
	    [d]table.systemactionhistory.actionDate,
	    [d]table.systemactionhistory.startTime, 
		[d]table.systemactionhistory.endTime"	
	queryId="billinglog.list" 	
	languageKeyPrefix="BILLING LOGS LIST"
	entityClass="<%=SystemActionHistory.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addVisible="false" 
	deleteVisible="false"
	sortedColumnIndex="0,1,2,3,4"
	aaSorting="[[1,'asc']]"
	deleteVisible="false" showUpdateLink="false" addUpdateWithPopup="false">
	
	<fnrender columnIndex="0">
		if (row['actionType']==1)
		return "Billing";
		else return "Proccessing"; 
	</fnrender>
</alepo-datatable:datatable>
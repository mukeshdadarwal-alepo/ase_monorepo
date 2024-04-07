<%@ include file="../init.jsp"%>

<script>
	jQuery(document).ready(function()
	{
		<%if(request.getParameter("userId")!=null) 
		{%>
			jQuery("[name='table.UsersHistory.Userid']").val("<%=request.getParameter("userId")%>");
			oTableFinancialTransactionsHistory.draw();
			jQuery("[name='table.UsersHistory.Userid']").prop("readonly", true);
		<%}%>
	});
</script>

<alepo-datatable:datatable tableIdentifier="oTableFinancialTransactionsHistory"	
	datatableColumns="
		table.FinancialTransactionsHistory.Reference,
		table.FinancialTransactionsHistory.HistoryDate,
		table.UsersHistory.UserId,
		table.OperationsEvent.Commandname,
		table.FinancialTransactionsHistory.TransType,
		table.FinancialTransactionsHistory.UserIndex,
		table.FinancialTransactionsHistory.Total,
		table.FinancialTransactionsHistory.Balance"
	searchColumns="
		table.UsersHistory.UserId,
		table.FinancialTransactionsHistory.TransType,
		[d]table.FinancialTransactionsHistory.HistoryDate"
	queryId="ASE.FINANCIALTRANSACTIONS.HISTORY.LIST"
	languageKeyPrefix="DELETEDUSERFINANCIALTRANSACTIONSHISTORY"
	entityClass="<%=SubscriberHistory.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
	hidddenColumnsIndex="5"
	addVisible="false"
	deleteVisible="false" 
	showUpdateLink="false" 
	addUpdateWithPopup="false">

	<searchColumnCriterias columnName="table.FinancialTransactionsHistory.TransType">
    </searchColumnCriterias>
	<searchColumnValues columnName="table.FinancialTransactionsHistory.TransType">
		=All,2=Credit,1=Debit
    </searchColumnValues>
    
	<fnrender columnIndex="1">
    	return removeLastZeroOfDate(row['HistoryDate']);
    </fnrender> 
    <fnrender columnIndex="4">
		return row['TransType'] == 1 ? "Debit" : "Credit";
    </fnrender>
</alepo-datatable:datatable>
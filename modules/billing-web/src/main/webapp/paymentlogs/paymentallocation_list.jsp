<jsp:directive.include file="../init.jsp" />












<%
	String paymentIndex = (String) request.getParameter("paymentIndex");
%>
<script type="text/javascript">
	function pushFunctionPaymentsAllocationLogs(formId, data){
		data['appFilter']= "table.p.paymentnumber:<%=paymentIndex%>";
	}
</script>
<alepo-datatable:datatable tableIdentifier="oTablePaymetAllocation" 
		datatableColumns="
			table.p.paymentnumber@PaymentNumber,
			[cf]table.p.amount,
			table.bl.billindex@InvoiceNumber,
			[cf]table.bl.total@InvoiceAmount,
			[cf]table.pa.allocatedamount@AllocatedAmount,
			[cf]table.bl.UNPAIDAMOUNT@UnpaidAmount" 
		searchColumns="" 
		queryId="ALLOCATEDPAYMENTS.LIST" 
		languageKeyPrefix="ALLOCATEDPAYMENTS" 
		entityClass="<%=PaymentAllocation.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath="" 
		hidddenColumnsIndex="" 
		aaSorting="[[ 2, 'desc' ]]"
		addVisible="false" 
		defaultDate="1" 
		dataColumnToAddDefaultDateSerach=""
		beforecallbackfunction="pushFunctionPaymentsAllocationLogs">
</alepo-datatable:datatable>
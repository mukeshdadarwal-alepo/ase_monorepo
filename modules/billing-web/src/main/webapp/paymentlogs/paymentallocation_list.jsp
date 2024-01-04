<jsp:directive.include file="../init.jsp" />












<%
	String paymentIndex = (String) request.getParameter("paymentIndex");
%>
<script type="text/javascript">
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
		dataColumnToAddDefaultDateSerach="">
    <fnServerDataAdditionalJS>
		{ 'name': 'appFilter', 'value': 'table.p.paymentnumber:' + <%=paymentIndex%>},	
	</fnServerDataAdditionalJS>
</alepo-datatable:datatable>
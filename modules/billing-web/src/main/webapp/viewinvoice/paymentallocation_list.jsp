<%@ include file="../init.jsp"%>


<%
	String billIndex = (String) request.getParameter("billIndex");
%>
<script type="text/javascript">
</script>
<alepo-datatable:datatable tableIdentifier="oTablePaymetAllocation" 
		datatableColumns="
			table.pa.PaymentallocationIndex,
			table.pa.billindex@InvoiceNumber,
			table.pa.PaymentIndex@PaymentId,
			[cf]table.pa.AllocatedAmount@AllocatedAmount,
			table.pa.Paymentdate@PaymentDate,
			table.pa.AdjustedGLCode@GLCode" 
		queryId="PAYMENTALLOCATION.LIST" 
		languageKeyPrefix="PAYMENTALLOCATION" 
		entityClass="<%=PaymentAllocation.class.getName() %>"
		processorClass="<%=DataTableAjaxProcessor.class.getName() %>" 
		hidddenColumnsIndex="0,5" 
		addVisible="false" 
		defaultDate="1" 
		dataColumnToAddDefaultDateSearch="">
    <fnServerDataAdditionalJS>
		{ 'name': 'appFilter', 'value': 'table.pa.billindex:' + <%=billIndex%>},	
	</fnServerDataAdditionalJS>
</alepo-datatable:datatable>
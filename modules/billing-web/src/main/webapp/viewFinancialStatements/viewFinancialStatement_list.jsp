<%@ include file="../init.jsp" %>
<%@page import="com.alepo.se.crm.subscriber.model.FinancialTransactions" %>


<alepo-datatable:datatable tableIdentifier="oTableFinancialTransactions"	
	datatableColumns="
		table.financialtransactions.reference,
		[d]table.financialtransactions.CREATEDATE,
		table.users.userId,
		table.OPERATIONSEVENT.commandname,
		table.financialtransactions.REMARK,
		table.financialtransactions.TransType,
		table.financialtransactions.userIndex,
		[cf]table.financialtransactions.Total,
		[cf]table.financialtransactions.Balance"
	searchColumns="
		table.users.userId,
	    table.financialtransactions.TransType,
		[d]table.financialtransactions.CREATEDATE"
	queryId="ASE.FINANCIALTRANSACTIONS.LIST"
	languageKeyPrefix="FINANCIALTRANSACTIONS"
	entityClass="<%=FinancialTransactions.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hidddenColumnsIndex="0,6"
	addVisible="false"
	aaSorting="[[ 1, 'asc' ]]"
	deleteVisible="false" showUpdateLink="false" addUpdateWithPopup="false">

	<searchColumnCriterias columnName="table.financialtransactions.TransType">
    </searchColumnCriterias>
	
	<searchColumnValues columnName="table.financialtransactions.TransType">
        =All,2=Credit,1=Debit
    </searchColumnValues>
    
    <fnrender columnIndex="5">
     	if(row['TransType'] == 1){
     		return "Debit";
     	}else{
     		return "Credit";
     	}
    </fnrender>

</alepo-datatable:datatable>

<script>
	jQuery(document).ready(function(){
		<% if(request.getParameter("userId")!=null){ %>
			jQuery("[name='table.users.userId']").val("<%=request.getParameter("userId")%>");
			oTableFinancialTransactions.draw();
			jQuery("[name='table.users.userId']").prop("readonly", true);
		<% }%>
	});
</script>
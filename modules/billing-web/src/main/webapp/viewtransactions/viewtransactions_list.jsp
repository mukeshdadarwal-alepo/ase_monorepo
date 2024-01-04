<%@ include file="../init.jsp" %>

<script>
function addNoSelect(formId, data)
{
	data['ADD_NO_SELECT']="ADD_NO_SELECT";
}
</script>

<alepo-datatable:datatable tableIdentifier="oTableBillingTransactions"	
	datatableColumns="
	    table.BillTrans.reference,
		table.BillTrans.CreateDate,
		table.usr.userid,
		table.billTranscredit,
		table.billTransdebit,
		table.BillTrans.TransType,
		table.BillTrans.userIndex,
		table.BillTrans.TransactionType@Cashback,
		[cf]table.BillTrans.Total"
	searchColumns="
		table.Usr.userid,
	    table.BillTrans.TransType,
		[d]table.BillTrans.CreateDate"
	queryId="ase.transactions.user"
	languageKeyPrefix="BILLINGTRANSACTIONS"
	beforecallbackfunction="addNoSelect"
	entityClass="<%=BillingTransactions.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hidddenColumnsIndex="6,8"
	addVisible="false"
	sortedColumnIndex="1"
	aaSorting="[[1,'asc']]"
	deleteVisible="false" showUpdateLink="false" addUpdateWithPopup="false">
	<searchColumnCriterias columnName="table.BillTrans.TransType">
    </searchColumnCriterias>
	<searchColumnValues columnName="table.BillTrans.TransType">
        =All,2=Credit,1=Debit
    </searchColumnValues>
    
     <fnrender columnIndex="3">
     	if(row['billTranscredit'] > 0){
     		return row['billTranscredit'];
     	}else{
     		return "";
     	}
    </fnrender>
    
     <fnrender columnIndex="4">
     	if(row['billTransdebit'] > 0){
     		return "";
     	}else{
     		return row['billTransdebit'];
     	}
    </fnrender>
    <fnrender columnIndex="5">
     	if(row['TransType'] == 1){
     		return "Debit";
     	}else{
     		return "Credit";
     	}
    </fnrender>

	<fnrender columnIndex="7">
   		if(row['Cashback'] == 3){
     		return "Yes";
     	}else{
     		return "";
     	}
    </fnrender>
</alepo-datatable:datatable>
<script>
	jQuery(document).ready(function(){
		<% if(request.getParameter("userId")!=null){ %>
			jQuery("[name='table.Usr.userid']").val("<%=request.getParameter("userId")%>");
			jQuery("#oTableBillingTransactions-search .search-button").click();
			jQuery("[name='table.Usr.userid']").attr("readonly","readonly");
		<% }%>
		
	});
</script>
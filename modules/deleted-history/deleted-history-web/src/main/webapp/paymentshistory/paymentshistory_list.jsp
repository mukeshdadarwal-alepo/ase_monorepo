<%@ include file="../init.jsp"%>

<%
	Map<String, String> userCategoryMap = ConfUtil.getInstance().getConfiguration("admin","", "UserCategory");
%>
<script type="text/javascript">
var checkboxSelector = 'input[type="checkbox"][name="table.UserCategory.ConfigValue"]';

// Use event delegation for the "Columns" button click event
$(document).off('click', '.buttons-collection');
$(document).on('click', '.buttons-collection', function() {
	
    $(checkboxSelector).prop('checked', true).prop('disabled', true);
});
</script>

<alepo-datatable:datatable tableIdentifier="oTablePaymentsHistoryDetails"
    datatableColumns="
    	table.PaymentsHistory.PaymentNumber,
    	[d]table.PaymentsHistory.HistoryDate,
    	table.UsersHistory.UserId,
    	[d]table.PaymentsHistory.CreateDate,
    	Customer_Name,
    	table.UserDetailsHistory.FirstName,
    	table.UserDetailsHistory.LastName,
    	table.PaymentsHistory.Amount,
    	table.UserCategory.ConfigValue,
    	table.UsersHistory.UserIndex"
    searchColumns="
    	table.UsersHistory.UserId,
    	[d]table.PaymentsHistory.HistoryDate,
    	table.PaymentsHistory.PaymentNumber,
    	[d]table.PaymentsHistory.CreateDate,
    	table.UserDetailsHistory.userCategory"
    queryId="deletedhistory.paymentshistory.user"
    languageKeyPrefix="DELETEDUSERPAYMENTSHISTORY"
    entityClass="<%=SubscriberHistory.class.getName()%>"
    processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
    hiddenColumnsIndex="0,5,6,9"
    aaSorting="[[ 1, 'asc']]"
    sortedColumnIndex="0,1,2,3,4,5,6,7,8,9"
    addVisible="false"
    deleteVisible="false"
    showUpdateLink="false"
    addUpdateWithPopup="false"
    sPaginationType="numbers"
    bAutoWidth="false">
    
    <searchColumnCriterias columnName="table.UsersHistory.UserId">
		eq=Is,sw=StartsWith,ew=EndsWith,like=Contains
    </searchColumnCriterias>
    <searchColumnCriterias columnName="table.PaymentsHistory.PaymentNumber">
		eq=Is,sw=StartsWith,ew=EndsWith,like=Contains
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.UserCategory.ConfigValue">
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.UserDetailsHistory.userCategory">        
	</searchColumnCriterias>
	<searchColumnValues columnName="table.UserDetailsHistory.userCategory">
    	<%=SearchCriteriasHelper.getCriteriaByMap(userCategoryMap, true)%>
    </searchColumnValues>
    
    <fnrender columnIndex="1">
    	return toDateTimeFormat(row['HistoryDate']);
    </fnrender>
    <fnrender columnIndex="3">
    	return toDateTimeFormat(row['CreateDate']);
    </fnrender>
    <fnrender columnIndex="4">
    	return row['FirstName'] + " " + row['LastName'];
    </fnrender>  
</alepo-datatable:datatable>
<%@include file="../init.jsp"%>

<%
	Map<String, String> userCategoryMap = ConfUtil.getInstance().getConfiguration("admin","", "UserCategory");
%>

<alepo-datatable:datatable tableIdentifier="oTableValidityAdjustmentHistoryDetails"
    datatableColumns="
    	[d]table.UserAccumulateDaysHistory.HistoryDate,
    	table.UsersHistory.UserId,
    	[d]table.UserAccumulateDaysHistory.AdjustedOnDate,
    	table.UserAccumulateDaysHistory.TransactionType,
    	table.UserAccumulateDaysHistory.Days,
    	table.UserAccumulateDaysHistory.Months,
    	table.UserAccumulateDaysHistory.Minutes,
    	table.UserCategory.ConfigValue,
    	table.UsersHistory.UserIndex,
    	table.UserAccumulateDaysHistory.AdminUser"
    searchColumns="
    	table.UsersHistory.UserId,
    	table.UserAccumulateDaysHistory.TransactionType,
    	table.UserCategory.ConfigValue,
    	[d]table.UserAccumulateDaysHistory.HistoryDate"
    queryId="deletedhistory.timecdr"
    languageKeyPrefix="DELETEDUSERVALIDITYADJUSTMENT"
    entityClass="<%=SubscriberHistory.class.getName()%>"
    processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
    hidddenColumnsIndex="4,5,6,7,8,9"
    aaSorting="[[ 1, 'asc']]"
    sortedColumnIndex="0,1,2,3,4,5,6,7,8,9"
    addVisible="false"
    deleteVisible="false"
    showUpdateLink="false"
    addUpdateWithPopup="false"
    sPaginationType="full_numbers"
    bAutoWidth="false">
    
    <searchColumnCriterias columnName="table.UsersHistory.UserId">
    	eq=Is,sw=StartsWith,ew=EndsWith,like=Contains
    </searchColumnCriterias>
    <searchColumnCriterias columnName="table.UserAccumulateDaysHistory.TransactionType">
    </searchColumnCriterias>
	<searchColumnValues columnName="table.UserAccumulateDaysHistory.TransactionType">
		=All,1=Credit,2=Debit
    </searchColumnValues>
    <searchColumnCriterias columnName="table.UserCategory.ConfigValue">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.UserCategory.ConfigValue">
    	<%=SearchCriteriasHelper.getCriteriaByMap(userCategoryMap, true)%>
    </searchColumnValues>
    
    <fnrender columnIndex="0">
    	return removeLastZeroOfDate(row['HistoryDate']);
    </fnrender>
    <fnrender columnIndex="2">
    	return removeLastZeroOfDate(row['AdjustedOnDate']);
    </fnrender>
    <fnrender columnIndex="3">
    	return parseInt(row['TransactionType'])==1 ? "Credit" : "Debit";
    </fnrender>  
</alepo-datatable:datatable>
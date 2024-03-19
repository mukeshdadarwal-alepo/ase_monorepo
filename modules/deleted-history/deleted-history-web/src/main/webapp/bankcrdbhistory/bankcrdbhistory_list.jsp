<%@include file="../init.jsp"%>
<%@include file="banktypes.js.jsp"%>

<%
	List<BankTypes> banktypesList = BankTypesLocalServiceUtil.getBankTypeses(0, BankTypesLocalServiceUtil.getBankTypesesCount());
	Map<String, String> bankNamesMap = banktypesList.stream().collect(Collectors.toMap(BankTypes::getBankName, BankTypes::getBankName));
	
	Map<String, String> bankCategoryKeyValues = ConfUtil.getInstance().getKeyValues("[BANKCATEGORY]","admin.conf");
	Map<String, String> bankCategoriesMap = bankCategoryKeyValues.entrySet().stream().collect(Collectors.toMap(Map.Entry::getValue, Map.Entry::getValue));
%>

<alepo-datatable:datatable tableIdentifier="oTableBankCrDbHistoryDetails"
    datatableColumns="
    	[d]table.UserBankLogHistory.HistoryDate,
    	table.UsersHistory.UserId,
    	table.BankTypes.BankName,
    	table.BankCategory.ConfigValue,
    	[d]table.UserBankLogHistory.CreateDate,
    	table.UserBankLogHistory.TransactionValue,
    	Transaction_Type,
    	table.User_.ScreenName,
    	table.UserBankLogHistory.Remark"
    searchColumns="
    	table.UsersHistory.UserId,
    	table.BankTypes.BankName,
    	table.BankCategory.ConfigValue,
    	[d]table.UserBankLogHistory.CreateDate"
    queryId="deletedhistory_bankcrdb_user"
    deleteVisible="false"
    languageKeyPrefix="BankCrDbHistory"
    entityClass="<%=SubscriberHistory.class.getName()%>"
    processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
    hidddenColumnsIndex="6,7,8"
    addVisible="false">	
	
	<searchColumnCriterias columnName="table.BankTypes.BankName">      
	</searchColumnCriterias>
	<searchColumnValues columnName="table.BankTypes.BankName">
		<%=SearchCriteriasHelper.getCriteriaByMap(bankNamesMap, true)%>
	</searchColumnValues>
	<searchColumnCriterias columnName="table.BankCategory.ConfigValue">         
	</searchColumnCriterias>
	<searchColumnValues columnName="table.BankCategory.ConfigValue">
		<%=SearchCriteriasHelper.getCriteriaByMap(bankCategoriesMap, true)%>
	</searchColumnValues>
	
	<searchColumnCriterias columnName="table.UserBankLogHistory.TransactionValue">
		eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.User_.ScreenName">
		eq=Is
	</searchColumnCriterias>
	
	<fnrender columnIndex="0">
		return toDateTimeFormat(row['HistoryDate']);
	</fnrender>	
	<fnrender columnIndex="5"> 
	if((row['TransactionValue'] != null) || (row['TransactionValue'] != ""))
	{
		var transactionValue = Math.abs(parseFloat(row['TransactionValue']));
		var convertedValue = convertSmallUnitToBigUnit(row['ConfigValue'], transactionValue);
		var unitValue = getBankTypeUnitAndValue(row['ConfigValue'])[0];
		return convertedValue + " " + unitValue;
	}
	else
	{
		return "0";
	}
	</fnrender>
	<fnrender columnIndex="6">
		return parseFloat(row['TransactionValue']) >= 0 ? "Debit" : "Credit";
	</fnrender>
</alepo-datatable:datatable>
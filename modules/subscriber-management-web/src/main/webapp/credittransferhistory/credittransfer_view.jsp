


<%@ include file="../init.jsp"%>
<%@include file="banktypes.js.jsp" %>
<%String pcrfDataBank = ConfUtil.getInstance().getKeyValue("Misc", "PCRFDataBank", "Message.properties");%>
     <alepo-datatable:datatable tableIdentifier="oTableCreditTransferHistory"	
	datatableColumns="
		table.CreditTransferHistory.historyIndex,
		table.CreditTransferHistory.gifterSubscriptionIdentifier,
		table.CreditTransferHistory.gifteeSubscriptionIdentifier,
		table.CreditTransferHistory.balanceTransferred,
		table.creditTransferHistory.bankTypeIndex,
		table.CreditTransferHistory.dataAllowance,
		[cf]table.CreditTransferHistory.transferFee,
		[d]table.CreditTransferHistory.transactionDate,
		table.CreditTransferHistory.remark"
	searchColumns="
		[d]table.CreditTransferHistory.transactionDate,
		table.CreditTransferHistory.gifterSubscriptionIdentifier,
		table.CreditTransferHistory.gifteeSubscriptionIdentifier"
	queryId="giftinghistory.list" 	
	languageKeyPrefix="CREDITTRANSFERHISTORY"
	entityClass="<%=CreditTransferHistory.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hidddenColumnsIndex="0" 
	addVisible="false" 
	sortedColumnIndex="7"
	aaSorting="[[ 7, 'desc' ]]"
	defaultDate="1"
	dataColumnToAddDefaultDateSearch="table.CreditTransferHistory.transactionDate"
	deleteVisible="false" showUpdateLink="false">
    
    <fnrender columnIndex="4">
	   if(row['bankTypeIndex'] == '') {
			return 'User Payment Balance';
		}
		var bankname=getBankTypeName(row['bankTypeIndex']);
		if(bankname == null) {
			return '<%=pcrfDataBank%>';
		}
		return bankname;
	</fnrender>
	<fnrender columnIndex="5">
		var transactionValue = 0;
			var getCategory = "3";
			if(parseFloat(row['dataAllowance']) < 0) 
			{
				transactionValue = parseFloat(row['dataAllowance']) * (-1);
			} else 
			{				
				transactionValue = parseFloat(row['dataAllowance']);
			}
			var convertedValue = convertSmallUnitToBigUnit(getCategoryValue(getCategory), transactionValue);
			var unitValue = getBankTypeUnitAndValue(getCategoryValue(getCategory))[0];

			return convertedValue + " " +unitValue;
		
	</fnrender>
	<fnrender columnIndex="3"> 
	if((row['balanceTransferred'] != null) || (row['balanceTransferred'] != "")) 
		{
			var transactionValue = 0;
			var getCategory = getCategoryKey(row['bankTypeIndex'])!= null ?getCategoryKey(row['bankTypeIndex']):"3";
			if(parseFloat(row['transferFee']) < 0) 
			{
				transactionValue = parseFloat(row['balanceTransferred']) * (-1);
			} else 
			{				
				transactionValue = parseFloat(row['balanceTransferred']);
			}
			var convertedValue = convertSmallUnitToBigUnit(getCategoryValue(getCategory), transactionValue);
			var unitValue = getBankTypeUnitAndValue(getCategoryValue(getCategory))[0];

			return convertedValue + " " +unitValue;
		} else 
		{
			return "0";
		}
		
  </fnrender>   
</alepo-datatable:datatable>
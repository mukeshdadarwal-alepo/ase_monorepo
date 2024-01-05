


<jsp:directive.include file="../init.jsp" />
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
	addMvcPath=""
	updateMvcPath=""
	hidddenColumnsIndex="0" 
	addVisible="false" 
	aaSorting="[[ 7, \"desc\" ]]"
	defaultDate="1"
	dataColumnToAddDefaultDateSerach="table.CreditTransferHistory.transactionDate"
	deleteVisible="false" showUpdateLink="false">
    
    <fnrender columnIndex="4">
	   if(row[4] == '') {
			return 'User Payment Balance';
		}
		var bankname=getBankTypeName(row[4]);
		if(bankname == null) {
			return '<%=pcrfDataBank%>';
		}
		return bankname;
	</fnrender>
	   <fnrender columnIndex="5">
		var transactionValue = 0;
			var getCategory = "3";
			if(parseFloat(row[5]) < 0) 
			{
				transactionValue = parseFloat(row[5]) * (-1);
			} else 
			{				
				transactionValue = parseFloat(row[5]);
			}
			var convertedValue = convertSmallUnitToBigUnit(getCategoryValue(getCategory), transactionValue);
			var unitValue = getBankTypeUnitAndValue(getCategoryValue(getCategory))[0];

			return convertedValue + " " +unitValue;
		
	</fnrender>
	<fnrender columnIndex="3"> 
	if((row[3] != null) || (row[3] != "")) 
		{
			var transactionValue = 0;
			var getCategory = getCategoryKey(row[4])!= null ?getCategoryKey(row[4]):"3";
			if(parseFloat(row[6]) < 0) 
			{
				transactionValue = parseFloat(row[3]) * (-1);
			} else 
			{				
				transactionValue = parseFloat(row[3]);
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
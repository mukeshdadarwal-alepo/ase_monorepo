



<%@ include file="../init.jsp"%>
<%@include file="banktypes.js.jsp" %>


<%
	String pcrfDataBank = ConfUtil.getInstance().getKeyValue("Misc", "PCRFDataBank", "Message.properties");
%>
<alepo-datatable:datatable tableIdentifier="oTableCreditTransferHistory"	
	datatableColumns="
		table.CreditTransferHistory.historyIndex,
		table.Gifter.userId@Gifter,
		table.Giftee.userId@Giftee,
		table.CreditTransferHistory.banktypeindex@BankName,
		table.CreditTransferHistory.balanceTransferred,
		[d]table.CreditTransferHistory.transactionDate,
		table.CreditTransferHistory.comments
		"
	searchColumns="
		table.Gifter.userId@Gifter,
		table.Giftee.userId@Giftee,
		[d]table.CreditTransferHistory.transactionDate"
	queryId="pcrfgiftinghistory.list" 	
	languageKeyPrefix="CREDITTRANSFERHISTORY"
	entityClass="<%=CreditTransferHistory.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
	hidddenColumnsIndex="0" 
	addVisible="false" 
	aaSorting="[[ 6, \"desc\" ]]"
	defaultDate="1"
	dataColumnToAddDefaultDateSearch="table.CreditTransferHistory.transactionDate"
	deleteVisible="false" showUpdateLink="false">

    <fnrender columnIndex="3">	   
			return '<%=pcrfDataBank %>';		
	</fnrender>
	<fnrender columnIndex="4"> 
	if((row['CreditTransferHistory.balanceTransferred'] != null) || (row['CreditTransferHistory.balanceTransferred'] != "")) 
		{
			var transactionValue = 0;
			if(parseFloat(row['CreditTransferHistory.balanceTransferred']) < 0) 
			{
				transactionValue = parseFloat(row['CreditTransferHistory.balanceTransferred']) * (-1);
			} else 
			{				
				transactionValue = parseFloat(row['CreditTransferHistory.balanceTransferred']);
			}
			var convertedValue = convertSmallUnitToBigUnit('DataVolume', transactionValue);
			var unitValue = getBankTypeUnitAndValue('DataVolume')[0];

			return convertedValue + " " +unitValue;
		} else 
		{
			return "0";
		}
									
  </fnrender>   
</alepo-datatable:datatable>
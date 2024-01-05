<jsp:directive.page import="com.alepo.ase.util.datatable.SearchCriteriasHelper"/>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil" />
<jsp:directive.page import="com.alepo.product.ase.model.CreditTransferHistory"/>
<jsp:directive.include file="../init.jsp" />
<%@include file="banktypes.js.jsp" %>
<alepo-core:help name="giftCreditHistory-guide"/>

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
	hidddenColumnsIndex="0" 
	addVisible="false" 
	aaSorting="[[ 6, \"desc\" ]]"
	defaultDate="1"
	dataColumnToAddDefaultDateSerach="table.CreditTransferHistory.transactionDate"
	deleteVisible="false" showUpdateLink="false">
    
    <fnrender columnIndex="3">	   
			return '<%=pcrfDataBank %>';		
	</fnrender>
	<fnrender columnIndex="4"> 
	if((oObj.aData[4] != null) || (oObj.aData[4] != "")) 
		{
			var transactionValue = 0;
			if(parseFloat(oObj.aData[4]) < 0) 
			{
				transactionValue = parseFloat(oObj.aData[4]) * (-1);
			} else 
			{				
				transactionValue = parseFloat(oObj.aData[4]);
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
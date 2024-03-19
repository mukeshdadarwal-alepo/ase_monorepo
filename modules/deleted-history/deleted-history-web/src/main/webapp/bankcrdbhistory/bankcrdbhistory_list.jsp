
<%@ include file="../init.jsp" %>
<%@include file="banktypes.js.jsp" %>

<style>
select[name="table.BANKCATEGORY.CONFIGVALUE"]{
	max-width:245px;
	min-width:245px;
	width:245px;
}
</style>
<alepo-datatable:datatable tableIdentifier="oTableBankCrDbHistoryDetails"
    datatableColumns="
	    [d]table.ublh.historydate,
		table.b.userid,
		table.banktypes.bankName,
		table.BANKCATEGORY.CONFIGVALUE,
		[d]table.ublh.createdate,
		table.ublh.transactionValue,
		TRANSACTION_TYPE,
		table.USER_.SCREENNAME,
		table.ublh.remark"
     searchColumns="
		table.b.userid=userId,
		table.banktypes.bankName,
		table.BANKCATEGORY.CONFIGVALUE,
		[d]table.ublh.createdate"
    queryId="deletedhistory_bankcrdb_user"
	deleteVisible="false"
    languageKeyPrefix="BankCrDbHistory"
    entityClass="<%=Subscriber.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
    hidddenColumnsIndex="6,7,8"
	addVisible="false">
		
	<searchColumnCriterias columnName="table.BANKCATEGORY.CONFIGVALUE">
           
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.BANKCATEGORY.CONFIGVALUE">
          =All,
	<%	Map<String,String> bankCategoryValues = ConfUtil.getInstance().getKeyValues("[BANKCATEGORY]","admin.conf");
		Set<String> keySet = bankCategoryValues.keySet();
		int count=0;
		for(Iterator<String> iterator=keySet.iterator();iterator.hasNext();)
		{
			String key = iterator.next();
			String value = bankCategoryValues.get(key);
		 	count++;
	%>
			<%=value%>=<%=value%>
	<%		if(count!=keySet.size()) {%>,<%}%>
	<%	} %> 
	</searchColumnValues>
	
	<searchColumnCriterias columnName="table.banktypes.bankName">
          
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.banktypes.bankName">
	=All,
	<%	List<BankTypes> banktypeList = BankTypesLocalServiceUtil.getBankTypeses(0, BankTypesLocalServiceUtil.getBankTypesesCount());
		int count2=0;
		for (Object obj : banktypeList) 
		{
			BankTypes banktypeObj = (BankTypes) obj;
			String key = banktypeObj.getBankTypeIndex().toString();
			String value = banktypeObj.getBankName();
		 	count2++;
	%>
			<%=value%>=<%=value%>
	<%		if(count2!=banktypeList.size()) {%>,<%}%>
	<%	}	%> 
	</searchColumnValues>
	
	<searchColumnCriterias columnName="table.USER_.SCREENNAME">
            eq=Is
	</searchColumnCriterias>
	
	<searchColumnCriterias columnName="table.ublh.transactionValue">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	
	<fnrender columnIndex="0"> 
        return toDateTimeFormat(row['historydate']);
    </fnrender>	

	<fnrender columnIndex="5"> 
        if((row['transactionValue'] != null) || (row['transactionValue'] != "")) 
		{
			var transactionValue = 0;
			if(parseFloat(row['transactionValue']) < 0) 
			{
				transactionValue = parseFloat(row['transactionValue']) * (-1);
			} 
			else 
			{				
				transactionValue = parseFloat(row['transactionValue']);
			}
			
			var convertedValue = convertSmallUnitToBigUnit(row['CONFIGVALUE'], transactionValue);
			var unitValue = getBankTypeUnitAndValue(row['CONFIGVALUE'])[0];

			return convertedValue + " " +unitValue;
		} 
		else 
		{
			return "0";
		}
									
    </fnrender>	
	<fnrender columnIndex="6"> 
        if(parseFloat(row['transactionValue'])>= 0) 
	    {
			return "Debit";
		}
		else 
	    {
    		return "Credit";
		}
    </fnrender>
</alepo-datatable:datatable>
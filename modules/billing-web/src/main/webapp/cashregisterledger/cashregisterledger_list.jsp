


<jsp:directive.include file="../init.jsp" />







 
<%
	Long cashRegisterIndex = ParamUtil.getLong(request, "cashRegisterIndex");
	RoleBasedAccessUtility rbaUtility=RoleBasedAccessUtility.getInstance();
	Map<String,String> adminRoleMap =SystemConfigurationsLocalServiceUtil.getConfiguration("admin","PartnerTypeRoleMap");
	String hidddenColumnsIndex="0";
	String pushVariables="appFilter=1:1,";
	String searchColumns="";
	boolean isAffiliateParentRole = false;
	boolean isAffiliateChildRole = false;
	
	for (Map.Entry<String, String> entry : adminRoleMap.entrySet())
        {
            if (rbaUtility.hasRole(entry.getValue(), user.getUserId()))
            {
				isAffiliateParentRole =true;
				break;
            }
        }
	
	if(LiferayExtensionHelper.getLoggedInAffiliateIndex()>0){
		pushVariables+="table.CD.AFFILIATEINDEX:" + LiferayExtensionHelper.getLoggedInAffiliateIndex()+",";
		isAffiliateChildRole = !isAffiliateParentRole?true:false;
	}
	
	if(cashRegisterIndex>0){
	   	    pushVariables+="table.CR.cashRegisterIndex:" + cashRegisterIndex+",";
	        pushVariables+="table.CR.paymentMethod:0" ;
	}else{
	    searchColumns+="table.CR.paymentMethod,";
	    if(!isAffiliateChildRole &&  !isAffiliateParentRole){
	    	searchColumns=searchColumns+"table.CD.AFFILIATEINDEX,";
	    }
	}
			
	if(isAffiliateParentRole){
	    searchColumns+="table.CD.CASHREGISTERID,";
		 hidddenColumnsIndex="0";
	}else if(isAffiliateChildRole){
	    hidddenColumnsIndex="0,1,4";
		pushVariables+=",table.CD.ASSIGNEDTO:"+user.getScreenName();
	}
	
	searchColumns+="table.CR.transactionType,[d]table.CR.transactionDate"; 
	Map<String, String> paymentMethodMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "paymentMethods");
	Map<String, String> transactionTypeMap = new HashMap<String,String>();
	transactionTypeMap.put("Credit","Credit");
	transactionTypeMap.put("Debit","Debit");
%>
<script type="text/javascript">
	var paymentMethodMap = new Map();
	function getPaymentMethod(paymentMethodKey) 
	{
	<%	Set<String> paymentMethodKeySet = paymentMethodMap.keySet();
		Iterator<String> setIterator = paymentMethodKeySet.iterator();
		while(setIterator.hasNext()) 
		{
			String key = setIterator.next();
			String value = paymentMethodMap.get(key);
	%>
			paymentMethodMap.set('<%=key%>','<%=value %>');
	<%	}	%>
		var paymentMethodValue = "";
		paymentMethodValue = paymentMethodMap.get(paymentMethodKey);
		return paymentMethodValue;
	}
	
	function getAffiliateIndex(formId, data){
		data['appFilter']="<%=pushVariables%>";
	}	
</script>	
<alepo-datatable:datatable tableIdentifier="oTableCashRegisterLedger"
	datatableColumns="
		table.CR.LEDGERINDEX,
		table.CD.CASHREGISTERID,
		table.CR.transactionValue,
		[cf]table.CR.BALANCE,
		[cf]table.CR.CHANGERETURNED,
		table.CR.SUBSCRIBERID,
		table.CR.transactionBy,
		table.CR.paymentMethod,
		[d]table.CR.transactionDate,
		table.CR.adjustmentType,
		table.CR.remarks"
	searchColumns="<%=searchColumns %>"		
	queryId="CASHREGISTERLEDGER.LIST"
	hidddenColumnsIndex="0,5,8" 
	sortedColumnIndex="0"
    aaSorting='[[ 8, "desc" ]]'
	languageKeyPrefix="CASHREGISTERLEDGER"
	entityClass="<%=CashRegisterLedger.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>" 
	addVisible="false"
	deleteVisible="false" 
	showUpdateLink="false" 
	addUpdateWithPopup="false"
	beforecallbackfunction="getAffiliateIndex"
	usePostMethod="true">
	
	<searchColumnValues columnName="table.CR.paymentMethod">
         <%= SearchCriteriasHelper.getCriteriaByMap(paymentMethodMap, true)%>
	</searchColumnValues>
	
	<searchColumnValues columnName="table.CR.transactionType">
         <%= SearchCriteriasHelper.getCriteriaByMap(transactionTypeMap, true)%>
	</searchColumnValues>
	
	<fnrender columnIndex="2"> 
		var transactionValue=row['transactionValue'];
		if(transactionValue>0){
			return '<span style="color:green">'+transactionValue+'<span>';
		}else{
			return '<span style="color:red">'+transactionValue+'<span>';
		}
	</fnrender>
	<fnrender columnIndex="7"> 
		   return getPaymentMethod(row['paymentMethod']);
	</fnrender>
</alepo-datatable:datatable>
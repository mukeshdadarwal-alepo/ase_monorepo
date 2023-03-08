<%@page import="com.liferay.portal.security.auth.CompanyThreadLocal"%>
<%@page import="com.alepo.se.workflow.helper.datatable.SearchCriteriasHelper"%>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import= "com.liferay.portlet.PortletURLImpl"/>
<jsp:directive.page import= "com.liferay.portal.kernel.service.LayoutLocalServiceUtil"/>
<jsp:directive.page import= "com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import= "com.liferay.portal.kernel.util.HttpUtil"/>
<jsp:directive.page import= "com.alepo.se.crm.billing.model.CashRegisterLedger"/>
<jsp:directive.page import= "com.alepo.se.taglib.util.LiferayExtensionHelper"/>
<jsp:directive.page import= "java.util.Map"/>
 <jsp:directive.page import= "java.util.Map.Entry"/>
<%
	Long cashRegisterIndex = ParamUtil.getLong(request, "cashRegisterIndex");
	RoleBasedAccessUtility rbaUtility=RoleBasedAccessUtility.getInstance();
	Map<String,String> adminRoleMap =SystemConfigurationsLocalServiceUtil.getConfiguration("admin","PartnerTypeRoleMap");
	String hidddenColumnsIndex="0";
	String pushVariables="appFilter=1:1,";
	String searchColumns="";
	boolean isAffiliateParentRole = false;
	boolean isAffiliateChildRole = false;
	
	for (Entry<String, String> entry : adminRoleMap.entrySet())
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
	pushVariables="<%=pushVariables%>"
	hidddenColumnsIndex="0,5,8" 
	sortedColumnIndex="0"
    aaSorting='[[ 8, "desc" ]]'
	languageKeyPrefix="CASHREGISTERLEDGER"
	entityClass="<%=CashRegisterLedger.class.getName()%>" 
	addVisible="false"
	deleteVisible="false" 
	showUpdateLink="false" 
	addUpdateWithPopup="false">
	
	<searchColumnValues columnName="table.CR.paymentMethod">
         <%= SearchCriteriasHelper.getCriteriaByMap(paymentMethodMap, true)%>
	</searchColumnValues>
	
	<searchColumnValues columnName="table.CR.transactionType">
         <%= SearchCriteriasHelper.getCriteriaByMap(transactionTypeMap, true)%>
	</searchColumnValues>
	
	<fnrender columnIndex="2"> 
		var transactionValue=oObj.aData[2];
		if(transactionValue>0){
			return '<span style="color:green">'+transactionValue+'<span>';
		}else{
			return '<span style="color:red">'+transactionValue+'<span>';
		}
	</fnrender>
	<fnrender columnIndex="7"> 
		   return getPaymentMethod(oObj.aData[7]);
	</fnrender>
</alepo-datatable:datatable>
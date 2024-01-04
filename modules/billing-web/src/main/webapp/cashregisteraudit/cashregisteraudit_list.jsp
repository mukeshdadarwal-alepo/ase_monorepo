


<jsp:directive.include file="../init.jsp" />






<%
	
	RoleBasedAccessUtility rbaUtility=RoleBasedAccessUtility.getInstance();
	String hidddenColumnsIndex="0";
	String pushVariables="appFilter=1:1";
	String searchColumns="";
	
	if(LiferayExtensionHelper.getLoggedInAffiliateIndex()>0){
		pushVariables+=",table.CR.AFFILIATEINDEX:" + LiferayExtensionHelper.getLoggedInAffiliateIndex();
	}	
	
	    if(!rbaUtility.hasRole("POS Agent", user.getUserId()) &&  !rbaUtility.hasRole("POS Admin", user.getUserId())){
	    	searchColumns=searchColumns+"table.CR.AFFILIATEINDEX,";
	    }
	
	if(rbaUtility.hasRole("POS Admin", user.getUserId())){
	    searchColumns+="table.CD.CASHREGISTERID,";
	}
%>
	
<alepo-datatable:datatable tableIdentifier="oTableCashRegisterVerification"
	datatableColumns="
		table.CD.AUDITINDEX,
		table.CD.CASHREGISTERID,
		[d]table.CD.STARTDATE,
		[d]table.CD.CLOSETIME,
		[cf]table.CD.OPENBALANCE,
		[cf]table.CD.CLOSEBALANCE,
		table.CD.ISVERIFIED,
		[cf]table.CD.BALANCEDIFFERENCE,
		table.CD.UPDATEDBY,
		table.CD.REMARKS"
	searchColumns="<%=searchColumns %>"		
	queryId="CASHREGISTERAUDIT.LIST" 
	pushVariables="<%=pushVariables%>"
	hidddenColumnsIndex="0,6,7,9" 
	sortedColumnIndex="1"
	languageKeyPrefix="CASHREGISTERVERIFICATION"
	entityClass="<%=CashRegisterLedger.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath="" 
	addVisible="false"
	deleteVisible="false" 
	showUpdateLink="false" 
	addUpdateWithPopup="false">
	<fnrender columnIndex="6"> 
		var isVerified=row[6];
		if(isVerified=='1')
		{
			return "Yes";
		}
		else{
			return "No";
		}
	</fnrender>
</alepo-datatable:datatable>
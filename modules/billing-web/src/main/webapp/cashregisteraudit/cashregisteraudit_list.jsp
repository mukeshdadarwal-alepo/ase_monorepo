


<jsp:directive.include file="../init.jsp" />






<%
	
	RoleBasedAccessUtility rbaUtility=RoleBasedAccessUtility.getInstance();
	String hidddenColumnsIndex="0";
	String searchColumns="";
	
	    if(!rbaUtility.hasRole("POS Agent", user.getUserId()) &&  !rbaUtility.hasRole("POS Admin", user.getUserId())){
	    	searchColumns=searchColumns+"table.CR.AFFILIATEINDEX,";
	    }
	
	if(rbaUtility.hasRole("POS Admin", user.getUserId())){
	    searchColumns+="table.CD.CASHREGISTERID,";
	}
%>
<script type="text/javascript">
function pushfunction(form, data){
	<%if(LiferayExtensionHelper.getLoggedInAffiliateIndex()>0){%>
       data['appFilter'] = "table.CR.AFFILIATEINDEX:"+ <%=LiferayExtensionHelper.getLoggedInAffiliateIndex()%>; 
    <%}%>
}
</script>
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
	beforecallbackfunction="pushfunction"
	hidddenColumnsIndex="0,6,7,9" 
	sortedColumnIndex="1"
	aaSorting="[[1,'asc']]"
	usePostMethod="true"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	languageKeyPrefix="CASHREGISTERVERIFICATION"
	entityClass="<%=CashRegisterLedger.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addVisible="false"
	deleteVisible="false" 
	showUpdateLink="false" 
	addUpdateWithPopup="false">
	<fnrender columnIndex="6"> 
		var isVerified=row['ISVERIFIED'];
		if(isVerified=='1')
		{
			return "Yes";
		}
		else{
			return "No";
		}
	</fnrender>
</alepo-datatable:datatable>


<jsp:directive.include file="../init.jsp" />


<%
    String struts_path = "/ase/giftingpolicy_action";
    actionURL.setParameter("mvcPath", struts_path);
    actionURL.setParameter("ENTITY", CreditTransferPolicy.class.getName());
    long policyRecordId = GetterUtil.getLong(request.getParameter("recId"));
	List<BankTypes>	walletBanksList = BankTypesLocalServiceUtil.getActiveBanks();
%>

<body> 	
<jsp:include page="giftingpolicy.jsp"></jsp:include>
<%if(policyRecordId != 0L){%> 
<% CreditTransferPolicy creditTransferPolicy = CreditTransferPolicyLocalServiceUtil.getCreditTransferPolicy(policyRecordId);
  boolean isLimitEligible=false;
	for(BankTypes bnkType:walletBanksList){
		if(creditTransferPolicy.getAllowedTransfer().contains(String.valueOf(bnkType.getBankTypeIndex()))){
			isLimitEligible=true;
			break;
		}
	}
 if(isLimitEligible){%>
<br>
<jsp:include page="giftingpolicylimits_list.jsp"></jsp:include>
<%}}%>
</body>
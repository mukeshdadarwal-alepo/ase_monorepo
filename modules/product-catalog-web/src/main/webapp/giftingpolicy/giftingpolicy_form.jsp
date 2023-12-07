<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil" />
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.alepo.utils.AjaxHelper"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil" />
<%
    String struts_path = "/ase/giftingpolicy_action";
    actionURL.setParameter("struts_action", struts_path);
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
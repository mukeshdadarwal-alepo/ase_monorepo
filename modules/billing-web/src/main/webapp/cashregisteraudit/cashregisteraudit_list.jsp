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
	addVisible="false"
	deleteVisible="false" 
	showUpdateLink="false" 
	addUpdateWithPopup="false">
	<fnrender columnIndex="6"> 
		var isVerified=oObj.aData[6];
		if(isVerified=='1')
		{
			return "Yes";
		}
		else{
			return "No";
		}
	</fnrender>
</alepo-datatable:datatable>
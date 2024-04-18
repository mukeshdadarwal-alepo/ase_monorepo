<%@ include file="../init.jsp" %>
<script type="text/javascript">
<%
	String pushVariables="";
	boolean enableParentQuery = GetterUtil.getBoolean(request.getParameter("ENABLE_MBQ_QUERY"), true);
	String affiliateName = "";
	Long affiliateIndex = 0L;
	int partnerType =1; // by deafult partnerType is
	String queryId="customerTroubleTicket.query";
	if(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null)
	{
		affiliateIndex = (Long)sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX);
		Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex);
		affiliateName = affiliate.getAffiliateName();
		partnerType = affiliate.getPartnerType();
	}
	if (enableParentQuery){
		queryId="customerMbr.query";					
	}							
	if(partnerType==3){
		pushVariables="appFilter=table.userDetails.affiliateindex:"+affiliateIndex;
	}
%>
	function returnJavascript( userIndex, userName)
	{
		jQuery("#index").val(userIndex);
		jQuery("#name").val(userName);
		setUser(userIndex , userName );
		$('.ui-dialog-titlebar-close').click();
	}
</script>
<alepo-datatable:datatable tableIdentifier="oTableCustomerDetails"
	datatableColumns="
	   table.users.userIndex,
	   table.users.userId,
	   table.userDetails.firstName,
	   table.userDetails.lastName,
	   table.userDetails.email,
	   completeName"
	searchColumns="
		table.users.userId,table.userDetails.firstName"
	queryId="<%=queryId%>"
	pushVariables="<%=pushVariables%>"
	languageKeyPrefix="USERS"
	entityClass="<%=Affiliates.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath="" 
	hidddenColumnsIndex="0,2,3,4" addVisible="false" >
	<fnrender columnIndex="1"> 
		return "<a href=\"javascript:;;\" onclick=\"returnJavascript(\'"+ row['userIndex'] + "\',\'" + row['userId'] +"\');\">" + row['userId'] + "</a>";
	</fnrender>
	<fnrender columnIndex="5">
	  return  row['firstName'] + " " + row['lastName'];
	</fnrender>
</alepo-datatable:datatable>
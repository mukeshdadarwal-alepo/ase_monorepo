<%@include file="../init.jsp" %>
<%@page import="com.alepo.se.extension.constants.RoleBasedAccessConstants"%>

<%
	Integer affIndex = (Integer) sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX);
	String pushVariables = affIndex != null && affIndex != 0 ? "appFilter=table.UserDetailsHistory.affiliateIndex:" + affIndex : "";
	
	String pName = "customerviewhistory_WAR_deletedhistory";
	long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, pName);
	PortletURL pURL = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.RENDER_PHASE);
	pURL.setParameter("mvcPath",  "/360customerviewhistory/viewHistory.jsp"); 
	pURL.setParameter("CMD", "view"); 
	pURL.setWindowState(LiferayWindowState.NORMAL);
	String currentTime = String.valueOf(System.currentTimeMillis());
%>

<script type="text/javascript">
function createRenderURL(userId, userIndex) 
{
	var url = '<%=pURL%>'+'&userIndex='+userIndex+'&_'+'<%=pName%>'+'_recId='+userIndex+'&userId='+userId+'&refreshTime=<%=currentTime%>';
	return '<a href="' + url + '"><i class="fa-solid fa-pen pr-1"></i>' + userId + '</a>'
}
</script>

<alepo-datatable:datatable tableIdentifier="oTableCustomerDetails"	
	datatableColumns="
		table.UsersHistory.UserId,
		[d]table.UsersHistory.HistoryDate,
		Customer_Name,
		table.UserDetailsHistory.FirstName,
		table.UserDetailsHistory.MiddleName,
		table.UserDetailsHistory.LastName,
		table.BillingPolicies.BillingPolicyName,
		table.UsersHistory.UserIndex,
		table.Plans.PlanName,
		table.OperationsHistory.Comments,
		table.UserCategory.ConfigValue,
		table.OperationsHistory.Source,
		table.OperationsHistory.OperatorId"
	queryId="deletedhistory.usershistory" 	
	languageKeyPrefix="DELETEDUSERHISTORY"
	entityClass=""
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hidddenColumnsIndex="3,4,5,7,11"
	aaSorting="[[ 7, 'asc']]"
	sortedColumnIndex="0,1,3,4,5,6,10"
	pushVariables="<%=pushVariables%>"
	addVisible="false"
	deleteVisible="false"
	showUpdateLink="false"
	addUpdateWithPopup="false"
	sPaginationType="full_numbers"
	usePostMethod="true"
	bAutoWidth="false">
	    
    <fnrender columnIndex="0">
        return createRenderURL(row['UserId'], row['UserIndex']);
    </fnrender>
    <fnrender columnIndex="1">
        return toDateTimeFormat(row['HistoryDate']);
    </fnrender>
    <fnrender columnIndex="2">
        return row['FirstName'] + " " + row['LastName'];
    </fnrender>  
</alepo-datatable:datatable>
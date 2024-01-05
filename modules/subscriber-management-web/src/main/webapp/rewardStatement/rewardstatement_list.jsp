<%@ include file="../init.jsp" %>

<% 
String userId="";
if(request.getParameter("userId")!=null)
{
	userId = request.getParameter("userId");
}
%>

<script>
	function pushfunction(searchFormId,aoData)
	{
		var userId="<%=userId%>";
	     if(userId != '')
		{
			aoData.push({ 'name':'appFilter','value':'table.USERS.USERID:'+userId});
		}
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableRwardStatement"	
	datatableColumns="
	table.USERS.userId, 
	table.REWARDPOINTSSTATEMENT.TRANSACTIONVALUE,
	[d]table.REWARDPOINTSSTATEMENT.TRANSACTIONDATE,
	table.REWARDPOINTSSTATEMENT.TRANSACTIONTYPE,
	table.OPERATIONSEVENT.DISPLAYEVENTNAME,
	table.REWARDPOINTSSTATEMENT.OFFERNAME,
	table.REWARDPOINTSSTATEMENT.PERFORMEDBY,
	table.REWARDPOINTSSTATEMENT.COMMENTS"
	queryId="REWARDSTATEMENT"	
	languageKeyPrefix="<%=RewardPointsStatement.class.getCanonicalName()%>"
    addVisible="false"
	entityClass="<%=RewardPointsStatement.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""	
    hidddenColumnsIndex=""
    beforecallbackfunction="pushfunction"
	defaultDate="1" 
	dataColumnToAddDefaultDateSerach="table.REWARDPOINTSSTATEMENT.TRANSACTIONDATE"
	aaSorting="[[ 2, 'desc' ]]">
	
 </alepo-datatable:datatable>
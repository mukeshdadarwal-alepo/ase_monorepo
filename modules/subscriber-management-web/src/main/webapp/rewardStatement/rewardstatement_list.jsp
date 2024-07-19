<%@ include file="../init.jsp" %>

<% 
String userId="";
if(request.getParameter("userId")!=null)
{
	userId = request.getParameter("userId");
}
%>

<script>
	function pushfunction(searchFormId,data)
	{
		var userId="<%=userId%>";
	     if(userId != '')
		{
			data['appFilter']= "table.USERS.USERID:<%=userId%>";
		}
	}
</script>

<div class="container-fluid">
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
    sortedColumnIndex="2"
	entityClass="<%=RewardPointsStatement.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
    beforecallbackfunction="pushfunction"
	aaSorting="[[ 2, 'desc' ]]">
 </alepo-datatable:datatable>
 </div>
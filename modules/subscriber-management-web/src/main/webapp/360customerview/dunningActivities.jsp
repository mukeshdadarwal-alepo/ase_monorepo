<%@ include file="../init.jsp"%>



<%
	String recId1 = (String) request.getParameter("recId");
	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId1));
%>
<script>
	function getAppFilter(formId, data)
	{	data['appFilter']="table.activities.subscriberId:"+ "<%=subscriber.getSubscriberId()%>";
		
	}
</script>
<alepo-datatable:datatable tableIdentifier="oTableActivities"
	datatableColumns="
		table.activities.activityName,
		table.activities.policyName,
		table.activities.createdAt,
		table.activities.comments,
		table.activities.performedBY"
		languageKeyPrefix="ACTIVITIES"
		aaSorting="[[ 2, 'desc' ]]"
	queryId="DUNNINGUSER.ACTIVITIES" 
	entityClass="<%=Subscriber.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	 addVisible="false"
	 beforecallbackfunction="getAppFilter" >
</alepo-datatable:datatable>





<%@ include file="../init.jsp"%>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.liferay.portal.service.LayoutLocalServiceUtil"/>

<%
	String recId1 = (String) request.getParameter("recId");
	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId1));
	String pushVariables = "appFilter=table.activities.subscriberId:"+subscriber.getSubscriberId();
%>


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
	pushVariables="<%=pushVariables%>"
	entityClass="" 
	 addVisible="false" >
</alepo-datatable:datatable>






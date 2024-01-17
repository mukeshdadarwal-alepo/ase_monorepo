<jsp:directive.page
	import="com.alepo.se.taglib.datatable.SearchCriteriasHelper" />


<%@ include file="../init.jsp"%>

<%
    PortletURL cancelFreezeRequest = actionURL;
			cancelFreezeRequest.setParameter("mvcPath", "/360customerview/view.jsp");
			cancelFreezeRequest.setParameter("CMD", "cancelFreezeRequest");
			cancelFreezeRequest.setParameter("ENTITY", FreezeRequests.class.getName());
%>
<!-- Url for cancel freeze request -->
<liferay-portlet:renderURL windowState="exclusive" varImpl="cancelFreezeURL">
	<portlet:param name="mvcPath" value="/ase/openPageOn360Action" />
	<portlet:param name="userIndex" value="${param.recId}" />
	<portlet:param name="recId" value="${cusPojo.subscriber.subscriberId}" />
	<portlet:param name="subscriberId" value="${cusPojo.subscriber.subscriberId}" />
	<portlet:param name="CMD" value="freezeUnFreezeURLForm" />
	<portlet:param name="mode" value="Unfreeze" />
	<portlet:param name="freezeRequestIndex" value="replace" />
</liferay-portlet:renderURL>
<script>
	jQuery(document).ready(function(){
		jQuery("[name='table.USERS.USERID']").prop("readonly","readonly");
	});
	
	function cancelFreezePopUp(freezeRequestIndex)
	{
		var cancelFreezeRequestURL = "${cancelFreezeURL}";
		cancelFreezeRequestURL = cancelFreezeRequestURL.replace('replace',freezeRequestIndex);
		modalPopup('<liferay-ui:message key="CANCEL_REQUEST" />', cancelFreezeRequestURL);
	}

</script>
         <alepo-datatable:datatable tableIdentifier="oTableFreezeRequests"
	datatableColumns="
		table.FREEZEREQUESTS.FREEZEREQUESTINDEX,
		FREEZEREQUEST_OPERATIONNAME,
		[d]table.FREEZEREQUESTS.FREEZEREQUESTDATE,
		[d]table.FREEZEREQUESTS.STARTFREEZEDATE,
		[d]table.FREEZEREQUESTS.ENDFREEZEDATE,
		table.USERS.USERINDEX,
		ACTION"
	searchColumns="
		table.USERS.USERID=userId"
	queryId="FREEZEREQUESTS.LIST" languageKeyPrefix="FREEZEREQUESTS"
	entityClass="<%=FreezeRequests.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
	hidddenColumnsIndex="0,5" addVisible="false" deleteVisible="false"
	showUpdateLink="false" addUpdateWithPopup="false">
	<fnrender columnIndex="1"> 
		return 'FreezeSubscriber'; 
	</fnrender>
	<fnrender columnIndex="6"> 
	var freezeRequestIndex = row['FREEZEREQUESTINDEX']; 
	var subscriberIndex = row['USERINDEX']; 
	return '<a href="javascript: void(0);" onClick="javascript:cancelFreezePopUp('+freezeRequestIndex+');"><liferay-ui:message key='CANCEL_REQUEST' /></a>'; </fnrender>
</alepo-datatable:datatable>
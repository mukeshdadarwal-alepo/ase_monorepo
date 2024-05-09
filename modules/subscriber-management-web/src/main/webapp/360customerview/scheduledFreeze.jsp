<%@ include file="../init.jsp"%>

<%
    PortletURL cancelFreezeRequest = actionURL;
			cancelFreezeRequest.setParameter("mvcPath", "/360customerview/view.jsp");
			cancelFreezeRequest.setParameter("CMD", "cancelFreezeRequest");
			cancelFreezeRequest.setParameter("ENTITY", FreezeRequests.class.getName());

	boolean isFromCust360 = GetterUtil.getBoolean(GetterUtil.getString(request.getParameter("isFromCust360")),false);
	String userId="";
	if( request.getParameter("userId")!=null &&  !request.getParameter("userId").equals("")){
		userId = request.getParameter("userId");		
	}
	PortletURL cancelFreezeURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	cancelFreezeURL.setWindowState(LiferayWindowState.POP_UP);
	cancelFreezeURL.setParameter("mvcPath", "/360customerview/accountsummary/freezeUnFreezeUser.jsp");
	cancelFreezeURL.setParameter("CMD", "freezeUnFreezeURLForm");
	cancelFreezeURL.setParameter("userIndex", (String) request.getParameter("recId"));
	cancelFreezeURL.setParameter("recId", (String) request.getParameter("recId"));
	cancelFreezeURL.setParameter("subscriberId", (String) request.getParameter("userId"));
	cancelFreezeURL.setParameter("mode", "Unfreeze");
	cancelFreezeURL.setParameter("freezeRequestIndex", "replace");
%>
<!-- Url for cancel freeze request -->
<script>
	jQuery(document).ready(function(){
		jQuery("[name='table.USERS.USERID']").prop("readonly","readonly");
	});
	
	function cancelFreezePopUp(freezeRequestIndex)
	{
		var cancelFreezeRequestURL = "<%=cancelFreezeURL.toString()%>";
		cancelFreezeRequestURL = cancelFreezeRequestURL.replace('replace',freezeRequestIndex);
		modalPopup('<liferay-ui:message key="CANCEL_REQUEST" />', cancelFreezeRequestURL,400,300);
	}

	function userFilter(formId, data)
	{
		<%if(isFromCust360) { %>
			data['appFilter']= "table.USERS.USERID:<%=userId%>";
		<% } %>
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
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	addMvcPath=""
	updateMvcPath=""
	hidddenColumnsIndex="0,5" addVisible="false" deleteVisible="false"
	showUpdateLink="false" addUpdateWithPopup="false"
	beforecallbackfunction="userFilter">
	<fnrender columnIndex="1"> 
		return 'FreezeSubscriber'; 
	</fnrender>
	<fnrender columnIndex="6"> 
	var freezeRequestIndex = row['FREEZEREQUESTINDEX']; 
	var subscriberIndex = row['USERINDEX']; 
	return '<a href="javascript: void(0);" onClick="javascript:cancelFreezePopUp('+freezeRequestIndex+');"><liferay-ui:message key='CANCEL_REQUEST' /></a>'; </fnrender>
</alepo-datatable:datatable>
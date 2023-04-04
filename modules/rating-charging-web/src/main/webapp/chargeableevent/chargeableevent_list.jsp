<%@ include file="../init.jsp"%>
<%@ include file="chargeableevent.js.jsp"%>

<%
    PortletURL changePriorityURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    changePriorityURL.setParameter("mvcPath", "/chargeableevent/changepriority_form.jsp");
    changePriorityURL.setParameter("CMD", "changepriority");
    changePriorityURL.setParameter("ENTITY", ChargeableEvent.class.getName());
    changePriorityURL.setWindowState(LiferayWindowState.EXCLUSIVE);
    
    PortletURL viewURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	viewURL.setParameter("mvcPath", "/chargeableevent/chargeableevent_popup.jsp");
	viewURL.setParameter("CMD", "popup");
	viewURL.setWindowState(LiferayWindowState.POP_UP);
%>

<alepo-datatable:datatable tableIdentifier="oTableChargeableEvent"	
	datatableColumns="
		table.chargeableEvent.chargeableEventIndex,
		table.chargeableEvent.EventName,
		table.chargeableEvent.ApplicationInterface@i1,
		table.chargeableEvent.ApplicationInterface@i2,
		table.chargeableEvent.EventDescription,
		table.chargeableEvent.isActive,
		table.chargeableEvent.Command,
		table.chargeableEvent.Priority,
		table.chargeableEvent.Service@s1,
		table.chargeableEvent.Direction,
		table.chargeableEvent.MessageType,
		table.chargeableEvent.MessageClass,
		table.chargeableEvent.DestCategory,
		table.chargeableEvent.SubscriberLocation,
		table.chargeableEvent.ChargingEventLabel,
		table.chargeableEvent.Service,
		checkbox"
	searchColumns="table.chargeableEvent.EventName"	
	queryId="chargeableevent.list" 	
	languageKeyPrefix="CHARGEABLEEVENT"
	entityClass="<%=ChargeableEvent.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hidddenColumnsIndex="0,2,5,6,9,10,11,15"
	sortedColumnIndex="1,5,7"
	aaSorting="[[ 0, 'asc' ]]"
	addVisible="true"
	addMvcPath="/chargeableevent/chargeableevent_form.jsp"
	updateMvcPath="/chargeableevent/chargeableevent_edit.jsp" 
	deleteVisible="true"
	deleteCMD="deleteEvent" 
	showUpdateLink="true" 
	addUpdateWithPopup="false"
	usePostMethod="true">
	
	<fnrender columnIndex="3">
 		return applicationInterface.get(row['ApplicationInterface@i2']);
 	</fnrender>
 	<fnrender columnIndex="4">
 		return '<div style="word-wrap: break-word; width: 200px" >'+row['EventDescription']+'</div>';
 	</fnrender>
 	<fnrender columnIndex="5">
 		return (row['isActive']=='0' ? "No":"Yes");
 	</fnrender>
 	<fnrender columnIndex="8">
 		if(row['ApplicationInterface@i1']==4)
			return gppService.get(row['Service@s1']);
		else if(row['ApplicationInterface@i1']==5)
			return textService.get(row['Service@s1']);
 	</fnrender>
 	<fnrender columnIndex="9">
 		return directionValue.get(row['Direction']);
 	</fnrender>
 	<fnrender columnIndex="10">
 		if(row['Service']==3)
			return mmsMessageTypeValue.get(row['MessageType']);
		else if(row['Service']==4)
			return smsMessageTypeValue.get(row['MessageType']);
		else return "";
 	</fnrender>
 	<fnrender columnIndex="11">
 		return messageClassValue.get(row['MessageClass']);
 	</fnrender>
 	<fnrender columnIndex="12">
 		return destCategory.get(row['DestCategory']);
 	</fnrender>
 	<fnrender columnIndex="13">
 		return subscriberLocation.get(row['SubscriberLocation']);
 	</fnrender>
 	
 	<actionHTML>
    	<input id="changepriority-button" class="update-button" type="Button" value="<liferay-ui:message key="CHARGEABLEEVENT_CHANGE_PRIORITY"/>" onClick="javascript:popup('Change Priority','<%=changePriorityURL %>',800,800);" />
	    <input class="view-button"  type="Button" value="<liferay-ui:message key="VIEW_LUA_FILE"/>"  onClick="javascript:modalPopup('View LUA','<%=viewURL.toString()%>');"  />
    </actionHTML>
		
</alepo-datatable:datatable>
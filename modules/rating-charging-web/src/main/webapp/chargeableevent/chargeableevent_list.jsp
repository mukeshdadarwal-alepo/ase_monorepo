<%@ include file="../init.jsp"%>
<%@ include file="chargeableevent.js.jsp"%>

<%
	PortletURL editURL = PortletURLFactoryUtil.create(request,
			themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	editURL.setParameter("mvcPath", "/chargeableevent/chargeableevent_edit.jsp");
	editURL.setParameter("CMD", "edit");
	editURL.setParameter("recId", "recIdValue");
	editURL.setParameter("formName", "chargeableEventForm");
	editURL.setParameter("ENTITY", ChargeableEvent.class.getName());
	editURL.setWindowState(LiferayWindowState.NORMAL);

	PortletURL addURL = PortletURLFactoryUtil.create(request,
			themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	addURL.setParameter("mvcPath", "/chargeableevent/chargeableevent_form.jsp");
	addURL.setParameter("CMD", "form");
	addURL.setParameter("formName", "chargeableEventForm");
	addURL.setParameter("ENTITY", ChargeableEvent.class.getName());
	addURL.setWindowState(LiferayWindowState.NORMAL);
	
	PortletURL changePriorityURL = PortletURLFactoryUtil.create(request,
			themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	changePriorityURL.setParameter("mvcPath", "/chargeableevent/changepriority_form.jsp");
	changePriorityURL.setParameter("CMD", "changepriority");
	changePriorityURL.setParameter("ENTITY", ChargeableEvent.class.getName());
	changePriorityURL.setWindowState(LiferayWindowState.POP_UP);

	PortletURL viewURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(),
			themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	viewURL.setParameter("mvcPath", "/chargeableevent/chargeableevent_popup.jsp");
	viewURL.setParameter("CMD", "popup");
	viewURL.setWindowState(LiferayWindowState.POP_UP);
%>

<script type="text/javascript">
	
    function createURL(eventName)
	{
		var url='<%=editURL%>';
		url = url.replace("recIdValue",eventName);
		window.location=url;
		return url;
	}
    
    function getDefaultValue(val)
    {
    	if(val == null)
    		return "";
    	else
    		return val;
    }
</script>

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
	addVisible="false"
	deleteVisible="true"
	deleteCMD="deleteEvent" 
	showUpdateLink="false" 
	usePostMethod="true">
	
	<fnrender columnIndex="1">
 		return '<a href="javascript: ;;" onclick="createURL(' + row['chargeableEventIndex'] + ');">' + row['EventName'] + '</a>';
 	</fnrender>
	<fnrender columnIndex="3">
 		return getDefaultValue(applicationInterface.get(row['ApplicationInterface@i2']));
 	</fnrender>
 	<fnrender columnIndex="4">
 		return '<div style="word-wrap: break-word; width: 200px" >'+row['EventDescription']+'</div>';
 	</fnrender>
 	<fnrender columnIndex="5">
 		return (row['isActive']=='0' ? "No":"Yes");
 	</fnrender>
 	<fnrender columnIndex="8">
 		if(row['ApplicationInterface@i1']==4)
			return getDefaultValue(gppService.get(row['Service@s1']));
		else if(row['ApplicationInterface@i1']==5)
			return getDefaultValue(textService.get(row['Service@s1']));
 	</fnrender>
 	<fnrender columnIndex="9">
 		return getDefaultValue(directionValue.get(row['Direction']));
 	</fnrender>
 	<fnrender columnIndex="10">
 		if(row['Service']==3)
			return getDefaultValue(mmsMessageTypeValue.get(row['MessageType']));
		else if(row['Service']==4)
			return getDefaultValue(smsMessageTypeValue.get(row['MessageType']));
		else return "";
 	</fnrender>
 	<fnrender columnIndex="11">
		return getDefaultValue(messageClassValue.get(row['MessageClass']));
 	</fnrender>
 	<fnrender columnIndex="12">
 		return getDefaultValue(destCategory.get(row['DestCategory']));
 	</fnrender>
 	<fnrender columnIndex="13">
 		return getDefaultValue(subscriberLocation.get(row['SubscriberLocation']));
 	</fnrender>
 	
 	<actionHTML>
 		<input id="add-button" type="Button" value="<liferay-ui:message key="CHARGEABLEEVENT_ADD_EVENTCHANGE"/>" onClick="location.href='<%=addURL.toString()%>'" />
    	<input id="changepriority-button" class="update-button" type="Button" value="<liferay-ui:message key="CHARGEABLEEVENT_CHANGE_PRIORITY"/>" onClick="javascript:modalPopup('<liferay-ui:message key="CHANGE_PRIORITY" />','<%=changePriorityURL %>','400','500');" />
	    <input class="view-button"  type="Button" value="<liferay-ui:message key="VIEW_LUA_FILE"/>"  onClick="javascript:modalPopup('<liferay-ui:message key="VIEW_LUA" />','<%=viewURL.toString()%>','700','700');"  />
    </actionHTML>
		
</alepo-datatable:datatable>
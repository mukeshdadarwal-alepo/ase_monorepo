<%@ include file="../init.jsp"%>
<%@ include file="chargeableevent.js.jsp"%>

<%
    String strutsPath = "/ase/chargeableevent_action";

    actionURL.setParameter("CMD", "deleteEvent");
    actionURL.setParameter("formName", "chargeableEventForm");
    actionURL.setParameter("ENTITY", ChargeableEvent.class.getName());
    
    
    PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    editURL.setParameter("mvcPath", "/chargeableevent/chargeableevent_edit.jsp");
    editURL.setParameter("CMD", "edit");
    editURL.setParameter("recId", "recIdValue");
    editURL.setParameter("formName", "chargeableEventForm");
    editURL.setParameter("ENTITY", ChargeableEvent.class.getName());
    editURL.setWindowState(LiferayWindowState.NORMAL);
        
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

<script type="text/javascript">
	
    function createURL(eventName)
	{
		var url='<%=editURL%>';
		url = url.replace("recIdValue",eventName);
		window.location=url;
		return url;
	}

</script>

<alepo-datatable:datatable tableIdentifier="oTableChargeableEvent"	
	datatableColumns="
		table.chargeableEvent.chargeableEventIndex,
		table.chargeableEvent.EventName,
		table.chargeableEvent.ApplicationInterface,
		table.chargeableEvent.ApplicationInterface,
		table.chargeableEvent.EventDescription,
		table.chargeableEvent.isActive,
		table.chargeableEvent.Command,
		table.chargeableEvent.Priority,
		table.chargeableEvent.Service,
		table.chargeableEvent.Direction,
		table.chargeableEvent.MessageType,
		table.chargeableEvent.MessageClass,
		table.chargeableEvent.DestCategory,
		table.chargeableEvent.SubscriberLocation,
		table.chargeableEvent.ChargingEventLabel,
		checkbox"
	searchColumns="table.chargeableEvent.EventName"	
	queryId="chargeableevent.list" 	
	languageKeyPrefix="CHARGEABLEEVENT"
	entityClass="<%=ChargeableEvent.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hidddenColumnsIndex=""
	addVisible="true"
	addMvcPath="/chargeableevent/chargeableevent_form.jsp"
	updateMvcPath="/chargeableevent/chargeableevent_edit.jsp" 
	deleteVisible="true" 
	showUpdateLink="true" 
	addUpdateWithPopup="false">
		
</alepo-datatable:datatable>
<%@page import="com.alepo.se.crm.provisioning.webhook.WebhookUtil"%>
<jsp:directive.include file="../init.jsp" />
<%
    PortletURL addURL = renderURL;
			addURL.setParameter("mvcPath", "/webhooks/webhooks_form.jsp");
			addURL.setParameter("CMD", "form");
	List<KeyValuePair> eventTypes = WebhookUtil.getEventTypes();
%>
<script type="text/javascript">
	$().ready(function()
	{
	   $(".add-button").click(function()
	   {
	        var URL = "<%=addURL%>";
			window.location = URL;
		});
	});
</script>
<alepo-datatable:datatable tableIdentifier="oTableWebhook"
	datatableColumns="
		checkbox,
		table.p.webhookConfigId,
		table.p.name,
		table.p.description,
		table.p.eventType,
		table.p.url,
		table.p.active,
		table.p.executionOrder"
	queryId="WEBHOOKS.LIST" deleteCMD="deleteWebhook"
	languageKeyPrefix="WEBHOOK"
	processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
	entityClass="<%=WebhookConfig.class.getName()%>"
	addVisible="true" 
	aaSorting="[[ 2, 'asc' ]]" 
	hiddenColumnsIndex="1"
	deleteKeyColumnIndex="1" addMvcPath="/webhooks/webhooks_form.jsp"
	addUpdateWithPopup="false">
	<fnrender columnIndex="2"> 
		return '<a href="<%=addURL.toString()%>&webhookConfigId='+row['webhookConfigId']+'">'+row['name']+'</a>';
	</fnrender>
	
	<fnrender columnIndex="4">
	    var eventTypeCode = row['eventType'];
	    var eventTypeName = '';
	    
	    var eventTypes = <%=new org.json.JSONArray(eventTypes).toString()%>;
	    
	    for(var i=0; i<eventTypes.length; i++) {
	        if(eventTypes[i].key === eventTypeCode) {
	            eventTypeName = eventTypes[i].value;
	            break;
	        }
	    }
	    
	    return eventTypeName || eventTypeCode;
	</fnrender>
	
	<fnrender columnIndex="6">
	    if (row['active'] == "true") {
	        return 'Yes';
	    } else {
	        return 'No';
	    }
	</fnrender>
</alepo-datatable:datatable>
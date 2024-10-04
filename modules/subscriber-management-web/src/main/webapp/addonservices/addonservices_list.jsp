<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.crm.subscriber.enums.SubscriberState" %>
<%
    Log logger=LogFactoryUtil.getLog("addonservices_list_jsp");
    String subscriberIndex = (String) request.getParameter("recId");
    logger.info("subscriberIndex : "+ subscriberIndex);
    String userId="";
    if(subscriberIndex!=null)
    {
         userId=SubscriberLocalServiceUtil.getSubscriber( Long.valueOf(subscriberIndex)).getSubscriberId();
         logger.info("UserId : "+ userId);
    }    
    actionURL.setParameter("CMD", "delete");
    actionURL.setParameter("ENTITY",Services.class.getName());

	String inv="customerview_WAR_subscribermanagement";
	long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, inv);
	PortletURL purchaseURL = PortletURLFactoryUtil.create(request, inv, plidVal, PortletRequest.RENDER_PHASE); 
    purchaseURL.setParameter("mvcPath", "/addonservices/addonservices_form.jsp");
    purchaseURL.setParameter("CMD", "purchaseService");
    purchaseURL.setParameter("subscriberIndex",subscriberIndex);
	purchaseURL.setWindowState(LiferayWindowState.POP_UP);
    purchaseURL.setParameter("subscriberId",userId);
    purchaseURL.setParameter("serviceName","_SERVICENAME_");
    purchaseURL.setParameter("serviceOptionName","_SERVICEOPTIONNAME_");
    purchaseURL.setParameter("serviceIndex","_SERVICEINDEX_");
    purchaseURL.setParameter("serviceOptionIndex","_SERVICEOPTIONINDEX_");
    
    Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.valueOf(subscriberIndex));
    SubscriberState currentState = subscriber.getState();
	Map<String, String> subscriptionType = ConfUtil.getInstance().getKeyValues("[SubscriptionTypes]", "Message.properties");
	String pushVariables = "appFilter=table.users.userId:" + userId;
%>

<script type="text/javascript">
	var subscriptionTypeMap = new Map();
	<% for (Map.Entry<String, String> entry : subscriptionType.entrySet()) {%>
         subscriptionTypeMap.set('<%=entry.getKey()%>','<%=entry.getValue()%>');                                          
	<%} %>

	function addParamToURL(serviceIndex,serviceName,serviceOptionIndex,serviceOptionName)
	{
		var url='<%=purchaseURL.toString()%>';
		url = url.replace("_SERVICENAME_",encodeURIComponent(serviceName));
		url = url.replace("_SERVICEOPTIONNAME_",encodeURIComponent(serviceOptionName));
		url = url.replace("_SERVICEINDEX_",encodeURIComponent(serviceIndex));
		url = url.replace("_SERVICEOPTIONINDEX_",encodeURIComponent(serviceOptionIndex));	
		modalPopup('<liferay-ui:message key="Purchase Services" />',url,"900","470");
		return url;
	}
</script>

         <alepo-datatable:datatable tableIdentifier="oTableAddonServices"
	datatableColumns="
		table.services.ServiceIndex,
		table.services.ServiceName,
		table.services.ServiceDisplayName, 
		table.services.subscriptionType,
		table.serviceoptions.ServiceOptionIndex,
		table.serviceoptions.ServiceOptionName,
		table.serviceoptions.ServiceOptionDisplayName,
		table.serviceoptions.purchaseCount,
		table.serviceoptions.AutoRenew,
		Action"
	searchColumns="table.services.subscriptionType,
		table.services.ServiceName,
		table.serviceoptions.ServiceOptionName"
	languageKeyPrefix=""
	aaSorting='[[ 1, "dsc" ]]'
	queryId="addonservices.services.list" 
	pushVariables="<%=pushVariables%>"
	entityClass="<%=Services.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>" 
	addMvcPath=""
	updateMvcPath="" 
	hiddenColumnsIndex="0,2,4,6,8" addVisible="false" deleteVisible="false">
	<fnrender columnIndex="8">
		return  ((row['purchaseCount']==1) ? "Yes" :"No"); 
	</fnrender>
	<fnrender columnIndex="9"> 
		var actionString = "";       	
		<%if(currentState != SubscriberState.FINALIZED){%>
			actionString = "<a onclick=\"addParamToURL('"+row['ServiceIndex']+"','"+row['ServiceOptionName']+"','"+row['ServiceOptionIndex']+"','"+row['ServiceOptionName']+"');\"><liferay-ui:message key='PURCHASE' /></a>";
		<%}%>
		return actionString;
    </fnrender>	
</alepo-datatable:datatable>
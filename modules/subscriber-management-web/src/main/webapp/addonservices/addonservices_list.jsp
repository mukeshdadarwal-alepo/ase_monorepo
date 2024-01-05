<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.alepo.constants.SubscriberState"%>
<%@page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.Services"%>
<%@ include file="../init.jsp"%>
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
    String strutsPath = "/ase/addonservices_action";

    actionURL.setParameter("struts_action", strutsPath);
    actionURL.setParameter("CMD", "delete");
    actionURL.setParameter("ENTITY",Services.class.getName());

    PortletURL purchaseURL=renderResponse.createRenderURL();
    purchaseURL.setParameter("struts_action", strutsPath);
    purchaseURL.setParameter("CMD", "purchaseService");
    purchaseURL.setParameter("subscriberIndex",subscriberIndex);
    purchaseURL.setParameter("subscriberId",userId);
    purchaseURL.setParameter("serviceName","_SERVICENAME_");
    purchaseURL.setParameter("serviceOptionName","_SERVICEOPTIONNAME_");
    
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

	function addParamToURL(serviceName,serviceOptionName)
	{
		var url='<%=purchaseURL%>';
		url = url.replace("_SERVICENAME_",encodeURIComponent(serviceName));
		url = url.replace("_SERVICEOPTIONNAME_",encodeURIComponent(serviceOptionName));		
		popup('Purchase Services',url,"","");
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
	hidddenColumnsIndex="0,2,4,6,8" addVisible="false" deleteVisible="false">
	<fnrender columnIndex="8">
		return  ((oObj.aData[7]==1) ? "Yes" :"No");
	</fnrender>
	<fnrender columnIndex="9"> 
		var actionString = "";       	
		<%if(currentState != SubscriberState.FINALIZED){%>
			actionString = "<a href='#' onclick=\"addParamToURL('"+oObj.aData[1]+"','"+oObj.aData[5]+"');\">Purchase</a>";
		<%}%>
		return actionString;
    </fnrender>	
</alepo-datatable:datatable>
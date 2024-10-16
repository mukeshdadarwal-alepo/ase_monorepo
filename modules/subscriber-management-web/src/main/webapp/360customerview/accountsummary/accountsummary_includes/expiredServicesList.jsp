<%@ include file="../../../init.jsp"%>
<%@page import="com.alepo.se.crm.subscriber.enums.SubscriberState" %>

<%
	Log logger=LogFactoryUtil.getLog("expiredServicesList.jsp");
	String userIndex = (String) request.getParameter("recId");
	String userId="";
	Subscriber users = null;
	if(userIndex!=null)
	{
			users =SubscriberLocalServiceUtil.getSubscriber(new Long(userIndex));
			userId = users.getSubscriberId();
			logger.info("UserId : "+ userId);
	}
	PortletURL expiredURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	expiredURL.setParameter("userIndex",userIndex);
	expiredURL.setParameter("subscriberId",userId);
	expiredURL.setWindowState(LiferayWindowState.POP_UP);
	expiredURL.setParameter("mvcPath","/managedaddonservices/managedaddonservices_form.jsp");
	expiredURL.setParameter("CMD","form");
	expiredURL.setParameter("Name","serviceName");
	expiredURL.setParameter("OptionName","serviceOptionName");
	expiredURL.setParameter("serviceTransactionIndex","SERVICETRANSACTION_INDEX");
	expiredURL.setParameter("expiredServiceCall","true");
	expiredURL.setParameter("Operation","Update");
	SubscriberState currentState = users.getState();
%>
<script type="text/javascript">
	function addParameterToUpdateLink(serviceName,serviceOptionName,stIndex)
	{
		var url='<%=expiredURL.toString()%>';
		url=url.replace("serviceName",serviceName);
		url=url.replace("serviceOptionName",serviceOptionName);
		url=url.replace("SERVICETRANSACTION_INDEX",stIndex);
		modalPopup('<liferay-ui:message key="UPDATE_SERVICE" />',url,"500","200");
		return url;
	}

	function getAppFilter(formId, data)
	{
		data['appFilter']= "table.servicestransactions.userIndex:" + '<%=userIndex%>';
	}

</script>
<alepo-datatable:datatable tableIdentifier="oTableExpiredServices"
		datatableColumns="
				table.services.ServiceName,
				table.services.ServiceDisplayName,
				table.serviceoptions.serviceOptionName,
				table.serviceoptions.serviceOptionDisplayName,
				table.plans.planname,
				table.servicestransactions.inputData1,
				table.servicestransactions.inputData2,
				table.servicesTransactions.Item,
				table.[d]servicestransactions.startdate,
				table.serviceoptions.purchaseOption,
				table.servicesTransactions.ServiceTransactionIndex,
				table.[d]servicestransactions.enddate,
				Update" 
		queryId="expiredServices.list"
		processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
		sAjaxSource="<%=cleanResourceURL.toString() %>"
		entityClass="<%=ServicesTransactions.class.getName()%>"
		languageKeyPrefix="EXPIRED_SERVICES"
		sortedColumnIndex="0,2,4,5,6,8,11,12" 
		hiddenColumnsIndex="1,3,9,10" 
		deleteVisible="false" 
		deleteKeyColumnIndex="8"
		addVisible="false" 
		showUpdateLink="false" 
		addUpdateWithPopup="false"
		usePostMethod="true"
		beforecallbackfunction="getAppFilter"
		aaSorting="[[ 9, 'dsc' ]]">

		<fnrender columnIndex="8">
        	return toDateTimeFormat(row["startdate"]);
    	</fnrender>
		<fnrender columnIndex="11">
			return toDateTimeFormat(row["enddate"]);
    	</fnrender>
    	<fnrender columnIndex="12">
        	var actionString = "";
			<%	if(currentState != SubscriberState.FINALIZED) { %>
					if(row["purchaseOption"] != 3)
					{
						
						actionString+= "<a onclick=\"addParameterToUpdateLink('"+row["ServiceName"]+"','"+row["serviceOptionName"]+"','"+row["ServiceTransactionIndex"]+"');\"><liferay-ui:message key="UPDATE" /></a>";
						
					}
				<%	} %>
				return actionString;
    	</fnrender>
		<actionHTML>	
			<button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
			</button>		
		</actionHTML>

</alepo-datatable:datatable>















<%@ taglib uri="http://www.alepo.com/core" prefix="alepo-core"%>
<%@ include file="../init.jsp"%>
<%
	Log logger=LogFactoryUtil.getLog("managedaddonservices_list_jsp");
	String userIndex = (String) request.getParameter("recId");
	String userId="";
	Subscriber users = null;
	long subscriberIndex = ParamUtil.getLong(request, "subscriberIndex", 0);
	String identifierIndex= ParamUtil.getString(request, "identifierIndex", "");
	String subscriptionType= ParamUtil.getString(request, "subscriptionType", "");
	if(userIndex!=null)
	{
			users =SubscriberLocalServiceUtil.getSubscriber(new Long(userIndex));
			userId = users.getSubscriberId();
	}else if(subscriberIndex !=0){
	    
	    users =SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
		userId = users.getSubscriberId();
		userIndex=String.valueOf(subscriberIndex);
	}
	StringBuffer appFilterBuffer=new StringBuffer();
	if(StringUtils.isNotEmpty(userId)){
	    appFilterBuffer.append("appFilter=table.users.userId:"+userId+",");
	}
	logger.info("appFilter 1: "+appFilterBuffer.toString());
	ServicesTransactions  mainServicesTransaction=null; 
	if(StringUtils.isNotEmpty(identifierIndex)){
	    List<ServicesTransactions> servicesTransactionList=ServicesTransactionsLocalServiceUtil.getServiceTransactionsBySubscriptionIdentifierIndexAndState(Long.parseLong(identifierIndex),0);
	    
	    //TODO ordering
	    List<ServiceRequest> list=ServiceRequestUtil.createOrderedServiceRequestFromTransactionList(servicesTransactionList);
	    if(!list.isEmpty()){
	        mainServicesTransaction=ServicesTransactionsLocalServiceUtil.getServicesTransactions(GetterUtil.getLong(list.get(0).getServiceTransactionIndex()));
	    }
	    appFilterBuffer.append("table.subscriptionidentifier.subscriptionidentifierindex:"+identifierIndex+",");
	}
	if(StringUtils.isNotEmpty(subscriptionType)){
	    appFilterBuffer.append("table.subscriptionidentifier.subscriptionType:"+subscriptionType+",");
	}
	appFilterBuffer.deleteCharAt(appFilterBuffer.length()-1);
	String appFilter=appFilterBuffer.toString();
	String strutsPath = "/ase/managedaddonservices_action";
    actionURL.setParameter("mvcPath",strutsPath);
    actionURL.setParameter("ENTITY",Services.class.getName());
    actionURL.setParameter("CMD","delete");
    
	PortletURL blockServiceURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	blockServiceURL.setParameter("mvcPath",strutsPath);
	blockServiceURL.setParameter("CMD","blockUnblockService");
	blockServiceURL.setParameter("mode","modecmd");
	blockServiceURL.setParameter("subscriberIndex",userIndex);
	blockServiceURL.setParameter("serviceTransactionIndex","SERVICETRANSACTION_INDEX");
	blockServiceURL.setParameter("Name","serviceName");
	blockServiceURL.setParameter("OptionName","serviceOptionName");
	blockServiceURL.setParameter("serviceOptionIndex","SERVICEOPTION_INDEX");
	
    PortletURL updateURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    updateURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	updateURL.setParameter("userIndex",userIndex);
	updateURL.setParameter("subscriberId",userId);
	updateURL.setParameter("mvcPath",strutsPath);
	updateURL.setParameter("CMD","form");
	updateURL.setParameter("Name","serviceName");
	updateURL.setParameter("OptionName","serviceOptionName");
	updateURL.setParameter("serviceTransactionIndex","SERVICETRANSACTION_INDEX");
	updateURL.setParameter("Operation","Update");
	
	PortletURL cancelURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	cancelURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	cancelURL.setParameter("userIndex",userIndex);
	cancelURL.setParameter("subscriberId",userId);
	cancelURL.setParameter("mvcPath",strutsPath);
	cancelURL.setParameter("CMD","cancelservice");
	cancelURL.setParameter("Name","serviceName");
	cancelURL.setParameter("OptionName","serviceOptionName");
	cancelURL.setParameter("serviceTransactionIndex","SERVICETRANSACTION_INDEX");
	cancelURL.setParameter("Operation","Cancel");
	
	PortletURL subscriptionURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	subscriptionURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	subscriptionURL.setParameter("subscriberIndex",userIndex);
	subscriptionURL.setParameter("subscriberId",userId);
	subscriptionURL.setParameter("mvcPath",strutsPath);
	subscriptionURL.setParameter("CMD","RENDER_CMD");
	subscriptionURL.setParameter("subscriptionIdentifierIndex","SUBSCRIPTION_IDENTIFIER_INDEX");
	subscriptionURL.setParameter("subscriptionType","SUBSCRIPTION_TYPE");
	
		
	SubscriberState currentState = users.getState();
	ServiceState[] values = ServiceState.values();
	Map<String, String> subscriptionTypeMap = ConfUtil.getInstance().getKeyValues("[SubscriptionTypes]", "Message.properties");
	
	long plidValADD = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"addcustomerwizard_WAR_subscribermanagement5231");
	String pNameADD = "addcustomerwizard_WAR_subscribermanagement5231";
	PortletURL addSubscriptionsURLwizard = new PortletURLImpl(request, pNameADD, plidValADD, PortletRequest.RENDER_PHASE);
	addSubscriptionsURLwizard.setWindowState(WindowState. NORMAL);
	addSubscriptionsURLwizard.setParameter("mvcPath", "/ase/addcustomerwizard_action");
	addSubscriptionsURLwizard.setParameter("CMD", "subscriptionview");
	addSubscriptionsURLwizard.setParameter("subscriberIndex",String.valueOf(subscriberIndex));

	actionURL2.setParameter("mvcPath","/ase/customerview_action");
%>

<script type="text/javascript">
	var oTableManageAddonServices;
	var toExport = false;
	var serviceStateMap = new Map();
	var subscriptionTypeMap = new Map();
	<%
	 for (ServiceState state : values)
     {
		%>
	        serviceStateMap.set('<%=state.getIntValue()%>','<%=state.toString()%>'); 
	    <%}
	%>
	  
	  <% for (Map.Entry<String, String> entry : subscriptionTypeMap.entrySet()) {%>
          subscriptionTypeMap.set('<%=entry.getKey()%>','<%=entry.getValue()%>');                                                   
	  <%} %>
	
	function addParamToUpdateLink(serviceName,serviceOptionName,stIndex)
	{
		var url='<%=updateURL%>';
		url=url.replace("serviceName",encodeURIComponent(serviceName));
		url=url.replace("serviceOptionName",encodeURIComponent(serviceOptionName));
		url=url.replace("SERVICETRANSACTION_INDEX",stIndex);
		modalPopup('Update Services',url,"500","400");
		return url;
	}
	
	function addParamToCancelLink(serviceName,serviceOptionName,stIndex)
	{
		var url='<%=cancelURL%>';
		url=url.replace("serviceName",encodeURIComponent(serviceName));
		url=url.replace("serviceOptionName",encodeURIComponent(serviceOptionName));
		url=url.replace("SERVICETRANSACTION_INDEX",stIndex);
		modalPopup('Cancel Services',url,"500","400");
		return url;
	}
	
	function blockUnblockService(id,cmd,serviceName,serviceOptionName,serviceOptionIndex)
	{
		var url='<%=blockServiceURL%>';
		url=url.replace("SERVICETRANSACTION_INDEX",id);
		url=url.replace("serviceName",encodeURIComponent(serviceName));
		url=url.replace("serviceOptionName",encodeURIComponent(serviceOptionName));
		url=url.replace("SERVICEOPTION_INDEX",serviceOptionIndex);
		if(cmd == 'block'){			
			url=url.replace("modecmd","block");
			modalPopup('Block Service',url,"500","400");
		}
		else if(cmd == 'unblock'){
			url=url.replace("modecmd","unblock");
			modalPopup('Unblock Service',url,"500","400");
		}
		
		
	}
	function toCamelCase(str){
		return str.replace(/_/g, " ").toLowerCase().replace(/(?:(^.)|(\s+.))/g, function(match) {
        return match.charAt(match.length-1).toUpperCase();
		});
	}
	function returnMenu(oObj){	
		var actionString = '';
		if( serviceStateMap.get(row[14]) == 'PENDING' ){
			 return actionString;
		 }
		<%	if(currentState != SubscriberState.FINALIZED) { %>
				if(row[8] != 4  && serviceStateMap.get(row[16]) != 'BLOCKED')
				{
						actionString=actionString+'<li>';
						actionString+= '<a href="javascript:;;" id="update-'+row[5]+'" onclick="addParamToUpdateLink(\''+row[2]+'\',\''+row[6]+'\',\''+row[1]+'\');">Update</a>';
						actionString=actionString+'</li>';
				}
				
								
				if(!(row[8] == 4 || row[8] == 0) && row[17] == 1)
				{
					actionString=actionString+'<li>';
					actionString += '<a href="javascript:;;" id="cancel-'+row[5]+'" onclick="addParamToCancelLink(\''+row[2]+'\',\''+row[6]+'\',\''+row[1]+'\');">Cancel</a>';
					actionString=actionString+'</li>';
				}
		 <%	} %>
		var str='';
		str=str+'<div tabindex="0" class="onclick-dropdown"> <img id="invoiceActionmenu-'+row[5]+'" src="/wintersky-theme/images/navigation/MenuIcon.png" style="height:20px;float:left;padding-left:20px;">';
		str=str+'<ul class="onclick-dropdown-content">';
		str=str+actionString;
		if(row[18] == 1)
		{
			if(serviceStateMap.get(row[16]) == 'ACTIVE')
			{	
				str=str+'<li>';
				str=str+'<a href="javascript:void(0)" id="block-'+row[5]+'" onclick="return blockUnblockService(\''+row[1]+'\',\'block\',\''+row[2]+'\',\''+row[6]+'\',\''+row[5] +'\');"><liferay-ui:message key="BLOCK_SERVICE" /></a>';
				str=str+'</li>';
			}
			if(serviceStateMap.get(row[16]) == 'BLOCKED')
			{
				str=str+'<li>';
				str=str+'<a href="javascript:void(0)" id="unblock-'+row[5]+'" onclick="return blockUnblockService(\''+row[1]+'\',\'unblock\',\''+row[2]+'\',\''+row[6]+'\',\''+row[5] +'\');"><liferay-ui:message key="UNBLOCK_SERVICE" /></a>';
				str=str+'</li>';
			}
		}
		str=str+'</ul>';
		str=str+'</div>';
		return str;
	}
	
	function cancelSubscriptions(identifierIndex,subscriptionType)
	{
		var url='<%=subscriptionURL%>';
		url=url.replace("SUBSCRIPTION_IDENTIFIER_INDEX",identifierIndex);
		url=url.replace("SUBSCRIPTION_TYPE",subscriptionType);
		url=url.replace("RENDER_CMD",'cancelsubscription');
		modalPopup('Cancel Subscription',url,"500","400");
		return true;
	}
	
	function updateSubscriptions(identifierIndex,subscriptionType)
	{
		$('.response').remove();
		<%if(mainServicesTransaction!=null){%>
		var url='<%=updateURL%>';
		url=url.replace("serviceName",'<%=mainServicesTransaction.fetchServiceOption().getServiceName()%>');
		url=url.replace("serviceOptionName",'<%=mainServicesTransaction.fetchServiceOption().getServiceOptionName()%>');
		url=url.replace("SERVICETRANSACTION_INDEX",'<%=mainServicesTransaction.getServiceTransactionIndex()%>');
		modalPopup('Update Subscription',url,"500","400");
		<%}else{%>
			$('#subscriberdservice').html('<span class="response portlet-msg-error"> Please check tokens configuration for services.</span>');
		<%}%>
		return true;
	}
	
	function goToAddSubscriptionsURLwizard()
	{
		var url ='<%=addSubscriptionsURLwizard%>';
		window.location =url;
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableManageAddonServices"
	datatableColumns="details, 
		table.servicesTransactions.ServiceTransactionIndex, 
		table.services.ServiceName,
		table.services.ServiceDisplayName,
		table.services.subscriptionType,
		table.servicestransactions.ServiceOptionIndex,
		table.serviceoptions.serviceOptionName,
		table.serviceoptions.serviceOptionDisplayName,
		table.serviceoptions.purchaseOption,
		[d]table.servicestransactions.startdate,
		[d]table.servicestransactions.enddate,
		state,
		table.subscriptionidentifier.identifierkey,
		table.subscriptionidentifier.identifiervalue,
		table.serviceoptions.perpetual,
		table.services.serviceType,
		table.servicestransactions.state,
		table.serviceoptions.cancelAllowed,
		table.serviceoptions.blockAllowed,
		table.subscriptionidentifier.subscriptionIdentifierIndex,
		table.servicesTransactions.Item,
		test@Action"
	searchColumns="table.services.subscriptionType,
		table.services.ServiceName,
		table.serviceoptions.ServiceOptionName,
		table.servicesTransactions.Item"
	queryId="manageaddonservices.list"
	pushVariables="<%=appFilter%>" 
	languageKeyPrefix="subscriptionidentifier"
	entityClass="<%=Services.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath="" 
	hidddenColumnsIndex="1,3,5,7,8,14,15,16,17,18,19" addVisible="false" deleteVisible="false" >

	
	<actionHTML> 
	  <alepo-core:button dependson="purchaseService" languageKey="PURCHASE_SERVICE" onclick="return goToAddSubscriptionsURLwizard();"></alepo-core:button>
	  <%if(StringUtils.isNotEmpty(identifierIndex)){ %>
			<input 	type='button' name='cancelSubscription' value="<liferay-ui:message key="CANCEL_SUBSCRIPTION" />"  class="cancel-button"	onclick="return cancelSubscriptions('<%=identifierIndex %>','<%=subscriptionType %>');"/>
			<input 	type='button' name='updateSubscription' value="<liferay-ui:message key="UPDATE_SUBSCRIPTION" />"  class="update-button"	onclick="return updateSubscriptions('<%=identifierIndex %>','<%=subscriptionType%>')"/>					
	   <%} %>																
	</actionHTML>
	
	<fnrender columnIndex="0">
		return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="showDetails(this)">';
	</fnrender>
	<fnrender columnIndex="10"> 
		if(row[14]==1){
			return 'Perpetual';
		}else{
			return toDateTimeFormat(row[10]);
		}
	</fnrender>
	<fnrender columnIndex="11"> 
		var state = toCamelCase(serviceStateMap.get(row[16]));
		return '<span class='+serviceStateMap.get(row[16])+' >'+ state +'</span>';
	</fnrender>
	<fnrender columnIndex="21"> 
		return returnMenu(oObj);
	</fnrender>
</alepo-datatable:datatable>
<script type="text/javascript">
	var oTableManageAddonServices;
	var postRequest='<%=actionURL2%>';
	function showServiceDetails(aData )
	{
		var serviceTransactionIndex=aData[1];
		if (serviceTransactionIndex != ""){
			var postData = {
					"CMD": "getServiceParamInfo",
					"serviceTransactionIndex":serviceTransactionIndex
			};	
			processAjaxPostRequest(postRequest, postData, function(err,data){
				if(err){
					alert('Failed to get ServiceParamInfo, please try again');
					return;
				}	
				 var rowOut='';
				if(data.statusCode==0 && data.additional){
					var obj=data.additional;
					var keys=Object.keys(data.additional);
					
					for(var index=0;index<keys.length;index++){
						 	rowOut += '<tr>';			
						 	rowOut += '<td width="5%" ><label><liferay-ui:message key="'+keys[index]+'" /></label></td><td >' + obj[keys[index]] + '</td>';
						 	rowOut += '</tr>';
					 }
					 
					
				}
				else
				{
					rowOut += '<tr>';
				    rowOut += '</tr>';
				}
				$('#detail'+serviceTransactionIndex).html(rowOut);
			});
		}
		var sOut = '';
		sOut += '<table class="taglib-search-iterator" width="90%" id="detail'+serviceTransactionIndex+'">';
		sOut += '<tr>';			
		sOut += '<td width="5%" ><img class="expand" src="/wintersky-theme/images/ase/ajax-loader-1.gif"></td>';
		sOut += '</tr>';
		sOut += '</table>';
		return sOut;
	}
		
	function showDetails(id) 
	{
		var nTr = id.parentNode.parentNode;
		if ( id.src.match('minus') )
		{
		    /* This row is already open - close it */
		    id.src = "/wintersky-theme/images/ase/plus.png";
		    oTableManageAddonServices.fnClose(nTr);
		}
		else
		{
		   /* Open this row */
		   id.src = "/wintersky-theme/images/ase/minus.png";
		   var aData = oTableManageAddonServices.fnGetData( nTr );
		   oTableManageAddonServices.fnOpen(nTr, showServiceDetails(aData), 'details');
		}
	}
	
</script>
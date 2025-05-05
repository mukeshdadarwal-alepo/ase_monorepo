<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.crm.subscriber.pojo.ServiceRequest" %>
<%@page import="com.alepo.se.crm.subscriber.helper.ServiceRequestUtil" %>
<%@page import="com.alepo.se.crm.subscriber.enums.*" %>
<%@ page import="com.alepo.se.crm.subscriber.activity.processor.utils.SubscriberConfigEOPUtil" %>
<%@ page import="java.util.Set" %>
<%@ page import="com.alepo.se.crm.inventory.model.InventoryRepository" %>
<%@ page import="com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil" %>
<%@ page import="com.alepo.se.crm.inventory.enums.InventoryState" %>
<%@ page import="com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil" %>
<%@ page import="com.alepo.se.crm.inventory.model.InventoryType" %>

<%
	Log logger=LogFactoryUtil.getLog("managedaddonservices_list_jsp");
	String userIndex = (String) request.getParameter("recId");
	logger.info("UserIndex"+ userIndex);
	String userId="";
	Subscriber users = null;
	long subscriberIndex = ParamUtil.getLong(request, "subscriberIndex", 0);
	if(subscriberIndex==0 && null!=session.getAttribute("subscriberIndex")){
		subscriberIndex=GetterUtil.getLong(session.getAttribute("subscriberIndex"));
	}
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
    
    actionURL.setParameter("ENTITY",Services.class.getName());
    actionURL.setParameter("CMD","delete");
    
	PortletURL blockServiceURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	blockServiceURL.setParameter("mvcPath","/managedaddonservices/blockUnBlockService.jsp");
	blockServiceURL.setWindowState(LiferayWindowState.POP_UP);
	blockServiceURL.setParameter("CMD","blockUnblockService");
	blockServiceURL.setParameter("mode","modecmd");
	blockServiceURL.setParameter("subscriberIndex",userIndex);
	blockServiceURL.setParameter("serviceTransactionIndex","SERVICETRANSACTION_INDEX");
	blockServiceURL.setParameter("Name","serviceName");
	blockServiceURL.setParameter("OptionName","serviceOptionName");
	blockServiceURL.setParameter("serviceOptionIndex","SERVICEOPTION_INDEX");
    
	PortletURL updateURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	updateURL.setWindowState(LiferayWindowState.POP_UP);
	updateURL.setParameter("userIndex",userIndex);
	updateURL.setParameter("subscriberId",userId);
	updateURL.setParameter("mvcPath","/managedaddonservices/managedaddonservices_form.jsp");
	updateURL.setParameter("CMD","form");
	updateURL.setParameter("Name","serviceName");
	updateURL.setParameter("OptionName","serviceOptionName");
	updateURL.setParameter("serviceTransactionIndex","SERVICETRANSACTION_INDEX");
	updateURL.setParameter("Operation","Update");
	
	PortletURL cancelURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	cancelURL.setWindowState(LiferayWindowState.POP_UP);
	cancelURL.setParameter("userIndex",userIndex);
	cancelURL.setParameter("subscriberId",userId);
	cancelURL.setParameter("mvcPath","/managedaddonservices/canceladdonservices_form.jsp");
	cancelURL.setParameter("CMD","cancelservice");
	cancelURL.setParameter("Name","serviceName");
	cancelURL.setParameter("OptionName","serviceOptionName");
	cancelURL.setParameter("serviceTransactionIndex","SERVICETRANSACTION_INDEX");
	cancelURL.setParameter("Operation","Cancel");
	
	SubscriberConfigEOPUtil eopUtil = SubscriberConfigEOPUtil.getInstance();
	Set<Long> scheduledCancelEOPServiceTransactions = eopUtil.getCancelEopServiceTransactions(Long.valueOf(userIndex));
	boolean isSwitchProductScheduled = eopUtil.isSwitchProductEopConfiguredForSubscriber(Long.parseLong(userIndex));
	
	PortletURL cancelEopURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	cancelEopURL.setWindowState(LiferayWindowState.POP_UP);
	cancelEopURL.setParameter("userIndex",userIndex);
	cancelEopURL.setParameter("subscriberId",userId);
	cancelEopURL.setParameter("mvcPath","/managedaddonservices/canceladdonserviceseop_form.jsp");
	cancelEopURL.setParameter("CMD","cancelServiceEop");
	cancelEopURL.setParameter("serviceName","SERVICE_NAME");
	cancelEopURL.setParameter("serviceOptionName","SERVICE_OPTION_NAME");
	cancelEopURL.setParameter("serviceTransactionIndex","SERVICE_TRANSACTION_INDEX");
	cancelEopURL.setParameter("serviceOptionName","SERVICE_OPTION_NAME");
	cancelEopURL.setParameter("cancellationDate",users.getExpiryDateString());
	cancelEopURL.setParameter("Operation","CancelEop");
	
	PortletURL subscriptionURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	subscriptionURL.setWindowState(LiferayWindowState.POP_UP);
	subscriptionURL.setParameter("subscriberIndex",userIndex);
	subscriptionURL.setParameter("subscriberId",userId);
	subscriptionURL.setParameter("mvcPath","/managedaddonservices/cancelsubscription_form.jsp");
	subscriptionURL.setParameter("CMD","RENDER_CMD");
	subscriptionURL.setParameter("subscriptionIdentifierIndex","SUBSCRIPTION_IDENTIFIER_INDEX");
	subscriptionURL.setParameter("subscriptionType","SUBSCRIPTION_TYPE");
	
	PortletURL viewQRDetails = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	viewQRDetails.setWindowState(LiferayWindowState.POP_UP);
	viewQRDetails.setParameter("mvcPath","/managedaddonservices/viewqrdetails.jsp");
	viewQRDetails.setParameter("CMD","viewqrdetails");
	viewQRDetails.setParameter("subscriberIndex",userIndex);
	viewQRDetails.setParameter("recId",userIndex);
	viewQRDetails.setParameter("serviceTransactionIndex","SERVICE_TRANSACTION_INDEX");
	
		
	SubscriberState currentState = users.getState();
	ServiceState[] values = ServiceState.values();
	Map<String, String> subscriptionTypeMap = ConfUtil.getInstance().getKeyValues("[SubscriptionTypes]", "Message.properties");
	
	long plidValADD = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"addcustomerwizard_WAR_subscribermanagement");
	String pNameADD = "addcustomerwizard_WAR_subscribermanagement";
	PortletURL addSubscriptionsURLwizard = PortletURLFactoryUtil.create(request, pNameADD, plidValADD, PortletRequest.RENDER_PHASE);
	addSubscriptionsURLwizard.setWindowState(WindowState. NORMAL);
	addSubscriptionsURLwizard.setParameter("mvcPath", "/addsubscriptionswizard/addcustomerwizard_list.jsp");
	addSubscriptionsURLwizard.setParameter("CMD", "subscriptionview");
	addSubscriptionsURLwizard.setParameter("subscriberIndex",String.valueOf(subscriberIndex));

	actionURL2.setParameter("mvcPath", "/360customerview/view.jsp");
	
	PortletURL getEsimProfileStatusUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	getEsimProfileStatusUrl.setParameter("CMD", "getEsimProfileStatus");
%>

<script type="text/javascript">
	
$(document).ready(function() {
    $('.alepo-list-search.alepo-card-header').on('click', function(e) {
        e.preventDefault();
        e.stopPropagation();
        var $target = $('#collapse-oTableManageAddonServices-Acc-searchtab');
        $target.toggleClass('show');
        var isExpanded = $target.hasClass('show');
        $(this).attr('aria-expanded', isExpanded);
        var $icon = $(this).find('.fa-angle-down, .fa-angle-up');
        if ($icon.length) {
            $icon.toggleClass('fa-angle-down fa-angle-up');
        }
    });
    
    $('#collapse-oTableManageAddonServices-Acc-searchtab').on('hide.bs.collapse show.bs.collapse', function(e) {
        if (e.type === 'hide' && $(this).hasClass('show')) {
            setTimeout(function() {
                $('#collapse-oTableManageAddonServices-Acc-searchtab').removeClass('show');
            }, 0);
        } else if (e.type === 'show' && !$(this).hasClass('show')) {
            setTimeout(function() {
                $('#collapse-oTableManageAddonServices-Acc-searchtab').addClass('show');
            }, 0);
        }
    });
});

	var serviceStateMap = new Map();
	<%for (ServiceState state : values){%>
       serviceStateMap.set('<%=state.getIntValue()%>','<%=state.toString()%>'); 
   <%}%>
   
   var scheduledCancelEOPServiceTransactions = new Set([
	    <% for (Long stIndex : scheduledCancelEOPServiceTransactions) { %>
	         <%= stIndex %>,
	    <% } %>
	]);

	function isServiceScheduledForCancelEOP(serviceTransactionIndex) 
	{
	    return scheduledCancelEOPServiceTransactions.has(parseInt(serviceTransactionIndex));
	}
	
	function addParamToUpdateLink(serviceName,serviceOptionName,stIndex)
	{
		var isAlreadyScheduled = isServiceScheduledForCancelEOP(stIndex); 
		var url='<%=updateURL%>';
		url=url.replace("serviceName",encodeURIComponent(serviceName));
		url=url.replace("serviceOptionName",encodeURIComponent(serviceOptionName));
		url=url.replace("SERVICETRANSACTION_INDEX",stIndex);
		url += '&isAlreadyScheduled=' + isAlreadyScheduled;
		modalPopup('Update Services',url,"580","300");
		return url;
	}
	
	function addParamToCancelLink(serviceName,serviceOptionName,stIndex)
	{
		var isAlreadyScheduled = isServiceScheduledForCancelEOP(stIndex); 
		var url='<%=cancelURL%>';
		url=url.replace("serviceName",encodeURIComponent(serviceName));
		url=url.replace("serviceOptionName",encodeURIComponent(serviceOptionName));
		url=url.replace("SERVICETRANSACTION_INDEX",stIndex);
		url += '&isAlreadyScheduled=' + isAlreadyScheduled;
		modalPopup('Cancel Services',url,"500","315");
		return url;
	}
	
	function addParamToCancelEopLink(serviceName,serviceOptionName,serviceTransactionIndex)
	{
		var isAlreadyScheduled = isServiceScheduledForCancelEOP(serviceTransactionIndex); 
		var isSwitchProductScheduled = <%= isSwitchProductScheduled %>;
		var url='<%=cancelEopURL%>';
		url=url.replace("SERVICE_NAME",encodeURIComponent(serviceName));
		url=url.replace("SERVICE_OPTION_NAME",encodeURIComponent(serviceOptionName));
		url=url.replace("SERVICE_TRANSACTION_INDEX",serviceTransactionIndex);
		url += '&isAlreadyScheduled=' + isAlreadyScheduled;
		url += '&isSwitchProductScheduled=' + isSwitchProductScheduled;
		modalPopup('Cancel Service at EOP',url,"480","350");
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
			modalPopup('Block Service',url,"500","270");
		}
		else if(cmd == 'unblock'){
			url=url.replace("modecmd","unblock");
			modalPopup('Unblock Service',url,"500","270");
		}
	}
	
	function toCamelCase(str){
		return str.replace(/_/g, " ").toLowerCase().replace(/(?:(^.)|(\s+.))/g, function(match) {
        return match.charAt(match.length-1).toUpperCase();
		});
	}
	
	function returnMenu(oObj){	
		var actionString = '';
		if( serviceStateMap.get(oObj["perpetual"]) == 'PENDING' ){
			 return actionString;
		 }
		<%	if(currentState != SubscriberState.FINALIZED) { %>
				if(oObj['purchaseOption'] != 4  && serviceStateMap.get(oObj['state']) != 'BLOCKED')
				{
					if(oObj['updateAllowed'] != 0)
					{
						actionString=actionString+'<li class="pb-1">';
						actionString+= '<a href="javascript:;;" id="update-'+oObj['ServiceOptionIndex']+'" onclick="addParamToUpdateLink(\''+oObj['ServiceName']+'\',\''+oObj['serviceOptionName']+'\',\''+oObj['ServiceTransactionIndex']+'\');"><liferay-ui:message key="UPDATE" /></a>';
						actionString=actionString+'</li>';
					}	
				}
				
								
				if(!(oObj['purchaseOption'] == 4 || oObj['purchaseOption'] == 0) && oObj['cancelAllowed'] == 1)
				{
					actionString=actionString+'<li class="pb-1">';
					actionString += '<a href="javascript:;;" id="cancel-'+oObj["ServiceOptionIndex"]+'" onclick="addParamToCancelLink(\''+oObj["ServiceName"]+'\',\''+oObj["serviceOptionName"]+'\',\''+oObj["ServiceTransactionIndex"]+'\');"><liferay-ui:message key="CANCEL" /></a>';
					actionString=actionString+'</li>';
				}
				if(oObj['purchaseOption'] != 0 && oObj['autorenew'] == 1 && oObj['cancelAllowed'] == 1)
				{
					actionString=actionString+'<li>';
					actionString += '<a href="javascript:;;" id="cancel-eop-'+oObj['ServiceOptionIndex']+'" onclick="addParamToCancelEopLink(\''+oObj['ServiceName']+'\',\''+oObj['serviceOptionName']+'\',\''+oObj['ServiceTransactionIndex']+'\');"><liferay-ui:message key="CANCEL_SERVICE_AT_EOP" /></a>';
					actionString=actionString+'</li>';
				}
		 <%	} %>
		var str='';
		str += '<div class="ml-3" onclick="toggleDropdown(this);">';
        str += '<i id="serviceActionmenu" class="fa-solid fa-bars"></i>';
        str += '<ul class="context-menu">';
		str=str+actionString;
		if(oObj["blockAllowed"] == 1)
		{
			if(serviceStateMap.get(oObj["state"]) == 'ACTIVE')
			{	
				str=str+'<li class="pb-1">';
				str=str+'<a href="javascript:void(0)" id="block-'+oObj["ServiceOptionIndex"]+'" onclick="return blockUnblockService(\''+oObj["ServiceTransactionIndex"]+'\',\'block\',\''+oObj["ServiceName"]+'\',\''+oObj["serviceOptionName"]+'\',\''+oObj["ServiceOptionIndex"] +'\');"><liferay-ui:message key="BLOCK_SERVICE" /></a>';
				str=str+'</li>';
			}
			if(serviceStateMap.get(oObj["state"]) == 'BLOCKED')
			{
				str=str+'<li class="pb-1">';
				str=str+'<a href="javascript:void(0)" id="unblock-'+oObj["ServiceOptionIndex"]+'" onclick="return blockUnblockService(\''+oObj["ServiceTransactionIndex"]+'\',\'unblock\',\''+oObj["ServiceName"]+'\',\''+oObj["serviceOptionName"]+'\',\''+oObj["ServiceOptionIndex"] +'\');"><liferay-ui:message key="UNBLOCK_SERVICE" /></a>';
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

	function toggleDropdown(element) {
            var dropdown = element.querySelector('ul');
            document.querySelectorAll('.context-menu').forEach(function (menu) {
                if (menu !== dropdown) {
                    menu.style.display = 'none';
                }
            });
            dropdown.style.display = (dropdown.style.display === 'none' || dropdown.style.display === '') ? 'block' : 'none';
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
	
	var postRequest='<%=actionURL2%>';
	
	function showServiceDetails(aData)
	{
		var serviceTransactionIndex=aData['ServiceTransactionIndex'];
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
					const isEsimService = Object.keys(obj).some(key => key === 'ESIM' && obj[key] === 'TRUE');
					delete obj.ESIM;
					var keys=Object.keys(obj);
					
					if(isEsimService)
					{
						rowOut += '<tr>';
						rowOut += '<td width="15%" ><div class="pt-1"><label><liferay-ui:message key="esim_activation" /></label></div></td><td><a class="viewQRClass" onclick="viewQRCode(' +serviceTransactionIndex+ ')"><liferay-ui:message key="esim_view_detail" /></a></td>';
						rowOut += '</tr>';
					}
					for(var index=0;index<keys.length;index++){
						rowOut += '<tr>';			
						rowOut += '<td width="15%"><div class="pt-1"><label><liferay-ui:message key="'+keys[index]+'" /></label></div></td><td >' + obj[keys[index]] + '</td>';
						rowOut += '</tr>';
					}
					if (isEsimService) {
						const getEsimProfileStatusUrl = '<%=getEsimProfileStatusUrl%>';
						const requestData = {
								"iccid":obj.ICCID
						};
						processAjaxPostRequest(getEsimProfileStatusUrl, requestData, function(error, response){
							if(response.statusCode==0 && response.additional){
								const esimProfileStatus = response.additional.esimProfileStatus;
								rowOut += '<tr>';
								rowOut += '<td width="15%" ><div class="pt-1"><label><liferay-ui:message key="ESIM_INVENTORY_REPOSITORY_STATUS_FROM" /></label></div></td><td >'+esimProfileStatus+'</td>';
								rowOut += '</tr>';
							}
						}, true)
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
		sOut += '<td width="5%" ><i class="fa fa-spinner fa-spin"></i></td>';
		sOut += '</tr>';
		sOut += '</table>';
		return sOut;
	}

	function viewQRCode(serviceTransactionIndex){
		var url = '<%=viewQRDetails%>';
		url=url.replace("SERVICE_TRANSACTION_INDEX", serviceTransactionIndex);
		modalPopup('<liferay-ui:message key="ESIM_ACTIVATION_LINK"/>',url,"450","430");
		return true;
	}
</script>

<style>
    .viewQRClass
    {
        color: var(--alepo-color500) !important;
        font-weight: 500;
    }
	.viewQRClass:hover
	{
		cursor: pointer;
		color: var(--link-hover);
	}
</style>

<alepo-datatable:datatable tableIdentifier="oTableManageAddonServices"
	datatableColumns="null,
	table.servicesTransactions.ServiceTransactionIndex,
	table.services.ServiceName,
	table.services.serviceDisplayName,
	table.services.subscriptionType,
	table.servicestransactions.ServiceOptionIndex,
	table.serviceoptions.serviceOptionName,
	table.serviceoptions.serviceOptionDisplayName,
	table.serviceOptions.purchaseOption,
	[d]table.servicestransactions.startdate,
	[d]table.servicestransactions.enddate,
	state,
	table.subscriptionidentifier.identifierkey,
	table.subscriptionidentifier.identifiervalue,
	table.serviceoptions.perpetual,
	table.services.serviceType,
	table.servicestransactions.state,
	table.serviceoptions.cancelAllowed,
	table.serviceoptions.autorenew,
	table.serviceoptions.blockAllowed,
	table.serviceoptions.updateAllowed,
	table.subscriptionidentifier.subscriptionIdentifierIndex,
	table.servicesTransactions.Item,
	table.serviceoptions.providesTokens,
	Action"
	searchColumns="table.services.subscriptionType,
		table.services.ServiceName,
		table.serviceoptions.ServiceOptionName,
		table.servicesTransactions.Item"
	queryId="manageaddonservices.list"
	pushVariables="<%=appFilter%>" 
	languageKeyPrefix=""
	entityClass="<%=ServicesTransactions.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	usePostMethod="true"
	sortedColumnIndex="1"
	aaSorting="[[ 1, 'asc' ]]"
	hiddenColumnsIndex="1,3,5,7,8,14,15,16,17,18,19,20,23" 
	addVisible="false" 
	deleteVisible="false" 
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	showUpdateLink="false">
	<actionHTML> 
	<%if(isShowable("purchaseService")){ %>
		<button type='button' name="purchaseService" dependson="purchaseService" class="btn btn-primary" onclick="return goToAddSubscriptionsURLwizard();">	
			<i class="fa-solid fa-cart-shopping btn-icon" style="float: none !important;"></i><liferay-ui:message key="PURCHASE_SERVICE" />
		</button>
	<%} %>
		<%if(StringUtils.isNotEmpty(identifierIndex)){ %>
			<button type='button' name='cancelSubscription' class="cancel-button" onclick="return cancelSubscriptions('<%=identifierIndex %>','<%=subscriptionType %>');">
			    <i class="fa-solid fa-xmark btn-outline-icon" style="float: none !important;"></i><liferay-ui:message key="CANCEL_SUBSCRIPTION" />
			</button>
			
			<button type='button' name='updateSubscription' class="update-button" onclick="return updateSubscriptions('<%=identifierIndex %>','<%=subscriptionType%>')">
			    <i class="fa-solid fa-floppy-disk btn-icon" style="float: none !important;"></i><liferay-ui:message key="UPDATE_SUBSCRIPTION" />
			</button>	
		 <%} %>																
	  </actionHTML>
	  
	  <fnrender columnIndex="10"> 
		  if(row['perpetual']==1){
			  return 'Perpetual';
		  }else{
			  return toDateTimeFormat(row['enddate']);
		  }
	  </fnrender>
	  <fnrender columnIndex="11"> 
		  var state = toCamelCase(serviceStateMap.get(row['state']));
		  return '<span class='+serviceStateMap.get(row['state'])+' >'+ state +'</span>';
	  </fnrender>
	  <fnrender columnIndex="24"> 
		  return returnMenu(row);
	  </fnrender>
</alepo-datatable:datatable>	
<style>
.alepo-list-body {
    padding: 45px 30px;
}
</style>






















<%
	Log logger=LogFactoryUtil.getLog("managedaddonservices_list_jsp");
	String subscriberIndex = (String) request.getParameter("recId");
	logger.info("UserIndex"+ subscriberIndex);
	String subscriberId="";
	Subscriber users = null;
	if(subscriberIndex!=null)
	{
			users =SubscriberLocalServiceUtil.getSubscriber(new Long(subscriberIndex));
			subscriberId = users.getSubscriberId();
			logger.info("UserId : "+ subscriberId);
	}
	String strutsPath = "/ase/managedaddonservices_action";
    actionURL.setParameter("mvcPath",strutsPath);
    actionURL.setParameter("ENTITY",Services.class.getName());
    actionURL.setParameter("CMD","delete");
    
    PortletURL updateURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	updateURL.setParameter("userIndex",subscriberIndex);
	updateURL.setParameter("subscriberId",subscriberId);
	updateURL.setParameter("mvcPath",strutsPath);
	updateURL.setParameter("CMD","form");
	updateURL.setParameter("Name","serviceName");
	updateURL.setParameter("OptionName","serviceOptionName");
	updateURL.setParameter("serviceTransactionIndex","SERVICETRANSACTION_INDEX");
	updateURL.setParameter("Operation","Update");
	
	PortletURL cancelURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	cancelURL.setParameter("userIndex",subscriberIndex);
	cancelURL.setParameter("subscriberId",subscriberId);
	cancelURL.setParameter("mvcPath","/ase/managedaddonservices_action");
	cancelURL.setParameter("CMD","cancelservice");
	cancelURL.setParameter("Name","serviceName");
	cancelURL.setParameter("OptionName","serviceOptionName");
	cancelURL.setParameter("serviceTransactionIndex","SERVICETRANSACTION_INDEX");
	cancelURL.setParameter("Operation","Cancel");
	
	boolean prepaidMode = BillingPolicyLocalServiceUtil.getBillingPolicy(
            Long.valueOf(users.getBillingPolicyIndex())).getIsPrepaid();
		
		Set<String> serviceSet = new HashSet<String>();
		Map<String, Object> responseMap = new HashMap<String, Object>();
		Map<String, String>[] rowMap = null;
		DelegateContext context = new DelegateContext();
		context.setOperationCode("getUsersServicesName");
		context.setValue("subscriberId", subscriberId);
		DelegateResponse delegateResponse = DelegateHandler.getInstance()
				.process(context);
		logger.debug("delegateResponse size---"+delegateResponse.getStatusCode());
		if (delegateResponse.getStatusCode() == 0) {
			if (delegateResponse.getKeyparamMap().size() != 0) {
				responseMap = delegateResponse.getKeyparamMap();
				if (responseMap.containsKey("rowMap")) {
					rowMap = (Map<String, String>[]) responseMap.get("rowMap");
					logger.debug("rowmap size---"+rowMap.length);
				}
			}
		}
%>
<%
for (int index = 0; (rowMap!=null && index < rowMap.length); index++)
{
	Map<String, String> objMap = rowMap[index];
	if (!serviceSet.contains(objMap.get("serviceName"))) 
	{
		String serviceName = objMap.get("serviceName");
		String serviceIndex = objMap.get("serviceIndex");
		String serviceoptName = objMap.get("serviceOptionName");
		String sserviceTransactionIndex = objMap.get("ServiceTransactionIndex");
		serviceSet.add(serviceName);
		int purchaseOption=Integer.parseInt(objMap.get("purchaseOption"));
%>

<table width='100%' class='taglib-search-iterator' > 
	<tr class='header' >
		<td nowrap="nowrap">
			<label><liferay-ui:message key="SERVICE"/> -</label>
		</td>
		<td width="31%" style="white-space: normal; padding: 0px;"><label> 
			<%if(serviceName != null) {%>
						<%=serviceName%>
			<%}%> 
			</label>
		</td>
	</tr>
</table>
		
		<%}}		
%>
		
		

<script type="text/javascript">
	
	function addParamToUpdateLink(serviceName,serviceOptionName,stIndex)
	{
		var url='<%=updateURL%>';
		url=url.replace("serviceName",serviceName);
		url=url.replace("serviceOptionName",serviceOptionName);
		url=url.replace("SERVICETRANSACTION_INDEX",stIndex);
		modalPopup('Update Services',url,"500","400");
		return url;
	}
	
	function addParamToCancelLink(serviceName,serviceOptionName,stIndex)
	{
		var url='<%=cancelURL%>';
		url=url.replace("serviceName",serviceName);
		url=url.replace("serviceOptionName",serviceOptionName);
		url=url.replace("SERVICETRANSACTION_INDEX",stIndex);
		modalPopup('Cancel Services',url,"500","400");
		return url;
	}

</script>

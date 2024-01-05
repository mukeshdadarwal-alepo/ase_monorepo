<html>
	<jsp:directive.page import="org.apache.commons.lang.StringUtils"/>
	<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
	<jsp:directive.page import="com.liferay.portlet.PortletURLImpl"/>
	<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
	<jsp:directive.page import="com.liferay.portal.service.LayoutLocalServiceUtil"/>
	<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>	
	<jsp:directive.page import="com.alepo.delegate.handler.DelegateContext"/>
	<jsp:directive.page import="com.alepo.delegate.handler.DelegateHandler"/>
	<jsp:directive.page import="com.alepo.delegate.handler.DelegateResponse"/>
	<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>
	<jsp:directive.page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"/>
	<jsp:directive.page import="com.alepo.product.ase.service.ServiceOptionsLocalServiceUtil"/>
	<jsp:directive.page import="com.alepo.product.ase.service.ServicesTransactionsLocalServiceUtil"/>
	<jsp:directive.page import="com.alepo.product.ase.model.ServicesTransactions"/>
    <jsp:directive.page import="com.alepo.product.ase.model.ServiceOptions"/>
    <jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil"/>
    <jsp:directive.page import="com.alepo.constants.FeesTypeGLCodeConstant" />
	<jsp:directive.page import="java.io.*"/>
	<%@include file="../init.jsp"%>
<%
    Log logger = LogFactoryUtil.getLog("com.alepo.contractServicelist_jsp");
    
    String planIndex = request.getParameter("planIndex");
    String subscriberIndex = request.getParameter("subscriberIndex");
    String contractIndex = request.getParameter("contractIndex");
    
    DelegateContext purchaseContractContext = new DelegateContext();
    purchaseContractContext.setOperationCode("purchaseContractDetails");
    purchaseContractContext.setValue("planIndex", planIndex);
    purchaseContractContext.setValue("subscriberIndex", subscriberIndex);
    purchaseContractContext.setValue("contractIndex", contractIndex);
    
    try
    {
        Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
        String currencySymbol = constantsMap.get("CurrencySymbol");
        DelegateResponse purchaseContractResponse = DelegateHandler.getInstance().process(purchaseContractContext);
        List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
        if (purchaseContractResponse.getStatusCode() == 0 && purchaseContractResponse.getKeyparamMap().size() != 0)
        {
            Map<String, Object> responseMap = new HashMap<String, Object>();
            responseMap = purchaseContractResponse.getKeyparamMap();
            if (responseMap.containsKey("rowMap"))
            {
                Map<String, String>[] rowMap = (Map<String, String>[]) responseMap.get("rowMap");
                List<ServicesTransactions> availableServicesList = ServicesTransactionsLocalServiceUtil
                        .getActiveServiceTransactionsOfSubscriber(GetterUtil.getLong(String.valueOf(subscriberIndex)),
                                GetterUtil.getLong(String.valueOf(planIndex)));
                logger.debug("Number of active services : " + availableServicesList.size());
                for (ServicesTransactions servicesTransactions : availableServicesList)
                {
                    Map<String, String> parameterMap = new ConcurrentHashMap<String, String>();
                    String serviceOptionName = ServiceOptionsLocalServiceUtil
                            .getServiceOptions(GetterUtil.getLong(String.valueOf(servicesTransactions.getServiceOptionIndex())))
                            .getServiceOptionName();
                    String serviceName = ServicesLocalServiceUtil
                            .getServices(GetterUtil.getLong(String.valueOf(servicesTransactions.getServiceIndex()))).getServiceName();
                    for (int i = 0; i < rowMap.length; i++)
                    {
                        Map<String, String> tempMap = rowMap[i];
                        if (servicesTransactions.getServiceOptionIndex() == GetterUtil.getInteger(tempMap.get("serviceoptionindex"), 0))
                        {
                            String feeAmount = currencySymbol + " " + tempMap.get("feeamount");
                            int glcode = GetterUtil.getInteger(tempMap.get("glcode"), 0);
                            
                            if (glcode == FeesTypeGLCodeConstant.SERVICE_PERIOD_FEE)
                            {
                                parameterMap.put("periodFee", feeAmount);
                            }
                            else if (glcode == FeesTypeGLCodeConstant.SERVICE_SETUP_FEE)
                            {
                                parameterMap.put("setupFee", feeAmount);
                            }
                            else if (glcode == FeesTypeGLCodeConstant.DEPOSIT_FEE)
                            {
                                parameterMap.put("depositFee", feeAmount);
                            }
                            else if (glcode == FeesTypeGLCodeConstant.FIXED_TERMINATION_FEE)
                            {
                                parameterMap.put("fixedTerminationFee", feeAmount);
                            }
                        }
                    }
                    if (parameterMap.size() > 0)
                    {
                        parameterMap.put("serviceTransactionIndexVal", String.valueOf(servicesTransactions.getServiceTransactionIndex()));
                        parameterMap.put("serviceOptionIndexVal", String.valueOf(servicesTransactions.getServiceOptionIndex()));
                        parameterMap.put("serviceIndexVal", String.valueOf(servicesTransactions.getServiceIndex()));
                        parameterMap.put("contractIndex", String.valueOf(contractIndex));
                        parameterMap.put("serviceOptionNameVal", serviceOptionName);
                        parameterMap.put("serviceNameVal", serviceName);
                        String contractFee = currencySymbol + " 0.0";
                        if(!parameterMap.containsKey("periodFee"))
                        {
                            parameterMap.put("periodFee", contractFee);
                        }
                        if(!parameterMap.containsKey("setupFee"))
                        {
                            parameterMap.put("setupFee", contractFee);
                        }
                        if(!parameterMap.containsKey("depositFee"))
                        {
                            parameterMap.put("depositFee", contractFee);
                        }
                        mapObj.add(parameterMap);
                    }
                }
            }
        }
        logger.debug("Contract service list : =====" + mapObj);
        request.setAttribute("contractServiceList", mapObj);
    }
    catch (Exception e)
    {
        logger.error("Fail to fetch service list for selected contract : " + e);
    }
%>
<div id="service-renderer">
	<table width='100%' class='taglib-search-iterator'>
		<thead>
			<alepo-core:tr class='header'>
				<th width="5%"><!-- <liferay-ui:message key="SELECT_OFFER" /> --></th>
				<th width="50%"><liferay-ui:message key="SERVICES" /></th>
				<th width="15%"><liferay-ui:message key="PERIOD_FEES" /></th>
				<th width="15%"><liferay-ui:message key="SETUP_FEES" /></th>
				<th width="15%"><liferay-ui:message key="DEPOSIT_FEES" /></th>
			</alepo-core:tr>
		</thead>
		<tbody>
			<c:forEach items="${contractServiceList}" var="contractServiceObj">
				<alepo-core:tr class='contractSubHeader'>
					<alepo-core:td width="5%"><input style='display: none' type="text"  value="${contractServiceObj.serviceNameVal}"></alepo-core:td>
					<alepo-core:td width="50%"><span id="service_${contractServiceObj.serviceIndexVal}"  name="serviceName">${contractServiceObj.serviceNameVal}</span></alepo-core:td>
					<alepo-core:td width="45%" colspan="3"><span style='display: none' >${contractServiceObj.serviceName}</span></alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr>
					<alepo-core:td width="5%"><input style='display: none' type="radio" id="serviceTransactionIndex_${contractServiceObj.serviceTransactionIndexVal}" name="serviceTransactionIndex" value="${contractServiceObj.serviceTransactionIndexVal}"></alepo-core:td>
					<alepo-core:td width="50%">
						<span id="serviceOption_${contractServiceObj.serviceOptionIndexVal}" name="serviceOptionName">${contractServiceObj.serviceOptionNameVal}</span>
					</alepo-core:td>
					<alepo-core:td width="15%">
						<span id="periodFee_${contractServiceObj.serviceTransactionIndexVal}">${contractServiceObj.periodFee}</span>
					</alepo-core:td>
					<alepo-core:td width="15%">
						<span id="setupFee_${contractServiceObj.serviceTransactionIndexVal}">${contractServiceObj.setupFee}</span>
					</alepo-core:td>
					<alepo-core:td width="15%">
						<span id="depositFee_${contractServiceObj.serviceTransactionIndexVal}">${contractServiceObj.depositFee} </span>
					</alepo-core:td>
				</alepo-core:tr>
			</c:forEach>
		</tbody>
	</table>
</div>
</html>
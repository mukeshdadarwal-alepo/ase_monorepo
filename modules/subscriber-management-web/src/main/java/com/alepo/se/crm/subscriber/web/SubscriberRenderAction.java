/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.web;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.crm.pc.constants.FeeCategoryConstants;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.subscriber.enums.ServiceState;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.portlet.ActionRequest;
import javax.portlet.PortletException;
import javax.portlet.PortletURL;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.apache.commons.lang.StringUtils;


/**
 * The class SubscriberAction will be used to retrieve the list of subscriber and render
 * it on JSPs. It also converts the request parameters to API compatible parameters.
 */
public class SubscriberRenderAction extends SubscriberAction
{

    Map<String, String> currencyOptionList = ConfUtil.getInstance().getKeyValues("[Supported_Currencies]", "admin.conf");
    DecimalFormat decimalFormat = new DecimalFormat("0.00");


    @Override
    public void renderSpecific(RenderRequest renderRequest, RenderResponse renderResponse) throws IOException, PortletException
    {
        String cmd = renderRequest.getParameter(StringPoolExt.CMD);
        if (StringUtils.isNotEmpty(cmd) && "serviceoptionslist".equalsIgnoreCase(cmd))
        {
            renderServiceOptionsList(renderRequest, renderResponse);
        }
        else if (StringUtils.isNotEmpty(cmd) && "serviceparameterpage".equalsIgnoreCase(cmd))
        {
            renderServiceParameterPage(renderRequest, renderResponse);
        }
        super.renderSpecific(renderRequest, renderResponse);
    }


    public ActionResponseClass processSpecific(ActionRequest actionRequest, PortletURL url, Class<?> entity) throws Exception
    {
        return super.processSpecific(actionRequest, url, entity);
    }


    private void renderServiceParameterPage(RenderRequest renderRequest, RenderResponse renderResponse)
    {
        int serviceIndex = ParamUtil.getInteger(renderRequest, "serviceIndex");
        int serviceOptionIndex = ParamUtil.getInteger(renderRequest, "serviceOptionIndex");
        String serviceOptionElementName = ParamUtil.getString(renderRequest, "serviceOptionElementName", "");
        long subscriberIndex = ParamUtil.getLong(renderRequest, "subscriberIndex", 0);
        List<ServiceParameters> allParametersList;
        try
        {
            // Already purchased services
            List<ServicesTransactions> list = ServicesTransactionsLocalServiceUtil.getServicesTransactions(subscriberIndex, serviceOptionIndex,
                    ServiceState.CANCELLED.getIntValue());
            Map<String, String> parameterValueMap = new ConcurrentHashMap<String, String>();
            boolean serviceAlreadyPurchased = false;
            // serviceOptionIndex
            ServiceOptions serviceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions((long) serviceOptionIndex);
            for (ServicesTransactions servicesTransactions : list)
            {
                serviceAlreadyPurchased = true;
                // code updated to return value separately.
                Map<String, ServiceParameters> serviceParamMap = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOptions);
                for (Object paramKey : serviceParamMap.keySet().toArray())
                {
                    ServiceParameters serviceParameters = serviceParamMap.get(paramKey);
                    if (serviceParameters.getDisplayType() == 4)
                    {
                        logger.info("Ignoring as displayType is hidden for serviceParameter: " + serviceParameters);
                        continue;
                    }
                    if (!StringUtils.isEmpty(serviceParameters.getServiceTransactionColumn()))
                    {
                        String columnName = serviceParameters.getServiceTransactionColumn();
                        String value = UIHelper.getValue(servicesTransactions, columnName);
                        if (parameterValueMap.containsKey(serviceParameters.getParameterName()))
                        {
                            parameterValueMap.put(serviceParameters.getParameterName(),
                                    parameterValueMap.get(serviceParameters.getParameterName()) + "," + value);
                        }
                        else
                        {
                            parameterValueMap.put(serviceParameters.getParameterName(), value);
                        }
                    }
                }
            }
            //
            allParametersList = ServiceParametersLocalServiceUtil.getAllParameters(serviceIndex, serviceOptionIndex);
            StringBuilder bundledInventory = new StringBuilder();
            for (ServiceParameters serviceParameter : allParametersList)
            {
                String defaultValue = serviceParameter.getDefaultValue();
                if (StringUtils.isNotEmpty(serviceParameter.getDefaultValue()) && defaultValue.startsWith("<INV"))
                {
                    defaultValue = defaultValue.replace("<", "");
                    defaultValue = defaultValue.replace(">", "");
                    String[] array = defaultValue.split(":");
                    String bundledInventoryName = array[1];
                    String columnName = array[2];
                    if (StringUtils.isEmpty(bundledInventory.toString()))
                    {
                        bundledInventory.append(bundledInventoryName + "=" + serviceParameter.getParameterName() + ":" + columnName);
                    }
                    else
                    {
                        bundledInventory.append("," + serviceParameter.getParameterName() + ":" + columnName);
                    }
                }
            }
            renderRequest.setAttribute("alreadyPurchasedParameters", parameterValueMap);
            renderRequest.setAttribute("serviceAlreadyPurchased", serviceAlreadyPurchased);
            renderRequest.setAttribute("allParametersList", allParametersList);
            renderRequest.setAttribute("bundledInventory", bundledInventory);
        }
        catch (SystemException | PortalException e)
        {
            logger.error("Exception e" + e.getMessage());
        }
        // return mapping.findForward("ase.addcustomerwizard.serviceparameterpage");
    }


    @SuppressWarnings("unchecked")
    private void renderServiceOptionsList(RenderRequest renderRequest, RenderResponse renderResponse)
    {
        DelegateResponse delegateResponse = null;
        try
        {
            //
            long subscriberIndex = ParamUtil.getLong(renderRequest, "subscriberIndex", 0);
            long contractIndex = ParamUtil.getLong(renderRequest, "contractIndex", 0);
            //
            DelegateContext context = new DelegateContext();
            context.setOperationCode("getServiceOptionsConfiguration");
            context.putHTTPParameterMap(renderRequest.getParameterMap());
            //
            delegateResponse = DelegateHandler.getInstance().process(context);
            if (delegateResponse.getStatusCode() == 0)
            {
                //
                Map<String, List<ServiceOptionConf>> serviceOptionListMap = new LinkedHashMap<>();
                List<ServiceOptionConf> serviceOptionList = new ArrayList<ServiceOptionConf>();
                Map<String, Object> responseMap = delegateResponse.getKeyparamMap();
                if (responseMap.containsKey("rowMap"))
                {
                    Map<String, String>[] maps = (Map<String, String>[]) responseMap.get("rowMap");
                    String oldSubscriptionType = StringPool.BLANK;
                    for (int i = 0; i < maps.length; i++)
                    {
                        Map<String, String> tempMap = maps[i];
                        //
                        String newSubscriptionType = GetterUtil.get(tempMap.get("subscriptionType"), "");
                        //
                        if (!oldSubscriptionType.equalsIgnoreCase(newSubscriptionType))
                        {
                            if (!serviceOptionList.isEmpty())
                            {
                                serviceOptionListMap.put(oldSubscriptionType, serviceOptionList);
                            }
                            serviceOptionList = new ArrayList<ServiceOptionConf>();
                        }
                        //
                        ServiceOptionConf serviceOptionConf = createServiceInstance(tempMap, subscriberIndex, contractIndex);
                        if (serviceOptionConf.getAvailableCount() > 0)
                        {
                            serviceOptionList.add(serviceOptionConf);
                        }
                        oldSubscriptionType = newSubscriptionType;
                    }
                    if (!serviceOptionList.isEmpty())
                    {
                        serviceOptionListMap.put(oldSubscriptionType, serviceOptionList);
                    }
                }
                renderRequest.setAttribute("serviceOptionListMap", serviceOptionListMap);
            }
            else
            {
                logger.error("Exception : " + delegateResponse.getStatusMessage());
                // return mapping.findForward("ase.addcustomerwizard.serviceoptionslist");
            }
        }
        catch (RuntimeException e)
        {
            logger.error("Exception :" + delegateResponse.getStatusMessage());
            // return mapping.findForward("ase.addcustomerwizard.serviceoptionslist");
        }
        // return mapping.findForward("ase.addcustomerwizard.serviceoptionslist");
    }


    private ServiceOptionConf createServiceInstance(Map<String, String> tempMap, long subscriberIndex, long contractIndex)
    {
        long serviceOptionIndex = GetterUtil.getLong(tempMap.get("serviceOptionIndex"), 0);
        int purchaseCount = GetterUtil.getInteger(tempMap.get("purchaseCount"), 0);
        //
        ServiceOptionConf serviceOptionConf = new ServiceOptionConf();
        serviceOptionConf.setServiceName(GetterUtil.get(tempMap.get("serviceName"), ""));
        serviceOptionConf.setServiceDisplayName(GetterUtil.get(tempMap.get("serviceDisplayName"), ""));
        serviceOptionConf.setServiceIndex(GetterUtil.getLong(tempMap.get("serviceIndex"), 0));
        serviceOptionConf.setServiceOptionName(GetterUtil.get(tempMap.get("serviceOptionName"), ""));
        serviceOptionConf.setServiceOptionDisplayName(GetterUtil.get(tempMap.get("serviceOptionDisplayName"), ""));
        serviceOptionConf.setServiceOptionIndex(serviceOptionIndex);
        serviceOptionConf.setDescription(GetterUtil.get(tempMap.get("description"), ""));
        serviceOptionConf.setSetupFeeInstalmentPeriod(GetterUtil.get(tempMap.get("setupFeeInstalmentPeriod"), ""));
        serviceOptionConf.setSubscriptionType(GetterUtil.get(tempMap.get("subscriptionType"), ""));
        serviceOptionConf.setServiceOptionCurrency(currencyOptionList.get(GetterUtil.get(tempMap.get("currency"), "")));
        serviceOptionConf.setPurchaseOption(GetterUtil.getInteger(tempMap.get("purchaseOption"), 0));
        serviceOptionConf.setPurchaseCount(purchaseCount);
        serviceOptionConf.setAvailableCount(getAvailableCount(purchaseCount, subscriberIndex, serviceOptionIndex));
        serviceOptionConf.setAutorenew("");
        serviceOptionConf.setValidity("");
        serviceOptionConf.setEnableWebCancel("");
        // Setting fees
        serviceOptionConf.setServiceOptionDeposit(tempMap.getOrDefault(FeeCategoryConstants.getNameForFeeCategory(3), ""));
        serviceOptionConf.setSetupFees(tempMap.getOrDefault(FeeCategoryConstants.getNameForFeeCategory(2), ""));
        serviceOptionConf.setPeriodFees(tempMap.getOrDefault(FeeCategoryConstants.getNameForFeeCategory(1), ""));
        return serviceOptionConf;
    }


    private int getAvailableCount(int purchaseCount, long subscriberIndex, long serviceOptionIndex)
    {
        int availableCount = purchaseCount;
        if (subscriberIndex > 0)
        {
            try
            {
                List<ServicesTransactions> servicesTransactions = ServicesTransactionsLocalServiceUtil.getServicesTransactions(subscriberIndex,
                        (int) serviceOptionIndex, ServiceState.CANCELLED.getIntValue());
                availableCount = purchaseCount - servicesTransactions.size();
            }
            catch (SystemException e)
            {
                logger.warn("Unable to calculate available count");
            }
        }
        return availableCount;
    }
}
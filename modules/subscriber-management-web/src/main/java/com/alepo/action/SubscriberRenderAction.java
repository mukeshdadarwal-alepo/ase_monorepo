/*
 * Alepo Copyright
 */
package com.alepo.action;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.portlet.PortletConfig;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.apache.commons.lang.StringUtils;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.alepo.constants.FeesTypeGLCodeConstant;
import com.alepo.constants.ServiceState;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateHandler;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.product.ase.model.ServiceOptionContractFees;
import com.alepo.product.ase.model.ServiceOptions;
import com.alepo.product.ase.model.ServiceOptionsFees;
import com.alepo.product.ase.model.ServiceParameters;
import com.alepo.product.ase.model.ServicesTransactions;
import com.alepo.product.ase.service.ServiceOptionContractFeesLocalServiceUtil;
import com.alepo.product.ase.service.ServiceOptionsFeesLocalServiceUtil;
import com.alepo.product.ase.service.ServiceOptionsLocalServiceUtil;
import com.alepo.product.ase.service.ServiceParametersLocalServiceUtil;
import com.alepo.product.ase.service.ServicesLocalServiceUtil;
import com.alepo.product.ase.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.util.StringPoolExt;
import com.alepo.utils.UIHelper;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.StringPool;


// TODO: Auto-generated Javadoc
/**
 * The class SubscriberAction will be used to retrieve the list of subscriber and render
 * it on JSPs. It also converts the request parameters to API compatible parameters.
 */
public class SubscriberRenderAction extends GenericAction
{

    Map<String, String> currencyOptionList = ConfUtil.getInstance().getKeyValues("[Supported_Currencies]", "admin.conf");
    DecimalFormat decimalFormat = new DecimalFormat("0.00");


    @Override
    public ActionForward renderSpecific(ActionMapping mapping, ActionForm form, PortletConfig config, RenderRequest renderRequest,
            RenderResponse renderResponse)
    {
        String cmd = renderRequest.getParameter(StringPoolExt.CMD);
        if (StringUtils.isNotEmpty(cmd) && "serviceoptionslist".equalsIgnoreCase(cmd))
        {
            return renderServiceOptionsList(mapping, form, config, renderRequest, renderResponse);
        }
        else if (StringUtils.isNotEmpty(cmd) && "serviceparameterpage".equalsIgnoreCase(cmd))
        {
            return renderServiceParameterPage(mapping, form, config, renderRequest, renderResponse);
        }
        else
        {
            return super.renderSpecific(mapping, form, config, renderRequest, renderResponse);
        }
    }


    private ActionForward renderServiceParameterPage(ActionMapping mapping, ActionForm form, PortletConfig config, RenderRequest renderRequest,
            RenderResponse renderResponse)
    {
        // TODO Auto-generated method stub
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
        return mapping.findForward("ase.addcustomerwizard.serviceparameterpage");
    }


    @SuppressWarnings("unchecked")
    private ActionForward renderServiceOptionsList(ActionMapping mapping, ActionForm form, PortletConfig config, RenderRequest renderRequest,
            RenderResponse renderResponse)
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
                return mapping.findForward("ase.addcustomerwizard.serviceoptionslist");
            }
        }
        catch (RuntimeException e)
        {
            logger.error("Exception :" + delegateResponse.getStatusMessage());
            return mapping.findForward("ase.addcustomerwizard.serviceoptionslist");
        }
        return mapping.findForward("ase.addcustomerwizard.serviceoptionslist");
    }


    private ServiceOptionConf createServiceInstance(Map<String, String> tempMap, long subscriberIndex, long contractIndex)
    {
        long serviceOptionIndex = GetterUtil.getLong(tempMap.get("serviceOptionIndex"), 0);
        int purchaseCount = GetterUtil.getInteger(tempMap.get("purchaseCount"), 0);
        //
        ServiceOptionConf serviceOptionConf = new ServiceOptionConf();
        serviceOptionConf.setServiceName(GetterUtil.get(tempMap.get("serviceName"), ""));
        serviceOptionConf.setServiceDisplayName(GetterUtil.get(tempMap.get("serviceDisplayName"),""));
        serviceOptionConf.setServiceIndex(GetterUtil.getLong(tempMap.get("serviceIndex"), 0));
        serviceOptionConf.setServiceOptionName(GetterUtil.get(tempMap.get("serviceOptionName"), ""));
        serviceOptionConf.setServiceOptionDisplayName(GetterUtil.get(tempMap.get("serviceOptionDisplayName"),""));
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
        serviceOptionConf.setServiceOptionDeposit(getServiceOptionFeeByType(serviceOptionIndex, contractIndex, FeesTypeGLCodeConstant.DEPOSIT_FEE));
        serviceOptionConf.setSetupFees(getServiceOptionFeeByType(serviceOptionIndex, contractIndex, FeesTypeGLCodeConstant.SERVICE_SETUP_FEE));
        serviceOptionConf.setPeriodFees(getServiceOptionFeeByType(serviceOptionIndex, contractIndex, FeesTypeGLCodeConstant.SERVICE_PERIOD_FEE));
        return serviceOptionConf;
    }


    private float getServiceOptionFeeByType(long serviceOptionIndex, long contractIndex, int feeType)
    {
        float optionDeposit = 0;
        try
        {
            ServiceOptionContractFees contractSpecificFee = null;
            ServiceOptionsFees depositFee = ServiceOptionsFeesLocalServiceUtil.findByServiceOptionAndFeeTypeGLCode(new Long(serviceOptionIndex),
                    feeType);
            if (contractIndex != 0)
            {
                contractSpecificFee = ServiceOptionContractFeesLocalServiceUtil.findByContractSpecificFee(serviceOptionIndex, feeType, contractIndex);
            }
            if (contractSpecificFee != null)
            {
                optionDeposit = (float) contractSpecificFee.getFeeAmount();
            }
            else if (depositFee != null)
            {
                optionDeposit = (float) depositFee.getFeeAmount();
            }
        }
        catch (SystemException e)
        {
            optionDeposit = 0;
        }
        return optionDeposit;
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

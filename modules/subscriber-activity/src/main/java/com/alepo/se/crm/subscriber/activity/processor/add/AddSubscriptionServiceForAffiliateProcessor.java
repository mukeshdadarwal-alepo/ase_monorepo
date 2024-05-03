package com.alepo.se.crm.subscriber.activity.processor.add;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.action.utils.ServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * This class Adds required parameters needed to add subscribers.
 * 
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class AddSubscriptionServiceForAffiliateProcessor extends RequestProcessorAbstract
{

    private static final Log logger = LogFactoryUtil.getLog(AddSubscriptionServiceForAffiliateProcessor.class);
    /** The Constant SERVICE_PREFIX. */
    private static final String SERVICE_PREFIX = "service_";


    public AddSubscriptionServiceForAffiliateProcessor() throws Exception
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        if (!ctx.containsKey(("serviceoptions")))
        {
            List<String> serviceOptionsArray = new ArrayList<>();
            Map<String, Object> ctxRequestMap = ctx.getKeyparamMap();
            try
            {
                if (MapUtils.isNotEmpty(ctxRequestMap))
                {
                    for (Entry<String, Object> entry : ctxRequestMap.entrySet())
                    {
                        if (containsServiceName(entry))
                        {
                            String serviceName = entry.getKey().replace(SERVICE_PREFIX, "");
                            String serviceOptionName = ContextHelperUtil.getString(entry.getValue());
                            ServiceOptions serviceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceName, serviceOptionName);
                            long serviceIndex = serviceOptions.getServiceIndex();
                            long serviceOptionIndex = serviceOptions.getServiceOptionIndex();
                            long purchaceCount = serviceOptions.getPurchaseCount();
                            String parameterString = ctx.getStringValue(serviceName + "_parameters");
                            String[] keyValuePairs = parameterString.split(";");
                            HashMap<String, String> keyValueMap = new HashMap<>();
                            for (String pair : keyValuePairs)
                            {
                                String[] entryArray = pair.split("=");
                                keyValueMap.put(entryArray[0], entryArray[1]);
                                ctx.setValue("parameterName_" + serviceIndex + "_" + serviceOptionIndex + "_" + purchaceCount, entryArray[0]);
                                ctx.setValue("parameterValue_" + serviceIndex + "_" + serviceOptionIndex + "_" + purchaceCount + "_" + entryArray[0],
                                        entryArray[1]);
                            }
                            serviceOptionsArray.add(serviceIndex + "_" + serviceOptionIndex + "_" + purchaceCount);
                        }
                    }
                    String serviceOptionsString = String.join(",", serviceOptionsArray);
                    logger.info("Service Options String : " + serviceOptionsString);
                    if (!serviceOptionsString.equals(""))
                    {
                        ctx.setValue("serviceoptions", serviceOptionsString);
                    }
                }
            }
            catch (Exception e)
            {
                logger.error("Error while adding service options for affiliate", e);
            }
        }
        DelegateResponse response = getNewResponseObject();
        try
        {
            ServiceUtil.convertServiceParametersForAddSubscriber(ctx);
            updateAffiliateWithServiceIdentifier(ctx);
        }
        catch (AlepoCustomException e)
        {
            logger_.info(e.getMessage());
        }
        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        return response;
    }


    /**
     * Checks whether the object contains service.
     * 
     * @param entry the entry
     * @return true, if successful
     */
    private static boolean containsServiceName(Entry<String, Object> entry)
    {
        String key = entry.getKey();
        if (StringUtils.isNotEmpty(key) && key.toLowerCase(Locale.getDefault()).startsWith(SERVICE_PREFIX))
        {
            return true;
        }
        return false;
    }


    private void updateAffiliateWithServiceIdentifier(DelegateContext ctx) throws AlepoCustomException
    {
        try
        {
            if (ctx.getValue("serviceOptions") != null)
            {
                String[] serviceOptions = GetterUtil.getString((String) ctx.getValue("serviceOptions")).split(StringPool.COMMA, -1);
                for (String serviceOptionInstance : serviceOptions)
                {
                    long serviceOptionIndex = Long.parseLong(serviceOptionInstance.split("_")[1]);
                    ServiceOptions serviceOptionsObject = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceOptionIndex);
                    if (ctx.containsKey(serviceOptionsObject.getServiceName() + "_parameters")
                            && null != (ctx.getValue(serviceOptionsObject.getServiceName() + "_parameters")))
                    {
                        String parameters = String.valueOf(ctx.getValue(serviceOptionsObject.getServiceName() + "_parameters"));
                        logger.debug("Affiliate Service Parameters are : " + parameters);
                        Affiliates affiliateObj = AffiliatesLocalServiceUtil.getAffiliates(String.valueOf(ctx.getValue("affiliateName")));
                        String identifier = null;
                        if (affiliateObj != null && parameters != null && StringUtils.isNotBlank(parameters))
                        {
                            List<String> parameterList = Arrays.asList(parameters.toString().split(";"));
                            for (String str : parameterList)
                            {
                                String[] strArray = str.split(StringPool.EQUAL);
                                if ("MSISDN".equalsIgnoreCase(strArray[0]))
                                {
                                    if ((strArray.length == 2) && StringUtils.isNotBlank(strArray[1]))
                                    {
                                        identifier = strArray[1];
                                    }
                                    else
                                    {
                                        logger.info("Affiliate service identifier (MSISDN) is found, but value is EMPTY.");
                                    }
                                    break;
                                }
                            }
                            if (StringUtils.isNotBlank(identifier))
                            {
                                logger.info("Affiliate service identifier MSISDN found. [" + identifier + "]");
                                affiliateObj.setServiceIdentifier(identifier.trim());
                                AffiliatesLocalServiceUtil.updateAffiliates(affiliateObj);
                            }
                            else
                            {
                                logger.info("Affiliate service identifier (MSISDN) is not found.");
                            }
                        }
                    }
                }
            }
            else
            {
                logger.info("No service option found for Affiliate.");
            }
        }
        catch (PortalException | SystemException e)
        {
            logger.debug(e.getCause());
            logger.error(e.getMessage());
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberManagementErrorKeys.KEY_INVALID_SERVICE_REQUEST, e);
        }
    }
}

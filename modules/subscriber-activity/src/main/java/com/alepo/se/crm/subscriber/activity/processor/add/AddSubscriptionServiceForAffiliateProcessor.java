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
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang.StringUtils;


/**
 * This class Adds required parameters needed to add subscribers.
 * 
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class AddSubscriptionServiceForAffiliateProcessor extends RequestProcessorAbstract
{

    private static final Log logger = LogFactoryUtil.getLog(AddSubscriptionServiceForAffiliateProcessor.class);


    public AddSubscriptionServiceForAffiliateProcessor() throws Exception
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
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

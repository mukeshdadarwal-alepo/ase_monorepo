/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import java.util.List;

import org.apache.commons.lang.StringUtils;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.ServicesTransactions;
import com.alepo.product.ase.model.SubscriptionIdentifier;
import com.alepo.product.ase.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.product.ase.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.product.ase.service.impl.ServicesTransactionsLocalServiceImpl;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.processor.SubscriberUtil;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.SystemException;


// TODO: Auto-generated Javadoc
/**
 * The class FetchSubscriberProcessor extends a request processor class to fetch the
 * subscriber details.
 */
public class ValidateSubscriberExpressPayProcessor extends RequestProcessor
{

    /**
     * Instantiates and fetches a new subscriber processor.
     *
     * @throws Exception the exception
     */
    public ValidateSubscriberExpressPayProcessor() throws Exception
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        return fetchSubscriberDetails(ctx);
    }


    /**
     * Fetches the subscriber details.
     *
     * @param ctx the ctx
     * @return the delegate response
     */
    private DelegateResponse fetchSubscriberDetails(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        DelegateResponse subscriberIdResponse = new DelegateResponse();
        DelegateResponse msisdnResponse = new DelegateResponse();
        if ((!ctx.containsKey("subscriberId")) && (!ctx.containsKey("msisdn")))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "subscriberId/msisdn");
            return response;
        }
        else
        {
            subscriberIdResponse.setStatusKey("0", BasicErrorCodes.KEY_SUCCESS);
            msisdnResponse.setStatusKey("0", BasicErrorCodes.KEY_SUCCESS);
        }
        if (ctx.containsKey("subscriberId") && (!StringUtils.isEmpty((String) ctx.getValue("subscriberId"))))
        {
            subscriberIdResponse = SubscriberUtil.addSubscriberInContext(ctx);
        }
        if (ctx.containsKey("msisdn") && (!StringUtils.isEmpty((String) ctx.getValue("msisdn"))))
        {
            SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                    .getSubscriptionIdentifierByIdentifierKeyAndValue("msisdn", (String) ctx.getValue("msisdn"));
            if (subscriptionIdentifier != null)
            {
                ctx.setValue("subscriberIndex", subscriptionIdentifier.getSubscriberIndex());
                msisdnResponse = SubscriberUtil.addSubscriberInContext(ctx);
            }
            else
            {
                msisdnResponse.setStatusKey("0", BasicErrorCodes.KEY_RECORD_NOT_FOUND);
            }
        }
        if (subscriberIdResponse.getStatusCode() == 0)
        {
            if (msisdnResponse.getStatusCode() == 0)
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
            }
            else
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
            }
        }
        else
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        return response;
    }
}

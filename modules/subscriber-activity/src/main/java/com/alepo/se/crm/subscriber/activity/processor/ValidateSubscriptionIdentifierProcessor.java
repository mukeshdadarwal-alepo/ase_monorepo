/*
 * Alepo Copyright
 */
package com.alepo.delegate.processor.subscriber;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.BasicErrorCodes;
import com.alepo.delegate.processor.base.RequestProcessor;
import com.alepo.delegate.processor.base.SubscriberActivityErrorKeys;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.model.SubscriptionIdentifier;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.product.ase.service.SubscriptionIdentifierLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;


// TODO: Auto-generated Javadoc
/**
 * The class FetchSubscriberProcessor extends a request processor class to fetch the
 * subscriber details.
 */
public class ValidateSubscriptionIdentifierProcessor extends RequestProcessor
{

    /**
     * Instantiates and fetches a new subscriber processor.
     *
     * @throws Exception the exception
     */
    public ValidateSubscriptionIdentifierProcessor() throws Exception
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
        return ValidateSubscriptionIdentifierProcessor(ctx);
    }


    /**
     * Fetches the subscriber details.
     *
     * @param ctx the ctx
     * @return the delegate response
     */
    private DelegateResponse ValidateSubscriptionIdentifierProcessor(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        if (ctx.containsKey("identifierName") && ctx.containsKey("identifierVal"))
        {
            try
            {
                SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                        .getSubscriptionIdentifierByIdentifierKeyAndValue(ctx.getStringValue("identifierName"), ctx.getStringValue("identifierVal"));
                if (null == subscriptionIdentifier)
                {
                    response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_INVENTORY_ISSUE, ctx.getStringValue("identifierName"));
                    return response;
                }
                Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriptionIdentifier.getSubscriberIndex());
                ctx.setValue("subscriberId", subscriber.getSubscriberId());
            }
            catch (Exception e)
            {
                logger_.info(e.getMessage());
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_INVENTORY_ISSUE, ctx.getStringValue("identifierName"));
            }
        }
        return response;
    }
}

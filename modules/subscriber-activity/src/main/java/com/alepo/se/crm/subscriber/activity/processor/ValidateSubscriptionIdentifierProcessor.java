/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class FetchSubscriberProcessor extends a request processor class to fetch the
 * subscriber details.
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateSubscriptionIdentifierProcessor extends RequestProcessorAbstract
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

package com.alepo.se.crm.subscriber.activity.processor.subscriptions;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Subscriptions;
import com.alepo.product.ase.service.SubscriptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.SystemException;


/**
 * The class FetchSubscriptionsUsingIdentifiers is used to fetch subscriptions using identifiers. 
 *   
 */
public class FetchSubscriptionsUsingIdentifiers extends RequestProcessor
{

    public FetchSubscriptionsUsingIdentifiers() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            Subscriptions subscription = SubscriptionsLocalServiceUtil.fetchSubscriptionUsingServiceIdentifier(
                    String.valueOf(ctx.getValue("serviceIdentifierName")), String.valueOf(ctx.getValue("serviceIdentifierValue")));
            response.setValue(Subscriptions.class.getCanonicalName(), subscription);
            response.setValue("SubscriptionIndex", subscription.getSubscriptionIndex());
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (SystemException e)
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILD_TO_FETCH_SUBSCRIPTIONS,
                    String.valueOf(ctx.getValue("serviceIdentifierName")) + "=" + String.valueOf(ctx.getValue("serviceIdentifierValue")));
        }
        catch (AlepoRollBackException e)
        {
            response.setStatus(operation, e);
        }
        return response;
    }
}

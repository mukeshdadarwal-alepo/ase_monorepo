package com.alepo.se.crm.subscriber.activity.processor.subscriptions;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.rc.model.Subscriptions;
import com.alepo.se.crm.rc.service.SubscriptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.SystemException;


/**
 * The class FetchSubscriptionsUsingIdentifiers is used to fetch subscriptions using
 * identifiers.
 * 
 */
@Component(service = RequestProcessorAbstract.class)
public class FetchSubscriptionsUsingIdentifiers extends RequestProcessorAbstract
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

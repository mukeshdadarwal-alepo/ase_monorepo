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
 * The FetchSubscriptionsUsingIdentifiers class extends the RequestProcessorAbstract to
 * provide functionality for fetching subscriptions using specific identifiers.
 *
 * This class is designed to handle the retrieval of subscription information from a
 * database or other data source based on given identifiers. It encapsulates the logic
 * necessary to perform this operation and extends RequestProcessorAbstract to utilize
 * common processing features.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class FetchSubscriptionsUsingIdentifiers extends RequestProcessorAbstract
{

    /**
     * Constructor for FetchSubscriptionsUsingIdentifiers.
     *
     * Initializes a new instance of the FetchSubscriptionsUsingIdentifiers class, which
     * is responsible for fetching subscriptions based on identifiers. It may throw an
     * AlepoCustomException if an error occurs during initialization.
     *
     * @throws AlepoCustomException if initialization fails due to custom conditions.
     *
     * @AIGeneratedComment.
     */
    public FetchSubscriptionsUsingIdentifiers() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a delegate request using the provided context.
     *
     * This method is responsible for handling the business logic associated with a
     * delegate request. It operates on the context which contains request data and
     * metadata necessary for processing.
     *
     * @param ctx The delegate context containing request information.
     * @return The response resulting from processing the request.
     *
     * @AIGeneratedComment.
     */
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

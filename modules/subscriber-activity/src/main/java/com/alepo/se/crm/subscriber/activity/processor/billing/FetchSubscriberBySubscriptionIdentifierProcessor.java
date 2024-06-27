package com.alepo.se.crm.subscriber.activity.processor.billing;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;

import org.apache.commons.lang.StringUtils;


/**
 * Handles the processing of fetching subscribers by their subscription identifiers. This
 * class extends the RequestProcessorAbstract to provide specific implementation for
 * processing requests that involve retrieving subscriber details based on subscription
 * identifiers. It defines the necessary methods to facilitate this operation and ensure
 * the correct workflow.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class FetchSubscriberBySubscriptionIdentifierProcessor extends RequestProcessorAbstract
{

    protected final static Log logger = LogFactoryUtil.getLog(FetchSubscriberBySubscriptionIdentifierProcessor.class.getName());


    /**
     * Constructor for FetchSubscriberBySubscriptionIdentifierProcessor. Initializes a new
     * instance of the processor which is responsible for handling requests to fetch
     * subscribers by their subscription identifiers.
     *
     * @throws AlepoCustomException if there is an error during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public FetchSubscriberBySubscriptionIdentifierProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request encapsulated in the delegate context. This method is
     * the entry point for processing requests related to fetching subscribers by
     * subscription identifier. It orchestrates the various steps involved in the
     * retrieval and validation of subscriber data.
     *
     * @param ctx The delegate context containing all necessary data for processing the
     *            request.
     * @return A DelegateResponse indicating the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            response = FetchSubscriberBySubscriptionIdentifier(ctx);
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
        }
        catch (PortalException | SystemException e)
        {
            logger.error("Portal or system Exception occurred while fetching subscriber");
            response.setStatusKey(ctx.getOperationCode(), e.getMessage());
        }
        return response;
    }


    /**
     * Fetches a subscriber based on a subscription identifier from the delegate context.
     * This method is typically called to retrieve subscriber information as part of a
     * larger process that requires subscriber details identified by their subscription.
     *
     * @param ctx The delegate context containing the subscription identifier and other
     *            relevant data.
     * @return A DelegateResponse containing the subscriber information or an appropriate
     *         failure response.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse FetchSubscriberBySubscriptionIdentifier(DelegateContext ctx)
            throws PortalException, SystemException, AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        Subscriber source, destination;
        String gifterSubscriptionIdentifier = ctx.getStringValue("gifterSubscriptionIdentifier");
        if (ctx.containsKey("gifteeSubscriptionIdentifier"))
        {
            String gifteeSubscriptionIdentifier = ctx.getStringValue("gifteeSubscriptionIdentifier");
            destination = getSubscriberByidentifierValue(gifteeSubscriptionIdentifier, "gifteeServiceIdentifierKey", "gifteeServiceIdentifierValue",
                    ctx);
            ctx.setValue("gifteeSubscriberId", destination.getSubscriberId());
            response.setValue("destSubscriberId", destination.getSubscriberId());
            checkActiveState(destination, "Giftee", ctx);
        }
        if (StringUtils.isNotEmpty(gifterSubscriptionIdentifier))
        {
            source = getSubscriberByidentifierValue(gifterSubscriptionIdentifier, "gifterServiceIdentifierKey", "gifterServiceIdentifierValue", ctx);
            ctx.setValue("subscriberId", source.getSubscriberId());
            response.setValue("subscriberId", source.getSubscriberId());
            checkActiveState(source, "Gifter", ctx);
        }
        else
        {
            Subscriber gifterSubscriber = SubscriberLocalServiceUtil.getSubscriber(ctx.getStringValue("subscriberId"));
            List<SubscriptionIdentifier> gifterIdentifierList = SubscriptionIdentifierLocalServiceUtil
                    .getBySubscriberIndex(gifterSubscriber.getSubscriberIndex());
            if (!gifterIdentifierList.isEmpty())
            {
                ctx.setValue("gifterServiceIdentifierKey", gifterIdentifierList.get(0).getIdentifierKey());
                ctx.setValue("gifterServiceIdentifierValue", gifterIdentifierList.get(0).getIdentifierValue());
                ctx.setValue("gifterSubscriptionIdentifier", gifterIdentifierList.get(0).getIdentifierValue());
            }
            else
            {
                logger.info("gifterServiceIdentifierKey and gifterServiceIdentifierValue not available");
            }
            logger.info("gifterServiceIdentifierKey and gifterServiceIdentifierValue not provided");
        }
        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        return response;
    }


    /**
     * Retrieves a subscriber by matching a specific identifier value. This method
     * searches for a subscriber whose attribute, specified by the key, matches the given
     * value. It is utilized to find subscribers based on unique or specific criteria.
     *
     * @param gifteeSubscriptionIdentifier The identifier used to locate the subscription.
     * @param key The key representing the attribute to match against the value.
     * @param value The value to be matched for the specified key.
     * @param ctx The delegate context providing the necessary environment for the
     *            operation.
     * @return The matching subscriber or null if no matching subscriber is found.
     *
     * @AIGeneratedComment.
     */
    private Subscriber getSubscriberByidentifierValue(String gifteeSubscriptionIdentifier, String key, String value, DelegateContext ctx)
            throws PortalException, SystemException, AlepoCustomException
    {
        SubscriptionIdentifier identifier = SubscriptionIdentifierLocalServiceUtil
                .getSubscriptionIdentifierByIdentifierValue(gifteeSubscriptionIdentifier);
        if (identifier != null)
        {
            ctx.setValue(key, identifier.getIdentifierKey());
            ctx.setValue(value, identifier.getIdentifierValue());
            return SubscriberLocalServiceUtil.getSubscriber(identifier.getSubscriberIndex());
        }
        else
        {
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVALID_SERVICEIDENTIFIER);
        }
    }


    /**
     * Checks if the given subscriber is in an active state based on the user type key.
     * This method is used internally to ensure that operations are performed only on
     * subscribers that are active according to the business rules defined by the
     * userTypeKey.
     *
     * @param subscriber The subscriber to check for active state.
     * @param userTypeKey The key representing the user type to determine the active state
     *            criteria.
     * @param ctx The delegate context for additional information required during the
     *            check.
     * @throws AlepoCustomException if the subscriber is not in an active state or if any
     *             other issue occurs.
     *
     * @AIGeneratedComment.
     */
    private static void checkActiveState(Subscriber subscriber, String userTypeKey, DelegateContext ctx) throws AlepoCustomException
    {
        try
        {
            if (!subscriber.getState().equals(SubscriberState.ACTIVE))
            {
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_OPERATION_ONLY_ALLOWED_IN_ACTIVE_STATE, userTypeKey,
                        subscriber.getState().name());
            }
        }
        catch (AlepoRollBackException ae)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ae);
        }
    }
}

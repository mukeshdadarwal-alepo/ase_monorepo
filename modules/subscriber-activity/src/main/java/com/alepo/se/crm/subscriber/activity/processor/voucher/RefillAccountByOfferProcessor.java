package com.alepo.se.crm.subscriber.activity.processor.voucher;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import org.osgi.service.component.annotations.Component;


/**
 * The RefillAccountByOfferProcessor class extends RequestProcessorAbstract to handle the
 * specific business logic of refilling accounts using predefined offers.
 *
 * This class is responsible for interfacing with the billing system to apply offers to
 * subscriber accounts as part of the refill process. It ensures that the offers are
 * applied correctly and that the account statuses are updated accordingly.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class RefillAccountByOfferProcessor extends RequestProcessorAbstract
{

    private static final String SUBSCRIBER_ID_KEY = "subscriberId";
    private static final String SUBSCRIBER_INDEX_KEY = "subscriberIndex";


    /**
     * Constructor for RefillAccountByOfferProcessor. Initializes the processor ready to
     * handle refill requests by offer.
     *
     * @throws AlepoCustomException If an error occurs during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public RefillAccountByOfferProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request encapsulated within the DelegateContext. It
     * orchestrates the overall workflow of refilling an account by an offer.
     *
     * @param context The DelegateContext containing all necessary information to process
     *            the request.
     * @return A DelegateResponse representing the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext context)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            Subscriber subscriber = getSubscriberFromContext(context);
            if (subscriber == null)
            {
                logger_.warn("No subscriber information found in context, cannot perform recharge");
                throw new AlepoCustomException("No subscriber information found, cannot perform recharge");
            }
            String subscriberId = subscriber.getSubscriberId();
            logger_.info("Processing request for Subscriber ID: " + subscriberId);
            if (subscriber.isPrepaid() && !subscriber.fetchWalletBanks().isEmpty())
            {
                context.setValue("MAINWALLETBALANCE", String.valueOf(subscriber.fetchWalletBalance()));
            }
            RefillAccountFacade refillFacade = new RefillAccountFacade(context.getOperationCode());
            response = refillFacade.refillByOfferID(context);
            logger_.info("Refill process completed successfully for Subscriber ID: " + subscriberId);
        }
        catch (AlepoCustomException e)
        {
            logger_.error("Error occurred during refill process: " + e.getErrorMessage());
            response.setStatus(e);
        }
        catch (SystemException | PortalException e)
        {
            logger_.error("Error occurred during refill process: " + e.getMessage());
        }
        return response;
    }


    /**
     * Retrieves the Subscriber object from the provided DelegateContext. This method
     * extracts the subscriber details from the context necessary for processing.
     *
     * @param context The DelegateContext containing subscriber information.
     * @return The Subscriber object extracted from the context.
     * @throws AlepoCustomException If the subscriber cannot be retrieved due to a custom
     *             exception condition.
     * @throws PortalException If a portal-related exception occurs during retrieval.
     *
     * @AIGeneratedComment.
     */
    private Subscriber getSubscriberFromContext(DelegateContext context) throws AlepoCustomException, PortalException
    {
        Subscriber subscriber = null;
        if (context.containsKey(Subscriber.class.getName()))
        {
            subscriber = (Subscriber) context.getValue(Subscriber.class.getName());
        }
        else if (context.containsKey(SUBSCRIBER_ID_KEY))
        {
            subscriber = SubscriberLocalServiceUtil.getSubscriber((String) context.getValue(SUBSCRIBER_ID_KEY));
        }
        else if (context.containsKey(SUBSCRIBER_INDEX_KEY))
        {
            subscriber = SubscriberLocalServiceUtil.getSubscriber((Long) context.getValue(SUBSCRIBER_INDEX_KEY));
        }
        return subscriber;
    }
}

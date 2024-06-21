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
 * The class RefillAccountByOfferProcessor is used to refill the subscriber's account by
 * using offers.
 */
@Component(service = RequestProcessorAbstract.class)
public class RefillAccountByOfferProcessor extends RequestProcessorAbstract
{

    private static final String SUBSCRIBER_ID_KEY = "subscriberId";
    private static final String SUBSCRIBER_INDEX_KEY = "subscriberIndex";


    /**
     * Instantiates a new offer refill account processor.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public RefillAccountByOfferProcessor() throws AlepoCustomException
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
                double updatedWalletBalance = subscriber.fetchWalletBalance();
                context.setValue("MAINWALLETBALANCE", updatedWalletBalance);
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

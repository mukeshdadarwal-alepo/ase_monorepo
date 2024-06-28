package com.alepo.se.crm.subscriber.activity.processor.bonusPoint;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.voucher.RefillAccountFacade;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberRewardPointLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * The ValidateAndRedeemOfferProcessor class extends the RequestProcessorAbstract to
 * provide specific implementations for validating and redeeming offers for subscribers.
 *
 * This class handles the logic required to ensure that subscribers meet the criteria to
 * redeem offers and applies the appropriate benefits to their accounts.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateAndRedeemOfferProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for ValidateAndRedeemOfferProcessor. Initializes a new instance of the
     * processor which is responsible for validating and redeeming offers. It sets up
     * necessary configurations and prepares the processor to handle requests.
     *
     * @throws AlepoCustomException if there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public ValidateAndRedeemOfferProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request based on the delegate context provided. This method
     * serves as an entry point to process requests and is responsible for orchestrating
     * the validation and redemption logic of an offer for a subscriber.
     *
     * @param ctx The delegate context containing all the necessary data for processing
     *            the request.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            response = validateSubscriberPointAndInvokeRefill(ctx);
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_UNABLE_TO_FETCH_SUBSCRIBER_POINT, e.getMessage());
        }
        return response;
    }


    /**
     * Validates the subscriber's points and, if applicable, invokes the refill operation.
     * This method checks if the subscriber has enough points and then performs a refill
     * action. It is intended to be used internally within the class.
     *
     * @param ctx The delegate context containing necessary information for processing.
     * @return A DelegateResponse object with the result of the validation and refill
     *         operation.
     * @throws AlepoCustomException if there is a custom exception defined by Alepo.
     * @throws SystemException if there is a system-level exception encountered during the
     *             operation.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse validateSubscriberPointAndInvokeRefill(DelegateContext ctx) throws AlepoCustomException, SystemException
    {
        DelegateResponse response = getNewResponseObject();
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        long pointCost = GetterUtil.getLong(String.valueOf(ctx.getValue("pointCost")), 0);
        String offerId = String.valueOf(ctx.getValue("offerId"));
        long subsciberRewardPoint = SubscriberRewardPointLocalServiceUtil.getRewardPoint(subscriber.getSubscriberIndex());
        ctx.setValue("skipPayment", "true");
        logger_.info("subscriber have reward point " + subsciberRewardPoint + " request to redeem point " + pointCost + " for offer Name " + offerId);
        if (subsciberRewardPoint >= pointCost)
        {
            RefillAccountFacade facade = new RefillAccountFacade(ctx.getOperationCode());
            response = facade.refillByOfferID(ctx);
        }
        else
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_REQUEST_POINT_IS_MORE_THAN_SUBSCRIBER_HAVE, pointCost + "");
        }
        return response;
    }
}

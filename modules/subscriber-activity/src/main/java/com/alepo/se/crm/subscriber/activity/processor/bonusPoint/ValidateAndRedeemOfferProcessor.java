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
 * The class ValidateAndRedeemOfferProcessor validates the point cost with subscriber's
 * reward points and invokes an API, if success, redeems the subscriber points.
 * 
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateAndRedeemOfferProcessor extends RequestProcessorAbstract
{

    public ValidateAndRedeemOfferProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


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

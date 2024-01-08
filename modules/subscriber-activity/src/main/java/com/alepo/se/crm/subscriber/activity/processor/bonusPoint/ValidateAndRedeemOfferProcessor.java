package com.alepo.se.crm.subscriber.activity.processor.bonusPoint;

import org.apache.commons.lang.StringUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.SubscriberRewardPointLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.voucher.RefillAccountFacade;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * The class ValidateAndRedeemOfferProcessor validates the point cost with subscriber's
 * reward points and invokes an API, if success, redeems the subscriber points.
 * 
 */
public class ValidateAndRedeemOfferProcessor extends RequestProcessor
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

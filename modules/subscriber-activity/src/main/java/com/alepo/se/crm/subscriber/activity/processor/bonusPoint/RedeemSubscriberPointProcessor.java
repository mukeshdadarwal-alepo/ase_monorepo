package com.alepo.se.crm.subscriber.activity.processor.bonusPoint;

import org.apache.commons.lang.StringUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.RewardPointsStatementLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberRewardPointLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringPool;


public class RedeemSubscriberPointProcessor extends RequestProcessor
{

    public RedeemSubscriberPointProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        try
        {
            validateReedemPoints(ctx);
            long pointCost = GetterUtil.getLong(String.valueOf(ctx.getValue("pointCost")));
            String comments = (String) ctx.getValue("comments", "Reward points redemption");
            ctx.setValue("operationComments", comments);
            String[] offerArray = ctx.getStringValue("offerName").split(StringPool.COMMA);
            String offerNmae = StringPool.BLANK;
            if (offerArray.length > 0)
            {
                offerNmae = offerArray[0];
            }
            SubscriberRewardPointLocalServiceUtil.redeemSubscriberPoint(subscriber.getSubscriberIndex(), pointCost);
            RewardPointsStatementLocalServiceUtil.createRewardPointHistory(pointCost, subscriber.getSubscriberIndex(), comments, "Redeemed",
                    offerNmae);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_REDEEM_SUBSCRIBER_POINT, e.getMessage());
        }
        catch (AlepoRollBackException arbExcp)
        {
            logger_.error(arbExcp);
            response.setStatus(operation, arbExcp);
        }
        return response;
    }


    private void validateReedemPoints(DelegateContext ctx) throws AlepoRollBackException
    {
        if (GetterUtil.getLong((String) ctx.getValue("pointCost")) == 0)
        {
            logger_.debug("Validation : Negative OR ZERO reedem point not allowed.");
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_FAIL_TO_ZERO_REEDEM_POINTS_NOT_ALLOWED);
        }
    }
}

package com.alepo.se.crm.subscriber.activity.processor.bonusPoint;

import java.util.List;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.context.ContextHelperUtil;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.SubscriberRewardPoint;
import com.alepo.product.ase.service.RewardPointsStatementLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberRewardPointLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.SystemException;


/**
 * Expire subscriber reward point
 * 
 * @author alepo
 * 
 */
public class ExpireSubscriberRewardPoint extends RequestProcessor
{

    public ExpireSubscriberRewardPoint() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        try
        {
            List<SubscriberRewardPoint> subscribersRewardPoints = SubscriberRewardPointLocalServiceUtil.getExpireRewardPoint(ContextHelperUtil
                    .getContextDate());
            for (SubscriberRewardPoint subscriberRewardPoint : subscribersRewardPoints)
            {
                SubscriberRewardPointLocalServiceUtil.expireSubscriberRewardPoint(subscriberRewardPoint);
                if (subscriberRewardPoint.getRewardPoint() != 0)
                {
                    RewardPointsStatementLocalServiceUtil.createRewardPointHistory(subscriberRewardPoint.getRewardPoint(),
                            subscriberRewardPoint.getSubscriberIndex(), "Expiring subscriber reward point", "Expired",null);
                }
            }
        }
        catch (SystemException e)
        {
            logger_.error("Failed to expire subscriber reward point " + e.getMessage());
            logger_.trace(e);
        }
        return response;
    }
}

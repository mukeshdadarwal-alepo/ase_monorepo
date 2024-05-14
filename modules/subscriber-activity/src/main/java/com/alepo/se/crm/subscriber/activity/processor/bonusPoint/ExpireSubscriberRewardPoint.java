package com.alepo.se.crm.subscriber.activity.processor.bonusPoint;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.SubscriberRewardPoint;
import com.alepo.se.crm.subscriber.service.RewardPointsStatementLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberRewardPointLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;


/**
 * Expire subscriber reward point
 * 
 * @author alepo
 * 
 */
@Component(service = RequestProcessorAbstract.class)
public class ExpireSubscriberRewardPoint extends RequestProcessorAbstract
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
            List<SubscriberRewardPoint> subscribersRewardPoints = SubscriberRewardPointLocalServiceUtil
                    .getExpireRewardPoint(ContextHelperUtil.getContextDate());
            for (SubscriberRewardPoint subscriberRewardPoint : subscribersRewardPoints)
            {
                SubscriberRewardPointLocalServiceUtil.expireSubscriberRewardPoint(subscriberRewardPoint);
                if (subscriberRewardPoint.getRewardPoint() != 0)
                {
                    RewardPointsStatementLocalServiceUtil.createRewardPointHistory(subscriberRewardPoint.getRewardPoint(),
                            subscriberRewardPoint.getSubscriberIndex(), "Expiring subscriber reward point", "Expired", null);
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

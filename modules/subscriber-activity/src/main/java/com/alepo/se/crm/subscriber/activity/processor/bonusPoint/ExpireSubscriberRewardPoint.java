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
 * Handles the expiration of subscriber reward points.
 *
 * This class extends RequestProcessorAbstract to provide an implementation specific to
 * the expiration of reward points for subscribers. It includes methods to process
 * requests, handle business logic, and interact with other system components for the
 * management of reward points.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ExpireSubscriberRewardPoint extends RequestProcessorAbstract
{

    /**
     * Constructor for ExpireSubscriberRewardPoint which initializes the necessary
     * components. This constructor may throw an AlepoCustomException if initialization
     * fails due to system or configuration issues.
     *
     * @throws AlepoCustomException if there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public ExpireSubscriberRewardPoint() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming delegate request and returns a response. This method
     * encapsulates the business logic for handling the specific type of request defined
     * by the context parameter. It is meant to be overridden by subclasses to provide
     * concrete implementation.
     *
     * @param ctx The context of the delegate request containing necessary data.
     * @return The response object representing the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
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

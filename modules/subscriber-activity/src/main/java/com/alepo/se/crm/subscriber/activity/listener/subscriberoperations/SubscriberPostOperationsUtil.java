package com.alepo.se.crm.subscriber.activity.listener.subscriberoperations;

import org.apache.log4j.MDC;

import com.alepo.ase.utils.PipelineOperationsConstants;
import com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateHandlerThreadLocal;
import com.alepo.delegate.handler.Subsystem;
import com.alepo.product.ase.model.Subscriber;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * @author hussain.rana
 *
 */
public class SubscriberPostOperationsUtil implements Runnable
{

    private DelegateContext ctx;
    private static Log logger_ = LogFactoryUtil.getLog(SubscriberPostOperationsUtil.class);


    public SubscriberPostOperationsUtil(DelegateContext context, String requestId)
    {
        this.ctx = context;
        String subscriberIndex = context.getStringValue("subscriberIndex");
        String subscriberId = context.getStringValue("subscriberId");
        MDC.put("subscriberIndex", subscriberIndex);
        MDC.put("subscriberId", subscriberId);
        MDC.put("RequestId", requestId);
        MDC.put("instanceId", Subsystem.INSTANCE_ID);
    }


    @Override
    public void run()
    {
        boolean isAddSub = PipelineOperationsConstants.ADDSUBSCRIBER.equalsIgnoreCase(ctx.getOperationCode());
        boolean isUpdateSub = PipelineOperationsConstants.UPDATEPERSONALDETAILS.equalsIgnoreCase(ctx.getOperationCode())
                || PipelineOperationsConstants.UPDATESUBSCRIBERTAGS.equalsIgnoreCase(ctx.getOperationCode());
        if (isAddSub)
        {
            validateReferralCount();
        }
        if (isAddSub || isUpdateSub)
        {
            updateSubscriberGlobalTags();
        }
    }


    public void updateSubscriberGlobalTags()
    {
        try
        {
            if (ctx.containsKey("tags") && !ctx.containsKey("bulk"))
            {
                SystemConfigurationsLocalServiceUtil.updateSystemGlobalTags(ctx.getStringValue("tags"));
            }
        }
        catch (SystemException e)
        {
            logger_.warn("Failed to update subscriber global tags");
        }
    }


    /**
     * validateReferralCount
     */
    private void validateReferralCount()
    {
        logger_.debug("validating referral count");
        Subscriber newSubscriber = (Subscriber) this.ctx.getValue(Subscriber.class.getName());
        try
        {
            DelegateHandlerThreadLocal.getThreadObect().setContext(this.ctx);
            newSubscriber.validateAndIncreaseReferralCount();
        }
        catch (PortalException | SystemException | AlepoRollBackException e)
        {
            logger_.debug(e.getCause());
        }
    }
}

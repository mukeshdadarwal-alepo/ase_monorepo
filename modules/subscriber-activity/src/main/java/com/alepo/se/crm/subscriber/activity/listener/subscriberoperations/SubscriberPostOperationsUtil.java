package com.alepo.se.crm.subscriber.activity.listener.subscriberoperations;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.pojo.Subsystem;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.apache.log4j.MDC;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import com.alepo.se.crm.subscriber.model.Subscriber;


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

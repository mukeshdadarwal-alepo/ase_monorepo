package com.alepo.se.crm.subscriber.activity.listener.subscriberoperations;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.pojo.Subsystem;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;

import java.util.Optional;


/**
 * Provides utility methods and operations to be performed after subscriber-related
 * actions.
 *
 * This class implements the Runnable interface, allowing it to be executed on a separate
 * thread. It is responsible for performing post-processing tasks such as updating
 * subscriber tags and validating referral limits.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SubscriberPostOperationsUtil implements Runnable
{

    private DelegateContext ctx;
    private static Log logger_ = LogFactoryUtil.getLog(SubscriberPostOperationsUtil.class);
    private long companyId;


    /**
     * Constructs a new SubscriberPostOperationsUtil with the given context and request
     * ID. The context provides necessary information for executing post-operations, while
     * the request ID uniquely identifies the current operation.
     *
     * @param context The delegate context for the operations.
     * @param requestId The unique identifier for the current request.
     *
     * @AIGeneratedComment.
     */
    public SubscriberPostOperationsUtil(DelegateContext context, String requestId, long companyId)
    {
        this.ctx = context;
        String subscriberIndex = context.getStringValue("subscriberIndex");
        String subscriberId = context.getStringValue("subscriberId");
        MDCHelper.put("subscriberIndex", subscriberIndex);
        MDCHelper.put("subscriberId", subscriberId);
        MDCHelper.put("RequestId", requestId);
        MDCHelper.put("instanceId", Subsystem.INSTANCE_ID);
        MDCHelper.put("companyId", Long.toString(companyId));
        Optional.ofNullable(companyId).filter(id -> id > 0).map(CompanyLocalServiceUtil::fetchCompany).map(Company::getWebId)
                .ifPresent(webId -> MDCHelper.put("webId", webId));
        this.companyId = companyId;
    }


    /**
     * The entry point for the thread when this class is used as a Runnable. This method
     * encapsulates the operations to be performed by the thread, including updating
     * global tags and validating referral counts.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        try
        {
            CompanyThreadLocal.setCompanyId(companyId);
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
        finally
        {
            CompanyThreadLocal.setCompanyId(0L);
            this.ctx = null;
        }
    }


    /**
     * Updates the global tags associated with a subscriber. This method retrieves the
     * latest tags from the database or external services and applies them to the
     * subscriber's profile.
     *
     * @AIGeneratedComment.
     */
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
     * Validates the referral count for a subscriber within the system. This method checks
     * if the number of referrals made by a subscriber exceeds the allowed limit and takes
     * appropriate action if necessary.
     *
     * @AIGeneratedComment.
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

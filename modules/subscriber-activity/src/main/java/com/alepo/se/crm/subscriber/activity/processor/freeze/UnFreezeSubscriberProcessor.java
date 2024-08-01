package com.alepo.se.crm.subscriber.activity.processor.freeze;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.FreezeRequests;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.FreezeRequestsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Handles the processing of unfreeze subscriber requests.
 *
 * The UnFreezeSubscriberProcessor class extends the RequestProcessorAbstract and is
 * responsible for coordinating the steps required to unfreeze a subscriber. This includes
 * validating the request, updating the subscriber's status, and ensuring that all
 * necessary post-unfreeze actions are taken.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class UnFreezeSubscriberProcessor extends RequestProcessorAbstract
{

    private static final int UNFREEZE = 2;
    private static final int NONE = 0;
    private static Log logger = LogFactoryUtil.getLog(UnFreezeSubscriberProcessor.class);


    /**
     * Constructs an UnFreezeSubscriberProcessor instance.
     *
     * This constructor initializes the processor that is responsible for handling
     * unfreeze subscriber operations. It may throw an AlepoCustomException if an error
     * occurs during the initialization process.
     *
     * @throws AlepoCustomException if there is an error during processor initialization.
     *
     * @AIGeneratedComment.
     */
    public UnFreezeSubscriberProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the unfreeze subscriber request.
     *
     * This method is the entry point for processing a request to unfreeze a subscriber.
     * It delegates to specific methods to perform the unfreeze operation and returns a
     * DelegateResponse with the outcome of the process.
     *
     * @param ctx The context of the request to be processed.
     * @return A DelegateResponse encapsulating the result of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return unFreezeSubscriber(ctx);
    }


    /**
     * Unfreezes the subscriber based on the context provided.
     *
     * This method handles the logic to unfreeze a subscriber. It is typically called
     * internally and may involve updating subscriber status in the database and
     * performing necessary cleanup tasks. The result of the operation is returned as a
     * DelegateResponse.
     *
     * @param ctx The context containing information necessary to unfreeze the subscriber.
     * @return A DelegateResponse indicating the result of the unfreeze operation.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse unFreezeSubscriber(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String freezeRequestString = String.valueOf(ctx.getValue("freezeRequestIndex"));
        long freezePeriod = 0;
        try
        {
            FreezeRequests freezeRequests = FreezeRequestsLocalServiceUtil.getFreezeRequests(GetterUtil.getLong(freezeRequestString));
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(freezeRequests.getSubscriberIndex());
            FreezeRequests cloneFreezeRequests = (FreezeRequests) freezeRequests.clone();
            ctx.setValue("rollbackFreezeRequests", cloneFreezeRequests);
            cloneFreezeRequests = null;
            if (subscriber.isPrepaid())
            {
                freezePeriod = GetterUtil.getLong(String.valueOf(ctx.getValue("freezePeriod")));
                logger.info("Subscriber is prepaid and unfreeze account interval period is : " + freezePeriod);
                SubscriberLocalServiceUtil.unfreezeSubscriber(subscriber, freezePeriod, true);
                try
                {
                    ctx.setValue("subscriberId", subscriber.getSubscriberId());
                    FreezeSubscriberFacade freezeSubscriberFacade = FreezeSubscriberFacade.getInstance(operation);
                    freezeSubscriberFacade.adjustDataPassValidity(ctx, "deduct-validity", freezePeriod);
                }
                catch (AlepoCustomException e)
                {
                    logger_.error(e);
                    throw new AlepoRollBackException(operation, SubscriberActivityErrorKeys.KEY_UNABLE_TO_ADJUST_DATAPASS_VALIDITY);
                }
            }
            else
            {
                logger.info("Subscriber is postpaid, So unfreeze account");
                SubscriberLocalServiceUtil.unfreezeSubscriber(subscriber, freezePeriod, false);
                // updateUnFreezeOnExpitationDate(subscriber);
            }
            String unFreezeComments = StringPool.BLANK;
            if (ctx.containsKey("unFreezeComments") && ctx.getValue("unFreezeComments") != null)
            {
                unFreezeComments = (String) ctx.getValue("unFreezeComments");
                logger.debug("UnFreeze Comments : " + unFreezeComments);
                freezeRequests.setUnFreezeComments(unFreezeComments);
            }
            if (StringUtils.isBlank(unFreezeComments))
            {
                unFreezeComments = "Unfreeze operation perform by System";
                freezeRequests.setUnFreezeComments(unFreezeComments);
            }
            freezeRequests.setStatus(UNFREEZE);
            freezeRequests.setUnFreezeRequestDate(AjaxHelper.convertStringToDate(AjaxHelper.formatDate(new Date())));
            FreezeRequestsLocalServiceUtil.updateFreezeRequests(freezeRequests);
            logger.info("Freeze request updated with status Unfreeze = 2");
            ctx.setValue("subscriberId", subscriber.getSubscriberId());
            ctx.setValue("freezeAccountPolicyIndex", subscriber.fetchFreezeAccountPolicyIndex());
            ctx.setValue("unFreezeRequestDate", AjaxHelper.formatDate(new Date()));
            ctx.setValue("newObject", SubscriberLocalServiceUtil.getSubscriber(freezeRequests.getSubscriberIndex()));
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (PortalException e)
        {
            logger.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        catch (SystemException e)
        {
            logger.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            logger.error(e);
            response.setStatus(operation, e);
        }
        catch (AlepoCustomException e)
        {
            logger.error(e);
            response.setStatus(operation, e);
        }
        return response;
    }


    /**
     * Updates the subscriber's status to unfrozen upon the expiration date.
     *
     * This method is responsible for changing the subscriber's status from frozen to
     * active when the expiration date of the freeze period is reached. It throws specific
     * exceptions if there are issues within the portal or system level during the update
     * process.
     *
     * @param subscriber The subscriber whose status needs to be updated.
     * @throws PortalException if there is a portal-level exception during the update.
     * @throws SystemException if there is a system-level exception during the update.
     *
     * @AIGeneratedComment.
     */
    private void updateUnFreezeOnExpitationDate(Subscriber subscriber) throws PortalException, SystemException
    {
        SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
        subscriberDetail.setOnExpireAction(NONE);
        SubscriberDetailLocalServiceUtil.updateSubscriberDetail(subscriberDetail);
    }
}

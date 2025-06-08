package com.alepo.se.crm.subscriber.activity.processor.freeze;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.service.FreezeRequestsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang.time.DateUtils;
import org.osgi.service.component.annotations.Component;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import com.alepo.se.crm.subscriber.model.FreezeRequests;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;


/**
 * Handles the initiation of freeze and unfreeze requests for subscribers.
 *
 * This class extends RequestProcessorAbstract and provides the functionality to process
 * freeze and unfreeze requests. It includes methods to check for same-day requests,
 * create freeze requests, update freeze status on expiration, and initialize the request
 * processing.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class InitiateFreezeUnfreezeRequestProcessor extends RequestProcessorAbstract
{

    private static final int PENDING = 0;
    private static final int FREEZE = 5;
    private static Log logger = LogFactoryUtil.getLog(InitiateFreezeUnfreezeRequestProcessor.class);


    /**
     * Constructs an InitiateFreezeUnfreezeRequestProcessor. This constructor initializes
     * the processor with any necessary configuration or resources.
     *
     * @throws AlepoCustomException if an error specific to Alepo systems occurs during
     *             initialization.
     *
     * @AIGeneratedComment.
     */
    public InitiateFreezeUnfreezeRequestProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a delegate request for freezing or unfreezing a subscriber. This method
     * orchestrates the steps involved in processing the freeze/unfreeze request.
     *
     * @param ctx The delegate context containing the request details.
     * @return A DelegateResponse object with the results of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return initFreezeUnfreezeRequest(ctx);
    }


    /**
     * Initializes the freeze or unfreeze request process. This method prepares the
     * necessary response for a freeze or unfreeze action based on the context.
     *
     * @param ctx The delegate context containing information for the request
     *            initialization.
     * @return A DelegateResponse object containing the outcome of the request
     *         initialization.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse initFreezeUnfreezeRequest(DelegateContext ctx)
    {
        boolean isFreezeSubscriber = ctx.getOperationCode().equalsIgnoreCase("FreezeSubscriber");
        boolean isUnFreezeSubscriber = ctx.getOperationCode().equalsIgnoreCase("UnfreezeSubscriber");
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        try
        {
            if (isFreezeSubscriber)
            {
                FreezeRequests freezeRequest = createFreezeRequest(ctx);
                if (freezeRequest != null)
                {
                    if (!subscriber.isPrepaid())
                    {
                        updateFreezeOnExpitationDate(subscriber);
                    }
                    if (checkSameDayRequest(ctx, subscriber) && subscriber.isPrepaid())
                    {
                        FreezeRequests currentFreezeRequests = FreezeRequestsLocalServiceUtil
                                .getSubscriberCurrentYearPendingFreezeRequests(subscriber.getSubscriberIndex()).get(0);
                        logger.info("Freeze NOW request.");
                        logger.debug(currentFreezeRequests.toString());
                        DelegateContext freezeBatch = new DelegateContext();
                        freezeBatch.setValue(Subscriber.class.getName(), subscriber);
                        freezeBatch.setValue("subscriberIndex", String.valueOf(subscriber.getSubscriberIndex()));
                        freezeBatch.setValue("freezeRequestIndex", currentFreezeRequests.getFreezeRequestIndex());
                        freezeBatch.setOperationCode("ScheduledFreezeJob");
                        response = DelegateHandler.getInstance().process(freezeBatch);
                        if (response.getStatusCode() == 0)
                        {
                            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUBSCRIBER_FREEZE_SUCCESS, subscriber.getSubscriberId());
                            ctx.setValue("newObject", SubscriberLocalServiceUtil.getSubscriber(currentFreezeRequests.getSubscriberIndex()));
                        }
                    }
                    else
                    {
                        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUBSCRIBER_FREEZE_REQUEST_SCHEDULE_SUCCESS);
                    }
                }
                else
                {
                    response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED);
                }
                return response;
            }
            else if (isUnFreezeSubscriber)
            {
                List<FreezeRequests> freezeRequestsList = (List<FreezeRequests>) FreezeRequestsLocalServiceUtil
                        .getSubscriberCurrentYearActiveFreezeRequests(subscriber.getSubscriberIndex());
                if (freezeRequestsList != null && !freezeRequestsList.isEmpty())
                {
                    DelegateContext unfreezeBatch = new DelegateContext();
                    FreezeRequests currentFreezeRequests = freezeRequestsList.get(0);
                    if (ctx.containsKey("unFreezeComments") && ctx.getValue("unFreezeComments") != null)
                    {
                        String unFreezeComments = (String) ctx.getValue("unFreezeComments");
                        unfreezeBatch.setValue("unFreezeComments", unFreezeComments);
                    }
                    unfreezeBatch.setValue(Subscriber.class.getName(), subscriber);
                    logger.info("Unfreeze request subscriber Index : " + subscriber.getSubscriberIndex());
                    unfreezeBatch.setValue("subscriberIndex", String.valueOf(subscriber.getSubscriberIndex()));
                    unfreezeBatch.setValue("freezeRequestIndex", currentFreezeRequests.getFreezeRequestIndex());
                    unfreezeBatch.setOperationCode("ScheduledUnfreezeJob");
                    response = DelegateHandler.getInstance().process(unfreezeBatch);
                    if (response.getStatusCode() == 0)
                    {
                        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUBSCRIBER_UNFREEZE_SUCCESS, subscriber.getSubscriberId());
                        ctx.setValue("newObject", SubscriberLocalServiceUtil.getSubscriber(currentFreezeRequests.getSubscriberIndex()));
                    }
                }
                else
                {
                    response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_NO_FREEZE_REQUEST_OF_SUSBSCRIBER);
                    return response;
                }
            }
        }
        catch (AlepoCustomException alepoException)
        {
            logger.error(alepoException.getCause());
            response.setStatus(alepoException);
        }
        catch (PortalException | SystemException e)
        {
            logger.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        return response;
    }


    /**
     * Updates the freeze status of a subscriber on their expiration date. This method is
     * responsible for ensuring that the subscriber's freeze status is updated when the
     * expiration date is reached.
     *
     * @param subscriber The subscriber whose freeze status needs to be updated.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    private void updateFreezeOnExpitationDate(Subscriber subscriber) throws PortalException, SystemException
    {
        SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
        subscriberDetail.setOnExpireAction(FREEZE);
        SubscriberDetailLocalServiceUtil.updateSubscriberDetail(subscriberDetail);
    }


    /**
     * Creates a new freeze request based on the provided delegate context. This method
     * encapsulates the logic for initializing a freeze request object.
     *
     * @param ctx The delegate context with details necessary for creating the freeze
     *            request.
     * @return A new FreezeRequests object representing the freeze request.
     * @throws AlepoCustomException if an error specific to Alepo systems occurs.
     *
     * @AIGeneratedComment.
     */
    private FreezeRequests createFreezeRequest(DelegateContext ctx) throws AlepoCustomException
    {
        FreezeRequests entityImplObj = null;
        FreezeRequests requestImplObj = null;
        try
        {
            entityImplObj = (FreezeRequests) UIHelper.getObjectByType(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(FreezeRequests.class));
            entityImplObj.setFreezeRequestIndex(CounterLocalServiceUtil.increment(FreezeRequests.class.getName()));
            entityImplObj.setFreezeRequestDate(new Date());
            entityImplObj.setStatus(PENDING);
            requestImplObj = FreezeRequestsLocalServiceUtil.addFreezeRequests(entityImplObj);
            logger.info("Freeze request created done.");
        }
        catch (IllegalArgumentException | SystemException | ClassNotFoundException e)
        {
            logger.error(e.getCause());
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        return requestImplObj;
    }


    /**
     * Checks if a request for the same subscriber has already been made on the same day.
     * This method is used to prevent duplicate requests within a single day.
     *
     * @param ctx The delegate context containing environmental data.
     * @param subscriber The subscriber for whom the request is being checked.
     * @return True if a same-day request exists, false otherwise.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("deprecation")
    private boolean checkSameDayRequest(DelegateContext ctx, Subscriber subscriber) throws PortalException, SystemException
    {
        Date startFreezeDate = AjaxHelper.getTenantDateTimeAsDate(ctx.getStringValue("startFreezeDate"));
        boolean samedate = DateUtils.isSameDay(startFreezeDate, AjaxHelper.getCurrentDateTime());
        return samedate;
    }
}

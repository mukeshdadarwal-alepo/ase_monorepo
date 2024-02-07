/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor.freeze;


import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.FreezeRequests;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.FreezeRequestsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.lang.reflect.InvocationTargetException;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.time.DateUtils;


/**
 * This process initiate the Freeze and Unfreeze subscriber request. Based on operation command.
 * 
 * @author KailasChougule
 */
@Component(service = RequestProcessorAbstract.class)
public class InitiateFreezeUnfreezeRequestProcessor extends RequestProcessorAbstract
{

    private static final int PENDING = 0;
    private static final int FREEZE = 5;
    private static Log logger = LogFactoryUtil.getLog(InitiateFreezeUnfreezeRequestProcessor.class);


    /**
     * @param configurationParam
     * @param checkProperty
     * @throws AlepoCustomException
     */
    public InitiateFreezeUnfreezeRequestProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo.delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return initFreezeUnfreezeRequest(ctx);
    }


    /**
     * Initialize the Freeze/Unfreeze request for subscriber.
     * 
     * @param ctx
     * @return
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
                    if(!subscriber.isPrepaid())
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
     * For postpaid subscriber we will update onExpireAction value as 5 (FREEZE) for FrezeEPO request.   
     * 
     * @param subscriber
     * @throws PortalException
     * @throws SystemException
     */
    private void updateFreezeOnExpitationDate(Subscriber subscriber) throws PortalException, SystemException
    {
        SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
        subscriberDetail.setOnExpireAction(FREEZE);
        SubscriberDetailLocalServiceUtil.updateSubscriberDetail(subscriberDetail);
    }


    /**
     * Create the freeze request. Default freeze request status will be Pending = 0.
     * 
     * @param ctx
     * @return
     * @throws AlepoCustomException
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
        catch (IllegalArgumentException | IllegalAccessException | InvocationTargetException | SystemException | ClassNotFoundException e)
        {
            logger.error(e.getCause());
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        return requestImplObj;
    }


    /**
     * This function check FreezeNow request. i.e. Same day freeze request.
     * 
     * @param ctx
     * @param subscriber
     * @return
     * @throws PortalException
     * @throws SystemException
     */
    @SuppressWarnings("deprecation")
    private boolean checkSameDayRequest(DelegateContext ctx, Subscriber subscriber) throws PortalException, SystemException
    {
        Date startFreezeDate = new Date(ctx.getStringValue("startFreezeDate"));
        boolean samedate = DateUtils.isSameDay(startFreezeDate, new Date());
        return samedate;
    }
}

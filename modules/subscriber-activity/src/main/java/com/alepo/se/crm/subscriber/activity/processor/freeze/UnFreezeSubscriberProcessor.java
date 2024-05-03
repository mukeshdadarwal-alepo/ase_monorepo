/**
 * 
 */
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
 * CRM will unfreeze the subscriber. For freeze request we set status as UNFREEZE which is
 * 2.
 * 
 * <pre>
 *      UnFreeze subscriber : BarringStatus = 0
 *                            AccountStatus = 0
 * </pre>
 * 
 * @author KailasChougule
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class UnFreezeSubscriberProcessor extends RequestProcessorAbstract
{

    private static final int UNFREEZE = 2;
    private static final int NONE = 0;
    private static Log logger = LogFactoryUtil.getLog(UnFreezeSubscriberProcessor.class);


    /**
     * @param configurationParam
     * @param checkProperty
     * @throws AlepoCustomException
     */
    public UnFreezeSubscriberProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return unFreezeSubscriber(ctx);
    }


    /**
     * @param ctx
     * @return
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
     * For postpaid subscriber we will update onExpireAction value as 0 (NONE) for
     * FrezeEPO request.
     * 
     * @param subscriber
     * @throws PortalException
     * @throws SystemException
     */
    private void updateUnFreezeOnExpitationDate(Subscriber subscriber) throws PortalException, SystemException
    {
        SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
        subscriberDetail.setOnExpireAction(NONE);
        SubscriberDetailLocalServiceUtil.updateSubscriberDetail(subscriberDetail);
    }
}

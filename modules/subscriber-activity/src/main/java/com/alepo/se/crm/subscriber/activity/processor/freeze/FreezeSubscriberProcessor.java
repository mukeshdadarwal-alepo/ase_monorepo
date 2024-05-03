/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor.freeze;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.FreezeRequests;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.FreezeRequestsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import org.osgi.service.component.annotations.Component;


/**
 * CRM will freeze the subscriber. For freeze request we set status as FREEZE which is 1.
 * 
 * <pre>
 *  Freeze subscriber : Barring Status = 1
 *                      AccountStatus = 8
 * </pre>
 * 
 * @author KailasChougule
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class FreezeSubscriberProcessor extends RequestProcessorAbstract
{

    private static final int FREEZE = 1;
    private static Log logger = LogFactoryUtil.getLog(FreezeSubscriberProcessor.class);


    /**
     * @throws AlepoCustomException
     */
    public FreezeSubscriberProcessor() throws AlepoCustomException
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
        return freezeSubscriber(ctx);
    }


    /**
     * @param ctx
     * @return
     */
    private DelegateResponse freezeSubscriber(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        String freezeRequestString = String.valueOf(ctx.getValue("freezeRequestIndex"));
        long freezePeriod = 0;
        try
        {
            if (subscriber.isPrepaid())
            {
                String subscriberId = subscriber.getSubscriberId();
                freezePeriod = GetterUtil.getLong(String.valueOf(ctx.getValue("freezePeriod")));
                logger.info("Subscriber is prepaid and freeze account interval period is : " + freezePeriod);
                SubscriberLocalServiceUtil.freezeSubscriber(subscriber, freezePeriod, true);
                try
                {
                    ctx.setValue("subscriberId", subscriberId);
                    FreezeSubscriberFacade freezeSubscriberFacade = FreezeSubscriberFacade.getInstance(operation);
                    freezeSubscriberFacade.adjustDataPassValidity(ctx, "add-validity", freezePeriod);
                }
                catch (AlepoCustomException e)
                {
                    logger_.error(e);
                    throw new AlepoRollBackException(operation, SubscriberActivityErrorKeys.KEY_UNABLE_TO_ADJUST_DATAPASS_VALIDITY);
                }
            }
            else
            {
                logger.info("Subscriber is postpaid, So freeze account");
                SubscriberLocalServiceUtil.freezeSubscriber(subscriber, freezePeriod, false);
            }
            FreezeRequests freezeRequests = updateFreezeStatus(freezeRequestString);
            logger.info("Freeze request updated with status freeze = 1");
            ctx.setValue("newObject", SubscriberLocalServiceUtil.getSubscriber(freezeRequests.getSubscriberIndex()));
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (PortalException | SystemException e)
        {
            logger.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            logger.error(e);
            response.setStatus(operation, e);
        }
        return response;
    }


    /**
     * @param freezeRequestString
     * @return
     * @throws PortalException
     * @throws SystemException
     */
    private FreezeRequests updateFreezeStatus(String freezeRequestString) throws PortalException, SystemException
    {
        FreezeRequests freezeRequests = FreezeRequestsLocalServiceUtil.getFreezeRequests(GetterUtil.getLong(freezeRequestString));
        freezeRequests.setStatus(FREEZE);
        FreezeRequestsLocalServiceUtil.updateFreezeRequests(freezeRequests);
        return freezeRequests;
    }
}

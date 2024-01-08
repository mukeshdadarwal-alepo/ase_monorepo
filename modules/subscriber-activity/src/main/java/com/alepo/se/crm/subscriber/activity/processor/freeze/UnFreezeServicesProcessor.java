/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor.freeze;

import java.text.ParseException;
import java.util.Date;
import java.util.List;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.ase.utils.DateUtil;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.FreezeRequests;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.FreezeRequestsLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * This processor unfreeze the subscriber freeze services. For Prepaid subscriber we will
 * adjust the service validity.
 * 
 * <pre>
 *      Freeze Service : BarringStatus = 0
 *                       State = ACTIVE (0)
 * </pre>
 * 
 * @author KailasChougule
 *
 */
public class UnFreezeServicesProcessor extends RequestProcessor
{

    private static Log logger = LogFactoryUtil.getLog(UnFreezeServicesProcessor.class);


    /**
     * @param configurationParam
     * @param checkProperty
     * @throws AlepoCustomException
     */
    public UnFreezeServicesProcessor() throws AlepoCustomException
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
        return unFreezeServices(ctx);
    }


    /**
     * Unfreeze the freeze services on subscriber.
     * 
     * @param ctx
     * @return
     */
    private DelegateResponse unFreezeServices(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String freezeRequestString = String.valueOf(ctx.getValue("freezeRequestIndex"));
        Subscriber subscriber = null;
        try
        {
            if (!ctx.containsKey("freezeRequestIndex"))
            {
                subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
                List<FreezeRequests> freezeRequestsList = (List<FreezeRequests>) FreezeRequestsLocalServiceUtil
                        .getSubscriberCurrentYearActiveFreezeRequests(subscriber.getSubscriberIndex());
                if (freezeRequestsList != null && !freezeRequestsList.isEmpty())
                {
                    freezeRequestString = String.valueOf(freezeRequestsList.get(0).getFreezeRequestIndex());
                    ctx.setValue("freezeRequestIndex", freezeRequestString);
                }
                else
                {
                    response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_NO_FREEZE_REQUEST_OF_SUSBSCRIBER);
                    return response;
                }
            }
            logger.info("UnFreeze request : " + freezeRequestString);
            FreezeRequests freezeRequests = FreezeRequestsLocalServiceUtil.getFreezeRequests(GetterUtil.getLong(freezeRequestString));
            if (freezeRequests != null)
            {
                ServiceFacade serviceFacade = ServiceFacade.getInstance(ctx.getOperationCode());
                subscriber = SubscriberLocalServiceUtil.getSubscriber(freezeRequests.getSubscriberIndex());
                if (subscriber.isPrepaid())
                {
                    long freezePeriod = DateUtil.daysBetween(new Date(), freezeRequests.getEndFreezeDate());
                    serviceFacade.unFreezeServices(subscriber, freezeRequests, true);
                    ctx.setValue("freezePeriod", freezePeriod);
                }
                else
                {
                    serviceFacade.unFreezeServices(subscriber, freezeRequests, false);
                }
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
            }
            else
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_NO_FREEZE_REQUEST_OF_SUSBSCRIBER);
            }
        }
        catch (AlepoRollBackException e)
        {
            logger.error(e);
            response.setStatus(operation, e);
        }
        catch (PortalException | SystemException e)
        {
            logger.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        catch (ParseException e)
        {
            logger.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_ADJUST_BANK_VALIDITY, e.getMessage());
        }
        return response;
    }
}

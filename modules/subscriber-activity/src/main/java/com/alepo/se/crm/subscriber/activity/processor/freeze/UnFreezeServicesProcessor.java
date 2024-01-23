/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor.freeze;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.utils.DateUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.crm.subscriber.model.FreezeRequests;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.FreezeRequestsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.ParseException;
import java.util.Date;
import java.util.List;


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
@Component(service = RequestProcessorAbstract.class)
public class UnFreezeServicesProcessor extends RequestProcessorAbstract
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

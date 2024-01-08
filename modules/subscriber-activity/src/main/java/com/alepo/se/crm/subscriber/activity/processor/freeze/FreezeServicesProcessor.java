/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor.freeze;

import java.text.ParseException;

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
 * This processor freeze the subscriber active services. For Prepaid subscriber we will extend the service validity. For Postpaid subscriber we will
 * not extend the service validity.
 * 
 * <pre>
 *     Freeze Service : BarringStatus = 1
 *                      State = FREEZE (7)
 * </pre>
 * 
 * @author KailasChougule
 *
 */
public class FreezeServicesProcessor extends RequestProcessor
{

    private static Log logger = LogFactoryUtil.getLog(FreezeServicesProcessor.class);


    /**
     * @throws AlepoCustomException
     */
    public FreezeServicesProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return freezeServices(ctx);
    }


    /**
     * @param ctx
     * @return
     */
    private DelegateResponse freezeServices(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String freezeRequestString = String.valueOf(ctx.getValue("freezeRequestIndex"));
        try
        {
            logger.info("Freeze request : " + freezeRequestString);
            FreezeRequests freezeRequests = FreezeRequestsLocalServiceUtil.getFreezeRequests(GetterUtil.getLong(freezeRequestString));
            ServiceFacade serviceFacade = ServiceFacade.getInstance(ctx.getOperationCode());
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(freezeRequests.getSubscriberIndex());
            if (subscriber.isPrepaid())
            {
                long freezePeriod = DateUtil.daysBetween(freezeRequests.getStartFreezeDate(), freezeRequests.getEndFreezeDate());
                serviceFacade.freezeServices(subscriber, freezeRequests, true);     // Prepaid subscriber we will extend the service validity.
                ctx.setValue("freezePeriod", freezePeriod);
                logger.info("Freeze Period will be : " + freezePeriod);
            }
            else
            {
                serviceFacade.freezeServices(subscriber, freezeRequests, false);    // Postpaid we do not extend the service validity.
            }
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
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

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


/**
 * This processor freeze the subscriber active services. For Prepaid subscriber we will
 * extend the service validity. For Postpaid subscriber we will not extend the service
 * validity.
 * 
 * <pre>
 *     Freeze Service : BarringStatus = 1
 *                      State = FREEZE (8)
 * </pre>
 * 
 * @author KailasChougule
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class FreezeServicesProcessor extends RequestProcessorAbstract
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
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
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
                serviceFacade.freezeServices(subscriber, freezeRequests, true);     // Prepaid
                                                                                    // subscriber
                                                                                    // we
                                                                                    // will
                                                                                    // extend
                                                                                    // the
                                                                                    // service
                                                                                    // validity.
                ctx.setValue("freezePeriod", freezePeriod);
                logger.info("Freeze Period will be : " + freezePeriod);
            }
            else
            {
                serviceFacade.freezeServices(subscriber, freezeRequests, false);    // Postpaid
                                                                                    // we
                                                                                    // do
                                                                                    // not
                                                                                    // extend
                                                                                    // the
                                                                                    // service
                                                                                    // validity.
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

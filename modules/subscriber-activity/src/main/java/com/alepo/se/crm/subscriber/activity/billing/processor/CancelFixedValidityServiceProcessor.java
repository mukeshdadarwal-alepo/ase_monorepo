package com.alepo.se.crm.subscriber.activity.billing.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import org.osgi.service.component.annotations.Component;


/**
 * The CancelFixedValidityServiceProcessor class handles the cancellation of services that
 * have a predetermined validity period. It extends the RequestProcessorAbstract class to
 * leverage common request processing functionalities while providing specialized logic
 * for handling fixed validity service cancellations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class CancelFixedValidityServiceProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for CancelFixedValidityServiceProcessor. Initializes a new instance of
     * the processor which is responsible for handling cancellation of services with fixed
     * validity. It may throw an AlepoCustomException if an error occurs during the
     * initialization process.
     *
     * @throws AlepoCustomException if initialization fails due to system-specific issues.
     *
     * @AIGeneratedComment.
     */
    public CancelFixedValidityServiceProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a DelegateResponse. This method acts as
     * a core business logic handler within the processing workflow. It takes a
     * DelegateContext object which contains all the necessary information for processing
     * the request and returns a response encapsulating the result of the request
     * processing.
     *
     * @param ctx The DelegateContext containing request data and processing resources.
     * @return A DelegateResponse object representing the outcome of the processed
     *         request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        if (ctx.containsKey("serviceTransactionIndex"))
        {
            try
            {
                long serviceTransactionIndex = GetterUtil.getLong(ctx.getValue("serviceTransactionIndex") + "");
                ServiceFacade serviceFace = ServiceFacade.getInstance(ctx.getOperationCode());
                serviceFace.cancelFixedValidityService(serviceTransactionIndex, ctx.getDateStamp());
                if (ctx.containsKey(Subscriber.class.getName()))
                {
                    Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
                    ctx.setValue("newObject", subscriber);
                }
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
            }
            catch (SystemException se)
            {
                logger_.error(se);
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_CANCEL_FIXED_VALITIDY_SERVICE);
            }
            catch (PortalException e)
            {
                logger_.error(e);
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_CANCEL_FIXED_VALITIDY_SERVICE);
            }
            catch (AlepoRollBackException e)
            {
                logger_.error(e);
                response.setStatus(operation, e);
            }
        }
        else
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_NO_SERVICE_TO_EXPIRE);
        }
        return response;
    }
}

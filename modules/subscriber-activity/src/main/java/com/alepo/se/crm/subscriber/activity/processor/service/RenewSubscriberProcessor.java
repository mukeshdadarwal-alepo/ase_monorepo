package com.alepo.se.crm.subscriber.activity.processor.service;

import static com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys.KEY_NO_SERVICE_TO_RENEW;
import static com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys.KEY_TO_FAILED_RENEW_SERVICE;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


/**
 * The RenewSubscriberProcessor class handles the renewal of subscriber services.
 *
 * This class extends RequestProcessorAbstract to inherit common request processing
 * capabilities. It specializes in the business logic required to renew subscriber
 * services within the system. Typical operations might include updating subscription
 * status, billing, and notification of renewal events.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class RenewSubscriberProcessor extends RequestProcessorAbstract
{

    // Class name AutoRenewSubscriberService
    /**
     * Constructor for RenewSubscriberProcessor. It initializes the processor with
     * necessary configurations for renewing subscribers. This may include setting up
     * connections, reading configurations, or preparing resources.
     *
     * @throws AlepoCustomException if initialization fails due to configuration errors or
     *             resource issues.
     *
     * @AIGeneratedComment.
     */
    public RenewSubscriberProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a delegate request with the provided context. This method is the core
     * business logic handler for delegate requests in the system. It is intended to be
     * overridden by subclasses to implement specific request processing behavior.
     *
     * @param ctx The context of the delegate request containing necessary information.
     * @return The response generated after processing the request.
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
                ServiceFacade serviceFacade = ServiceFacade.getInstance(ctx.getOperationCode());
                serviceFacade.processRenewSubscriberService(ctx);
                if (ctx.containsKey(Subscriber.class.getName()))
                {
                    ctx.setValue("newObject", ctx.getValue(Subscriber.class.getName()));
                }
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
            }
            catch (AlepoRollBackException e)
            {
                logger_.error(e);
                response.setStatus(new AlepoCustomException(ctx.getOperationCode(), e));
            }
            catch (SystemException e)
            {
                logger_.error(e);
                response.setStatusKey(ctx.getOperationCode(), KEY_TO_FAILED_RENEW_SERVICE);
            }
            catch (PortalException e)
            {
                logger_.error(e);
                response.setStatusKey(ctx.getOperationCode(), KEY_TO_FAILED_RENEW_SERVICE);
            }
        }
        else
        {
            response.setStatusKey(operation, KEY_NO_SERVICE_TO_RENEW);
        }
        return response;
    }
}

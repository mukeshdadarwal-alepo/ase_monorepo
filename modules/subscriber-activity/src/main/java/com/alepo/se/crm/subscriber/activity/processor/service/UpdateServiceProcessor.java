package com.alepo.se.crm.subscriber.activity.processor.service;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


/**
 * The UpdateServiceProcessor class extends RequestProcessorAbstract to provide specific
 * implementation for updating services. It encapsulates the logic required to process
 * service update requests and generate appropriate responses.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class UpdateServiceProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new UpdateServiceProcessor instance, initializing resources required
     * for processing. The constructor may throw an AlepoCustomException if initialization
     * fails due to environment or configuration issues.
     *
     * @throws AlepoCustomException If there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public UpdateServiceProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request within the given delegate context and produces a
     * response. This method is designed to handle the specifics of request processing in
     * a subclass of RequestProcessorAbstract.
     *
     * @param ctx The delegate context containing the request and other contextual
     *            information.
     * @return The response resulting from processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        ServiceFacade servicefacade = ServiceFacade.getInstance(ctx.getOperationCode());
        try
        {
            servicefacade.updateService(ctx);
            response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.trace(e);
            response.setStatus(operation, e);
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_UPDATE_SERVICE, e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_UPDATE_SERVICE, e.getMessage());
        }
        return response;
    }
}

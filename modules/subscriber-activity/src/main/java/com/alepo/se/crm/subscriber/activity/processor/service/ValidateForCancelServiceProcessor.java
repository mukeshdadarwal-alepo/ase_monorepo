package com.alepo.se.crm.subscriber.activity.processor.service;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


/**
 * Represents a processor dedicated to validating requests for service cancellation.
 *
 * This class extends RequestProcessorAbstract and provides implementation specific to the
 * validation of service cancellation requests within the system. It overrides necessary
 * methods to ensure proper validation logic is applied.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateForCancelServiceProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for ValidateForCancelServiceProcessor. Initializes a new instance of
     * the service processor, potentially throwing a custom exception if initialization
     * fails.
     *
     * @throws AlepoCustomException if there is an error during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public ValidateForCancelServiceProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming service cancellation request based on the provided delegate
     * context. This method encapsulates the business logic for handling the request and
     * preparing the response.
     *
     * @param ctx The context of the delegate request containing necessary information for
     *            processing.
     * @return The response generated after processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        ServiceFacade service = ServiceFacade.getInstance(ctx.getOperationCode());
        try
        {
            service.processForCancelOldService(ctx);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(e);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_CANCEL_SERVICE, e.getMessage());
        }
        catch (NoSuchServiceOptionsException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_CANCEL_SERVICE, e.getMessage());
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_CANCEL_SERVICE, e.getMessage());
        }
        return response;
    }
}

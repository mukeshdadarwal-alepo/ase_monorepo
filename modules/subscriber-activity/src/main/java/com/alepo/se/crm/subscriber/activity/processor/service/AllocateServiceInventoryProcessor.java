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
 * Handles the allocation of service inventory as part of request processing.
 *
 * This class extends RequestProcessorAbstract to provide specific implementations for
 * allocating resources in service inventory. It is responsible for managing the workflow
 * of service allocation requests and ensuring that inventory is allocated as per the
 * business rules defined.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AllocateServiceInventoryProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs an AllocateServiceInventoryProcessor instance. It initializes the
     * processor with necessary configurations and handles any custom exceptions that may
     * arise during initialization.
     *
     * @throws AlepoCustomException if an error occurs during processor initialization.
     *
     * @AIGeneratedComment.
     */
    public AllocateServiceInventoryProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming service request using the provided context. It is
     * responsible for handling the request logic and returning the appropriate delegate
     * response.
     *
     * @param ctx The context of the request containing necessary information.
     * @return The response resulting from processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            ServiceFacade serviceFacade = ServiceFacade.getInstance();
            serviceFacade.allocateServiceInventory(ctx);
            response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e.getErrorMessage());
            response.setStatus(operation, e);
        }
        catch (SystemException | PortalException e)
        {
            logger_.error(e.getMessage());
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_UPDATE_SERVICE, e.getMessage());
        }
        return response;
    }
}

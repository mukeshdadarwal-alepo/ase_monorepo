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
 * The AllocateSharedInventoryProcessor class extends RequestProcessorAbstract to provide
 * specific implementations for processing shared inventory allocation requests.
 *
 * This class is responsible for managing the allocation of shared resources among users
 * and ensuring that the inventory is updated accordingly.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AllocateSharedInventoryProcessor extends RequestProcessorAbstract
{

    /**
     * Initializes a new instance of AllocateSharedInventoryProcessor. This constructor
     * may throw an AlepoCustomException if an error occurs during initialization.
     *
     * @throws AlepoCustomException If initialization fails due to custom business logic
     *             constraints.
     *
     * @AIGeneratedComment.
     */
    public AllocateSharedInventoryProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request using the provided delegate context. This method
     * acts as a core business logic entry point for handling specific request types in a
     * subclass of RequestProcessorAbstract.
     *
     * @param ctx The delegate context containing request and environment data.
     * @return The response generated after processing the request.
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
            serviceFacade.allocateSharedInventory(ctx);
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

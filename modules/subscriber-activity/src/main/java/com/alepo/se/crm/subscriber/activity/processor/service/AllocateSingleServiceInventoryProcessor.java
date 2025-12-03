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
 * Represents a processor specifically designed for allocating inventory for a single
 * service. This class extends RequestProcessorAbstract to inherit the processing
 * capabilities and provides additional logic to handle single service inventory
 * allocation requests.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AllocateSingleServiceInventoryProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new AllocateSingleServiceInventoryProcessor. Initializes the
     * processor, setting up any necessary state or resources required. This may involve
     * establishing connections with other systems or preparing the processor to handle
     * requests.
     *
     * @throws AlepoCustomException if there is an issue during the initialization
     *             process.
     *
     * @AIGeneratedComment.
     */
    public AllocateSingleServiceInventoryProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a delegate request within a given context and returns a response. This
     * method is responsible for the core business logic associated with processing the
     * request. It is designed to be overridden by subclasses to provide specific
     * implementation details.
     *
     * @param ctx The context of the delegate request.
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
            serviceFacade.allocateSingleServiceInventory(ctx);
            response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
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

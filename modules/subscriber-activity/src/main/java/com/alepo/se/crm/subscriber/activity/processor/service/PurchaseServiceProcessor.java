package com.alepo.se.crm.subscriber.activity.processor.service;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import org.osgi.service.component.annotations.Component;


/**
 * The PurchaseServiceProcessor class extends the RequestProcessorAbstract to process
 * purchase service requests. It is responsible for implementing the abstract methods
 * defined in the superclass and may provide additional functionality specific to purchase
 * service processing.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class PurchaseServiceProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for PurchaseServiceProcessor. Initializes the processor and sets up any
     * necessary configurations or dependencies. It may throw an exception if the
     * initialization fails.
     *
     * @throws Exception if there is an error during processor initialization.
     *
     * @AIGeneratedComment.
     */
    public PurchaseServiceProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request based on the provided DelegateContext. This method
     * handles the specifics of processing a purchase service request, such as validating
     * the context, executing the service logic, and generating a response.
     *
     * @param ctx The DelegateContext containing information about the request.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            ServiceFacade serviceFacade = ServiceFacade.getInstance(ctx.getOperationCode());
            serviceFacade.purchaseServices(ctx);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
            // SER-3848
            if (ctx.getOperationCode().equals("addSubscriber") && e.getErrorKey().equals("INVALID_REQUIRED_TOKENS"))
            {
                ctx.setValue("Message", response.getStatusMessage());
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
            }
        }
        catch (NumberFormatException | SystemException | PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_TO_FAILED_ADD_SERVICE, e.getMessage());
        }
        catch (Exception e)
        {
            logger_.error(e);
            if (e.getCause() instanceof java.sql.BatchUpdateException && e.getCause().getMessage().contains("Duplicate entry"))
            {
                response.setStatusKey(ctx.getOperationCode(), "DUPLICATE_SUBSCRIBER_ID");
            }
            else
            {
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_TO_FAILED_ADD_SERVICE, e.getMessage());
            }
        }
        return response;
    }
}
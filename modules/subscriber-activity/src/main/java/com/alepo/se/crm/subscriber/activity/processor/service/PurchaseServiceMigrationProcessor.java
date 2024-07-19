package com.alepo.se.crm.subscriber.activity.processor.service;

import static com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys.KEY_TO_FAILED_ADD_SERVICE;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


/**
 * The PurchaseServiceMigrationProcessor class is responsible for processing purchase
 * service migration requests.
 *
 * This class extends RequestProcessorAbstract and is specifically designed to handle
 * requests related to the migration of purchase services. It encapsulates the logic
 * necessary to process such requests and provides the appropriate responses.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class PurchaseServiceMigrationProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new PurchaseServiceMigrationProcessor instance.
     *
     * This constructor initializes the PurchaseServiceMigrationProcessor. It may throw an
     * exception if initialization fails due to issues such as configuration errors or
     * inability to establish necessary connections.
     *
     * @throws Exception if the processor cannot be initialized properly.
     *
     * @AIGeneratedComment.
     */
    public PurchaseServiceMigrationProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a delegate response.
     *
     * This method is responsible for handling the request contained within the
     * DelegateContext. It processes the request and returns the appropriate response
     * encapsulating the result.
     *
     * @param ctx The context of the delegate request containing necessary information for
     *            processing.
     * @return The processed response as a DelegateResponse object.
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
            serviceFacade.purchaseServicesMigration(ctx);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
        }
        catch (NumberFormatException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), KEY_TO_FAILED_ADD_SERVICE, e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), KEY_TO_FAILED_ADD_SERVICE, e.getMessage());
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), KEY_TO_FAILED_ADD_SERVICE, e.getMessage());
        }
        return response;
    }
}
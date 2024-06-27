package com.alepo.se.crm.subscriber.activity.processor.inventory;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;

import org.apache.commons.lang.StringUtils;


/**
 * The InventoryLockProcessor class processes inventory lock requests.
 *
 * This class extends RequestProcessorAbstract and is responsible for handling requests
 * related to locking inventory items during transactions. It ensures concurrent access to
 * inventory items is managed correctly to prevent conflicts.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class InventoryLockProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs an InventoryLockProcessor with the specified configuration parameter.
     * This constructor initializes the processor with configuration settings necessary
     * for its operation.
     *
     * @param configurationParam The configuration parameter used to initialize the
     *            processor.
     * @throws Exception if there is an error during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public InventoryLockProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
        if (StringUtils.isEmpty(configurationParam))
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_PRINTMESSAGE, "Invalid configuration parameter:" + configurationParam);
        }
    }


    /**
     * Processes the incoming request and returns a DelegateResponse. This method uses the
     * provided DelegateContext to perform necessary business logic and generate an
     * appropriate response based on the context data.
     *
     * @param ctx The context of the delegate request containing relevant data.
     * @return The processed response encapsulated in a DelegateResponse object.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        try
        {
            if ("Lock".equalsIgnoreCase(getConfigurationParamName()))
            {
                logger_.info("Processing inventory lock request.....");
                InventoryTransferFacade.getInstance().lockInventories(ctx);
            }
            else if ("unLock".equalsIgnoreCase(getConfigurationParamName()))
            {
                logger_.info("Processing inventory unlock request.....");
                InventoryTransferFacade.getInstance().unLockInventories(ctx);
            }
        }
        catch (AlepoCustomException e)
        {
            logger_.error(e.getMessage());
            response.setStatus(e);
        }
        return response;
    }
}

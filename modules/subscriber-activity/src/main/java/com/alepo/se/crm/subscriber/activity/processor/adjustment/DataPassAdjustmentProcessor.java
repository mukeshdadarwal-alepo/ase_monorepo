package com.alepo.se.crm.subscriber.activity.processor.adjustment;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;

import org.osgi.service.component.annotations.Component;


/**
 * The DataPassAdjustmentProcessor class extends RequestProcessorAbstract to provide
 * specific implementations for data pass adjustment requests.
 *
 * This class is responsible for handling the business logic associated with adjusting
 * data passes based on the incoming requests and system rules.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class DataPassAdjustmentProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new DataPassAdjustmentProcessor instance. This constructor initializes
     * the processor and may throw an AlepoCustomException if an error occurs during the
     * initialization process.
     *
     * @throws AlepoCustomException if the initialization fails due to custom business
     *             logic constraints.
     *
     * @AIGeneratedComment.
     */
    public DataPassAdjustmentProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request based on the provided DelegateContext. This method
     * is responsible for handling the logic related to the request processing, such as
     * validating the context data, performing the necessary adjustments, and returning an
     * appropriate response.
     *
     * @param ctx The context of the delegate request containing necessary data.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            DataAdjustmentFacade dataAdjustment = new DataAdjustmentFacade(ctx.getOperationCode());
            return dataAdjustment.adjustDataPass(ctx);
        }
        catch (AlepoCustomException e)
        {
            logger_.error("Error in data adjustment " + e);
            response.setStatus(e);
        }
        return response;
    }
}

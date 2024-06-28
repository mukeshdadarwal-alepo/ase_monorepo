package com.alepo.se.crm.subscriber.activity.processor.adjustment;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;

import org.osgi.service.component.annotations.Component;


/**
 * Handles data adjustment processing requests.
 *
 * The DataAdjustmentProcessor class extends RequestProcessorAbstract to provide specific
 * implementations for processing data adjustment requests. It leverages the abstract
 * class's framework for request handling and implements the necessary logic for adjusting
 * data as per business requirements.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class DataAdjustmentProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for DataAdjustmentProcessor.
     *
     * Initializes a new instance of DataAdjustmentProcessor. This may involve setting up
     * necessary state or performing initialization logic. The constructor can throw an
     * AlepoCustomException if any issues occur during the initialization process.
     *
     * @throws AlepoCustomException if initialization fails due to custom business logic
     *             conditions.
     *
     * @AIGeneratedComment.
     */
    public DataAdjustmentProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and generates a response.
     *
     * This method is responsible for handling the business logic associated with the
     * request contained within the DelegateContext. The processing logic is protected,
     * ensuring that it is only accessible within the class hierarchy.
     *
     * @param ctx The context of the delegate request containing necessary information.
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
            return dataAdjustment.adjustAccumulatorData(ctx);
        }
        catch (AlepoCustomException e)
        {
            logger_.error("Error in data adjustment " + e);
            response.setStatus(e);
        }
        return response;
    }
}

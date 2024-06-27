package com.alepo.se.crm.subscriber.activity.processor.airtimetransfer;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;


/**
 * Represents the history log of airtime transfers.
 *
 * This class extends the RequestProcessorAbstract and is responsible for processing
 * requests related to airtime transfer history, including logging and maintaining records
 * of transfers.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AirTimeTransferHistoryLog extends RequestProcessorAbstract
{

    /**
     * Constructor for AirTimeTransferHistoryLog. Initializes a new instance of the
     * AirTimeTransferHistoryLog class, setting up any necessary resources or state.
     *
     * @throws Exception if there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public AirTimeTransferHistoryLog() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request within the given delegate context. This method is
     * responsible for handling the business logic associated with the request. It is
     * typically called by the framework when a new request is to be processed.
     *
     * @param ctx The delegate context containing information and state required for
     *            processing the request.
     * @return The response resulting from the processing of the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        AirtimeTransferHistoryFacade facade = new AirtimeTransferHistoryFacade();
        response = facade.LogOperationHistory(ctx);
        return response;
    }
}

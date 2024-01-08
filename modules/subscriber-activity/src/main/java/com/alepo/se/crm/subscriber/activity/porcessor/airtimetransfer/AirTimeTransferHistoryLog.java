package com.alepo.se.crm.subscriber.activity.porcessor.airtimetransfer;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;


/**
 * The class AirTimeTransferHistoryLog is used to log required history.
 */
public class AirTimeTransferHistoryLog extends RequestProcessor
{

    /**
     * Instantiates a new offer refill account processor.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public AirTimeTransferHistoryLog() throws Exception
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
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

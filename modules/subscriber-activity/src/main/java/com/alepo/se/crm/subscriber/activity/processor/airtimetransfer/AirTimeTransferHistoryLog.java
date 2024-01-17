package com.alepo.se.crm.subscriber.activity.processor.airtimetransfer;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;


/**
 * The class AirTimeTransferHistoryLog is used to log required history.
 */
@Component(service = RequestProcessorAbstract.class)
public class AirTimeTransferHistoryLog extends RequestProcessorAbstract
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

package com.alepo.se.crm.subscriber.activity.processor.adjustment;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessorAbstract;


public class DataPassAdjustmentProcessor extends RequestProcessorAbstract
{

    public DataPassAdjustmentProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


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

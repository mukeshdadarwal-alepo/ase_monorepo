package com.alepo.se.crm.subscriber.activity.processor.adjustment;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;

import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class DataAdjustmentProcessor extends RequestProcessorAbstract
{

    public DataAdjustmentProcessor() throws AlepoCustomException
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

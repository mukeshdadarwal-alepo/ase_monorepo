package com.alepo.se.crm.subscriber.activity.porcessor.list;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;


public class GetProductSwitchingChargeProcessor extends RequestProcessor
{

    public GetProductSwitchingChargeProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        ProductSwitchChrageFacade facade = new ProductSwitchChrageFacade(ctx.getOperationCode());
        return facade.getProductSwitchingCharge(ctx);
    }
}

package com.alepo.se.crm.subscriber.activity.porcessor.list;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;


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

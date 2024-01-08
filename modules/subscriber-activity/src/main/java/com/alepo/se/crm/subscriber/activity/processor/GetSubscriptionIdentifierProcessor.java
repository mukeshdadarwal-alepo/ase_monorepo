package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;


public class GetSubscriptionIdentifierProcessor extends RequestProcessor
{

    public GetSubscriptionIdentifierProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        SubscriptionIdentifierFacade facade=new SubscriptionIdentifierFacade(ctx.getOperationCode());
        return facade.getServiceIdentifier(ctx);
    }
}

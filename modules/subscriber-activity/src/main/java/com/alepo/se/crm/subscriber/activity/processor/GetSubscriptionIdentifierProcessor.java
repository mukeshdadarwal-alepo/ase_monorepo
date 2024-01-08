package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;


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

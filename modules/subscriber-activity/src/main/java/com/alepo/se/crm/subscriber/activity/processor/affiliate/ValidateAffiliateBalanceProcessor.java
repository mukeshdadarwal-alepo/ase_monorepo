package com.alepo.se.crm.subscriber.activity.processor.affiliate;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


public class ValidateAffiliateBalanceProcessor extends RequestProcessor
{

    protected final static Log logger = LogFactoryUtil.getLog(ValidateAffiliateBalanceProcessor.class.getName());


    public ValidateAffiliateBalanceProcessor() throws Exception
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return AffiliateManageBalanceFacade.getInstance(operation).checkAffiliateSubscriberBalance(ctx);
    }
}

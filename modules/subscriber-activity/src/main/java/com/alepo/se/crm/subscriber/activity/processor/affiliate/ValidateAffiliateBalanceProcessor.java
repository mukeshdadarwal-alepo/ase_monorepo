package com.alepo.se.crm.subscriber.activity.processor.affiliate;

import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


@Component(service = RequestProcessorAbstract.class)
public class ValidateAffiliateBalanceProcessor extends RequestProcessorAbstract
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

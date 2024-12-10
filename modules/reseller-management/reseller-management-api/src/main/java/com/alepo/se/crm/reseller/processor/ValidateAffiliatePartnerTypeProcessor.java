package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.taglib.util.LiferayExtensionHelper;
import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class ValidateAffiliatePartnerTypeProcessor extends RequestProcessorAbstract
{

    public ValidateAffiliatePartnerTypeProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        try
        {
            long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
            if (loggedInAffiliateIndex != 0)
            {
                int loggedInAffiliatePartnerType = AffiliatesLocalServiceUtil.getAffiliates(loggedInAffiliateIndex).getPartnerType();
                if (loggedInAffiliatePartnerType == 1)
                {
                    ctx.getKeyparamMap().remove("affiliateIndex");
                }
            }
            response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            response.setStatusKey(ctx.getOperationCode(),ResellerErrorCode.KEY_FAILED, e.getMessage());
            return response;
        }
        return response;
    }
}
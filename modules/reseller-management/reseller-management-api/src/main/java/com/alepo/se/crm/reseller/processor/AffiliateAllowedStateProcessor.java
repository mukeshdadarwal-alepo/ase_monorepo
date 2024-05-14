package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;

import org.apache.commons.lang.StringUtils;


/**
 * 
 * AffiliateAllowedStateProcessor rollback's the transaction if the affiliate's current
 * state is not in allowed states passed as an arguments
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class AffiliateAllowedStateProcessor extends RequestProcessorAbstract
{

    public AffiliateAllowedStateProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        if (StringUtils.isEmpty(configurationParam))
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_PRINTMESSAGE, "Invalid configuration parameter:" + configurationParam);
        }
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
        return AffiliateAllowedStateUtil.validateAffiliateState(ctx, getConfigurationParamName());
    }
}

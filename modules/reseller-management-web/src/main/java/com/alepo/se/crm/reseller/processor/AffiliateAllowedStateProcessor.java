package com.alepo.se.crm.reseller.processor;

import org.apache.commons.lang.StringUtils;
import com.alepo.ase.exception.AlepoCustomException;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.BasicErrorCodes;
import com.alepo.delegate.processor.base.RequestProcessor;


/**
 * 
 * AffiliateAllowedStateProcessor rollback's the transaction if the affiliate's current state is not in allowed states passed as an arguments
 *
 */
public class AffiliateAllowedStateProcessor extends RequestProcessor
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
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return AffiliateAllowedStateUtil.validateAffiliateState(ctx, getConfigurationParamName());
    }
}

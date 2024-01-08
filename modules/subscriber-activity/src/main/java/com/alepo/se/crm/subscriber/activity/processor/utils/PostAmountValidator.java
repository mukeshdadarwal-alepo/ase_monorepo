/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor.utils;

import org.apache.commons.lang.StringUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.BillingErrorKeys;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessorAbstract;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * @author alepo
 *
 */
public class PostAmountValidator extends RequestProcessorAbstract
{

    public PostAmountValidator() throws AlepoCustomException
    {
        super(null, false);
        // TODO Auto-generated constructor stub
    }


    /**
     * The class PostAmountValidator allows to manage the subscriptions for a user's account.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            if ((ctx.containsKey("invoiceNumber") && StringUtils.isNotBlank(ctx.getValue("invoiceNumber").toString()))
                    && (ctx.containsKey("amount") && GetterUtil.getDouble((String) ctx.getValue("amount")) > 0))
            {
                throw new AlepoRollBackException(BillingErrorKeys.KEY_PASS_ONLY_AMOUNT_OR_INVOICENUMBER);
            }
            validateMandatoryParameters(ctx);
            response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(ctx.getOperationCode(), e);
        }
        return response;
    }


    private void validateMandatoryParameters(DelegateContext ctx) throws AlepoRollBackException
    {
        if (!ctx.containsKey("amount") && !ctx.containsKey("invoiceNumber"))
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "amount");
        }
        if (ctx.containsKey("transactionType"))
        {
            if (!ctx.getValue("transactionType").toString().equalsIgnoreCase("Debit")
                    && !ctx.getValue("transactionType").toString().equalsIgnoreCase("Credit"))
            {
                throw new AlepoRollBackException(BasicErrorCodes.KEY_INVALID_VALUE, ctx.getValue("transactionType").toString(), "transactionType");
            }
        }
        else
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "transactionType");
        }
    }
}

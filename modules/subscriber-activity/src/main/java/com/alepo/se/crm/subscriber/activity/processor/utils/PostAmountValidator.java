package com.alepo.se.crm.subscriber.activity.processor.utils;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.billing.constants.BillingErrorKeys;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.util.GetterUtil;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The PostAmountValidator class extends RequestProcessorAbstract to provide specific
 * validation for post-amount processing in financial transactions.
 *
 * This class is responsible for ensuring that the amount posted is within acceptable
 * parameters and complies with business rules before allowing the transaction to proceed.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class PostAmountValidator extends RequestProcessorAbstract
{

    /**
     * Constructor for PostAmountValidator that initializes the validator. It may throw an
     * AlepoCustomException if an error occurs during initialization.
     *
     * @throws AlepoCustomException if the initialization fails due to a custom condition.
     *
     * @AIGeneratedComment.
     */
    public PostAmountValidator() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request based on the DelegateContext provided. It
     * orchestrates the validation of mandatory parameters, execution of business logic,
     * and ultimately returns a DelegateResponse indicating the outcome of the process.
     *
     * @param ctx The DelegateContext containing all necessary information to process the
     *            request.
     * @return A DelegateResponse object representing the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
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


    /**
     * Validates that all mandatory parameters are present in the provided
     * DelegateContext. If any mandatory parameter is missing, an AlepoRollBackException
     * is thrown.
     *
     * @param ctx The DelegateContext containing parameters to be validated.
     * @throws AlepoRollBackException if any mandatory parameter is missing.
     *
     * @AIGeneratedComment.
     */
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

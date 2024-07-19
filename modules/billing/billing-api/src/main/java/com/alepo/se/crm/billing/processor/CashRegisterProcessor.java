package com.alepo.se.crm.billing.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.billing.constants.BillingErrorKeys;
import com.alepo.se.crm.billing.model.CashRegister;
import com.alepo.se.crm.billing.service.CashRegisterLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.liferay.portal.kernel.util.GetterUtil;

import org.apache.commons.lang.StringUtils;


/**
 * The CashRegisterProcessor class is responsible for processing transactions and
 * operations related to cash registers.
 *
 * This class extends GenericEntityProcessor to provide specific functionalities for cash
 * register management, including processing payments, refunds, and other cash-related
 * activities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class CashRegisterProcessor extends GenericEntityProcessor
{

    /**
     * Constructs a new CashRegisterProcessor with the specified configuration parameter.
     * This constructor initializes the processor with the necessary configuration to
     * handle cash register operations.
     *
     * @param configurationParam The configuration parameter used to set up the processor.
     * @throws AlepoCustomException if there is an error during the initialization
     *             process.
     *
     * @AIGeneratedComment.
     */
    public CashRegisterProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Processes the deletion of an entity within the given context. This method handles
     * the logic for removing an entity from the system, ensuring that all necessary
     * checks and balances are performed according to the context provided.
     *
     * @param ctx The context in which the entity deletion is to be processed.
     * @param entity The class of the entity that is to be deleted.
     * @return A DelegateResponse containing the outcome of the delete operation.
     * @throws AlepoCustomException if any custom exception occurs during the deletion
     *             process.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse processDelete(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            Long cashRegisterIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("primaryKey")));
            logger_.debug("processDelete");
            CashRegister cashRegister = CashRegisterLocalServiceUtil.getCashRegister(cashRegisterIndex);
            if (cashRegister.getStatus() == 1 || (!ctx.getUser().getScreenName().equalsIgnoreCase(cashRegister.getAssignedTo())
                    && (StringUtils.isNotBlank(cashRegister.getAssignedTo()) && !cashRegister.getAssignedTo().equals("0"))))
            {
                logger_.debug("cashRegister.getStatus()" + cashRegister.getStatus());
                delegateResponse.setStatusKey(ctx.getOperationCode(), BillingErrorKeys.KEY_OPERATION_NOT_ALLOWED);
            }
            else
            {
                logger_.debug("cashRegister.getStatus()" + cashRegister.getStatus());
                deleteData(ctx, entity);
                delegateResponse.setStatusKey(ctx.getOperationCode(), BillingErrorKeys.KEY_SUCCESS);
            }
        }
        catch (Exception genericException)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), BillingErrorKeys.KEY_PRINTMESSAGE, genericException,
                    genericException.getMessage());
        }
        return delegateResponse;
    }
}
/*
 * Alepo Copyright
 */
package com.alepo.se.crm.billing.cashRegister;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.billing.model.CashRegister;
import com.alepo.se.crm.billing.processor.base.BillingErrorKeys;
import com.alepo.se.crm.billing.service.CashRegisterLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.liferay.portal.kernel.util.GetterUtil;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * * The class CashRegisterProcessor instantiate a new CashRegister Processor and deletes the CashRegisterProcessor.
 *
 */
public class CashRegisterProcessor extends GenericEntityProcessor
{

    /**
     * Instantiates a new CashRegister Processor.
     *
     * @param configurationParam the configuration param
     * @throws AlepoCustomException the alepo custom exception
     */
    public CashRegisterProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Delete CashRegister .
     *
     * @param ctx the ctx
     * @param entity the entity
     * @return delegateResponse
     * @throws AlepoCustomException the alepo custom exception
     */
    public DelegateResponse processDelete(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            Long cashRegisterIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("primaryKey")));
            logger_.debug("processDelete");
            CashRegister cashRegister = CashRegisterLocalServiceUtil.getCashRegister(cashRegisterIndex);
            if (cashRegister.getStatus() == 1
                    || (!ctx.getUser().getScreenName().equalsIgnoreCase(cashRegister.getAssignedTo()) && (StringUtils.isNotBlank(cashRegister.getAssignedTo())
                            && !cashRegister.getAssignedTo().equals("0"))))
            {
                logger_.debug("cashRegister.getStatus()"+cashRegister.getStatus());
                delegateResponse.setStatusKey(ctx.getOperationCode(), BillingErrorKeys.KEY_OPERATION_NOT_ALLOWED);
            }
            else
            {
                logger_.debug("cashRegister.getStatus()"+cashRegister.getStatus());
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
/*
 * Alepo Copyright
 */
package com.alepo.delegate.processor.cashRegister;

import org.apache.commons.lang.StringUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.BillingErrorKeys;
import com.alepo.delegate.processor.base.GenericEntityProcessor;
import com.alepo.product.ase.model.CashRegister;
import com.alepo.product.ase.service.CashRegisterLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;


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
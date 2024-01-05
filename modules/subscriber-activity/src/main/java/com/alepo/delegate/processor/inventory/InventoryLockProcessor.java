package com.alepo.delegate.processor.inventory;

import org.apache.commons.lang.StringUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.facade.InventoryTransferFacade;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.BasicErrorCodes;
import com.alepo.delegate.processor.base.RequestProcessor;


public class InventoryLockProcessor extends RequestProcessor
{

    public InventoryLockProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
        if (StringUtils.isEmpty(configurationParam))
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_PRINTMESSAGE, "Invalid configuration parameter:" + configurationParam);
        }
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        try
        {
            if ("Lock".equalsIgnoreCase(getConfigurationParamName()))
            {
                logger_.info("Processing inventory lock request.....");
                InventoryTransferFacade.getInstance().lockInventories(ctx);
            }
            else if ("unLock".equalsIgnoreCase(getConfigurationParamName()))
            {
                logger_.info("Processing inventory unlock request.....");
                InventoryTransferFacade.getInstance().unLockInventories(ctx);
            }
        }
        catch (AlepoCustomException e)
        {
            logger_.error(e.getMessage());
            response.setStatus(e);
        }
        return response;
    }
}

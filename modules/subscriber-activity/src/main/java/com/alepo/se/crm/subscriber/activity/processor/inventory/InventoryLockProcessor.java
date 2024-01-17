package com.alepo.se.crm.subscriber.activity.processor.inventory;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;

import org.apache.commons.lang.StringUtils;


@Component(service = RequestProcessorAbstract.class)
public class InventoryLockProcessor extends RequestProcessorAbstract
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

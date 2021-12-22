/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class GenericEntityProcessor instantiate a new generic entity processor and
 * performs add, update and delete operation.
 * 
 */
@Component(service = RequestProcessorAbstract.class)
public class GenericEntityProcessor extends GenericEntityRequest
{

    /**
     * Instantiates a new generic entity processor.
     *
     * @param configurationParam the configuration param
     * @throws AlepoCustomException the alepo custom exception
     */
    public GenericEntityProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Returns the operation command.
     * 
     * @param ctx the ctx
     * @return the operation command
     */
    protected String getOperationCommand(DelegateContext ctx)
    {
        String operationCommand = super.getOperationCommand();
        if (ctx.getValue(COMMAND) != null && StringUtils.isNotEmpty(ctx.getStringValue(COMMAND)))
        {
            operationCommand = String.valueOf(ctx.getValue(COMMAND));
        }
        return operationCommand;
    }


    /*
     * Processes the request.
     * 
     * @see
     * com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(com.
     * alepo .delegate.handler.DelegateContext)
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String operationCommand = getOperationCommand(ctx);
        logger_.trace("Operation command : " + operationCommand);
        try
        {
            Class<?> entityClass = getEntityClass();
            if (operationCommand.equalsIgnoreCase("add"))
            {
                processUniqueCheck(ctx, entityClass);
                response = processCreate(ctx, entityClass);
            }
            else if (operationCommand.equalsIgnoreCase("update"))
            {
                processUniqueCheck(ctx, entityClass);
                response = processUpdate(ctx, entityClass);
            }
            else if (operationCommand.equalsIgnoreCase("setNewHistory"))
            {
                response = setHistoryForEntity(ctx, entityClass, true, "");
            }
            else if (operationCommand.equalsIgnoreCase("setOldValue"))
            {
                response = setHistoryForEntity(ctx, entityClass, false, "oldObject");
            }
            else if (operationCommand.equalsIgnoreCase("setNewValue"))
            {
                response = setHistoryForEntity(ctx, entityClass, false, "newObject");
            }
            else if (operationCommand.equalsIgnoreCase("delete"))
            {
                response = processDelete(ctx, entityClass);
            }
            else
            {
                response.setStatusKey(operation, "invalidOperation", "");
                return response;
            }
        }
        catch (AlepoCustomException ae)
        {
            logger_.error(ae);
            response.setStatus(ae);
        }
        catch (Exception e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNKNOWN_ERROR);
        }
        return response;
    }
}

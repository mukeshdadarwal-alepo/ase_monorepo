/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.model.SystemConfigurations;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.service.persistence.SystemConfigurationsPK;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.exception.PortalException;

import org.apache.commons.lang.StringUtils;


/**
 * The class GenericEntityProcessor instantiate a new generic entity processor and
 * performs add, update and delete operation.
 * 
 */
public class SystemConfigurationsUpdateProcessor extends GenericEntityRequest
{

    /**
     * Instantiates a new generic entity processor.
     *
     * @param configurationParam the configuration param
     * @throws AlepoCustomException the alepo custom exception
     */
    public SystemConfigurationsUpdateProcessor(String configurationParam) throws AlepoCustomException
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
     * @see com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(
     * com.alepo .delegate.handler.DelegateContext)
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getSuccessResponse();
        String operationCommand = getOperationCommand(ctx);
        logger_.trace("Operation command : " + operationCommand);
        try
        {
            String configKey = ctx.getStringValue("configKey");
            String configGroup = ctx.getStringValue("configGroup");
            SystemConfigurationsPK systemConfigurationsPK = new SystemConfigurationsPK(0, configGroup, configKey);
            SystemConfigurations systemConfigurations = SystemConfigurationsLocalServiceUtil.getSystemConfigurations(systemConfigurationsPK);
            systemConfigurations = configKey.equalsIgnoreCase(configGroup) ? null : systemConfigurations;
            systemConfigurations.setConfigKey("xyz");
            return response;
        }
        catch (RuntimeException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNKNOWN_ERROR);
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNKNOWN_ERROR);
        }
        return response;
    }
}

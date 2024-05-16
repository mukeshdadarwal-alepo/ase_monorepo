/*
 * Alepo Copyright
 */
package com.alepo.se.crm.provisioning.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.provisioning.constants.ProvisioningErrorKeys;
import com.alepo.se.crm.provisioning.helper.RestClientCache;
import com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetParametersLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;


/**
 * The class ProvisioningTargetsProcessor provides information on provisioning target
 * processors, evaluates response and populates the information into output parameters.
 */
public class ProvisioningTargetsProcessor extends GenericEntityProcessor
{

    /**
     * Instantiates a new provisioning target processor.
     *
     * @param configurationParam the configuration param
     * @throws Exception the exception
     */
    public ProvisioningTargetsProcessor(String configurationParam) throws Exception
    {
        super(configurationParam);
    }


    /*
     * (non-Javadoc)
     *
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#process(com.alepo.
     * delegate.handler.DelegateContext)
     */
    @Override
    public DelegateResponse process(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String operationCommand = getOperationCommand(ctx);
        operation = ctx.getOperationCode();
        logger_.trace("Operation command : " + operationCommand);
        try
        {
            if (operationCommand.equalsIgnoreCase("deleteProvisioningParameter"))
            {
                response = deleteProvisioningParameter(ctx);
            }
            else
            {
                if ("add".equalsIgnoreCase(operationCommand) && StringUtils.isEmpty(ctx.getStringValue("provisioningTargetLabel")))
                {
                    ctx.setValue("provisioningTargetLabel", ctx.getValue("provisioningTargetName"));
                }
                response = super.processRequest(ctx);
            }
        }
        catch (Exception e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNKNOWN_ERROR);
        }
        return response;
    }


    /**
     * Deletes the provisioning parameters.
     *
     * @param ctx the ctx
     * @return the delegate response
     */
    private DelegateResponse deleteProvisioningParameter(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            long targetParameterIndex = GetterUtil.getLong(ctx.getValue("targetParameterIndex").toString(), 0);
            ProvisioningTargetParameters provisioningTargetParameter = ProvisioningTargetParametersLocalServiceUtil
                    .getProvisioningTargetParameters(targetParameterIndex);
            ProvisioningTargetParametersLocalServiceUtil.deleteProvisioningTargetParameters(provisioningTargetParameter);
            response.setStatusKey(operation, ProvisioningErrorKeys.KEY_SUCCESS);
        }
        catch (PortalException e)
        {
            logger_.error("Error in deleting targetparamter" + e);
            response.setStatusKey(operation, ProvisioningErrorKeys.KEY_FAIL_TO_DELETE_PROVISIONING_TARGET_PARAMETER);
        }
        catch (SystemException e)
        {
            logger_.error("Error in deleting targetparamter" + e);
            response.setStatusKey(operation, ProvisioningErrorKeys.KEY_FAIL_TO_DELETE_PROVISIONING_TARGET_PARAMETER);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error("Error in deleting targetparamter" + e);
            response.setStatusKey(operation, ProvisioningErrorKeys.KEY_FAIL_TO_DELETE_PROVISIONING_TARGET_PARAMETER);
        }
        return response;
    }


    /**
     * Adds a new provisioning target and its target parameters.
     *
     * @param ctx the ctx
     * @param entity the entity
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    @Override
    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            // Adding ProvisioningTarget
            response = super.processCreate(ctx, entity);
            logger_.debug("Provisioning target added : " + response);
            if (response.isSucceeded())
            {
                // Adding Provisioning Target Parameters
                response = processProvisioningTargetParameters(ctx);
                if (response.isSucceeded())
                {
                    logger_.debug("Target parameter added : " + response);
                    response.setStatusKey(operation, ProvisioningErrorKeys.KEY_SUCCESS);
                }
            }
            else
            {
                response.setStatusKey(operation, ProvisioningErrorKeys.KEY_FAIL_TO_ADD_PROVISIONING_TARGETS);
            }
        }
        catch (AlepoCustomException ace)
        {
            logger_.error(ace);
            logger_.error(ace.getMessage());
            response.setStatus(ace);
        }
        catch (Exception e)
        {
            logger_.error(e);
            logger_.error(e.getMessage());
            response.setStatusKey(operation, ProvisioningErrorKeys.KEY_FAIL_TO_ADD_PROVISIONING_TARGETS);
        }
        return response;
    }


    /**
     * Updates the provisioning target and its target parameters.
     *
     * @param ctx the ctx
     * @param entity the entity
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    @Override
    public DelegateResponse processUpdate(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            response = super.processUpdate(ctx, entity);
            if (response.isSucceeded())
            {
                logger_.debug("Provisioning target updated : " + response);
                response = processProvisioningTargetParameters(ctx);
                if (response.isSucceeded())
                {
                    logger_.debug("Target parameter updated : " + response);
                    response.setStatusKey(operation, ProvisioningErrorKeys.KEY_SUCCESS);
                }
            }
            else
            {
                response.setStatusKey(operation, ProvisioningErrorKeys.KEY_FAIL_TO_UPDATE_PROVISIONING_TARGETS);
            }
            RestClientCache.getInstance().clearCache();
        }
        catch (AlepoCustomException ace)
        {
            logger_.error(ace);
            logger_.error(ace.getMessage());
            response.setStatus(ace);
        }
        catch (Exception e)
        {
            logger_.error(e);
            logger_.error(e.getMessage());
            response.setStatusKey(operation, ProvisioningErrorKeys.KEY_FAIL_TO_UPDATE_PROVISIONING_TARGETS);
        }
        return response;
    }


    /**
     * Determines add/update operation and depending on that allows to perform operation
     * on the target parameters.
     *
     * @param ctx the ctx
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    public DelegateResponse processProvisioningTargetParameters(DelegateContext ctx) throws AlepoCustomException
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            ProvisioningTargetsLocalServiceUtil.clearCache();
            ProvisioningTargets provisioningTargetsObj = ProvisioningTargetsLocalServiceUtil
                    .getProvisioningTargets(ctx.getValue("provisioningTargetName").toString());
            String operation = getOperationCommand();
            logger_.debug("Operation command : " + operation);
            if (ctx.containsKey("targetparameterindex") != false && ctx.getValue("targetparameterindex") != null)
            {
                Map<String, String[]> httpParameterMap = ctx.getHTTPParameterMap();
                String[] parameterIndexArray = httpParameterMap.get("targetparameterindex");
                String[] parameterNameArray = httpParameterMap.get("targetparametername");
                String[] parameterDescriptionArray = httpParameterMap.get("parameterdescription");
                for (int i = 0; i < parameterIndexArray.length; i++)
                {
                    String targetParameterName = GetterUtil.getString(parameterNameArray[i], "");
                    String parameterDescription = GetterUtil.getString(parameterDescriptionArray[i], "");
                    Long targetParameterIndex = Long.valueOf(GetterUtil.getLong(parameterIndexArray[i]));
                    if (!StringUtils.isEmpty(targetParameterName))
                    {
                        logger_.debug("Target Parameter Datails : " + targetParameterName + " and " + parameterDescription);
                        if ("ADD".equalsIgnoreCase(operation))
                        {
                            addProvisioningTargetParameter(targetParameterName, provisioningTargetsObj.getProvisioningTargetIndex(),
                                    parameterDescription);
                        }
                        else if ("UPDATE".equalsIgnoreCase(operation))
                        {
                            if (!StringUtils.isEmpty(targetParameterName))
                            {
                                try
                                {
                                    ProvisioningTargetParameters provisioningTargetParameters = ProvisioningTargetParametersLocalServiceUtil
                                            .getProvisioningTargetParameters(targetParameterIndex);
                                    updateProvisioningTargetParameter(provisioningTargetParameters, targetParameterName,
                                            provisioningTargetsObj.getProvisioningTargetIndex(), parameterDescription);
                                }
                                catch (Exception e)
                                {
                                    addProvisioningTargetParameter(targetParameterName, provisioningTargetsObj.getProvisioningTargetIndex(),
                                            parameterDescription);
                                }
                            }
                        }
                    }
                }
            }
            response.setStatusKey(ctx.getOperationCode(), ProvisioningErrorKeys.KEY_SUCCESS);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            logger_.error(e.getMessage());
            response.setStatusKey(operation, ProvisioningErrorKeys.KEY_FAIL_TO_PROCESS_PROVISIONING_TARGETS_PARAMETER);
        }
        catch (PortalException e)
        {
            logger_.error(e);
            logger_.error(e.getMessage());
            response.setStatusKey(operation, ProvisioningErrorKeys.KEY_NO_SUCH_PROVISIONING_TRAGET_EXISTS);
        }
        return response;
    }


    /**
     * Updates the provisioning target parameters.
     *
     * @param provisioningTargetParameters the provisioning target parameters
     * @param targetParameterName the target parameter name
     * @param provisioningTargetIndex the provisioning target index
     * @param parameterDescription the parameter description
     * @return the provisioning target parameters
     * @throws AlepoCustomException the alepo custom exception
     */
    private ProvisioningTargetParameters updateProvisioningTargetParameter(ProvisioningTargetParameters provisioningTargetParameters,
            String targetParameterName, long provisioningTargetIndex, String parameterDescription) throws AlepoCustomException
    {
        try
        {
            logger_.info("Update paramter for : " + targetParameterName);
            provisioningTargetParameters.setProvisioningTargetIndex(provisioningTargetIndex);
            provisioningTargetParameters.setTargetParameterName(targetParameterName);
            provisioningTargetParameters.setParameterDescription(parameterDescription);
            return ProvisioningTargetParametersLocalServiceUtil.updateProvisioningTargetParameters(provisioningTargetParameters);
        }
        catch (Exception addExp)
        {
            logger_.error(addExp);
            logger_.error(addExp.getMessage());
            throw new AlepoCustomException(operation, ProvisioningErrorKeys.KEY_FAIL_TO_UPDATE_PROVISIONING_TARGETS_PARAMETER);
        }
    }


    /**
     * Adds the provisioning target parameters.
     *
     * @param targetParameterName the target parameter name
     * @param provisioningTargetIndex the provisioning target index
     * @param parameterDescription the parameter description
     * @return the provisioning target parameters
     * @throws AlepoCustomException the alepo custom exception
     */
    private ProvisioningTargetParameters addProvisioningTargetParameter(String targetParameterName, long provisioningTargetIndex,
            String parameterDescription) throws AlepoCustomException
    {
        try
        {
            DynamicQuery dynamicQuery = ProvisioningTargetParametersLocalServiceUtil.dynamicQuery();
            dynamicQuery.setLimit(0, 1);
            dynamicQuery.setProjection(ProjectionFactoryUtil.max("targetParameterIndex"));
            List<Object> result = ProvisioningTargetParametersLocalServiceUtil.dynamicQuery(dynamicQuery);
            long maxIndex = 0L;
            if (result.get(0) != null && !result.isEmpty())
            {
                maxIndex = (Long) result.get(0);
            }
            long counterIndex = maxIndex + 1;
            logger_.info("Add paramter for provisioningTargetIndex : " + provisioningTargetIndex + " and paramter name : " + targetParameterName);
            ProvisioningTargetParameters provisioningTargetParameters = ProvisioningTargetParametersLocalServiceUtil
                    .createProvisioningTargetParameters(counterIndex);
            provisioningTargetParameters.setTargetParameterName(targetParameterName);
            provisioningTargetParameters.setParameterDescription(parameterDescription);
            provisioningTargetParameters.setProvisioningTargetIndex(provisioningTargetIndex);
            return ProvisioningTargetParametersLocalServiceUtil.addProvisioningTargetParameters(provisioningTargetParameters);
        }
        catch (Exception addExp)
        {
            logger_.error(addExp);
            logger_.error(addExp.getMessage());
            throw new AlepoCustomException(operation, ProvisioningErrorKeys.KEY_FAIL_TO_ADD_PROVISIONING_TARGETS_PARAMETER);
        }
    }
}

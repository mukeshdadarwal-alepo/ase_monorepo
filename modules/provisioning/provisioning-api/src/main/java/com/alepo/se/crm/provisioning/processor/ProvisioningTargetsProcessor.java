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
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The ProvisioningTargetsProcessor class extends the functionality of the
 * GenericEntityProcessor to specifically handle provisioning target related operations
 * within the system. It provides methods for creating, updating, deleting, and processing
 * provisioning target parameters.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ProvisioningTargetsProcessor extends GenericEntityProcessor
{

    /**
     * Constructs a new ProvisioningTargetsProcessor with the specified configuration
     * parameter. The processor is responsible for handling provisioning targets based on
     * the provided configuration.
     *
     * @param configurationParam the configuration parameter used to initialize the
     *            processor
     * @throws Exception if an error occurs during the initialization of the processor
     *
     * @AIGeneratedComment.
     */
    public ProvisioningTargetsProcessor(String configurationParam) throws Exception
    {
        super(configurationParam);
    }


    /**
     * The primary processing method for delegate operations. This method serves as the
     * entry point for processing various delegate requests and returns a DelegateResponse
     * that indicates the result of the processing.
     *
     * @param ctx the delegate context to be processed
     * @return DelegateResponse the response from processing the delegate context
     *
     * @AIGeneratedComment.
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
     * Executes the deletion of a provisioning parameter from the delegate context. This
     * method performs the necessary logic to remove the specified parameter and returns a
     * DelegateResponse that details the outcome of the deletion.
     *
     * @param ctx the delegate context containing the provisioning parameter to be deleted
     * @return DelegateResponse the response after the deletion of the provisioning
     *         parameter
     *
     * @AIGeneratedComment.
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
     * Handles the creation of a new entity within the delegate context. This method
     * orchestrates the creation process, ensuring that the new entity is properly
     * instantiated and persisted. It returns a DelegateResponse that reflects the success
     * or failure of the creation process.
     *
     * @param ctx the delegate context with the necessary information for entity creation
     * @param entity the class of the entity to be created
     * @return DelegateResponse the response that indicates the result of the creation
     *         operation
     * @throws AlepoCustomException if an error occurs during the creation process
     *
     * @AIGeneratedComment.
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
     * Processes an update request for a given entity. This method applies the necessary
     * updates to the entity within the context of a delegate operation and returns a
     * response representing the result of the update process.
     *
     * @param ctx the delegate context that contains the information for the update
     * @param entity the class of the entity that is to be updated
     * @return DelegateResponse the response indicating the outcome of the update process
     * @throws AlepoCustomException if there is an error during the update operation
     *
     * @AIGeneratedComment.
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
     * Processes provisioning target parameters based on the provided delegate context.
     * This method is responsible for handling the business logic associated with
     * provisioning target parameters within the delegate context and returns a response
     * indicative of the processing outcome.
     *
     * @param ctx the delegate context containing provisioning target parameters to
     *            process
     * @return DelegateResponse the response after processing the provisioning target
     *         parameters
     * @throws AlepoCustomException if there is an error during the processing
     *
     * @AIGeneratedComment.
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
     * Updates an existing provisioning target parameter. This method allows for modifying
     * the details of an existing parameter such as its name, index, or description. It
     * throws an AlepoCustomException if the update cannot be performed.
     *
     * @param provisioningTargetParameters the provisioning target parameters to update
     * @param targetParameterName the new name for the target parameter
     * @param provisioningTargetIndex the new index for the provisioning target
     * @param parameterDescription the new description of the target parameter
     * @return ProvisioningTargetParameters the updated provisioning target parameters
     * @throws AlepoCustomException if there is an error during the update operation
     *
     * @AIGeneratedComment.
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
     * Adds a new provisioning target parameter to the system. This method is used to
     * create a new parameter with the given name, index, and description. It throws an
     * AlepoCustomException if the operation cannot be completed.
     *
     * @param targetParameterName the name of the target parameter to add
     * @param provisioningTargetIndex the index of the provisioning target
     * @param parameterDescription a description of the target parameter
     * @return ProvisioningTargetParameters the newly created provisioning target
     *         parameters
     * @throws AlepoCustomException if there is an error during the operation
     *
     * @AIGeneratedComment.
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

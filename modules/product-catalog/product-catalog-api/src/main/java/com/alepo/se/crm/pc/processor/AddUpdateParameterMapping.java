package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.model.ParameterMapping;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ParameterMappingLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The AddUpdateParameterMapping class handles the addition and updating of parameter
 * mappings for service provisioning.
 *
 * It extends RequestProcessorAbstract to leverage common request processing
 * functionalities and provides specific implementations for handling parameter mappings
 * in a service provisioning context.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AddUpdateParameterMapping extends RequestProcessorAbstract
{

    /**
     * Constructor for AddUpdateParameterMapping which initializes the request processor.
     *
     * @throws AlepoCustomException If an error occurs during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public AddUpdateParameterMapping() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and performs the necessary updates to the parameter
     * mappings.
     *
     * @param ctx The delegate context containing information about the request.
     * @return A DelegateResponse object indicating the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        ServiceParameters serviceParameter = (ServiceParameters) ctx.getValue("entity");
        try
        {
            int targetParameterCount = updateParameterMapping(ctx, serviceParameter);
            logger_.debug("Service parameter added successfully with " + targetParameterCount + " target parameter mapping");
            response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_SUCCESS);
        }
        catch (AlepoCustomException exception)
        {
            response.setStatus(exception);
        }
        return response;
    }


    /**
     * Updates the parameter mapping for a service based on the provided context and
     * service parameters.
     *
     * @param ctx The delegate context containing environmental data for the operation.
     * @param serviceParameters The service parameters containing the mappings to be
     *            updated.
     * @return The number of updated mappings.
     * @throws AlepoCustomException If an error occurs during the update process.
     *
     * @AIGeneratedComment.
     */
    public int updateParameterMapping(DelegateContext ctx, ServiceParameters serviceParameters) throws AlepoCustomException
    {
        if (ctx.getValue("targetParameterIndex") == null || ctx.getValue("provisioningTargetIndex") == null)
        {
            return 0;
        }
        List<ParameterMapping> existingParameterMappingList = null;
        try
        {
            existingParameterMappingList = ParameterMappingLocalServiceUtil.findByServiceParameter(serviceParameters.getServiceParameterIndex());
        }
        catch (SystemException e)
        {
            logger_.error("Error in find By ServiceParameter list");
        }
        String[] targetParameters = ((String) ctx.getValue("targetParameterIndex")).split(",");
        String[] provisiongTragets = ((String) ctx.getValue("provisioningTargetIndex")).split(",");
        int targetParameterCount = 0;
        if (targetParameters != null && targetParameters.length > 0)
        {
            for (int index = 0; index < targetParameters.length; index++)
            {
                long targetParameterIndex = GetterUtil.getLong(targetParameters[index], 0);
                long provisioningTargetIndex = GetterUtil.getLong(provisiongTragets[index], 0);
                if (targetParameterIndex == 0)
                {
                    deleteParameter(provisioningTargetIndex, serviceParameters);
                    targetParameterCount--;
                }
                else
                {
                    addParameter(provisioningTargetIndex, serviceParameters, targetParameterIndex);
                    targetParameterCount++;
                }
            }
            deleteUnUsedParameter(serviceParameters, existingParameterMappingList, targetParameters);
        }
        else
        {
            deleteAllParamterMapping(serviceParameters, provisiongTragets);
        }
        return targetParameterCount;
    }


    /**
     * Deletes parameters from the service parameters that are not used in the current
     * target parameters list.
     *
     * @param serviceParameters The service parameters from which unused parameters should
     *            be deleted.
     * @param existingParameterMappingList The list of existing parameter mappings to
     *            check against.
     * @param targetParameters An array of target parameters to retain.
     * @throws NumberFormatException If parsing of the parameters' indices fails.
     *
     * @AIGeneratedComment.
     */
    private void deleteUnUsedParameter(ServiceParameters serviceParameters, List<ParameterMapping> existingParameterMappingList,
            String[] targetParameters) throws NumberFormatException
    // Converts the array of target parameters into a LinkedList for easier manipulation.
    // @AIGeneratedComment.
    {
        List<String> list = new LinkedList<String>(Arrays.asList(targetParameters));
        list.removeAll(Collections.singleton(""));
        List<Long> longList = new ArrayList<Long>();
        for (String s : list)
            longList.add(Long.parseLong(s));
        if (existingParameterMappingList != null && longList.size() < existingParameterMappingList.size())
        {
            logger_.info("Remove unused target parameter from Parameter Mapping");
            for (ParameterMapping object : existingParameterMappingList)
            {
                if (!longList.contains(object.getTargetParameterIndex()))
                {
                    logger_.debug("Remove unused target parameter : " + object.getTargetParameterIndex());
                    deleteParameter(object.getProvisioningTargetIndex(), serviceParameters);
                }
            }
        }
    }


    /**
     * Deletes all parameter mappings associated with the given service parameters for the
     * specified provisioning targets.
     *
     * @param serviceParameters The service parameters whose associated mappings are to be
     *            deleted.
     * @param provisiongTragets An array of provisioning target names for which the
     *            parameter mappings should be deleted.
     *
     * @AIGeneratedComment.
     */
    private void deleteAllParamterMapping(ServiceParameters serviceParameters, String[] provisiongTragets)
    {
        if (provisiongTragets.length > 0)
        {
            for (int index = 0; index < provisiongTragets.length; index++)
            {
                deleteParameter(GetterUtil.getLong(provisiongTragets[index], 0), serviceParameters);
            }
        }
    }


    /**
     * Deletes a parameter from a service parameter set based on the provisioning target
     * index.
     *
     * @param provisioningTargetIndex The index of the provisioning target from which the
     *            parameter should be deleted.
     * @param serviceParameters The set of service parameters from which the parameter
     *            should be deleted.
     *
     * @AIGeneratedComment.
     */
    private void deleteParameter(long provisioningTargetIndex, ServiceParameters serviceParameters)
    {
        try
        {
            ParameterMapping parameterMapping = ParameterMappingLocalServiceUtil.findByProvisioningTargetAndServiceParameter(provisioningTargetIndex,
                    serviceParameters.getServiceParameterIndex());
            ParameterMappingLocalServiceUtil.deleteParameterMapping(parameterMapping.getParameterMappingIndex());
            ParameterMappingLocalServiceUtil.clearCache();
        }
        catch (Exception e)
        {
            logger_.error("Error in deleting the parameter mapping");
        }
    }


    /**
     * Adds a parameter to a service parameter set at a specified index.
     *
     * @param provisioningTargetIndex The index of the provisioning target where the
     *            parameter should be added.
     * @param serviceParameters The set of service parameters to which the parameter
     *            should be added.
     * @param targetParameterIndex The index at which the parameter should be inserted.
     *
     * @AIGeneratedComment.
     */
    private void addParameter(long provisioningTargetIndex, ServiceParameters serviceParameters, long targetParameterIndex)
    {
        try
        {
            ParameterMapping parameterMapping = ParameterMappingLocalServiceUtil.findByProvisioningTargetAndServiceParameter(provisioningTargetIndex,
                    serviceParameters.getServiceParameterIndex());
            parameterMapping.setTargetParameterIndex(targetParameterIndex);
            ParameterMappingLocalServiceUtil.updateParameterMapping(parameterMapping);
        }
        catch (SystemException e)
        {
            try
            {
                ParameterMapping parameterMapping = ParameterMappingLocalServiceUtil.createParameterMapping(0L);
                parameterMapping.setParameterMappingIndex(CounterLocalServiceUtil.increment(ParameterMapping.class.getName()));
                parameterMapping.setServiceParameterIndex(serviceParameters.getServiceParameterIndex());
                parameterMapping.setProvisioningTargetIndex(provisioningTargetIndex);
                parameterMapping.setTargetParameterIndex(targetParameterIndex);
                ParameterMappingLocalServiceUtil.addParameterMapping(parameterMapping);
            }
            catch (Exception e2)
            {
                logger_.error("Error in adding the parameter mapping on service parameter update page");
            }
        }
        catch (Exception e)
        {
            logger_.error("Error in updating the parameter mapping");
        }
    }
}

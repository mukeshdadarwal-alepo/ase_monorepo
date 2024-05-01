/*
 * Alepo Copyright
 */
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
 * The Class AddUpdateParameterMapping.
 */
@Component(service = RequestProcessorAbstract.class)
public class AddUpdateParameterMapping extends RequestProcessorAbstract
{

    /**
     * Instantiates a new adds the update parameter mapping.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public AddUpdateParameterMapping() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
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
     * Update parameter mapping.
     * 
     * @param ctx the ctx
     * @param serviceParameters the service parameters
     * @return the int
     * @throws AlepoCustomException the alepo custom exception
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
     * @param serviceParameters
     * @param existingParameterMappingList
     * @param targetParameters
     * @throws NumberFormatException
     */
    private void deleteUnUsedParameter(ServiceParameters serviceParameters, List<ParameterMapping> existingParameterMappingList,
            String[] targetParameters) throws NumberFormatException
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
     * Delete all paramter mapping.
     * 
     * @param serviceParameters the service parameters
     * @param provisiongTragets the provisiong tragets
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
     * Delete parameter.
     * 
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameters the service parameters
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
     * Adds the parameter.
     * 
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameters the service parameters
     * @param targetParameterIndex the target parameter index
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

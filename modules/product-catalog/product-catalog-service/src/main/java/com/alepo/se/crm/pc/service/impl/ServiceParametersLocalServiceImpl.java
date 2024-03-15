/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.exception.NoSuchServiceParametersException;
import com.alepo.se.crm.pc.model.ParameterMapping;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ParameterMappingLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.ServiceParametersLocalServiceBaseImpl;
import com.alepo.se.crm.pc.service.persistence.ParameterMappingUtil;
import com.alepo.se.crm.pc.service.persistence.ServiceParametersUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.google.gson.internal.LinkedTreeMap;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the service parameters local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.ServiceParametersLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceParametersLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.ServiceParameters", service = AopService.class)
public class ServiceParametersLocalServiceImpl extends ServiceParametersLocalServiceBaseImpl
{

    /** The Constant logger. */
    private static final Log logger = LogFactoryUtil.getLog(ServiceParametersLocalServiceImpl.class);
    private static Map<String, List<ServiceParameters>> allServiceParamListMap = new ConcurrentHashMap<String, List<ServiceParameters>>();
    private static Map<Long, Map<String, ServiceParameters>> parameterMapByServiceOption = new ConcurrentHashMap<Long, Map<String, ServiceParameters>>();
    private static Map<String, ServiceParameters> serviceParameterMapByServiceOptionInputColumn = new ConcurrentHashMap<String, ServiceParameters>();


    /**
     * Returns the list of service overridden parameters.
     * 
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @return the overriden service paramters
     * @throws SystemException the system exception
     */
    public List<ServiceParameters> getOverridenServiceParamters(int serviceIndex, int serviceOptionIndex) throws SystemException
    {
        return this.serviceParametersPersistence.findByOverridenAllParameter(serviceIndex, serviceOptionIndex);
    }


    /**
     * Returns the list of service parameters.
     * 
     * @param serviceIndex the service index
     * @return the service paramters
     * @throws SystemException the system exception
     */
    public List<ServiceParameters> getServiceParamters(int serviceIndex) throws SystemException
    {
        return this.serviceParametersPersistence.findByOverridenAllParameter(serviceIndex, 0);
    }


    /**
     * Returns the merged list of service parameters for service & service option name.
     * The service level service parameter will get overridden with service option level
     * service parameter.
     * 
     * @param serviceOption the service option
     * @return HashMap<String, ServiceParameters>
     * @throws SystemException the system exception
     */
    public Map<String, ServiceParameters> getAllServiceParameter(ServiceOptions serviceOption) throws SystemException
    {
        if (parameterMapByServiceOption.isEmpty() || !parameterMapByServiceOption.containsKey(serviceOption.getServiceOptionIndex()))
        {
            synchronized (parameterMapByServiceOption)
            {
                Map<String, ServiceParameters> parameterMap = new LinkedTreeMap<String, ServiceParameters>(String.CASE_INSENSITIVE_ORDER);
                // GET SERVICE OPTION LEVEL PARAMETER LIST
                List<ServiceParameters> listServiceOptionParameters = getOverridenServiceParamters(serviceOption.getServiceIndex(),
                        (int) serviceOption.getServiceOptionIndex());
                // GET SERVICE LEVEL PARAMETER LIST
                List<ServiceParameters> listServiceParameters = getServiceParamters(serviceOption.getServiceIndex());
                // ADD SERVICE LEVEL PARAMETERS
                if (listServiceParameters != null && listServiceParameters.size() != 0)
                {
                    for (ServiceParameters parameter : listServiceParameters)
                    {
                        parameterMap.put(parameter.getParameterName(), parameter);
                    }
                }
                // OVERRIDE SERVICE LEVEL PARAMETERS WITH SERVICE OPTION LEVEL PARAMETERS
                if (listServiceOptionParameters != null && listServiceOptionParameters.size() != 0)
                {
                    for (ServiceParameters parameter : listServiceOptionParameters)
                    {
                        parameterMap.put(parameter.getParameterName(), parameter);
                    }
                }
                parameterMapByServiceOption.put(serviceOption.getServiceOptionIndex(), parameterMap);
            }
        }
        return parameterMapByServiceOption.get(serviceOption.getServiceOptionIndex());
    }


    /**
     * Returns the service parameter object, if exists with the service at service level
     * or overrides the parameter which has service transaction column containing input
     * date value or returns null if not.
     * 
     * @param serviceOptionIndex the service option index
     * @param inputData the input data
     * @return the service parameter
     */
    public ServiceParameters getServiceParameter(int serviceOptionIndex, int serviceIndex, String inputData)
    {
        String mapKey = serviceOptionIndex + StringPool.COLON + serviceIndex + StringPool.COLON + inputData;
        try
        {
            if (serviceParameterMapByServiceOptionInputColumn.isEmpty() || !serviceParameterMapByServiceOptionInputColumn.containsKey(mapKey))
            {
                synchronized (serviceParameterMapByServiceOptionInputColumn)
                {
                    DynamicQuery dynamicQuery = ServiceParametersLocalServiceUtil.dynamicQuery()
                            .add(PropertyFactoryUtil.forName("serviceIndex").eq(serviceIndex))
                            .add(RestrictionsFactoryUtil.or(PropertyFactoryUtil.forName("serviceOptionIndex").eq(serviceOptionIndex),
                                    PropertyFactoryUtil.forName("serviceOptionIndex").ge(0)))
                            .add(RestrictionsFactoryUtil.ilike("serviceTransactionColumn", inputData))
                            .addOrder(PropertyFactoryUtil.forName("serviceOptionIndex").asc());
                    List<Object> serviceParamList = ServiceParametersLocalServiceUtil.dynamicQuery(dynamicQuery);
                    ServiceParameters serviceParameters = ServiceParametersLocalServiceUtil.createServiceParameters(0L);
                    if (serviceParamList.size() > 0)
                    {
                        serviceParameters = (ServiceParameters) serviceParamList.get(0);
                    }
                    serviceParameterMapByServiceOptionInputColumn.put(mapKey, serviceParameters);
                }
            }
        }
        catch (Exception e)
        {
            logger.error("error in fetching servicePrameter which serviceTransactionColumn contains " + inputData);
            logger.error(e);
        }
        return serviceParameterMapByServiceOptionInputColumn.get(mapKey);
    }


    /*
     * Returns all the service parameters.
     * 
     * @see com.alepo.product.ase.service.ServiceParametersLocalService#getAllParameters(
     * int, int)
     */
    public List<ServiceParameters> getAllParameters(int serviceIndex, int serviceOptionIndex) throws SystemException
    {
        List<ServiceParameters> returnList = new ArrayList<ServiceParameters>();
        if (allServiceParamListMap.isEmpty() || !allServiceParamListMap.containsKey(serviceIndex + StringPool.COLON + serviceOptionIndex))
        {
            synchronized (allServiceParamListMap)
            {
                List<ServiceParameters> allParameters = ServiceParametersUtil.findByOverridenAllParameter(serviceIndex, 0);
                List<ServiceParameters> overridenParameters = ServiceParametersUtil.findByOverridenAllParameter(serviceIndex, serviceOptionIndex);
                Map<String, ServiceParameters> overridenParameterMap = new HashMap<String, ServiceParameters>();
                for (ServiceParameters parameter : overridenParameters)
                {
                    overridenParameterMap.put(parameter.getParameterName(), parameter);
                }
                for (ServiceParameters parameter : allParameters)
                {
                    ServiceParameters ovr = overridenParameterMap.get(parameter.getParameterName());
                    if (ovr != null)
                    {
                        returnList.add(ovr);
                    }
                    else
                    {
                        returnList.add(parameter);
                    }
                }
                allServiceParamListMap.put(serviceIndex + StringPool.COLON + serviceOptionIndex, returnList);
            }
        }
        return allServiceParamListMap.get(serviceIndex + StringPool.COLON + serviceOptionIndex);
    }


    /*
     * Finds the service parameters based on service options.
     * 
     * @see com.alepo.product.ase.service.ServiceParametersLocalService#
     * findParameterServiceAndServiceOptions(java.lang.String, int, int)
     */
    public ServiceParameters findParameterServiceAndServiceOptions(String serviceParam, int serviceIndex, int serviceOptionIndex)
            throws SystemException
    {
        try
        {
            return ServiceParametersUtil.findByOverridenParameterName(serviceParam, serviceIndex, serviceOptionIndex);
        }
        catch (NoSuchServiceParametersException nexception)
        {
            return getServiceLevelParameter(serviceParam, serviceIndex);
        }
    }


    /**
     * Returns the service level parameters.
     * 
     * @param serviceParam the service param
     * @param serviceIndex the service index
     * @return the service level parameter
     * @throws SystemException the system exception
     */
    private ServiceParameters getServiceLevelParameter(String serviceParam, int serviceIndex) throws SystemException
    {
        try
        {
            return ServiceParametersUtil.findByOverridenParameterName(serviceParam, serviceIndex, 0);
        }
        catch (NoSuchServiceParametersException nexception)
        {
            throw new SystemException(nexception);
        }
    }


    /*
     * Deletes the service parameters.
     * 
     * @see com.alepo.product.ase.service.base.ServiceParametersLocalServiceBaseImpl#
     * deleteServiceParameters(com.alepo.product.ase.model.ServiceParameters)
     */
    @Override
    public ServiceParameters deleteServiceParameters(ServiceParameters serviceParameters) throws SystemException, AlepoRollBackException
    {
        if (serviceParameters.getServiceOptionIndex() == 0)
        {
            DependentCheckUtil.getInstance().validateDependencies("serviceParameter", serviceParameters.getParameterName(), serviceParameters);
        }
        else
        {
            DependentCheckUtil.getInstance().validateDependencies("optionParameter", serviceParameters.getParameterName(), serviceParameters);
        }
        clearCache();
        return super.deleteServiceParameters(serviceParameters);
    }


    /*
     * Adds the service parameters.
     * 
     * @see com.alepo.product.ase.service.base.ServiceParametersLocalServiceBaseImpl#
     * addServiceParameters(com.alepo.product.ase.model.ServiceParameters)
     */
    @Override
    public ServiceParameters addServiceParameters(ServiceParameters serviceParameters) throws SystemException, AlepoRollBackException
    {
        validateServiceParameters(serviceParameters, "Add");
        setPreRequisite(serviceParameters);
        clearCache();
        return super.addServiceParameters(serviceParameters);
    }


    /**
     * Validates the service parameters.
     * 
     * @param serviceParameters the service parameters
     * @param operation the operation
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
     */
    private void validateServiceParameters(ServiceParameters serviceParameters, String operation) throws AlepoRollBackException, SystemException
    {
        DynamicQuery query2 = ServiceParametersLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("serviceIndex").eq(serviceParameters.getServiceIndex()))
                .add(PropertyFactoryUtil.forName("displayOrder").eq(serviceParameters.getDisplayOrder()))
                .add(PropertyFactoryUtil.forName("serviceOptionIndex").eq(serviceParameters.getServiceOptionIndex()));
        List<Object> serviceParameterList1 = ServiceParametersLocalServiceUtil.dynamicQuery(query2);
        if (operation.equalsIgnoreCase("ADD") && serviceParameterList1.size() > 0)
        {
            throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_DUPLICATE_DISPLAY_ORDER, serviceParameters.getDisplayOrder() + "");
        }
        if (operation.equalsIgnoreCase("Update") && serviceParameterList1.size() > 1)
        {
            throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_DUPLICATE_DISPLAY_ORDER, serviceParameters.getDisplayOrder() + "");
        }
        if (operation.equalsIgnoreCase("ADD"))
        {
            DynamicQuery query1 = ServiceParametersLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("serviceIndex").eq(serviceParameters.getServiceIndex()))
                    .add(PropertyFactoryUtil.forName("parameterName").eq(serviceParameters.getParameterName()))
                    .add(PropertyFactoryUtil.forName("serviceOptionIndex").eq(serviceParameters.getServiceOptionIndex()));
            List<Object> serviceParameterList = ServiceParametersLocalServiceUtil.dynamicQuery(query1);
            if (serviceParameterList.size() > 0)
            {
                throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_DUPLICATE_PARAMETER_NMAE, serviceParameters.getParameterName());
            }
        }
    }


    /*
     * Updates the service parameters.
     * 
     * @see com.alepo.product.ase.service.base.ServiceParametersLocalServiceBaseImpl#
     * updateServiceParameters(com.alepo.product.ase.model.ServiceParameters)
     */
    @Override
    public ServiceParameters updateServiceParameters(ServiceParameters serviceParameters) throws SystemException, AlepoRollBackException
    {
        // TODO Auto-generated method stub
        validateServiceParameters(serviceParameters, "Update");
        setPreRequisite(serviceParameters);
        clearCache();
        return super.updateServiceParameters(serviceParameters);
    }


    private void setPreRequisite(ServiceParameters serviceParameters)
    {
        if (serviceParameters.getExternalProcessor().equalsIgnoreCase("Services"))
        { // set display type to hidden
            serviceParameters.setDisplayType(4);
        }
    }


    /*
     * Returns the service parameter based on inventory type.
     * 
     * @see com.alepo.product.ase.service.ServiceParametersLocalService#
     * getServiceParameterByInventoryType(int)
     */
    public List<ServiceParameters> getServiceParameterByInventoryType(int inventoryTypeIndex) throws SystemException
    {
        return this.serviceParametersPersistence.findByInventoryType(inventoryTypeIndex);
    }


    /**
     * Clones the service parameters.
     * 
     * @param olServiceParameters the ol service parameters
     * @param serviceIndex the new service index
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
     */
    public void clonedServiceParameters(List<ServiceParameters> olServiceParameters, Long serviceIndex, Long serviceOptionIndex)
            throws AlepoRollBackException, SystemException
    {
        for (ServiceParameters oldServiceParameter : olServiceParameters)
        {
            ServiceParameters cloneServiceParameter = (ServiceParameters) oldServiceParameter.clone();
            cloneServiceParameter.setServiceParameterIndex(CounterLocalServiceUtil.increment(ServiceParameters.class.getName()));
            if (serviceOptionIndex == null)
            {
                cloneServiceParameter.setServiceIndex(serviceIndex.intValue());
            }
            else
            {
                cloneServiceParameter.setServiceIndex(serviceIndex.intValue());
                cloneServiceParameter.setServiceOptionIndex(serviceOptionIndex.intValue());
            }
            ServiceParameters newServiceParameter = ServiceParametersLocalServiceUtil.addServiceParameters(cloneServiceParameter);
            List<ParameterMapping> parameterMappings = ParameterMappingLocalServiceUtil
                    .findByServiceParameter(oldServiceParameter.getServiceParameterIndex());
            for (ParameterMapping parameterMapping : parameterMappings)
            {
                ParameterMapping cloneParameterMapping = (ParameterMapping) parameterMapping.clone();
                cloneParameterMapping.setParameterMappingIndex(CounterLocalServiceUtil.increment(ParameterMapping.class.getName()));
                cloneParameterMapping.setServiceParameterIndex(newServiceParameter.getServiceParameterIndex());
                ParameterMappingLocalServiceUtil.addParameterMapping(cloneParameterMapping);
            }
        }
    }


    /**
     * Delete the overRidden service parameter
     * 
     * @param service Index
     * @param service option index
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
     */
    public void deleteOverriddenServiceParameter(int serviceIndex, Long serviceOptionIndex) throws SystemException, AlepoRollBackException
    {
        List<ServiceParameters> overridden = getOverridenServiceParamters(serviceIndex, serviceOptionIndex.intValue());
        for (ServiceParameters optionParam : overridden)
        {
            ServiceParametersLocalServiceUtil.deleteServiceParameters(optionParam);
        }
    }


    public void clearCache()
    {
        logger.debug("Clearing ServiceParameter cache...");
        synchronized (allServiceParamListMap)
        {
            allServiceParamListMap.clear();
        }
        synchronized (parameterMapByServiceOption)
        {
            parameterMapByServiceOption.clear();
        }
        synchronized (serviceParameterMapByServiceOptionInputColumn)
        {
            serviceParameterMapByServiceOptionInputColumn.clear();
        }
    }


    public boolean isAnyOtherSubscriptionIdentifierAlreadyExist(int serviceIndex, int serviceOptionIndex, long serviceParameterIndex)
            throws SystemException, AlepoRollBackException
    {
        boolean flag = false;
        DynamicQuery serviceParameterQuery = ServiceParametersLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("serviceIndex").eq(serviceIndex))
                .add(RestrictionsFactoryUtil.or(PropertyFactoryUtil.forName("serviceOptionIndex").eq(serviceOptionIndex),
                        PropertyFactoryUtil.forName("serviceOptionIndex").eq(0)))
                .add(PropertyFactoryUtil.forName("serviceIdentifier").eq(true));
        List<Object> serviceParameterList = ServiceParametersLocalServiceUtil.dynamicQuery(serviceParameterQuery);
        logger.info("serviceParameterList size :" + serviceParameterList.size());
        for (Object parameter : serviceParameterList)
        {
            ServiceParameters serviceParameter = (ServiceParameters) parameter;
            if (serviceParameter.getServiceParameterIndex() != serviceParameterIndex && serviceParameter.isServiceIdentifier())
            {
                flag = true;
            }
        }
        logger.info("flag :" + flag);
        return flag;
    }


    /**
     * Returns the list of subscription identifier name.
     * 
     * @throws SystemException the system exception
     */
    public Set<String> getSubscriptionIdentifierParameterNameSet()
    {
        Set<String> identifierSet = new LinkedHashSet<>();
        List<ServiceParameters> serviceParameterList;
        try
        {
            serviceParameterList = this.serviceParametersPersistence.findBySubscriptionIdentifierParameter(true);
            serviceParameterList.forEach(item -> identifierSet.add(item.getParameterName().toLowerCase()));
        }
        catch (SystemException e)
        {
            logger.warn("Subscription identifiers not found!");
        }
        return identifierSet;
    }


    public List<ServiceParameters> getSubscriptionIdentifierParameters() throws SystemException
    {
        return this.serviceParametersPersistence.findBySubscriptionIdentifierParameter(true);
    }


    public Set<String> getSubscriptionIdentifierParameterNameSet(int serviceIndex)
    {
        Set<String> identifierSet = new LinkedHashSet<>();
        List<ServiceParameters> serviceParameterList;
        try
        {
            serviceParameterList = this.serviceParametersPersistence.findByServiceAndSubscriptionIdentifierParameter(serviceIndex, true);
            serviceParameterList.forEach(item -> identifierSet.add(item.getParameterName().toLowerCase()));
        }
        catch (SystemException e)
        {
            logger.warn("Subscription identifiers not found for service!");
        }
        return identifierSet;
    }


    /**
     * @param serviceIndex
     * @param targetParamName
     * @param taregetIndex
     * @return
     * @throws SystemException
     * @throws PortalException
     * @throws AlepoRollBackException
     * 
     *             fetches default value configured in the service parameter which is
     *             mapped to a give provisioningTarget and provisioningTarget Parameter
     */
    public String fetchValueByProvisioningTargetAndTargetParam(int serviceIndex, String targetParamName, int taregetIndex)
            throws SystemException, PortalException, AlepoRollBackException
    {
        Method getProvisioningTargetParameters = getMethod("com.alepo.se.crm.provisioning.service.ProvisioningTargetParametersLocalServiceUtil",
                "getProvisioningTargetParameters");
        Method getTargetParameterName = getMethod("com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters", "getTargetParameterName");
        List<ServiceParameters> paramsList = ServiceParametersLocalServiceUtil.getServiceParamters(serviceIndex);
        for (ServiceParameters param : paramsList)
        {
            long serviceParameterIndex = param.getServiceParameterIndex();
            logger.debug(param.getParameterName());
            List<ParameterMapping> parameterMappingList = ParameterMappingUtil.findByProvisioningTargetAndServiceParameter(taregetIndex,
                    serviceParameterIndex);
            if (parameterMappingList.size() != 0)
            {
                ParameterMapping parameterMapping = parameterMappingList.get(0);
                String defaultValue = getDefaultvalue(getProvisioningTargetParameters, getTargetParameterName, param, parameterMapping,
                        targetParamName);
                if (!Objects.isNull(defaultValue))
                {
                    return defaultValue;
                }
            }
        }
        throw new AlepoRollBackException(BasicErrorCodes.KEY_RECORD_NOT_FOUND);
    }


    private String getDefaultvalue(Method getProvisioningTargetParameters, Method getTargetParameterName, ServiceParameters param,
            ParameterMapping parameterMapping, String targetParamName)
    {
        try
        {
            Object targetParameterObj = getProvisioningTargetParameters.invoke(null, parameterMapping.getTargetParameterIndex());
            String targetParameterName = String.valueOf(getTargetParameterName.invoke(targetParameterObj));
            logger.debug("mapped to : " + targetParameterName);
            if (targetParameterName.equals(targetParamName))
            {
                return param.getDefaultValue();
            }
        }
        catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e)
        {
            logger.debug("Error occurred while processing :" + e.getMessage());
        }
        return null;
    }


    private Method getMethod(String className, String methodName) throws AlepoRollBackException
    {
        try
        {
            if (methodName.equalsIgnoreCase("getProvisioningTargetParameters"))
            {
                return Class.forName(className).getMethod(methodName, long.class);
            }
            else
            {
                return Class.forName(className).getMethod(methodName);
            }
        }
        catch (NoSuchMethodException | SecurityException | ClassNotFoundException e)
        {
            throw new AlepoRollBackException("getMethod", BasicErrorCodes.KEY_FAILED_TO_PROCESS_OPERATION);
        }
    }
}
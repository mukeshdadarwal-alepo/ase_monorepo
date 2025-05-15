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
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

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
 * Provides an implementation for the local service parameters. This class extends
 * ServiceParametersLocalServiceBaseImpl to offer concrete implementations for the methods
 * defined in the base class. It is used to manage service parameters that are specific to
 * the local environment or instance.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.ServiceParameters", service = AopService.class)
public class ServiceParametersLocalServiceImpl extends ServiceParametersLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.ServiceParametersLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil</code>.
     */

    private static final Log logger = LogFactoryUtil.getLog(ServiceParametersLocalServiceImpl.class);
    /**
     * A concurrent hash map to store lists of all service parameters, indexed by a string
     * key. This provides thread-safe access to service parameters lists.
     *
     * @AIGeneratedComment.
     */
    private static Map<String, List<ServiceParameters>> allServiceParamListMap = new ConcurrentHashMap<String, List<ServiceParameters>>();
    /**
     * A concurrent hash map that maps service option IDs to their corresponding maps of
     * service parameters. This allows for thread-safe access and modification of service
     * parameters by service option.
     *
     * @AIGeneratedComment.
     */
    private static Map<Long, Map<String, ServiceParameters>> parameterMapByServiceOption = new ConcurrentHashMap<Long, Map<String, ServiceParameters>>();
    /**
     * A concurrent hash map to store service parameters indexed by service option input
     * column names. This structure is thread-safe and allows concurrent access.
     *
     * @AIGeneratedComment.
     */
    private static Map<String, ServiceParameters> serviceParameterMapByServiceOptionInputColumn = new ConcurrentHashMap<String, ServiceParameters>();


    /**
     * Obtains a list of overridden service parameters for a specified service and service
     * option index. It throws a SystemException in case of retrieval issues.
     *
     * @param serviceIndex The index of the service.
     * @param serviceOptionIndex The index of the service option.
     * @return A list of overridden ServiceParameters.
     * @throws SystemException If the retrieval process encounters a system error.
     *
     * @AIGeneratedComment.
     */
    public List<ServiceParameters> getOverridenServiceParamters(int serviceIndex, int serviceOptionIndex) throws SystemException
    {
        return this.serviceParametersPersistence.findByOverridenAllParameter(serviceIndex, serviceOptionIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Fetches a list of ServiceParameters based on the service index provided. In case of
     * failure during the process, a SystemException is thrown.
     *
     * @param serviceIndex The index identifying the service.
     * @return A list of ServiceParameters associated with the given service index.
     * @throws SystemException If there is an error in retrieving the service parameters.
     *
     * @AIGeneratedComment.
     */
    public List<ServiceParameters> getServiceParamters(int serviceIndex) throws SystemException
    {
        return this.serviceParametersPersistence.findByOverridenAllParameter(serviceIndex, 0, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a map of all service parameters associated with a given service option.
     * This method throws a SystemException if it encounters issues during the retrieval
     * process.
     *
     * @param serviceIndex The service index
     * @param serviceOptionIndex The service option index
     * @return A map of parameter names to ServiceParameters objects.
     * @throws SystemException If retrieval of parameters fails due to a system error.
     *
     * @AIGeneratedComment.
     */
    public Map<String, ServiceParameters> getAllServiceParameter(int serviceIndex, long serviceOptionIndex)
    {
        if (parameterMapByServiceOption.isEmpty() || !parameterMapByServiceOption.containsKey(serviceOptionIndex))
        {
            synchronized (parameterMapByServiceOption)
            {
                /**
                 * Creates a LinkedTreeMap to store service parameters with
                 * case-insensitive keys for ordering. This ensures that parameter lookups
                 * are not sensitive to the case of the key.
                 *
                 * @AIGeneratedComment.
                 */
                Map<String, ServiceParameters> parameterMap = new LinkedTreeMap<>(String.CASE_INSENSITIVE_ORDER);
                // GET SERVICE OPTION LEVEL PARAMETER LIST
                List<ServiceParameters> listServiceOptionParameters = getOverridenServiceParamters(serviceIndex, (int) serviceOptionIndex);
                // GET SERVICE LEVEL PARAMETER LIST
                List<ServiceParameters> listServiceParameters = getServiceParamters(serviceIndex);
                // ADD SERVICE LEVEL PARAMETERS
                if ((listServiceParameters != null) && (listServiceParameters.size() != 0))
                {
                    for (ServiceParameters parameter : listServiceParameters)
                    {
                        parameterMap.put(parameter.getParameterName(), parameter);
                    }
                }
                // OVERRIDE SERVICE LEVEL PARAMETERS WITH SERVICE OPTION LEVEL PARAMETERS
                if ((listServiceOptionParameters != null) && (listServiceOptionParameters.size() != 0))
                {
                    for (ServiceParameters parameter : listServiceOptionParameters)
                    {
                        parameterMap.put(parameter.getParameterName(), parameter);
                    }
                }
                parameterMapByServiceOption.put(serviceOptionIndex, parameterMap);
            }
        }
        return parameterMapByServiceOption.get(serviceOptionIndex);
    }


    /**
     * Retrieves a map of all service parameters associated with a given service option.
     * This method throws a SystemException if it encounters issues during the retrieval
     * process.
     *
     * @param serviceOption The ServiceOptions object for which parameters are to be
     *            retrieved.
     * @return A map of parameter names to ServiceParameters objects.
     * @throws SystemException If retrieval of parameters fails due to a system error.
     *
     * @AIGeneratedComment.
     */
    public Map<String, ServiceParameters> getAllServiceParameter(ServiceOptions serviceOption)
    {
        return getAllServiceParameter(serviceOption.getServiceIndex(), serviceOption.getServiceOptionIndex());
    }


    /**
     * Gets a specific ServiceParameters instance based on the service option index,
     * service index, and input data.
     *
     * @param serviceOptionIndex The index representing the service option.
     * @param serviceIndex The index representing the service.
     * @param inputData The input data used to identify the specific ServiceParameters.
     * @return The corresponding ServiceParameters object, or null if no matching
     *         parameter is found.
     *
     * @AIGeneratedComment.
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


    /**
     * Retrieves all parameters for a given service and service option index. This method
     * may throw a SystemException if it encounters issues during retrieval.
     *
     * @param serviceIndex The index of the service.
     * @param serviceOptionIndex The index of the service option.
     * @return A list of ServiceParameters for the specified service and option index.
     * @throws SystemException If retrieval of parameters fails due to a system error.
     *
     * @AIGeneratedComment.
     */
    public List<ServiceParameters> getAllParameters(int serviceIndex, int serviceOptionIndex) throws SystemException
    {
        List<ServiceParameters> returnList = new ArrayList<ServiceParameters>();
        if (allServiceParamListMap.isEmpty() || !allServiceParamListMap.containsKey(serviceIndex + StringPool.COLON + serviceOptionIndex))
        {
            synchronized (allServiceParamListMap)
            {
                List<ServiceParameters> allParameters = ServiceParametersUtil.findByOverridenAllParameter(serviceIndex, 0,
                        CompanyThreadLocal.getCompanyId());
                List<ServiceParameters> overridenParameters = ServiceParametersUtil.findByOverridenAllParameter(serviceIndex, serviceOptionIndex,
                        CompanyThreadLocal.getCompanyId());
                /**
                 * Initializes an empty HashMap to store overridden service parameters
                 * with case-sensitive keys.
                 *
                 * @AIGeneratedComment.
                 */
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


    /**
     * Finds and returns the service parameters associated with a specific service and
     * service option. This method is useful for determining the effective parameters that
     * apply to a service option, including any overrides.
     *
     * @param serviceParam The name of the service parameter to find.
     * @param serviceIndex The index of the service associated with the parameter.
     * @param serviceOptionIndex The index of the service option associated with the
     *            parameter.
     * @return The service parameters object if found, otherwise null.
     *
     * @AIGeneratedComment.
     */
    public ServiceParameters findParameterServiceAndServiceOptions(String serviceParam, int serviceIndex, int serviceOptionIndex)
            throws SystemException
    {
        try
        {
            return ServiceParametersUtil.findByOverridenParameterName(serviceParam, serviceIndex, serviceOptionIndex,
                    CompanyThreadLocal.getCompanyId());
        }
        catch (NoSuchServiceParametersException nexception)
        {
            return getServiceLevelParameter(serviceParam, serviceIndex);
        }
    }


    /**
     * Retrieves service parameters at the service level based on the provided parameter
     * name and service index. This method is used to fetch specific service parameters
     * that are not overridden at the service option level.
     *
     * @param serviceParam The name of the service parameter to retrieve.
     * @param serviceIndex The index of the service associated with the parameter.
     * @return The service parameters object if found, otherwise null.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
    private ServiceParameters getServiceLevelParameter(String serviceParam, int serviceIndex) throws SystemException
    {
        try
        {
            return ServiceParametersUtil.findByOverridenParameterName(serviceParam, serviceIndex, 0, CompanyThreadLocal.getCompanyId());
        }
        catch (NoSuchServiceParametersException nexception)
        {
            throw new SystemException(nexception);
        }
    }


    /**
     * Deletes the specified service parameters from the system. This method is used to
     * remove service parameters that are no longer needed or have become obsolete.
     *
     * @param serviceParameters The service parameters to be deleted.
     * @return The service parameters object that was deleted.
     * @throws SystemException If there is a system-level error during the deletion
     *             process.
     * @throws AlepoRollBackException If the transaction needs to be rolled back due to an
     *             inconsistency or error.
     *
     * @AIGeneratedComment.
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


    /**
     * Adds new service parameters to the system. This method is used to create a new set
     * of service parameters that can be associated with services and service options.
     *
     * @param serviceParameters The new service parameters to add to the system.
     * @return The service parameters object after it has been added to the system.
     * @throws SystemException If there is a system-level error during the addition
     *             process.
     * @throws AlepoRollBackException If the transaction needs to be rolled back due to an
     *             inconsistency or error.
     *
     * @AIGeneratedComment.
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
     * Validates the given service parameters against business rules and
     * operation-specific conditions. This method is used internally to ensure data
     * integrity before performing operations like add, update, or delete.
     *
     * @param serviceParameters The service parameters to validate.
     * @param operation The type of operation (e.g., 'add', 'update', 'delete') for which
     *            the validation is being performed.
     * @throws AlepoRollBackException If the validation fails and the transaction needs to
     *             be rolled back.
     * @throws SystemException If there is a system-level error during the validation
     *             process.
     *
     * @AIGeneratedComment.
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


    /**
     * Updates an existing set of service parameters with new information. This method is
     * used to modify service parameters and ensure that changes are persisted in the
     * system.
     *
     * @param serviceParameters The service parameters object containing the updated
     *            information.
     * @return The updated service parameters object after the changes have been saved.
     * @throws SystemException If there is a system-level error during the update process.
     * @throws AlepoRollBackException If the transaction needs to be rolled back due to an
     *             inconsistency or error.
     *
     * @AIGeneratedComment.
     */
    @Override
    public ServiceParameters updateServiceParameters(ServiceParameters serviceParameters) throws SystemException, AlepoRollBackException
    {
        validateServiceParameters(serviceParameters, "Update");
        setPreRequisite(serviceParameters);
        clearCache();
        return super.updateServiceParameters(serviceParameters);
    }


    /**
     * Sets prerequisite conditions for a service parameter before it is processed
     * further. This method may involve setting default values or validating the state of
     * the service parameter.
     *
     * @param serviceParameters The service parameters object to set prerequisites for.
     *
     * @AIGeneratedComment.
     */
    private void setPreRequisite(ServiceParameters serviceParameters)
    {
        if (serviceParameters.getExternalProcessor().equalsIgnoreCase("Services"))
        { // set display type to hidden
            serviceParameters.setDisplayType(4);
        }
    }


    /**
     * Retrieves a list of service parameters associated with a specific inventory type.
     * This method is useful for filtering service parameters that are applicable to a
     * particular type of inventory.
     *
     * @param inventoryTypeIndex The index of the inventory type for which to retrieve the
     *            service parameters.
     * @return A list of service parameters associated with the specified inventory type.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
    public List<ServiceParameters> getServiceParameterByInventoryType(int inventoryTypeIndex) throws SystemException
    {
        return this.serviceParametersPersistence.findByInventoryType(inventoryTypeIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Clones a list of service parameters to a new service and service option based on
     * the provided indices. This method is typically used when creating a new service
     * option that should inherit parameters from an existing one.
     *
     * @param olServiceParameters The original list of service parameters to clone.
     * @param serviceIndex The index of the new service to associate with the cloned
     *            parameters.
     * @param serviceOptionIndex The index of the new service option to associate with the
     *            cloned parameters.
     *
     * @AIGeneratedComment.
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
     * Deletes overridden service parameters identified by the given service index and
     * service option index. This operation is used to remove customizations for a service
     * option, reverting it to default parameters.
     *
     * @param serviceIndex The index of the service whose overridden parameters are to be
     *            deleted.
     * @param serviceOptionIndex The index of the service option whose overridden
     *            parameters are to be deleted.
     * @throws SystemException If there is a system-level error during the deletion
     *             process.
     * @throws AlepoRollBackException If the transaction needs to be rolled back due to an
     *             inconsistency or error.
     *
     * @AIGeneratedComment.
     */
    public void deleteOverriddenServiceParameter(int serviceIndex, Long serviceOptionIndex) throws SystemException, AlepoRollBackException
    {
        List<ServiceParameters> overridden = getOverridenServiceParamters(serviceIndex, serviceOptionIndex.intValue());
        for (ServiceParameters optionParam : overridden)
        {
            ServiceParametersLocalServiceUtil.deleteServiceParameters(optionParam);
        }
    }


    /**
     * Clears the cache used to store service parameters and other related information.
     * This method should be called to ensure that stale data is not used in subsequent
     * operations.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Checks if any other subscription identifier already exists for the given service
     * and service option indices and parameter index.
     * 
     * @param serviceIndex The index of the service to check within.
     * @param serviceOptionIndex The index of the service option to check within.
     * @param serviceParameterIndex The index of the service parameter to check for
     *            existing identifiers.
     * @return True if another subscription identifier exists, false otherwise.
     *
     * @AIGeneratedComment.
     */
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
     * Retrieves a set of all subscription identifier parameter names. This set maintains
     * the order of insertion and ensures that the parameter names are unique.
     * 
     * @return A set of unique subscription identifier parameter names.
     *
     * @AIGeneratedComment.
     */
    public Set<String> getSubscriptionIdentifierParameterNameSet()
    {
        // Initializes a set to store unique subscription identifier parameter names while
        // preserving insertion order.
        Set<String> identifierSet = new LinkedHashSet<>();
        List<ServiceParameters> serviceParameterList;
        try
        {
            serviceParameterList = this.serviceParametersPersistence.findBySubscriptionIdentifierParameter(true, CompanyThreadLocal.getCompanyId());
            serviceParameterList.forEach(item -> identifierSet.add(item.getParameterName().toLowerCase()));
        }
        catch (SystemException e)
        {
            logger.warn("Subscription identifiers not found!");
        }
        return identifierSet;
    }


    /**
     * Fetches a list of ServiceParameters that are used as subscription identifiers.
     * 
     * @return A list of ServiceParameters that act as subscription identifiers.
     * @throws SystemException if there is an issue retrieving the parameters.
     *
     * @AIGeneratedComment.
     */
    public List<ServiceParameters> getSubscriptionIdentifierParameters() throws SystemException
    {
        return this.serviceParametersPersistence.findBySubscriptionIdentifierParameter(true, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a set of subscription identifier parameter names for a given service
     * index. The set maintains the order of insertion and ensures that parameter names
     * are unique.
     * 
     * @param serviceIndex The index of the service to retrieve identifier parameter names
     *            for.
     * @return A set of unique subscription identifier parameter names.
     *
     * @AIGeneratedComment.
     */
    public Set<String> getSubscriptionIdentifierParameterNameSet(int serviceIndex)
    {
        // Initializes a set to store unique subscription identifier parameter names while
        // preserving insertion order.
        Set<String> identifierSet = new LinkedHashSet<>();
        List<ServiceParameters> serviceParameterList;
        try
        {
            serviceParameterList = this.serviceParametersPersistence.findByServiceAndSubscriptionIdentifierParameter(serviceIndex, true,
                    CompanyThreadLocal.getCompanyId());
            serviceParameterList.forEach(item -> identifierSet.add(item.getParameterName().toLowerCase()));
        }
        catch (SystemException e)
        {
            logger.warn("Subscription identifiers not found for service!");
        }
        return identifierSet;
    }


    /**
     * Fetches the value associated with a provisioning target and its specific parameter
     * based on the provided indices.
     * 
     * @param serviceIndex The index identifying the service in the context.
     * @param targetParamName The name of the target parameter to fetch the value for.
     * @param taregetIndex The index identifying the target in the context.
     * @return The fetched value as a String, or null if no value is found.
     *
     * @AIGeneratedComment.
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
                    serviceParameterIndex, CompanyThreadLocal.getCompanyId());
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


    /**
     * Determines the default value for a target parameter by invoking relevant methods
     * and considering the provided parameter mappings.
     * 
     * @param getProvisioningTargetParameters The method to retrieve provisioning target
     *            parameters.
     * @param getTargetParameterName The method to retrieve the name of the target
     *            parameter.
     * @param param The service parameters involved in the operation.
     * @param parameterMapping The mapping information between service and target
     *            parameters.
     * @param targetParamName The name of the target parameter for which the default value
     *            is sought.
     * @return The default value for the target parameter as a String.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves a Method object that reflects the specified public member method of the
     * class or interface represented by the given class name. The method must be a public
     * member of the class or interface.
     * 
     * @param className The fully qualified name of the class to search for the method.
     * @param methodName The name of the method to retrieve.
     * @return The Method object for the specified method of the given class.
     * @throws AlepoRollBackException if the method is not found or if the class cannot be
     *             loaded.
     *
     * @AIGeneratedComment.
     */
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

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
package com.alepo.se.crm.pc.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link ServiceParametersLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceParametersLocalService
 * @generated
 */
public class ServiceParametersLocalServiceWrapper implements ServiceParametersLocalService, ServiceWrapper<ServiceParametersLocalService>
{

    public ServiceParametersLocalServiceWrapper(ServiceParametersLocalService serviceParametersLocalService)
    {
        _serviceParametersLocalService = serviceParametersLocalService;
    }


    /**
     * Adds the service parameters to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceParametersLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceParameters the service parameters
     * @return the service parameters that was added
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceParameters addServiceParameters(com.alepo.se.crm.pc.model.ServiceParameters serviceParameters)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceParametersLocalService.addServiceParameters(serviceParameters);
    }


    /**
     * Clears the cache used to store service parameters and other related information.
     * This method should be called to ensure that stale data is not used in subsequent
     * operations.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void clearCache()
    {
        _serviceParametersLocalService.clearCache();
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
     *            cloned parameters. @AIGeneratedComment.
     */
    @Override
    public void clonedServiceParameters(java.util.List<com.alepo.se.crm.pc.model.ServiceParameters> olServiceParameters, Long serviceIndex,
            Long serviceOptionIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        _serviceParametersLocalService.clonedServiceParameters(olServiceParameters, serviceIndex, serviceOptionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceParametersLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new service parameters with the primary key. Does not add the service
     * parameters to the database.
     *
     * @param serviceParameterIndex the primary key for the new service parameters
     * @return the new service parameters
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceParameters createServiceParameters(long serviceParameterIndex)
    {
        return _serviceParametersLocalService.createServiceParameters(serviceParameterIndex);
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
     *             inconsistency or error. @AIGeneratedComment.
     */
    @Override
    public void deleteOverriddenServiceParameter(int serviceIndex, Long serviceOptionIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        _serviceParametersLocalService.deleteOverriddenServiceParameter(serviceIndex, serviceOptionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceParametersLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the service parameters with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceParametersLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceParameterIndex the primary key of the service parameters
     * @return the service parameters that was removed
     * @throws PortalException if a service parameters with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceParameters deleteServiceParameters(long serviceParameterIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceParametersLocalService.deleteServiceParameters(serviceParameterIndex);
    }


    /**
     * Deletes the service parameters from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceParametersLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceParameters the service parameters
     * @return the service parameters that was removed
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceParameters deleteServiceParameters(com.alepo.se.crm.pc.model.ServiceParameters serviceParameters)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceParametersLocalService.deleteServiceParameters(serviceParameters);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _serviceParametersLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _serviceParametersLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _serviceParametersLocalService.dynamicQuery(dynamicQuery);
    }


    /**
     * Performs a dynamic query on the database and returns a range of the matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pc.model.impl.ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _serviceParametersLocalService.dynamicQuery(dynamicQuery, start, end);
    }


    /**
     * Performs a dynamic query on the database and returns an ordered range of the
     * matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pc.model.impl.ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _serviceParametersLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _serviceParametersLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _serviceParametersLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.ServiceParameters fetchServiceParameters(long serviceParameterIndex)
    {
        return _serviceParametersLocalService.fetchServiceParameters(serviceParameterIndex);
    }


    /**
     * Fetches the value associated with a provisioning target and its specific parameter
     * based on the provided indices.
     *
     * @param serviceIndex The index identifying the service in the context.
     * @param targetParamName The name of the target parameter to fetch the value for.
     * @param taregetIndex The index identifying the target in the context.
     * @return The fetched value as a String, or null if no value is
     *         found. @AIGeneratedComment.
     */
    @Override
    public String fetchValueByProvisioningTargetAndTargetParam(int serviceIndex, String targetParamName, int taregetIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceParametersLocalService.fetchValueByProvisioningTargetAndTargetParam(serviceIndex, targetParamName, taregetIndex);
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
     * @return The service parameters object if found, otherwise
     *         null. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceParameters findParameterServiceAndServiceOptions(String serviceParam, int serviceIndex,
            int serviceOptionIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceParametersLocalService.findParameterServiceAndServiceOptions(serviceParam, serviceIndex, serviceOptionIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _serviceParametersLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves all parameters for a given service and service option index. This method
     * may throw a SystemException if it encounters issues during retrieval.
     *
     * @param serviceIndex The index of the service.
     * @param serviceOptionIndex The index of the service option.
     * @return A list of ServiceParameters for the specified service and option index.
     * @throws SystemException If retrieval of parameters fails due to a system
     *             error. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ServiceParameters> getAllParameters(int serviceIndex, int serviceOptionIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceParametersLocalService.getAllParameters(serviceIndex, serviceOptionIndex);
    }


    /**
     * Retrieves a map of all service parameters associated with a given service option.
     * This method throws a SystemException if it encounters issues during the retrieval
     * process.
     *
     * @param serviceIndex The service index
     * @param serviceOptionIndex The service option index
     * @return A map of parameter names to ServiceParameters objects.
     * @throws SystemException If retrieval of parameters fails due to a system
     *             error. @AIGeneratedComment.
     */
    @Override
    public java.util.Map<String, com.alepo.se.crm.pc.model.ServiceParameters> getAllServiceParameter(int serviceIndex, long serviceOptionIndex)
    {
        return _serviceParametersLocalService.getAllServiceParameter(serviceIndex, serviceOptionIndex);
    }


    /**
     * Retrieves a map of all service parameters associated with a given service option.
     * This method throws a SystemException if it encounters issues during the retrieval
     * process.
     *
     * @param serviceOption The ServiceOptions object for which parameters are to be
     *            retrieved.
     * @return A map of parameter names to ServiceParameters objects.
     * @throws SystemException If retrieval of parameters fails due to a system
     *             error. @AIGeneratedComment.
     */
    @Override
    public java.util.Map<String, com.alepo.se.crm.pc.model.ServiceParameters> getAllServiceParameter(
            com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
    {
        return _serviceParametersLocalService.getAllServiceParameter(serviceOption);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _serviceParametersLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _serviceParametersLocalService.getOSGiServiceIdentifier();
    }


    /**
     * Obtains a list of overridden service parameters for a specified service and service
     * option index. It throws a SystemException in case of retrieval issues.
     *
     * @param serviceIndex The index of the service.
     * @param serviceOptionIndex The index of the service option.
     * @return A list of overridden ServiceParameters.
     * @throws SystemException If the retrieval process encounters a system
     *             error. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ServiceParameters> getOverridenServiceParamters(int serviceIndex, int serviceOptionIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceParametersLocalService.getOverridenServiceParamters(serviceIndex, serviceOptionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceParametersLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Gets a specific ServiceParameters instance based on the service option index,
     * service index, and input data.
     *
     * @param serviceOptionIndex The index representing the service option.
     * @param serviceIndex The index representing the service.
     * @param inputData The input data used to identify the specific ServiceParameters.
     * @return The corresponding ServiceParameters object, or null if no matching
     *         parameter is found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceParameters getServiceParameter(int serviceOptionIndex, int serviceIndex, String inputData)
    {
        return _serviceParametersLocalService.getServiceParameter(serviceOptionIndex, serviceIndex, inputData);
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
     *             process. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ServiceParameters> getServiceParameterByInventoryType(int inventoryTypeIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceParametersLocalService.getServiceParameterByInventoryType(inventoryTypeIndex);
    }


    /**
     * Returns the service parameters with the primary key.
     *
     * @param serviceParameterIndex the primary key of the service parameters
     * @return the service parameters
     * @throws PortalException if a service parameters with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceParameters getServiceParameters(long serviceParameterIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceParametersLocalService.getServiceParameters(serviceParameterIndex);
    }


    /**
     * Returns a range of all the service parameterses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pc.model.impl.ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @return the range of service parameterses
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ServiceParameters> getServiceParameterses(int start, int end)
    {
        return _serviceParametersLocalService.getServiceParameterses(start, end);
    }


    /**
     * Returns the number of service parameterses.
     *
     * @return the number of service parameterses
     */
    @Override
    public int getServiceParametersesCount()
    {
        return _serviceParametersLocalService.getServiceParametersesCount();
    }


    /**
     * Fetches a list of ServiceParameters based on the service index provided. In case of
     * failure during the process, a SystemException is thrown.
     *
     * @param serviceIndex The index identifying the service.
     * @return A list of ServiceParameters associated with the given service index.
     * @throws SystemException If there is an error in retrieving the service
     *             parameters. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ServiceParameters> getServiceParamters(int serviceIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceParametersLocalService.getServiceParamters(serviceIndex);
    }


    /**
     * Retrieves a set of all subscription identifier parameter names. This set maintains
     * the order of insertion and ensures that the parameter names are unique.
     *
     * @return A set of unique subscription identifier parameter
     *         names. @AIGeneratedComment.
     */
    @Override
    public java.util.Set<String> getSubscriptionIdentifierParameterNameSet()
    {
        return _serviceParametersLocalService.getSubscriptionIdentifierParameterNameSet();
    }


    /**
     * Retrieves a set of subscription identifier parameter names for a given service
     * index. The set maintains the order of insertion and ensures that parameter names
     * are unique.
     *
     * @param serviceIndex The index of the service to retrieve identifier parameter names
     *            for.
     * @return A set of unique subscription identifier parameter
     *         names. @AIGeneratedComment.
     */
    @Override
    public java.util.Set<String> getSubscriptionIdentifierParameterNameSet(int serviceIndex)
    {
        return _serviceParametersLocalService.getSubscriptionIdentifierParameterNameSet(serviceIndex);
    }


    /**
     * Fetches a list of ServiceParameters that are used as subscription identifiers.
     *
     * @return A list of ServiceParameters that act as subscription identifiers.
     * @throws SystemException if there is an issue retrieving the
     *             parameters. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ServiceParameters> getSubscriptionIdentifierParameters()
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceParametersLocalService.getSubscriptionIdentifierParameters();
    }


    /**
     * Checks if any other subscription identifier already exists for the given service
     * and service option indices and parameter index.
     *
     * @param serviceIndex The index of the service to check within.
     * @param serviceOptionIndex The index of the service option to check within.
     * @param serviceParameterIndex The index of the service parameter to check for
     *            existing identifiers.
     * @return True if another subscription identifier exists, false
     *         otherwise. @AIGeneratedComment.
     */
    @Override
    public boolean isAnyOtherSubscriptionIdentifierAlreadyExist(int serviceIndex, int serviceOptionIndex, long serviceParameterIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceParametersLocalService.isAnyOtherSubscriptionIdentifierAlreadyExist(serviceIndex, serviceOptionIndex, serviceParameterIndex);
    }


    /**
     * Updates the service parameters in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceParametersLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceParameters the service parameters
     * @return the service parameters that was updated
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceParameters updateServiceParameters(com.alepo.se.crm.pc.model.ServiceParameters serviceParameters)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceParametersLocalService.updateServiceParameters(serviceParameters);
    }


    @Override
    public ServiceParametersLocalService getWrappedService()
    {
        return _serviceParametersLocalService;
    }


    @Override
    public void setWrappedService(ServiceParametersLocalService serviceParametersLocalService)
    {
        _serviceParametersLocalService = serviceParametersLocalService;
    }

    private ServiceParametersLocalService _serviceParametersLocalService;
}
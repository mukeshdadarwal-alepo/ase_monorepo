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


    @Override
    public void clearCache()
    {
        _serviceParametersLocalService.clearCache();
    }


    /**
     * Clones the service parameters.
     *
     * @param olServiceParameters the ol service parameters
     * @param serviceIndex the new service index
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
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
     * Delete the overRidden service parameter
     *
     * @param service Index
     * @param service option index
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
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
     * @param serviceIndex
     * @param targetParamName
     * @param taregetIndex
     * @return
     * @throws SystemException
     * @throws PortalException
     * @throws AlepoRollBackException fetches default value configured in the service
     *             parameter which is mapped to a give provisioningTarget and
     *             provisioningTarget Parameter
     */
    @Override
    public String fetchValueByProvisioningTargetAndTargetParam(int serviceIndex, String targetParamName, int taregetIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceParametersLocalService.fetchValueByProvisioningTargetAndTargetParam(serviceIndex, targetParamName, taregetIndex);
    }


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
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @return A map of parameter names to ServiceParameters objects.
     * @throws SystemException If retrieval of parameters fails due to a system
     *             error. @AIGeneratedComment.
     */
    @Override
    public java.util.Map<String, com.alepo.se.crm.pc.model.ServiceParameters> getAllServiceParameter(int serviceIndex, long serviceOptionIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceParametersLocalService.getAllServiceParameter(serviceIndex, serviceOptionIndex);
    }


    /**
     * Returns the map of service parameters for service & service option name. The
     * service level service parameter will get overridden with service option level
     * service parameter.
     *
     * @param serviceOption the service option
     * @return HashMap<String, ServiceParameters>
     * @throws SystemException the system exception
     */
    @Override
    public java.util.Map<String, com.alepo.se.crm.pc.model.ServiceParameters> getAllServiceParameter(
            com.alepo.se.crm.pc.model.ServiceOptions serviceOption) throws com.liferay.portal.kernel.exception.SystemException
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
     * Returns the list of service overridden parameters.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @return the overriden service paramters
     * @throws SystemException the system exception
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
     * Returns the service parameter object, if exists with the service at service level
     * or overrides the parameter which has service transaction column containing input
     * date value or returns null if not.
     *
     * @param serviceOptionIndex the service option index
     * @param inputData the input data
     * @return the service parameter
     */
    @Override
    public com.alepo.se.crm.pc.model.ServiceParameters getServiceParameter(int serviceOptionIndex, int serviceIndex, String inputData)
    {
        return _serviceParametersLocalService.getServiceParameter(serviceOptionIndex, serviceIndex, inputData);
    }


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
     * Returns the list of service parameters.
     *
     * @param serviceIndex the service index
     * @return the service paramters
     * @throws SystemException the system exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ServiceParameters> getServiceParamters(int serviceIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceParametersLocalService.getServiceParamters(serviceIndex);
    }


    /**
     * Returns the list of subscription identifier name.
     *
     * @throws SystemException the system exception
     */
    @Override
    public java.util.Set<String> getSubscriptionIdentifierParameterNameSet()
    {
        return _serviceParametersLocalService.getSubscriptionIdentifierParameterNameSet();
    }


    @Override
    public java.util.Set<String> getSubscriptionIdentifierParameterNameSet(int serviceIndex)
    {
        return _serviceParametersLocalService.getSubscriptionIdentifierParameterNameSet(serviceIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ServiceParameters> getSubscriptionIdentifierParameters()
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _serviceParametersLocalService.getSubscriptionIdentifierParameters();
    }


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
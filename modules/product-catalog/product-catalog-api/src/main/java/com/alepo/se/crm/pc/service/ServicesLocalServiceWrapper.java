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
 * Provides a wrapper for {@link ServicesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ServicesLocalService
 * @generated
 */
public class ServicesLocalServiceWrapper implements ServicesLocalService, ServiceWrapper<ServicesLocalService>
{

    public ServicesLocalServiceWrapper(ServicesLocalService servicesLocalService)
    {
        _servicesLocalService = servicesLocalService;
    }


    /**
     * Adds the services to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServicesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param services the services
     * @return the services that was added
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.pc.model.Services addServices(com.alepo.se.crm.pc.model.Services services)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesLocalService.addServices(services);
    }


    /**
     * Clears the cache of services. This method is used to remove all cached service
     * entries to ensure that subsequent requests for services will retrieve the most
     * up-to-date information from the persistent store.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void clearCache()
    {
        _servicesLocalService.clearCache();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _servicesLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new services with the primary key. Does not add the services to the
     * database.
     *
     * @param serviceIndex the primary key for the new services
     * @return the new services
     */
    @Override
    public com.alepo.se.crm.pc.model.Services createServices(long serviceIndex)
    {
        return _servicesLocalService.createServices(serviceIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _servicesLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the services with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServicesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceIndex the primary key of the services
     * @return the services that was removed
     * @throws PortalException if a services with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.Services deleteServices(long serviceIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _servicesLocalService.deleteServices(serviceIndex);
    }


    /**
     * Deletes the services from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServicesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param services the services
     * @return the services that was removed
     * @throws AlepoRollBackException
     * @throws PortalException
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.pc.model.Services deleteServices(com.alepo.se.crm.pc.model.Services services)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesLocalService.deleteServices(services);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _servicesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _servicesLocalService.dynamicQuery();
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
        return _servicesLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.ServicesModelImpl</code>.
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
        return _servicesLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.ServicesModelImpl</code>.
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
        return _servicesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _servicesLocalService.dynamicQueryCount(dynamicQuery);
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
        return _servicesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.Services fetchServices(long serviceIndex)
    {
        return _servicesLocalService.fetchServices(serviceIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _servicesLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _servicesLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _servicesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _servicesLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the services with the primary key.
     *
     * @param serviceIndex the primary key of the services
     * @return the services
     * @throws PortalException if a services with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.Services getServices(long serviceIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _servicesLocalService.getServices(serviceIndex);
    }


    /**
     * Retrieves a service by its name. This method looks up a service in the persistent
     * store based on its name. It throws SystemException or NoSuchServicesException if
     * there are issues with retrieval or if the service is not found.
     *
     * @param serviceName The name of the service to retrieve.
     * @return The Services object associated with the given name, or null if not found.
     * @throws SystemException if there is a system-level error during the retrieval.
     * @throws NoSuchServicesException if the service with the given name is not
     *             found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.Services getServices(String serviceName)
            throws com.alepo.se.crm.pc.exception.NoSuchServicesException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesLocalService.getServices(serviceName);
    }


    /**
     * Retrieves a list of services by subscription type. This method queries the
     * persistent store for services that match a given subscription type. It throws
     * SystemException or NoSuchServicesException if there are issues with retrieval or if
     * no services are found.
     *
     * @param subscriptionType The subscription type to filter the services by.
     * @return A list of Services objects that match the given subscription type.
     * @throws SystemException if there is a system-level error during the retrieval.
     * @throws NoSuchServicesException if no services are found for the given subscription
     *             type. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.Services> getServicesBySubscriptionType(String subscriptionType)
            throws com.alepo.se.crm.pc.exception.NoSuchServicesException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesLocalService.getServicesBySubscriptionType(subscriptionType);
    }


    /**
     * Returns a range of all the serviceses.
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
     * <code>com.alepo.se.crm.pc.model.impl.ServicesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @return the range of serviceses
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.Services> getServiceses(int start, int end)
    {
        return _servicesLocalService.getServiceses(start, end);
    }


    /**
     * Returns the number of serviceses.
     *
     * @return the number of serviceses
     */
    @Override
    public int getServicesesCount()
    {
        return _servicesLocalService.getServicesesCount();
    }


    /**
     * Checks if a subscription type is present for a given service index. This method
     * determines whether a specific subscription type is associated with a service
     * identified by the service index. It throws SystemException or
     * NoSuchServicesException if there are retrieval issues or if the service is not
     * found.
     *
     * @param serviceIndex The index of the service to check.
     * @param subscriptionType The subscription type to look for.
     * @return True if the subscription type is associated with the service, false
     *         otherwise.
     * @throws SystemException if there is a system-level error during the check.
     * @throws NoSuchServicesException if the service is not found. @AIGeneratedComment.
     */
    @Override
    public boolean isSubscriptionTypePresent(long serviceIndex, String subscriptionType)
            throws com.alepo.se.crm.pc.exception.NoSuchServicesException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesLocalService.isSubscriptionTypePresent(serviceIndex, subscriptionType);
    }


    /**
     * Updates the services in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServicesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param services the services
     * @return the services that was updated
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.pc.model.Services updateServices(com.alepo.se.crm.pc.model.Services services)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesLocalService.updateServices(services);
    }


    @Override
    public ServicesLocalService getWrappedService()
    {
        return _servicesLocalService;
    }


    @Override
    public void setWrappedService(ServicesLocalService servicesLocalService)
    {
        _servicesLocalService = servicesLocalService;
    }

    private ServicesLocalService _servicesLocalService;
}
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
package com.alepo.se.crm.subscriber.service;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link ServiceStatusHistoryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceStatusHistoryLocalService
 * @generated
 */
public class ServiceStatusHistoryLocalServiceWrapper implements ServiceStatusHistoryLocalService, ServiceWrapper<ServiceStatusHistoryLocalService>
{

    public ServiceStatusHistoryLocalServiceWrapper(ServiceStatusHistoryLocalService serviceStatusHistoryLocalService)
    {
        _serviceStatusHistoryLocalService = serviceStatusHistoryLocalService;
    }


    /**
     * Adds the service status history to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceStatusHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceStatusHistory the service status history
     * @return the service status history that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServiceStatusHistory addServiceStatusHistory(
            com.alepo.se.crm.subscriber.model.ServiceStatusHistory serviceStatusHistory)
    {
        return _serviceStatusHistoryLocalService.addServiceStatusHistory(serviceStatusHistory);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceStatusHistoryLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new service status history with the primary key. Does not add the service
     * status history to the database.
     *
     * @param serviceStatusHistoryIndex the primary key for the new service status history
     * @return the new service status history
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServiceStatusHistory createServiceStatusHistory(long serviceStatusHistoryIndex)
    {
        return _serviceStatusHistoryLocalService.createServiceStatusHistory(serviceStatusHistoryIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceStatusHistoryLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the service status history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceStatusHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceStatusHistoryIndex the primary key of the service status history
     * @return the service status history that was removed
     * @throws PortalException if a service status history with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServiceStatusHistory deleteServiceStatusHistory(long serviceStatusHistoryIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceStatusHistoryLocalService.deleteServiceStatusHistory(serviceStatusHistoryIndex);
    }


    /**
     * Deletes the service status history from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceStatusHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceStatusHistory the service status history
     * @return the service status history that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServiceStatusHistory deleteServiceStatusHistory(
            com.alepo.se.crm.subscriber.model.ServiceStatusHistory serviceStatusHistory)
    {
        return _serviceStatusHistoryLocalService.deleteServiceStatusHistory(serviceStatusHistory);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _serviceStatusHistoryLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _serviceStatusHistoryLocalService.dynamicQuery();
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
        return _serviceStatusHistoryLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ServiceStatusHistoryModelImpl</code>.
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
        return _serviceStatusHistoryLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ServiceStatusHistoryModelImpl</code>.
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
        return _serviceStatusHistoryLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _serviceStatusHistoryLocalService.dynamicQueryCount(dynamicQuery);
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
        return _serviceStatusHistoryLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.ServiceStatusHistory fetchServiceStatusHistory(long serviceStatusHistoryIndex)
    {
        return _serviceStatusHistoryLocalService.fetchServiceStatusHistory(serviceStatusHistoryIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _serviceStatusHistoryLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _serviceStatusHistoryLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _serviceStatusHistoryLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceStatusHistoryLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns a range of all the service status histories.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ServiceStatusHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service status histories
     * @param end the upper bound of the range of service status histories (not inclusive)
     * @return the range of service status histories
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServiceStatusHistory> getServiceStatusHistories(int start, int end)
    {
        return _serviceStatusHistoryLocalService.getServiceStatusHistories(start, end);
    }


    /**
     * Returns the number of service status histories.
     *
     * @return the number of service status histories
     */
    @Override
    public int getServiceStatusHistoriesCount()
    {
        return _serviceStatusHistoryLocalService.getServiceStatusHistoriesCount();
    }


    /**
     * Returns the service status history with the primary key.
     *
     * @param serviceStatusHistoryIndex the primary key of the service status history
     * @return the service status history
     * @throws PortalException if a service status history with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServiceStatusHistory getServiceStatusHistory(long serviceStatusHistoryIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _serviceStatusHistoryLocalService.getServiceStatusHistory(serviceStatusHistoryIndex);
    }


    /**
     * Updates the service status history in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceStatusHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceStatusHistory the service status history
     * @return the service status history that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServiceStatusHistory updateServiceStatusHistory(
            com.alepo.se.crm.subscriber.model.ServiceStatusHistory serviceStatusHistory)
    {
        return _serviceStatusHistoryLocalService.updateServiceStatusHistory(serviceStatusHistory);
    }


    @Override
    public ServiceStatusHistoryLocalService getWrappedService()
    {
        return _serviceStatusHistoryLocalService;
    }


    @Override
    public void setWrappedService(ServiceStatusHistoryLocalService serviceStatusHistoryLocalService)
    {
        _serviceStatusHistoryLocalService = serviceStatusHistoryLocalService;
    }

    private ServiceStatusHistoryLocalService _serviceStatusHistoryLocalService;
}
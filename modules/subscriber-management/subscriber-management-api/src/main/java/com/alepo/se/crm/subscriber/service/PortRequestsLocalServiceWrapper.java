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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link PortRequestsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PortRequestsLocalService
 * @generated
 */
public class PortRequestsLocalServiceWrapper implements PortRequestsLocalService, ServiceWrapper<PortRequestsLocalService>
{

    public PortRequestsLocalServiceWrapper(PortRequestsLocalService portRequestsLocalService)
    {
        _portRequestsLocalService = portRequestsLocalService;
    }


    /**
     * Adds the port requests to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PortRequestsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param portRequests the port requests
     * @return the port requests that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.PortRequests addPortRequests(com.alepo.se.crm.subscriber.model.PortRequests portRequests)
    {
        return _portRequestsLocalService.addPortRequests(portRequests);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _portRequestsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new port requests with the primary key. Does not add the port requests to
     * the database.
     *
     * @param portRequestId the primary key for the new port requests
     * @return the new port requests
     */
    @Override
    public com.alepo.se.crm.subscriber.model.PortRequests createPortRequests(long portRequestId)
    {
        return _portRequestsLocalService.createPortRequests(portRequestId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _portRequestsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the port requests with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PortRequestsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param portRequestId the primary key of the port requests
     * @return the port requests that was removed
     * @throws PortalException if a port requests with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.PortRequests deletePortRequests(long portRequestId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _portRequestsLocalService.deletePortRequests(portRequestId);
    }


    /**
     * Deletes the port requests from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PortRequestsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param portRequests the port requests
     * @return the port requests that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.PortRequests deletePortRequests(com.alepo.se.crm.subscriber.model.PortRequests portRequests)
    {
        return _portRequestsLocalService.deletePortRequests(portRequests);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _portRequestsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _portRequestsLocalService.dynamicQuery();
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
        return _portRequestsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.PortRequestsModelImpl</code>.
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
        return _portRequestsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.PortRequestsModelImpl</code>.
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
        return _portRequestsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _portRequestsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _portRequestsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.PortRequests fetchPortRequests(long portRequestId)
    {
        return _portRequestsLocalService.fetchPortRequests(portRequestId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _portRequestsLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _portRequestsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _portRequestsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _portRequestsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the port requests with the primary key.
     *
     * @param portRequestId the primary key of the port requests
     * @return the port requests
     * @throws PortalException if a port requests with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.PortRequests getPortRequests(long portRequestId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _portRequestsLocalService.getPortRequests(portRequestId);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.PortRequests getPortRequestsByNumbertoPort(String NumberToPort)
    {
        return _portRequestsLocalService.getPortRequestsByNumbertoPort(NumberToPort);
    }


    /**
     * Retrieves port request details for a given subscriber ID.
     *
     * @param SubscriberId The unique identifier of the subscriber to fetch port request
     *            for
     * @return PortRequests object containing the port request details if found, null
     *         otherwise
     */
    @Override
    public com.alepo.se.crm.subscriber.model.PortRequests getPortRequestsBySubscriberId(String SubscriberId)
    {
        return _portRequestsLocalService.getPortRequestsBySubscriberId(SubscriberId);
    }


    /**
     * Returns a range of all the port requestses.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.PortRequestsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of port requestses
     * @param end the upper bound of the range of port requestses (not inclusive)
     * @return the range of port requestses
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.PortRequests> getPortRequestses(int start, int end)
    {
        return _portRequestsLocalService.getPortRequestses(start, end);
    }


    /**
     * Returns the number of port requestses.
     *
     * @return the number of port requestses
     */
    @Override
    public int getPortRequestsesCount()
    {
        return _portRequestsLocalService.getPortRequestsesCount();
    }


    /**
     * Updates the port requests in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PortRequestsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param portRequests the port requests
     * @return the port requests that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.PortRequests updatePortRequests(com.alepo.se.crm.subscriber.model.PortRequests portRequests)
    {
        return _portRequestsLocalService.updatePortRequests(portRequests);
    }


    @Override
    public PortRequestsLocalService getWrappedService()
    {
        return _portRequestsLocalService;
    }


    @Override
    public void setWrappedService(PortRequestsLocalService portRequestsLocalService)
    {
        _portRequestsLocalService = portRequestsLocalService;
    }

    private PortRequestsLocalService _portRequestsLocalService;
}
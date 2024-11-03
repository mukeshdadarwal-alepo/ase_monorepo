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
package com.alepo.se.config.management.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link DSCNotificationLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see DSCNotificationLocalService
 * @generated
 */
public class DSCNotificationLocalServiceWrapper implements DSCNotificationLocalService, ServiceWrapper<DSCNotificationLocalService>
{

    public DSCNotificationLocalServiceWrapper(DSCNotificationLocalService dscNotificationLocalService)
    {
        _dscNotificationLocalService = dscNotificationLocalService;
    }


    /**
     * Adds the dsc notification to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DSCNotificationLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param dscNotification the dsc notification
     * @return the dsc notification that was added
     */
    @Override
    public com.alepo.se.config.management.model.DSCNotification addDSCNotification(
            com.alepo.se.config.management.model.DSCNotification dscNotification)
    {
        return _dscNotificationLocalService.addDSCNotification(dscNotification);
    }


    /**
     * Creates a new dsc notification with the primary key. Does not add the dsc
     * notification to the database.
     *
     * @param recId the primary key for the new dsc notification
     * @return the new dsc notification
     */
    @Override
    public com.alepo.se.config.management.model.DSCNotification createDSCNotification(long recId)
    {
        return _dscNotificationLocalService.createDSCNotification(recId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _dscNotificationLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the dsc notification from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DSCNotificationLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param dscNotification the dsc notification
     * @return the dsc notification that was removed
     */
    @Override
    public com.alepo.se.config.management.model.DSCNotification deleteDSCNotification(
            com.alepo.se.config.management.model.DSCNotification dscNotification)
    {
        return _dscNotificationLocalService.deleteDSCNotification(dscNotification);
    }


    /**
     * Deletes the dsc notification with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DSCNotificationLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param recId the primary key of the dsc notification
     * @return the dsc notification that was removed
     * @throws PortalException if a dsc notification with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.config.management.model.DSCNotification deleteDSCNotification(long recId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _dscNotificationLocalService.deleteDSCNotification(recId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _dscNotificationLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _dscNotificationLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _dscNotificationLocalService.dynamicQuery();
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
        return _dscNotificationLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.config.management.model.impl.DSCNotificationModelImpl</code>.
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
        return _dscNotificationLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.config.management.model.impl.DSCNotificationModelImpl</code>.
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
        return _dscNotificationLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _dscNotificationLocalService.dynamicQueryCount(dynamicQuery);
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
        return _dscNotificationLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.config.management.model.DSCNotification fetchDSCNotification(long recId)
    {
        return _dscNotificationLocalService.fetchDSCNotification(recId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _dscNotificationLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the dsc notification with the primary key.
     *
     * @param recId the primary key of the dsc notification
     * @return the dsc notification
     * @throws PortalException if a dsc notification with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.config.management.model.DSCNotification getDSCNotification(long recId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _dscNotificationLocalService.getDSCNotification(recId);
    }


    /**
     * Returns a range of all the dsc notifications.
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
     * <code>com.alepo.se.config.management.model.impl.DSCNotificationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dsc notifications
     * @param end the upper bound of the range of dsc notifications (not inclusive)
     * @return the range of dsc notifications
     */
    @Override
    public java.util.List<com.alepo.se.config.management.model.DSCNotification> getDSCNotifications(int start, int end)
    {
        return _dscNotificationLocalService.getDSCNotifications(start, end);
    }


    /**
     * Returns the number of dsc notifications.
     *
     * @return the number of dsc notifications
     */
    @Override
    public int getDSCNotificationsCount()
    {
        return _dscNotificationLocalService.getDSCNotificationsCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _dscNotificationLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _dscNotificationLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _dscNotificationLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the dsc notification in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DSCNotificationLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param dscNotification the dsc notification
     * @return the dsc notification that was updated
     */
    @Override
    public com.alepo.se.config.management.model.DSCNotification updateDSCNotification(
            com.alepo.se.config.management.model.DSCNotification dscNotification)
    {
        return _dscNotificationLocalService.updateDSCNotification(dscNotification);
    }


    @Override
    public DSCNotificationLocalService getWrappedService()
    {
        return _dscNotificationLocalService;
    }


    @Override
    public void setWrappedService(DSCNotificationLocalService dscNotificationLocalService)
    {
        _dscNotificationLocalService = dscNotificationLocalService;
    }

    private DSCNotificationLocalService _dscNotificationLocalService;
}
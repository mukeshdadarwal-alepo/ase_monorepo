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
package com.alepo.se.notification.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link NotificationObjLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see NotificationObjLocalService
 * @generated
 */
public class NotificationObjLocalServiceWrapper implements NotificationObjLocalService, ServiceWrapper<NotificationObjLocalService>
{

    public NotificationObjLocalServiceWrapper(NotificationObjLocalService notificationObjLocalService)
    {
        _notificationObjLocalService = notificationObjLocalService;
    }


    /**
     * Adds the notification obj to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect NotificationObjLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param notificationObj the notification obj
     * @return the notification obj that was added
     */
    @Override
    public com.alepo.se.notification.model.NotificationObj addNotificationObj(com.alepo.se.notification.model.NotificationObj notificationObj)
    {
        return _notificationObjLocalService.addNotificationObj(notificationObj);
    }


    /**
     * Creates a new notification obj with the primary key. Does not add the notification
     * obj to the database.
     *
     * @param notificationId the primary key for the new notification obj
     * @return the new notification obj
     */
    @Override
    public com.alepo.se.notification.model.NotificationObj createNotificationObj(long notificationId)
    {
        return _notificationObjLocalService.createNotificationObj(notificationId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _notificationObjLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the notification obj with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect NotificationObjLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param notificationId the primary key of the notification obj
     * @return the notification obj that was removed
     * @throws PortalException if a notification obj with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.notification.model.NotificationObj deleteNotificationObj(long notificationId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _notificationObjLocalService.deleteNotificationObj(notificationId);
    }


    /**
     * Deletes the notification obj from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect NotificationObjLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param notificationObj the notification obj
     * @return the notification obj that was removed
     */
    @Override
    public com.alepo.se.notification.model.NotificationObj deleteNotificationObj(com.alepo.se.notification.model.NotificationObj notificationObj)
    {
        return _notificationObjLocalService.deleteNotificationObj(notificationObj);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _notificationObjLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _notificationObjLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _notificationObjLocalService.dynamicQuery();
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
        return _notificationObjLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.notification.model.impl.NotificationObjModelImpl</code>.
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
        return _notificationObjLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.notification.model.impl.NotificationObjModelImpl</code>.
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
        return _notificationObjLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _notificationObjLocalService.dynamicQueryCount(dynamicQuery);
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
        return _notificationObjLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.notification.model.NotificationObj fetchNotificationObj(long notificationId)
    {
        return _notificationObjLocalService.fetchNotificationObj(notificationId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _notificationObjLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _notificationObjLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the notification obj with the primary key.
     *
     * @param notificationId the primary key of the notification obj
     * @return the notification obj
     * @throws PortalException if a notification obj with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.notification.model.NotificationObj getNotificationObj(long notificationId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _notificationObjLocalService.getNotificationObj(notificationId);
    }


    /**
     * Returns a range of all the notification objs.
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
     * <code>com.alepo.se.notification.model.impl.NotificationObjModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notification objs
     * @param end the upper bound of the range of notification objs (not inclusive)
     * @return the range of notification objs
     */
    @Override
    public java.util.List<com.alepo.se.notification.model.NotificationObj> getNotificationObjs(int start, int end)
    {
        return _notificationObjLocalService.getNotificationObjs(start, end);
    }


    /**
     * Returns the number of notification objs.
     *
     * @return the number of notification objs
     */
    @Override
    public int getNotificationObjsCount()
    {
        return _notificationObjLocalService.getNotificationObjsCount();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _notificationObjLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _notificationObjLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the notification obj in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect NotificationObjLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param notificationObj the notification obj
     * @return the notification obj that was updated
     */
    @Override
    public com.alepo.se.notification.model.NotificationObj updateNotificationObj(com.alepo.se.notification.model.NotificationObj notificationObj)
    {
        return _notificationObjLocalService.updateNotificationObj(notificationObj);
    }


    @Override
    public NotificationObjLocalService getWrappedService()
    {
        return _notificationObjLocalService;
    }


    @Override
    public void setWrappedService(NotificationObjLocalService notificationObjLocalService)
    {
        _notificationObjLocalService = notificationObjLocalService;
    }

    private NotificationObjLocalService _notificationObjLocalService;
}
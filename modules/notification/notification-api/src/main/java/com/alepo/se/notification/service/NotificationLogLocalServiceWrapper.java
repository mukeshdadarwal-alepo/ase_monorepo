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
 * Provides a wrapper for {@link NotificationLogLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see NotificationLogLocalService
 * @generated
 */
public class NotificationLogLocalServiceWrapper implements NotificationLogLocalService, ServiceWrapper<NotificationLogLocalService>
{

    public NotificationLogLocalServiceWrapper(NotificationLogLocalService notificationLogLocalService)
    {
        _notificationLogLocalService = notificationLogLocalService;
    }


    /**
     * Adds the notification log to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect NotificationLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param notificationLog the notification log
     * @return the notification log that was added
     */
    @Override
    public com.alepo.se.notification.model.NotificationLog addNotificationLog(com.alepo.se.notification.model.NotificationLog notificationLog)
    {
        return _notificationLogLocalService.addNotificationLog(notificationLog);
    }


    /**
     * Creates a new notification log with the primary key. Does not add the notification
     * log to the database.
     *
     * @param notificationLogId the primary key for the new notification log
     * @return the new notification log
     */
    @Override
    public com.alepo.se.notification.model.NotificationLog createNotificationLog(long notificationLogId)
    {
        return _notificationLogLocalService.createNotificationLog(notificationLogId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _notificationLogLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the notification log with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect NotificationLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param notificationLogId the primary key of the notification log
     * @return the notification log that was removed
     * @throws PortalException if a notification log with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.notification.model.NotificationLog deleteNotificationLog(long notificationLogId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _notificationLogLocalService.deleteNotificationLog(notificationLogId);
    }


    /**
     * Deletes the notification log from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect NotificationLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param notificationLog the notification log
     * @return the notification log that was removed
     */
    @Override
    public com.alepo.se.notification.model.NotificationLog deleteNotificationLog(com.alepo.se.notification.model.NotificationLog notificationLog)
    {
        return _notificationLogLocalService.deleteNotificationLog(notificationLog);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _notificationLogLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _notificationLogLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _notificationLogLocalService.dynamicQuery();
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
        return _notificationLogLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.notification.model.impl.NotificationLogModelImpl</code>.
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
        return _notificationLogLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.notification.model.impl.NotificationLogModelImpl</code>.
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
        return _notificationLogLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _notificationLogLocalService.dynamicQueryCount(dynamicQuery);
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
        return _notificationLogLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.notification.model.NotificationLog fetchNotificationLog(long notificationLogId)
    {
        return _notificationLogLocalService.fetchNotificationLog(notificationLogId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _notificationLogLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _notificationLogLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the notification log with the primary key.
     *
     * @param notificationLogId the primary key of the notification log
     * @return the notification log
     * @throws PortalException if a notification log with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.notification.model.NotificationLog getNotificationLog(long notificationLogId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _notificationLogLocalService.getNotificationLog(notificationLogId);
    }


    /**
     * Returns a range of all the notification logs.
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
     * <code>com.alepo.se.notification.model.impl.NotificationLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @return the range of notification logs
     */
    @Override
    public java.util.List<com.alepo.se.notification.model.NotificationLog> getNotificationLogs(int start, int end)
    {
        return _notificationLogLocalService.getNotificationLogs(start, end);
    }


    /**
     * Returns the number of notification logs.
     *
     * @return the number of notification logs
     */
    @Override
    public int getNotificationLogsCount()
    {
        return _notificationLogLocalService.getNotificationLogsCount();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _notificationLogLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _notificationLogLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the notification log in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect NotificationLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param notificationLog the notification log
     * @return the notification log that was updated
     */
    @Override
    public com.alepo.se.notification.model.NotificationLog updateNotificationLog(com.alepo.se.notification.model.NotificationLog notificationLog)
    {
        return _notificationLogLocalService.updateNotificationLog(notificationLog);
    }


    @Override
    public NotificationLogLocalService getWrappedService()
    {
        return _notificationLogLocalService;
    }


    @Override
    public void setWrappedService(NotificationLogLocalService notificationLogLocalService)
    {
        _notificationLogLocalService = notificationLogLocalService;
    }

    private NotificationLogLocalService _notificationLogLocalService;
}
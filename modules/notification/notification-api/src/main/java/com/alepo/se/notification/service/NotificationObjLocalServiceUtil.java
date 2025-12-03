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

import com.alepo.se.notification.model.NotificationObj;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for NotificationObj. This utility wraps
 * <code>com.alepo.se.notification.service.impl.NotificationObjLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see NotificationObjLocalService
 * @generated
 */
public class NotificationObjLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.notification.service.impl.NotificationObjLocalServiceImpl</code>
     * and rerun ServiceBuilder to regenerate this class.
     */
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
    public static NotificationObj addNotificationObj(NotificationObj notificationObj)
    {
        return getService().addNotificationObj(notificationObj);
    }


    /**
     * Creates a new notification obj with the primary key. Does not add the notification
     * obj to the database.
     *
     * @param notificationId the primary key for the new notification obj
     * @return the new notification obj
     */
    public static NotificationObj createNotificationObj(long notificationId)
    {
        return getService().createNotificationObj(notificationId);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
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
    public static NotificationObj deleteNotificationObj(long notificationId) throws PortalException
    {
        return getService().deleteNotificationObj(notificationId);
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
    public static NotificationObj deleteNotificationObj(NotificationObj notificationObj)
    {
        return getService().deleteNotificationObj(notificationObj);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static NotificationObj fetchNotificationObj(long notificationId)
    {
        return getService().fetchNotificationObj(notificationId);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the notification obj with the primary key.
     *
     * @param notificationId the primary key of the notification obj
     * @return the notification obj
     * @throws PortalException if a notification obj with the primary key could not be
     *             found
     */
    public static NotificationObj getNotificationObj(long notificationId) throws PortalException
    {
        return getService().getNotificationObj(notificationId);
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
    public static List<NotificationObj> getNotificationObjs(int start, int end)
    {
        return getService().getNotificationObjs(start, end);
    }


    /**
     * Returns the number of notification objs.
     *
     * @return the number of notification objs
     */
    public static int getNotificationObjsCount()
    {
        return getService().getNotificationObjsCount();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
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
    public static NotificationObj updateNotificationObj(NotificationObj notificationObj)
    {
        return getService().updateNotificationObj(notificationObj);
    }


    public static NotificationObjLocalService getService()
    {
        return _service;
    }

    private static volatile NotificationObjLocalService _service;
}
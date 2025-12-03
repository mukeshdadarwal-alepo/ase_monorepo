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
package com.alepo.se.notification.service.persistence;

import com.alepo.se.notification.exception.NoSuchNotificationObjException;
import com.alepo.se.notification.model.NotificationObj;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the notification obj service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see NotificationObjUtil
 * @generated
 */
@ProviderType
public interface NotificationObjPersistence extends BasePersistence<NotificationObj>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * NotificationObjUtil} to access the notification obj persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the notification objs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching notification objs
     */
    public java.util.List<NotificationObj> findByCompanyId(long companyId);


    /**
     * Returns a range of all the notification objs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationObjModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of notification objs
     * @param end the upper bound of the range of notification objs (not inclusive)
     * @return the range of matching notification objs
     */
    public java.util.List<NotificationObj> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the notification objs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationObjModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of notification objs
     * @param end the upper bound of the range of notification objs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching notification objs
     */
    public java.util.List<NotificationObj> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<NotificationObj> orderByComparator);


    /**
     * Returns an ordered range of all the notification objs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationObjModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of notification objs
     * @param end the upper bound of the range of notification objs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching notification objs
     */
    public java.util.List<NotificationObj> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<NotificationObj> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first notification obj in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching notification obj
     * @throws NoSuchNotificationObjException if a matching notification obj could not be
     *             found
     */
    public NotificationObj findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<NotificationObj> orderByComparator)
            throws NoSuchNotificationObjException;


    /**
     * Returns the first notification obj in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching notification obj, or <code>null</code> if a matching
     *         notification obj could not be found
     */
    public NotificationObj fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<NotificationObj> orderByComparator);


    /**
     * Returns the last notification obj in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching notification obj
     * @throws NoSuchNotificationObjException if a matching notification obj could not be
     *             found
     */
    public NotificationObj findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<NotificationObj> orderByComparator)
            throws NoSuchNotificationObjException;


    /**
     * Returns the last notification obj in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching notification obj, or <code>null</code> if a matching
     *         notification obj could not be found
     */
    public NotificationObj fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<NotificationObj> orderByComparator);


    /**
     * Returns the notification objs before and after the current notification obj in the
     * ordered set where companyId = &#63;.
     *
     * @param notificationId the primary key of the current notification obj
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next notification obj
     * @throws NoSuchNotificationObjException if a notification obj with the primary key
     *             could not be found
     */
    public NotificationObj[] findByCompanyId_PrevAndNext(long notificationId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<NotificationObj> orderByComparator) throws NoSuchNotificationObjException;


    /**
     * Removes all the notification objs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of notification objs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching notification objs
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the notification obj in the entity cache if it is enabled.
     *
     * @param notificationObj the notification obj
     */
    public void cacheResult(NotificationObj notificationObj);


    /**
     * Caches the notification objs in the entity cache if it is enabled.
     *
     * @param notificationObjs the notification objs
     */
    public void cacheResult(java.util.List<NotificationObj> notificationObjs);


    /**
     * Creates a new notification obj with the primary key. Does not add the notification
     * obj to the database.
     *
     * @param notificationId the primary key for the new notification obj
     * @return the new notification obj
     */
    public NotificationObj create(long notificationId);


    /**
     * Removes the notification obj with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param notificationId the primary key of the notification obj
     * @return the notification obj that was removed
     * @throws NoSuchNotificationObjException if a notification obj with the primary key
     *             could not be found
     */
    public NotificationObj remove(long notificationId) throws NoSuchNotificationObjException;


    public NotificationObj updateImpl(NotificationObj notificationObj);


    /**
     * Returns the notification obj with the primary key or throws a
     * <code>NoSuchNotificationObjException</code> if it could not be found.
     *
     * @param notificationId the primary key of the notification obj
     * @return the notification obj
     * @throws NoSuchNotificationObjException if a notification obj with the primary key
     *             could not be found
     */
    public NotificationObj findByPrimaryKey(long notificationId) throws NoSuchNotificationObjException;


    /**
     * Returns the notification obj with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param notificationId the primary key of the notification obj
     * @return the notification obj, or <code>null</code> if a notification obj with the
     *         primary key could not be found
     */
    public NotificationObj fetchByPrimaryKey(long notificationId);


    /**
     * Returns all the notification objs.
     *
     * @return the notification objs
     */
    public java.util.List<NotificationObj> findAll();


    /**
     * Returns a range of all the notification objs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationObjModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notification objs
     * @param end the upper bound of the range of notification objs (not inclusive)
     * @return the range of notification objs
     */
    public java.util.List<NotificationObj> findAll(int start, int end);


    /**
     * Returns an ordered range of all the notification objs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationObjModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notification objs
     * @param end the upper bound of the range of notification objs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of notification objs
     */
    public java.util.List<NotificationObj> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<NotificationObj> orderByComparator);


    /**
     * Returns an ordered range of all the notification objs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationObjModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notification objs
     * @param end the upper bound of the range of notification objs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of notification objs
     */
    public java.util.List<NotificationObj> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<NotificationObj> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the notification objs from the database.
     */
    public void removeAll();


    /**
     * Returns the number of notification objs.
     *
     * @return the number of notification objs
     */
    public int countAll();
}
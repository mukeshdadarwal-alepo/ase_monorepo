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

import com.alepo.se.notification.exception.NoSuchNotificationLogException;
import com.alepo.se.notification.model.NotificationLog;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the notification log service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see NotificationLogUtil
 * @generated
 */
@ProviderType
public interface NotificationLogPersistence extends BasePersistence<NotificationLog>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * NotificationLogUtil} to access the notification log persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the notification logs where notificationId = &#63; and companyId =
     * &#63;.
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @return the matching notification logs
     */
    public java.util.List<NotificationLog> findBynotificationId(long notificationId, long companyId);


    /**
     * Returns a range of all the notification logs where notificationId = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @return the range of matching notification logs
     */
    public java.util.List<NotificationLog> findBynotificationId(long notificationId, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the notification logs where notificationId = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching notification logs
     */
    public java.util.List<NotificationLog> findBynotificationId(long notificationId, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<NotificationLog> orderByComparator);


    /**
     * Returns an ordered range of all the notification logs where notificationId = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching notification logs
     */
    public java.util.List<NotificationLog> findBynotificationId(long notificationId, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<NotificationLog> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first notification log in the ordered set where notificationId = &#63;
     * and companyId = &#63;.
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching notification log
     * @throws NoSuchNotificationLogException if a matching notification log could not be
     *             found
     */
    public NotificationLog findBynotificationId_First(long notificationId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<NotificationLog> orderByComparator) throws NoSuchNotificationLogException;


    /**
     * Returns the first notification log in the ordered set where notificationId = &#63;
     * and companyId = &#63;.
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching notification log, or <code>null</code> if a matching
     *         notification log could not be found
     */
    public NotificationLog fetchBynotificationId_First(long notificationId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<NotificationLog> orderByComparator);


    /**
     * Returns the last notification log in the ordered set where notificationId = &#63;
     * and companyId = &#63;.
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching notification log
     * @throws NoSuchNotificationLogException if a matching notification log could not be
     *             found
     */
    public NotificationLog findBynotificationId_Last(long notificationId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<NotificationLog> orderByComparator) throws NoSuchNotificationLogException;


    /**
     * Returns the last notification log in the ordered set where notificationId = &#63;
     * and companyId = &#63;.
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching notification log, or <code>null</code> if a matching
     *         notification log could not be found
     */
    public NotificationLog fetchBynotificationId_Last(long notificationId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<NotificationLog> orderByComparator);


    /**
     * Returns the notification logs before and after the current notification log in the
     * ordered set where notificationId = &#63; and companyId = &#63;.
     *
     * @param notificationLogId the primary key of the current notification log
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next notification log
     * @throws NoSuchNotificationLogException if a notification log with the primary key
     *             could not be found
     */
    public NotificationLog[] findBynotificationId_PrevAndNext(long notificationLogId, long notificationId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<NotificationLog> orderByComparator) throws NoSuchNotificationLogException;


    /**
     * Removes all the notification logs where notificationId = &#63; and companyId =
     * &#63; from the database.
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     */
    public void removeBynotificationId(long notificationId, long companyId);


    /**
     * Returns the number of notification logs where notificationId = &#63; and companyId
     * = &#63;.
     *
     * @param notificationId the notification ID
     * @param companyId the company ID
     * @return the number of matching notification logs
     */
    public int countBynotificationId(long notificationId, long companyId);


    /**
     * Returns all the notification logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching notification logs
     */
    public java.util.List<NotificationLog> findByCompanyId(long companyId);


    /**
     * Returns a range of all the notification logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @return the range of matching notification logs
     */
    public java.util.List<NotificationLog> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the notification logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching notification logs
     */
    public java.util.List<NotificationLog> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<NotificationLog> orderByComparator);


    /**
     * Returns an ordered range of all the notification logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching notification logs
     */
    public java.util.List<NotificationLog> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<NotificationLog> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first notification log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching notification log
     * @throws NoSuchNotificationLogException if a matching notification log could not be
     *             found
     */
    public NotificationLog findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<NotificationLog> orderByComparator)
            throws NoSuchNotificationLogException;


    /**
     * Returns the first notification log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching notification log, or <code>null</code> if a matching
     *         notification log could not be found
     */
    public NotificationLog fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<NotificationLog> orderByComparator);


    /**
     * Returns the last notification log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching notification log
     * @throws NoSuchNotificationLogException if a matching notification log could not be
     *             found
     */
    public NotificationLog findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<NotificationLog> orderByComparator)
            throws NoSuchNotificationLogException;


    /**
     * Returns the last notification log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching notification log, or <code>null</code> if a matching
     *         notification log could not be found
     */
    public NotificationLog fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<NotificationLog> orderByComparator);


    /**
     * Returns the notification logs before and after the current notification log in the
     * ordered set where companyId = &#63;.
     *
     * @param notificationLogId the primary key of the current notification log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next notification log
     * @throws NoSuchNotificationLogException if a notification log with the primary key
     *             could not be found
     */
    public NotificationLog[] findByCompanyId_PrevAndNext(long notificationLogId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<NotificationLog> orderByComparator) throws NoSuchNotificationLogException;


    /**
     * Removes all the notification logs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of notification logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching notification logs
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the notification log in the entity cache if it is enabled.
     *
     * @param notificationLog the notification log
     */
    public void cacheResult(NotificationLog notificationLog);


    /**
     * Caches the notification logs in the entity cache if it is enabled.
     *
     * @param notificationLogs the notification logs
     */
    public void cacheResult(java.util.List<NotificationLog> notificationLogs);


    /**
     * Creates a new notification log with the primary key. Does not add the notification
     * log to the database.
     *
     * @param notificationLogId the primary key for the new notification log
     * @return the new notification log
     */
    public NotificationLog create(long notificationLogId);


    /**
     * Removes the notification log with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param notificationLogId the primary key of the notification log
     * @return the notification log that was removed
     * @throws NoSuchNotificationLogException if a notification log with the primary key
     *             could not be found
     */
    public NotificationLog remove(long notificationLogId) throws NoSuchNotificationLogException;


    public NotificationLog updateImpl(NotificationLog notificationLog);


    /**
     * Returns the notification log with the primary key or throws a
     * <code>NoSuchNotificationLogException</code> if it could not be found.
     *
     * @param notificationLogId the primary key of the notification log
     * @return the notification log
     * @throws NoSuchNotificationLogException if a notification log with the primary key
     *             could not be found
     */
    public NotificationLog findByPrimaryKey(long notificationLogId) throws NoSuchNotificationLogException;


    /**
     * Returns the notification log with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param notificationLogId the primary key of the notification log
     * @return the notification log, or <code>null</code> if a notification log with the
     *         primary key could not be found
     */
    public NotificationLog fetchByPrimaryKey(long notificationLogId);


    /**
     * Returns all the notification logs.
     *
     * @return the notification logs
     */
    public java.util.List<NotificationLog> findAll();


    /**
     * Returns a range of all the notification logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @return the range of notification logs
     */
    public java.util.List<NotificationLog> findAll(int start, int end);


    /**
     * Returns an ordered range of all the notification logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of notification logs
     */
    public java.util.List<NotificationLog> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<NotificationLog> orderByComparator);


    /**
     * Returns an ordered range of all the notification logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>NotificationLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of notification logs
     * @param end the upper bound of the range of notification logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of notification logs
     */
    public java.util.List<NotificationLog> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<NotificationLog> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the notification logs from the database.
     */
    public void removeAll();


    /**
     * Returns the number of notification logs.
     *
     * @return the number of notification logs
     */
    public int countAll();
}
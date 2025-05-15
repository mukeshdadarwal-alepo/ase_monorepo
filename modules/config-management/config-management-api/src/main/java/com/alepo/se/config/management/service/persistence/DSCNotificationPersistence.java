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
package com.alepo.se.config.management.service.persistence;

import com.alepo.se.config.management.exception.NoSuchDSCNotificationException;
import com.alepo.se.config.management.model.DSCNotification;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the dsc notification service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see DSCNotificationUtil
 * @generated
 */
@ProviderType
public interface DSCNotificationPersistence extends BasePersistence<DSCNotification>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * DSCNotificationUtil} to access the dsc notification persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the dsc notifications where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching dsc notifications
     */
    public java.util.List<DSCNotification> findByCompanyId(long companyId);


    /**
     * Returns a range of all the dsc notifications where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DSCNotificationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dsc notifications
     * @param end the upper bound of the range of dsc notifications (not inclusive)
     * @return the range of matching dsc notifications
     */
    public java.util.List<DSCNotification> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the dsc notifications where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DSCNotificationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dsc notifications
     * @param end the upper bound of the range of dsc notifications (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching dsc notifications
     */
    public java.util.List<DSCNotification> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DSCNotification> orderByComparator);


    /**
     * Returns an ordered range of all the dsc notifications where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DSCNotificationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dsc notifications
     * @param end the upper bound of the range of dsc notifications (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching dsc notifications
     */
    public java.util.List<DSCNotification> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DSCNotification> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first dsc notification in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dsc notification
     * @throws NoSuchDSCNotificationException if a matching dsc notification could not be
     *             found
     */
    public DSCNotification findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<DSCNotification> orderByComparator)
            throws NoSuchDSCNotificationException;


    /**
     * Returns the first dsc notification in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dsc notification, or <code>null</code> if a matching dsc
     *         notification could not be found
     */
    public DSCNotification fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DSCNotification> orderByComparator);


    /**
     * Returns the last dsc notification in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dsc notification
     * @throws NoSuchDSCNotificationException if a matching dsc notification could not be
     *             found
     */
    public DSCNotification findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<DSCNotification> orderByComparator)
            throws NoSuchDSCNotificationException;


    /**
     * Returns the last dsc notification in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dsc notification, or <code>null</code> if a matching dsc
     *         notification could not be found
     */
    public DSCNotification fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<DSCNotification> orderByComparator);


    /**
     * Returns the dsc notifications before and after the current dsc notification in the
     * ordered set where companyId = &#63;.
     *
     * @param recId the primary key of the current dsc notification
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next dsc notification
     * @throws NoSuchDSCNotificationException if a dsc notification with the primary key
     *             could not be found
     */
    public DSCNotification[] findByCompanyId_PrevAndNext(long recId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DSCNotification> orderByComparator) throws NoSuchDSCNotificationException;


    /**
     * Removes all the dsc notifications where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of dsc notifications where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching dsc notifications
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the dsc notification in the entity cache if it is enabled.
     *
     * @param dscNotification the dsc notification
     */
    public void cacheResult(DSCNotification dscNotification);


    /**
     * Caches the dsc notifications in the entity cache if it is enabled.
     *
     * @param dscNotifications the dsc notifications
     */
    public void cacheResult(java.util.List<DSCNotification> dscNotifications);


    /**
     * Creates a new dsc notification with the primary key. Does not add the dsc
     * notification to the database.
     *
     * @param recId the primary key for the new dsc notification
     * @return the new dsc notification
     */
    public DSCNotification create(long recId);


    /**
     * Removes the dsc notification with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param recId the primary key of the dsc notification
     * @return the dsc notification that was removed
     * @throws NoSuchDSCNotificationException if a dsc notification with the primary key
     *             could not be found
     */
    public DSCNotification remove(long recId) throws NoSuchDSCNotificationException;


    public DSCNotification updateImpl(DSCNotification dscNotification);


    /**
     * Returns the dsc notification with the primary key or throws a
     * <code>NoSuchDSCNotificationException</code> if it could not be found.
     *
     * @param recId the primary key of the dsc notification
     * @return the dsc notification
     * @throws NoSuchDSCNotificationException if a dsc notification with the primary key
     *             could not be found
     */
    public DSCNotification findByPrimaryKey(long recId) throws NoSuchDSCNotificationException;


    /**
     * Returns the dsc notification with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param recId the primary key of the dsc notification
     * @return the dsc notification, or <code>null</code> if a dsc notification with the
     *         primary key could not be found
     */
    public DSCNotification fetchByPrimaryKey(long recId);


    /**
     * Returns all the dsc notifications.
     *
     * @return the dsc notifications
     */
    public java.util.List<DSCNotification> findAll();


    /**
     * Returns a range of all the dsc notifications.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DSCNotificationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dsc notifications
     * @param end the upper bound of the range of dsc notifications (not inclusive)
     * @return the range of dsc notifications
     */
    public java.util.List<DSCNotification> findAll(int start, int end);


    /**
     * Returns an ordered range of all the dsc notifications.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DSCNotificationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dsc notifications
     * @param end the upper bound of the range of dsc notifications (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of dsc notifications
     */
    public java.util.List<DSCNotification> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DSCNotification> orderByComparator);


    /**
     * Returns an ordered range of all the dsc notifications.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DSCNotificationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dsc notifications
     * @param end the upper bound of the range of dsc notifications (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of dsc notifications
     */
    public java.util.List<DSCNotification> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DSCNotification> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the dsc notifications from the database.
     */
    public void removeAll();


    /**
     * Returns the number of dsc notifications.
     *
     * @return the number of dsc notifications
     */
    public int countAll();
}
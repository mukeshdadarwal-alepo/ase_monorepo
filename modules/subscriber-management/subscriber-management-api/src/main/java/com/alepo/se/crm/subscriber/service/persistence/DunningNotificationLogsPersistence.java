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
package com.alepo.se.crm.subscriber.service.persistence;

import com.alepo.se.crm.subscriber.exception.NoSuchDunningNotificationLogsException;
import com.alepo.se.crm.subscriber.model.DunningNotificationLogs;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the dunning notification logs service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see DunningNotificationLogsUtil
 * @generated
 */
@ProviderType
public interface DunningNotificationLogsPersistence extends BasePersistence<DunningNotificationLogs>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * DunningNotificationLogsUtil} to access the dunning notification logs persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the dunning notification logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching dunning notification logses
     */
    public java.util.List<DunningNotificationLogs> findByCompanyId(long companyId);


    /**
     * Returns a range of all the dunning notification logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>DunningNotificationLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dunning notification logses
     * @param end the upper bound of the range of dunning notification logses (not
     *            inclusive)
     * @return the range of matching dunning notification logses
     */
    public java.util.List<DunningNotificationLogs> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the dunning notification logses where companyId =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>DunningNotificationLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dunning notification logses
     * @param end the upper bound of the range of dunning notification logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching dunning notification logses
     */
    public java.util.List<DunningNotificationLogs> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DunningNotificationLogs> orderByComparator);


    /**
     * Returns an ordered range of all the dunning notification logses where companyId =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>DunningNotificationLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dunning notification logses
     * @param end the upper bound of the range of dunning notification logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching dunning notification logses
     */
    public java.util.List<DunningNotificationLogs> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DunningNotificationLogs> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first dunning notification logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dunning notification logs
     * @throws NoSuchDunningNotificationLogsException if a matching dunning notification
     *             logs could not be found
     */
    public DunningNotificationLogs findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DunningNotificationLogs> orderByComparator)
            throws NoSuchDunningNotificationLogsException;


    /**
     * Returns the first dunning notification logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dunning notification logs, or <code>null</code> if a
     *         matching dunning notification logs could not be found
     */
    public DunningNotificationLogs fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DunningNotificationLogs> orderByComparator);


    /**
     * Returns the last dunning notification logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dunning notification logs
     * @throws NoSuchDunningNotificationLogsException if a matching dunning notification
     *             logs could not be found
     */
    public DunningNotificationLogs findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DunningNotificationLogs> orderByComparator)
            throws NoSuchDunningNotificationLogsException;


    /**
     * Returns the last dunning notification logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dunning notification logs, or <code>null</code> if a
     *         matching dunning notification logs could not be found
     */
    public DunningNotificationLogs fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DunningNotificationLogs> orderByComparator);


    /**
     * Returns the dunning notification logses before and after the current dunning
     * notification logs in the ordered set where companyId = &#63;.
     *
     * @param notificationLogIndex the primary key of the current dunning notification
     *            logs
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next dunning notification logs
     * @throws NoSuchDunningNotificationLogsException if a dunning notification logs with
     *             the primary key could not be found
     */
    public DunningNotificationLogs[] findByCompanyId_PrevAndNext(long notificationLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DunningNotificationLogs> orderByComparator)
            throws NoSuchDunningNotificationLogsException;


    /**
     * Removes all the dunning notification logses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of dunning notification logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching dunning notification logses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the dunning notification logs in the entity cache if it is enabled.
     *
     * @param dunningNotificationLogs the dunning notification logs
     */
    public void cacheResult(DunningNotificationLogs dunningNotificationLogs);


    /**
     * Caches the dunning notification logses in the entity cache if it is enabled.
     *
     * @param dunningNotificationLogses the dunning notification logses
     */
    public void cacheResult(java.util.List<DunningNotificationLogs> dunningNotificationLogses);


    /**
     * Creates a new dunning notification logs with the primary key. Does not add the
     * dunning notification logs to the database.
     *
     * @param notificationLogIndex the primary key for the new dunning notification logs
     * @return the new dunning notification logs
     */
    public DunningNotificationLogs create(long notificationLogIndex);


    /**
     * Removes the dunning notification logs with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param notificationLogIndex the primary key of the dunning notification logs
     * @return the dunning notification logs that was removed
     * @throws NoSuchDunningNotificationLogsException if a dunning notification logs with
     *             the primary key could not be found
     */
    public DunningNotificationLogs remove(long notificationLogIndex) throws NoSuchDunningNotificationLogsException;


    public DunningNotificationLogs updateImpl(DunningNotificationLogs dunningNotificationLogs);


    /**
     * Returns the dunning notification logs with the primary key or throws a
     * <code>NoSuchDunningNotificationLogsException</code> if it could not be found.
     *
     * @param notificationLogIndex the primary key of the dunning notification logs
     * @return the dunning notification logs
     * @throws NoSuchDunningNotificationLogsException if a dunning notification logs with
     *             the primary key could not be found
     */
    public DunningNotificationLogs findByPrimaryKey(long notificationLogIndex) throws NoSuchDunningNotificationLogsException;


    /**
     * Returns the dunning notification logs with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param notificationLogIndex the primary key of the dunning notification logs
     * @return the dunning notification logs, or <code>null</code> if a dunning
     *         notification logs with the primary key could not be found
     */
    public DunningNotificationLogs fetchByPrimaryKey(long notificationLogIndex);


    /**
     * Returns all the dunning notification logses.
     *
     * @return the dunning notification logses
     */
    public java.util.List<DunningNotificationLogs> findAll();


    /**
     * Returns a range of all the dunning notification logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>DunningNotificationLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dunning notification logses
     * @param end the upper bound of the range of dunning notification logses (not
     *            inclusive)
     * @return the range of dunning notification logses
     */
    public java.util.List<DunningNotificationLogs> findAll(int start, int end);


    /**
     * Returns an ordered range of all the dunning notification logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>DunningNotificationLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dunning notification logses
     * @param end the upper bound of the range of dunning notification logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of dunning notification logses
     */
    public java.util.List<DunningNotificationLogs> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DunningNotificationLogs> orderByComparator);


    /**
     * Returns an ordered range of all the dunning notification logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>DunningNotificationLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dunning notification logses
     * @param end the upper bound of the range of dunning notification logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of dunning notification logses
     */
    public java.util.List<DunningNotificationLogs> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DunningNotificationLogs> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the dunning notification logses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of dunning notification logses.
     *
     * @return the number of dunning notification logses
     */
    public int countAll();
}
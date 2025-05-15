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
package com.alepo.se.crm.archive.service.persistence;

import com.alepo.se.crm.archive.exception.NoSuchSubscriberDetailHistoryException;
import com.alepo.se.crm.archive.model.SubscriberDetailHistory;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the subscriber detail history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberDetailHistoryUtil
 * @generated
 */
@ProviderType
public interface SubscriberDetailHistoryPersistence extends BasePersistence<SubscriberDetailHistory>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SubscriberDetailHistoryUtil} to access the subscriber detail history persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the subscriber detail histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber detail histories
     */
    public java.util.List<SubscriberDetailHistory> findByCompanyId(long companyId);


    /**
     * Returns a range of all the subscriber detail histories where companyId = &#63;.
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
     * <code>SubscriberDetailHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber detail histories
     * @param end the upper bound of the range of subscriber detail histories (not
     *            inclusive)
     * @return the range of matching subscriber detail histories
     */
    public java.util.List<SubscriberDetailHistory> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the subscriber detail histories where companyId =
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
     * <code>SubscriberDetailHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber detail histories
     * @param end the upper bound of the range of subscriber detail histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber detail histories
     */
    public java.util.List<SubscriberDetailHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetailHistory> orderByComparator);


    /**
     * Returns an ordered range of all the subscriber detail histories where companyId =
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
     * <code>SubscriberDetailHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber detail histories
     * @param end the upper bound of the range of subscriber detail histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber detail histories
     */
    public java.util.List<SubscriberDetailHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetailHistory> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscriber detail history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail history
     * @throws NoSuchSubscriberDetailHistoryException if a matching subscriber detail
     *             history could not be found
     */
    public SubscriberDetailHistory findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetailHistory> orderByComparator)
            throws NoSuchSubscriberDetailHistoryException;


    /**
     * Returns the first subscriber detail history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail history, or <code>null</code> if a
     *         matching subscriber detail history could not be found
     */
    public SubscriberDetailHistory fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetailHistory> orderByComparator);


    /**
     * Returns the last subscriber detail history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail history
     * @throws NoSuchSubscriberDetailHistoryException if a matching subscriber detail
     *             history could not be found
     */
    public SubscriberDetailHistory findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetailHistory> orderByComparator)
            throws NoSuchSubscriberDetailHistoryException;


    /**
     * Returns the last subscriber detail history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail history, or <code>null</code> if a
     *         matching subscriber detail history could not be found
     */
    public SubscriberDetailHistory fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetailHistory> orderByComparator);


    /**
     * Returns the subscriber detail histories before and after the current subscriber
     * detail history in the ordered set where companyId = &#63;.
     *
     * @param userIndex the primary key of the current subscriber detail history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber detail history
     * @throws NoSuchSubscriberDetailHistoryException if a subscriber detail history with
     *             the primary key could not be found
     */
    public SubscriberDetailHistory[] findByCompanyId_PrevAndNext(long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetailHistory> orderByComparator)
            throws NoSuchSubscriberDetailHistoryException;


    /**
     * Removes all the subscriber detail histories where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of subscriber detail histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber detail histories
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the subscriber detail history in the entity cache if it is enabled.
     *
     * @param subscriberDetailHistory the subscriber detail history
     */
    public void cacheResult(SubscriberDetailHistory subscriberDetailHistory);


    /**
     * Caches the subscriber detail histories in the entity cache if it is enabled.
     *
     * @param subscriberDetailHistories the subscriber detail histories
     */
    public void cacheResult(java.util.List<SubscriberDetailHistory> subscriberDetailHistories);


    /**
     * Creates a new subscriber detail history with the primary key. Does not add the
     * subscriber detail history to the database.
     *
     * @param userIndex the primary key for the new subscriber detail history
     * @return the new subscriber detail history
     */
    public SubscriberDetailHistory create(long userIndex);


    /**
     * Removes the subscriber detail history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param userIndex the primary key of the subscriber detail history
     * @return the subscriber detail history that was removed
     * @throws NoSuchSubscriberDetailHistoryException if a subscriber detail history with
     *             the primary key could not be found
     */
    public SubscriberDetailHistory remove(long userIndex) throws NoSuchSubscriberDetailHistoryException;


    public SubscriberDetailHistory updateImpl(SubscriberDetailHistory subscriberDetailHistory);


    /**
     * Returns the subscriber detail history with the primary key or throws a
     * <code>NoSuchSubscriberDetailHistoryException</code> if it could not be found.
     *
     * @param userIndex the primary key of the subscriber detail history
     * @return the subscriber detail history
     * @throws NoSuchSubscriberDetailHistoryException if a subscriber detail history with
     *             the primary key could not be found
     */
    public SubscriberDetailHistory findByPrimaryKey(long userIndex) throws NoSuchSubscriberDetailHistoryException;


    /**
     * Returns the subscriber detail history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param userIndex the primary key of the subscriber detail history
     * @return the subscriber detail history, or <code>null</code> if a subscriber detail
     *         history with the primary key could not be found
     */
    public SubscriberDetailHistory fetchByPrimaryKey(long userIndex);


    /**
     * Returns all the subscriber detail histories.
     *
     * @return the subscriber detail histories
     */
    public java.util.List<SubscriberDetailHistory> findAll();


    /**
     * Returns a range of all the subscriber detail histories.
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
     * <code>SubscriberDetailHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber detail histories
     * @param end the upper bound of the range of subscriber detail histories (not
     *            inclusive)
     * @return the range of subscriber detail histories
     */
    public java.util.List<SubscriberDetailHistory> findAll(int start, int end);


    /**
     * Returns an ordered range of all the subscriber detail histories.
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
     * <code>SubscriberDetailHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber detail histories
     * @param end the upper bound of the range of subscriber detail histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriber detail histories
     */
    public java.util.List<SubscriberDetailHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetailHistory> orderByComparator);


    /**
     * Returns an ordered range of all the subscriber detail histories.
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
     * <code>SubscriberDetailHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber detail histories
     * @param end the upper bound of the range of subscriber detail histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriber detail histories
     */
    public java.util.List<SubscriberDetailHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetailHistory> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the subscriber detail histories from the database.
     */
    public void removeAll();


    /**
     * Returns the number of subscriber detail histories.
     *
     * @return the number of subscriber detail histories
     */
    public int countAll();
}
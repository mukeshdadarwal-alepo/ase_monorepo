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

import com.alepo.se.crm.archive.exception.NoSuchSubscriberHistoryException;
import com.alepo.se.crm.archive.model.SubscriberHistory;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the subscriber history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberHistoryUtil
 * @generated
 */
@ProviderType
public interface SubscriberHistoryPersistence extends BasePersistence<SubscriberHistory>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SubscriberHistoryUtil} to access the subscriber history persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the subscriber histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber histories
     */
    public java.util.List<SubscriberHistory> findByCompanyId(long companyId);


    /**
     * Returns a range of all the subscriber histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber histories
     * @param end the upper bound of the range of subscriber histories (not inclusive)
     * @return the range of matching subscriber histories
     */
    public java.util.List<SubscriberHistory> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the subscriber histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber histories
     * @param end the upper bound of the range of subscriber histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber histories
     */
    public java.util.List<SubscriberHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHistory> orderByComparator);


    /**
     * Returns an ordered range of all the subscriber histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber histories
     * @param end the upper bound of the range of subscriber histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber histories
     */
    public java.util.List<SubscriberHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHistory> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscriber history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber history
     * @throws NoSuchSubscriberHistoryException if a matching subscriber history could not
     *             be found
     */
    public SubscriberHistory findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHistory> orderByComparator) throws NoSuchSubscriberHistoryException;


    /**
     * Returns the first subscriber history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber history, or <code>null</code> if a matching
     *         subscriber history could not be found
     */
    public SubscriberHistory fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHistory> orderByComparator);


    /**
     * Returns the last subscriber history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber history
     * @throws NoSuchSubscriberHistoryException if a matching subscriber history could not
     *             be found
     */
    public SubscriberHistory findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHistory> orderByComparator) throws NoSuchSubscriberHistoryException;


    /**
     * Returns the last subscriber history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber history, or <code>null</code> if a matching
     *         subscriber history could not be found
     */
    public SubscriberHistory fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHistory> orderByComparator);


    /**
     * Returns the subscriber histories before and after the current subscriber history in
     * the ordered set where companyId = &#63;.
     *
     * @param userIndex the primary key of the current subscriber history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber history
     * @throws NoSuchSubscriberHistoryException if a subscriber history with the primary
     *             key could not be found
     */
    public SubscriberHistory[] findByCompanyId_PrevAndNext(long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHistory> orderByComparator) throws NoSuchSubscriberHistoryException;


    /**
     * Removes all the subscriber histories where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of subscriber histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber histories
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the subscriber history in the entity cache if it is enabled.
     *
     * @param subscriberHistory the subscriber history
     */
    public void cacheResult(SubscriberHistory subscriberHistory);


    /**
     * Caches the subscriber histories in the entity cache if it is enabled.
     *
     * @param subscriberHistories the subscriber histories
     */
    public void cacheResult(java.util.List<SubscriberHistory> subscriberHistories);


    /**
     * Creates a new subscriber history with the primary key. Does not add the subscriber
     * history to the database.
     *
     * @param userIndex the primary key for the new subscriber history
     * @return the new subscriber history
     */
    public SubscriberHistory create(long userIndex);


    /**
     * Removes the subscriber history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param userIndex the primary key of the subscriber history
     * @return the subscriber history that was removed
     * @throws NoSuchSubscriberHistoryException if a subscriber history with the primary
     *             key could not be found
     */
    public SubscriberHistory remove(long userIndex) throws NoSuchSubscriberHistoryException;


    public SubscriberHistory updateImpl(SubscriberHistory subscriberHistory);


    /**
     * Returns the subscriber history with the primary key or throws a
     * <code>NoSuchSubscriberHistoryException</code> if it could not be found.
     *
     * @param userIndex the primary key of the subscriber history
     * @return the subscriber history
     * @throws NoSuchSubscriberHistoryException if a subscriber history with the primary
     *             key could not be found
     */
    public SubscriberHistory findByPrimaryKey(long userIndex) throws NoSuchSubscriberHistoryException;


    /**
     * Returns the subscriber history with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param userIndex the primary key of the subscriber history
     * @return the subscriber history, or <code>null</code> if a subscriber history with
     *         the primary key could not be found
     */
    public SubscriberHistory fetchByPrimaryKey(long userIndex);


    /**
     * Returns all the subscriber histories.
     *
     * @return the subscriber histories
     */
    public java.util.List<SubscriberHistory> findAll();


    /**
     * Returns a range of all the subscriber histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber histories
     * @param end the upper bound of the range of subscriber histories (not inclusive)
     * @return the range of subscriber histories
     */
    public java.util.List<SubscriberHistory> findAll(int start, int end);


    /**
     * Returns an ordered range of all the subscriber histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber histories
     * @param end the upper bound of the range of subscriber histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriber histories
     */
    public java.util.List<SubscriberHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHistory> orderByComparator);


    /**
     * Returns an ordered range of all the subscriber histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber histories
     * @param end the upper bound of the range of subscriber histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriber histories
     */
    public java.util.List<SubscriberHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHistory> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the subscriber histories from the database.
     */
    public void removeAll();


    /**
     * Returns the number of subscriber histories.
     *
     * @return the number of subscriber histories
     */
    public int countAll();
}
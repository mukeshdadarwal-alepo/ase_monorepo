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

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberRewardPointHistoryException;
import com.alepo.se.crm.subscriber.model.SubscriberRewardPointHistory;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the subscriber reward point history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberRewardPointHistoryUtil
 * @generated
 */
@ProviderType
public interface SubscriberRewardPointHistoryPersistence extends BasePersistence<SubscriberRewardPointHistory>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SubscriberRewardPointHistoryUtil} to access the subscriber reward point history
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this interface.
     */
    /**
     * Returns all the subscriber reward point histories where serviceOptionIndex = &#63;
     * and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching subscriber reward point histories
     */
    public java.util.List<SubscriberRewardPointHistory> findByServiceOptionIndex(long serviceOptionIndex, long companyId);


    /**
     * Returns a range of all the subscriber reward point histories where
     * serviceOptionIndex = &#63; and companyId = &#63;.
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
     * <code>SubscriberRewardPointHistoryModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward point histories
     * @param end the upper bound of the range of subscriber reward point histories (not
     *            inclusive)
     * @return the range of matching subscriber reward point histories
     */
    public java.util.List<SubscriberRewardPointHistory> findByServiceOptionIndex(long serviceOptionIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the subscriber reward point histories where
     * serviceOptionIndex = &#63; and companyId = &#63;.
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
     * <code>SubscriberRewardPointHistoryModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward point histories
     * @param end the upper bound of the range of subscriber reward point histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber reward point histories
     */
    public java.util.List<SubscriberRewardPointHistory> findByServiceOptionIndex(long serviceOptionIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPointHistory> orderByComparator);


    /**
     * Returns an ordered range of all the subscriber reward point histories where
     * serviceOptionIndex = &#63; and companyId = &#63;.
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
     * <code>SubscriberRewardPointHistoryModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward point histories
     * @param end the upper bound of the range of subscriber reward point histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber reward point histories
     */
    public java.util.List<SubscriberRewardPointHistory> findByServiceOptionIndex(long serviceOptionIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPointHistory> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscriber reward point history in the ordered set where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber reward point history
     * @throws NoSuchSubscriberRewardPointHistoryException if a matching subscriber reward
     *             point history could not be found
     */
    public SubscriberRewardPointHistory findByServiceOptionIndex_First(long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPointHistory> orderByComparator)
            throws NoSuchSubscriberRewardPointHistoryException;


    /**
     * Returns the first subscriber reward point history in the ordered set where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber reward point history, or <code>null</code> if
     *         a matching subscriber reward point history could not be found
     */
    public SubscriberRewardPointHistory fetchByServiceOptionIndex_First(long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPointHistory> orderByComparator);


    /**
     * Returns the last subscriber reward point history in the ordered set where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber reward point history
     * @throws NoSuchSubscriberRewardPointHistoryException if a matching subscriber reward
     *             point history could not be found
     */
    public SubscriberRewardPointHistory findByServiceOptionIndex_Last(long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPointHistory> orderByComparator)
            throws NoSuchSubscriberRewardPointHistoryException;


    /**
     * Returns the last subscriber reward point history in the ordered set where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber reward point history, or <code>null</code> if
     *         a matching subscriber reward point history could not be found
     */
    public SubscriberRewardPointHistory fetchByServiceOptionIndex_Last(long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPointHistory> orderByComparator);


    /**
     * Returns the subscriber reward point histories before and after the current
     * subscriber reward point history in the ordered set where serviceOptionIndex = &#63;
     * and companyId = &#63;.
     *
     * @param rewardPointHistoryIndex the primary key of the current subscriber reward
     *            point history
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber reward point history
     * @throws NoSuchSubscriberRewardPointHistoryException if a subscriber reward point
     *             history with the primary key could not be found
     */
    public SubscriberRewardPointHistory[] findByServiceOptionIndex_PrevAndNext(long rewardPointHistoryIndex, long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPointHistory> orderByComparator)
            throws NoSuchSubscriberRewardPointHistoryException;


    /**
     * Removes all the subscriber reward point histories where serviceOptionIndex = &#63;
     * and companyId = &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     */
    public void removeByServiceOptionIndex(long serviceOptionIndex, long companyId);


    /**
     * Returns the number of subscriber reward point histories where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching subscriber reward point histories
     */
    public int countByServiceOptionIndex(long serviceOptionIndex, long companyId);


    /**
     * Returns all the subscriber reward point histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber reward point histories
     */
    public java.util.List<SubscriberRewardPointHistory> findByCompanyId(long companyId);


    /**
     * Returns a range of all the subscriber reward point histories where companyId =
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
     * <code>SubscriberRewardPointHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward point histories
     * @param end the upper bound of the range of subscriber reward point histories (not
     *            inclusive)
     * @return the range of matching subscriber reward point histories
     */
    public java.util.List<SubscriberRewardPointHistory> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the subscriber reward point histories where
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
     * include the default ORDER BY logic from
     * <code>SubscriberRewardPointHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward point histories
     * @param end the upper bound of the range of subscriber reward point histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber reward point histories
     */
    public java.util.List<SubscriberRewardPointHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPointHistory> orderByComparator);


    /**
     * Returns an ordered range of all the subscriber reward point histories where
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
     * include the default ORDER BY logic from
     * <code>SubscriberRewardPointHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber reward point histories
     * @param end the upper bound of the range of subscriber reward point histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber reward point histories
     */
    public java.util.List<SubscriberRewardPointHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPointHistory> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscriber reward point history in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber reward point history
     * @throws NoSuchSubscriberRewardPointHistoryException if a matching subscriber reward
     *             point history could not be found
     */
    public SubscriberRewardPointHistory findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPointHistory> orderByComparator)
            throws NoSuchSubscriberRewardPointHistoryException;


    /**
     * Returns the first subscriber reward point history in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber reward point history, or <code>null</code> if
     *         a matching subscriber reward point history could not be found
     */
    public SubscriberRewardPointHistory fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPointHistory> orderByComparator);


    /**
     * Returns the last subscriber reward point history in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber reward point history
     * @throws NoSuchSubscriberRewardPointHistoryException if a matching subscriber reward
     *             point history could not be found
     */
    public SubscriberRewardPointHistory findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPointHistory> orderByComparator)
            throws NoSuchSubscriberRewardPointHistoryException;


    /**
     * Returns the last subscriber reward point history in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber reward point history, or <code>null</code> if
     *         a matching subscriber reward point history could not be found
     */
    public SubscriberRewardPointHistory fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPointHistory> orderByComparator);


    /**
     * Returns the subscriber reward point histories before and after the current
     * subscriber reward point history in the ordered set where companyId = &#63;.
     *
     * @param rewardPointHistoryIndex the primary key of the current subscriber reward
     *            point history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber reward point history
     * @throws NoSuchSubscriberRewardPointHistoryException if a subscriber reward point
     *             history with the primary key could not be found
     */
    public SubscriberRewardPointHistory[] findByCompanyId_PrevAndNext(long rewardPointHistoryIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPointHistory> orderByComparator)
            throws NoSuchSubscriberRewardPointHistoryException;


    /**
     * Removes all the subscriber reward point histories where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of subscriber reward point histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber reward point histories
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the subscriber reward point history in the entity cache if it is enabled.
     *
     * @param subscriberRewardPointHistory the subscriber reward point history
     */
    public void cacheResult(SubscriberRewardPointHistory subscriberRewardPointHistory);


    /**
     * Caches the subscriber reward point histories in the entity cache if it is enabled.
     *
     * @param subscriberRewardPointHistories the subscriber reward point histories
     */
    public void cacheResult(java.util.List<SubscriberRewardPointHistory> subscriberRewardPointHistories);


    /**
     * Creates a new subscriber reward point history with the primary key. Does not add
     * the subscriber reward point history to the database.
     *
     * @param rewardPointHistoryIndex the primary key for the new subscriber reward point
     *            history
     * @return the new subscriber reward point history
     */
    public SubscriberRewardPointHistory create(long rewardPointHistoryIndex);


    /**
     * Removes the subscriber reward point history with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param rewardPointHistoryIndex the primary key of the subscriber reward point
     *            history
     * @return the subscriber reward point history that was removed
     * @throws NoSuchSubscriberRewardPointHistoryException if a subscriber reward point
     *             history with the primary key could not be found
     */
    public SubscriberRewardPointHistory remove(long rewardPointHistoryIndex) throws NoSuchSubscriberRewardPointHistoryException;


    public SubscriberRewardPointHistory updateImpl(SubscriberRewardPointHistory subscriberRewardPointHistory);


    /**
     * Returns the subscriber reward point history with the primary key or throws a
     * <code>NoSuchSubscriberRewardPointHistoryException</code> if it could not be found.
     *
     * @param rewardPointHistoryIndex the primary key of the subscriber reward point
     *            history
     * @return the subscriber reward point history
     * @throws NoSuchSubscriberRewardPointHistoryException if a subscriber reward point
     *             history with the primary key could not be found
     */
    public SubscriberRewardPointHistory findByPrimaryKey(long rewardPointHistoryIndex) throws NoSuchSubscriberRewardPointHistoryException;


    /**
     * Returns the subscriber reward point history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param rewardPointHistoryIndex the primary key of the subscriber reward point
     *            history
     * @return the subscriber reward point history, or <code>null</code> if a subscriber
     *         reward point history with the primary key could not be found
     */
    public SubscriberRewardPointHistory fetchByPrimaryKey(long rewardPointHistoryIndex);


    /**
     * Returns all the subscriber reward point histories.
     *
     * @return the subscriber reward point histories
     */
    public java.util.List<SubscriberRewardPointHistory> findAll();


    /**
     * Returns a range of all the subscriber reward point histories.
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
     * <code>SubscriberRewardPointHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber reward point histories
     * @param end the upper bound of the range of subscriber reward point histories (not
     *            inclusive)
     * @return the range of subscriber reward point histories
     */
    public java.util.List<SubscriberRewardPointHistory> findAll(int start, int end);


    /**
     * Returns an ordered range of all the subscriber reward point histories.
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
     * <code>SubscriberRewardPointHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber reward point histories
     * @param end the upper bound of the range of subscriber reward point histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriber reward point histories
     */
    public java.util.List<SubscriberRewardPointHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPointHistory> orderByComparator);


    /**
     * Returns an ordered range of all the subscriber reward point histories.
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
     * <code>SubscriberRewardPointHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber reward point histories
     * @param end the upper bound of the range of subscriber reward point histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriber reward point histories
     */
    public java.util.List<SubscriberRewardPointHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberRewardPointHistory> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the subscriber reward point histories from the database.
     */
    public void removeAll();


    /**
     * Returns the number of subscriber reward point histories.
     *
     * @return the number of subscriber reward point histories
     */
    public int countAll();
}
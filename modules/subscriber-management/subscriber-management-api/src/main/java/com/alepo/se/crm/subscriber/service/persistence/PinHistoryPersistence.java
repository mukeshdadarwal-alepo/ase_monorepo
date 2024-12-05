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

import com.alepo.se.crm.subscriber.exception.NoSuchPinHistoryException;
import com.alepo.se.crm.subscriber.model.PinHistory;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the pin history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PinHistoryUtil
 * @generated
 */
@ProviderType
public interface PinHistoryPersistence extends BasePersistence<PinHistory>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PinHistoryUtil} to access the pin history persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the pin histories where subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching pin histories
     */
    public java.util.List<PinHistory> findBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns a range of all the pin histories where subscriberIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @return the range of matching pin histories
     */
    public java.util.List<PinHistory> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the pin histories where subscriberIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching pin histories
     */
    public java.util.List<PinHistory> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PinHistory> orderByComparator);


    /**
     * Returns an ordered range of all the pin histories where subscriberIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching pin histories
     */
    public java.util.List<PinHistory> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PinHistory> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first pin history in the ordered set where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pin history
     * @throws NoSuchPinHistoryException if a matching pin history could not be found
     */
    public PinHistory findBySubscriberIndex_First(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PinHistory> orderByComparator) throws NoSuchPinHistoryException;


    /**
     * Returns the first pin history in the ordered set where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pin history, or <code>null</code> if a matching pin
     *         history could not be found
     */
    public PinHistory fetchBySubscriberIndex_First(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PinHistory> orderByComparator);


    /**
     * Returns the last pin history in the ordered set where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pin history
     * @throws NoSuchPinHistoryException if a matching pin history could not be found
     */
    public PinHistory findBySubscriberIndex_Last(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PinHistory> orderByComparator) throws NoSuchPinHistoryException;


    /**
     * Returns the last pin history in the ordered set where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pin history, or <code>null</code> if a matching pin
     *         history could not be found
     */
    public PinHistory fetchBySubscriberIndex_Last(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PinHistory> orderByComparator);


    /**
     * Returns the pin histories before and after the current pin history in the ordered
     * set where subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param pinHistoryIndex the primary key of the current pin history
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next pin history
     * @throws NoSuchPinHistoryException if a pin history with the primary key could not
     *             be found
     */
    public PinHistory[] findBySubscriberIndex_PrevAndNext(long pinHistoryIndex, long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PinHistory> orderByComparator) throws NoSuchPinHistoryException;


    /**
     * Removes all the pin histories where subscriberIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     */
    public void removeBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns the number of pin histories where subscriberIndex = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching pin histories
     */
    public int countBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns all the pin histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching pin histories
     */
    public java.util.List<PinHistory> findByCompanyId(long companyId);


    /**
     * Returns a range of all the pin histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @return the range of matching pin histories
     */
    public java.util.List<PinHistory> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the pin histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching pin histories
     */
    public java.util.List<PinHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PinHistory> orderByComparator);


    /**
     * Returns an ordered range of all the pin histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching pin histories
     */
    public java.util.List<PinHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PinHistory> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first pin history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pin history
     * @throws NoSuchPinHistoryException if a matching pin history could not be found
     */
    public PinHistory findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<PinHistory> orderByComparator)
            throws NoSuchPinHistoryException;


    /**
     * Returns the first pin history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pin history, or <code>null</code> if a matching pin
     *         history could not be found
     */
    public PinHistory fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<PinHistory> orderByComparator);


    /**
     * Returns the last pin history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pin history
     * @throws NoSuchPinHistoryException if a matching pin history could not be found
     */
    public PinHistory findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<PinHistory> orderByComparator)
            throws NoSuchPinHistoryException;


    /**
     * Returns the last pin history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pin history, or <code>null</code> if a matching pin
     *         history could not be found
     */
    public PinHistory fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<PinHistory> orderByComparator);


    /**
     * Returns the pin histories before and after the current pin history in the ordered
     * set where companyId = &#63;.
     *
     * @param pinHistoryIndex the primary key of the current pin history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next pin history
     * @throws NoSuchPinHistoryException if a pin history with the primary key could not
     *             be found
     */
    public PinHistory[] findByCompanyId_PrevAndNext(long pinHistoryIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PinHistory> orderByComparator) throws NoSuchPinHistoryException;


    /**
     * Removes all the pin histories where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of pin histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching pin histories
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the pin history in the entity cache if it is enabled.
     *
     * @param pinHistory the pin history
     */
    public void cacheResult(PinHistory pinHistory);


    /**
     * Caches the pin histories in the entity cache if it is enabled.
     *
     * @param pinHistories the pin histories
     */
    public void cacheResult(java.util.List<PinHistory> pinHistories);


    /**
     * Creates a new pin history with the primary key. Does not add the pin history to the
     * database.
     *
     * @param pinHistoryIndex the primary key for the new pin history
     * @return the new pin history
     */
    public PinHistory create(long pinHistoryIndex);


    /**
     * Removes the pin history with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param pinHistoryIndex the primary key of the pin history
     * @return the pin history that was removed
     * @throws NoSuchPinHistoryException if a pin history with the primary key could not
     *             be found
     */
    public PinHistory remove(long pinHistoryIndex) throws NoSuchPinHistoryException;


    public PinHistory updateImpl(PinHistory pinHistory);


    /**
     * Returns the pin history with the primary key or throws a
     * <code>NoSuchPinHistoryException</code> if it could not be found.
     *
     * @param pinHistoryIndex the primary key of the pin history
     * @return the pin history
     * @throws NoSuchPinHistoryException if a pin history with the primary key could not
     *             be found
     */
    public PinHistory findByPrimaryKey(long pinHistoryIndex) throws NoSuchPinHistoryException;


    /**
     * Returns the pin history with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param pinHistoryIndex the primary key of the pin history
     * @return the pin history, or <code>null</code> if a pin history with the primary key
     *         could not be found
     */
    public PinHistory fetchByPrimaryKey(long pinHistoryIndex);


    /**
     * Returns all the pin histories.
     *
     * @return the pin histories
     */
    public java.util.List<PinHistory> findAll();


    /**
     * Returns a range of all the pin histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @return the range of pin histories
     */
    public java.util.List<PinHistory> findAll(int start, int end);


    /**
     * Returns an ordered range of all the pin histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of pin histories
     */
    public java.util.List<PinHistory> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<PinHistory> orderByComparator);


    /**
     * Returns an ordered range of all the pin histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of pin histories
     */
    public java.util.List<PinHistory> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<PinHistory> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the pin histories from the database.
     */
    public void removeAll();


    /**
     * Returns the number of pin histories.
     *
     * @return the number of pin histories
     */
    public int countAll();
}
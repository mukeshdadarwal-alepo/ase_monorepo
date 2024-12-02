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

import com.alepo.se.crm.subscriber.exception.NoSuchQrCodeHistoryException;
import com.alepo.se.crm.subscriber.model.QrCodeHistory;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the qr code history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see QrCodeHistoryUtil
 * @generated
 */
@ProviderType
public interface QrCodeHistoryPersistence extends BasePersistence<QrCodeHistory>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * QrCodeHistoryUtil} to access the qr code history persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the qr code histories where subscriberIndex = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @return the matching qr code histories
     */
    public java.util.List<QrCodeHistory> findBySubscriberIndex(Long subscriberIndex);


    /**
     * Returns a range of all the qr code histories where subscriberIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeHistoryModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @return the range of matching qr code histories
     */
    public java.util.List<QrCodeHistory> findBySubscriberIndex(Long subscriberIndex, int start, int end);


    /**
     * Returns an ordered range of all the qr code histories where subscriberIndex =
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
     * include the default ORDER BY logic from <code>QrCodeHistoryModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching qr code histories
     */
    public java.util.List<QrCodeHistory> findBySubscriberIndex(Long subscriberIndex, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<QrCodeHistory> orderByComparator);


    /**
     * Returns an ordered range of all the qr code histories where subscriberIndex =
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
     * include the default ORDER BY logic from <code>QrCodeHistoryModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching qr code histories
     */
    public java.util.List<QrCodeHistory> findBySubscriberIndex(Long subscriberIndex, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<QrCodeHistory> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first qr code history in the ordered set where subscriberIndex = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching qr code history
     * @throws NoSuchQrCodeHistoryException if a matching qr code history could not be
     *             found
     */
    public QrCodeHistory findBySubscriberIndex_First(Long subscriberIndex,
            com.liferay.portal.kernel.util.OrderByComparator<QrCodeHistory> orderByComparator) throws NoSuchQrCodeHistoryException;


    /**
     * Returns the first qr code history in the ordered set where subscriberIndex = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching qr code history, or <code>null</code> if a matching qr
     *         code history could not be found
     */
    public QrCodeHistory fetchBySubscriberIndex_First(Long subscriberIndex,
            com.liferay.portal.kernel.util.OrderByComparator<QrCodeHistory> orderByComparator);


    /**
     * Returns the last qr code history in the ordered set where subscriberIndex = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching qr code history
     * @throws NoSuchQrCodeHistoryException if a matching qr code history could not be
     *             found
     */
    public QrCodeHistory findBySubscriberIndex_Last(Long subscriberIndex,
            com.liferay.portal.kernel.util.OrderByComparator<QrCodeHistory> orderByComparator) throws NoSuchQrCodeHistoryException;


    /**
     * Returns the last qr code history in the ordered set where subscriberIndex = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching qr code history, or <code>null</code> if a matching qr
     *         code history could not be found
     */
    public QrCodeHistory fetchBySubscriberIndex_Last(Long subscriberIndex,
            com.liferay.portal.kernel.util.OrderByComparator<QrCodeHistory> orderByComparator);


    /**
     * Returns the qr code histories before and after the current qr code history in the
     * ordered set where subscriberIndex = &#63;.
     *
     * @param qrCodeHistoryIndex the primary key of the current qr code history
     * @param subscriberIndex the subscriber index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next qr code history
     * @throws NoSuchQrCodeHistoryException if a qr code history with the primary key
     *             could not be found
     */
    public QrCodeHistory[] findBySubscriberIndex_PrevAndNext(long qrCodeHistoryIndex, Long subscriberIndex,
            com.liferay.portal.kernel.util.OrderByComparator<QrCodeHistory> orderByComparator) throws NoSuchQrCodeHistoryException;


    /**
     * Removes all the qr code histories where subscriberIndex = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     */
    public void removeBySubscriberIndex(Long subscriberIndex);


    /**
     * Returns the number of qr code histories where subscriberIndex = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @return the number of matching qr code histories
     */
    public int countBySubscriberIndex(Long subscriberIndex);


    /**
     * Caches the qr code history in the entity cache if it is enabled.
     *
     * @param qrCodeHistory the qr code history
     */
    public void cacheResult(QrCodeHistory qrCodeHistory);


    /**
     * Caches the qr code histories in the entity cache if it is enabled.
     *
     * @param qrCodeHistories the qr code histories
     */
    public void cacheResult(java.util.List<QrCodeHistory> qrCodeHistories);


    /**
     * Creates a new qr code history with the primary key. Does not add the qr code
     * history to the database.
     *
     * @param qrCodeHistoryIndex the primary key for the new qr code history
     * @return the new qr code history
     */
    public QrCodeHistory create(long qrCodeHistoryIndex);


    /**
     * Removes the qr code history with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param qrCodeHistoryIndex the primary key of the qr code history
     * @return the qr code history that was removed
     * @throws NoSuchQrCodeHistoryException if a qr code history with the primary key
     *             could not be found
     */
    public QrCodeHistory remove(long qrCodeHistoryIndex) throws NoSuchQrCodeHistoryException;


    public QrCodeHistory updateImpl(QrCodeHistory qrCodeHistory);


    /**
     * Returns the qr code history with the primary key or throws a
     * <code>NoSuchQrCodeHistoryException</code> if it could not be found.
     *
     * @param qrCodeHistoryIndex the primary key of the qr code history
     * @return the qr code history
     * @throws NoSuchQrCodeHistoryException if a qr code history with the primary key
     *             could not be found
     */
    public QrCodeHistory findByPrimaryKey(long qrCodeHistoryIndex) throws NoSuchQrCodeHistoryException;


    /**
     * Returns the qr code history with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param qrCodeHistoryIndex the primary key of the qr code history
     * @return the qr code history, or <code>null</code> if a qr code history with the
     *         primary key could not be found
     */
    public QrCodeHistory fetchByPrimaryKey(long qrCodeHistoryIndex);


    /**
     * Returns all the qr code histories.
     *
     * @return the qr code histories
     */
    public java.util.List<QrCodeHistory> findAll();


    /**
     * Returns a range of all the qr code histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @return the range of qr code histories
     */
    public java.util.List<QrCodeHistory> findAll(int start, int end);


    /**
     * Returns an ordered range of all the qr code histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of qr code histories
     */
    public java.util.List<QrCodeHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<QrCodeHistory> orderByComparator);


    /**
     * Returns an ordered range of all the qr code histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of qr code histories
     */
    public java.util.List<QrCodeHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<QrCodeHistory> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the qr code histories from the database.
     */
    public void removeAll();


    /**
     * Returns the number of qr code histories.
     *
     * @return the number of qr code histories
     */
    public int countAll();
}
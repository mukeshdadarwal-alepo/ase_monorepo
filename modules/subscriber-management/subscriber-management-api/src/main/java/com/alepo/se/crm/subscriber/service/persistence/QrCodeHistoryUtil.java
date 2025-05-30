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

import com.alepo.se.crm.subscriber.model.QrCodeHistory;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the qr code history service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.QrCodeHistoryPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see QrCodeHistoryPersistence
 * @generated
 */
public class QrCodeHistoryUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
     */
    public static void clearCache()
    {
        getPersistence().clearCache();
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
     */
    public static void clearCache(QrCodeHistory qrCodeHistory)
    {
        getPersistence().clearCache(qrCodeHistory);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
     */
    public static long countWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().countWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
     */
    public static Map<Serializable, QrCodeHistory> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<QrCodeHistory> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<QrCodeHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<QrCodeHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<QrCodeHistory> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static QrCodeHistory update(QrCodeHistory qrCodeHistory)
    {
        return getPersistence().update(qrCodeHistory);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static QrCodeHistory update(QrCodeHistory qrCodeHistory, ServiceContext serviceContext)
    {
        return getPersistence().update(qrCodeHistory, serviceContext);
    }


    /**
     * Returns all the qr code histories where subscriberIndex = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching qr code histories
     */
    public static List<QrCodeHistory> findBySubscriberIndex(Long subscriberIndex, long companyId)
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex, companyId);
    }


    /**
     * Returns a range of all the qr code histories where subscriberIndex = &#63; and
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
     * include the default ORDER BY logic from <code>QrCodeHistoryModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @return the range of matching qr code histories
     */
    public static List<QrCodeHistory> findBySubscriberIndex(Long subscriberIndex, long companyId, int start, int end)
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the qr code histories where subscriberIndex = &#63;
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
     * include the default ORDER BY logic from <code>QrCodeHistoryModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching qr code histories
     */
    public static List<QrCodeHistory> findBySubscriberIndex(Long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<QrCodeHistory> orderByComparator)
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the qr code histories where subscriberIndex = &#63;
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
     * include the default ORDER BY logic from <code>QrCodeHistoryModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching qr code histories
     */
    public static List<QrCodeHistory> findBySubscriberIndex(Long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<QrCodeHistory> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first qr code history in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching qr code history
     * @throws NoSuchQrCodeHistoryException if a matching qr code history could not be
     *             found
     */
    public static QrCodeHistory findBySubscriberIndex_First(Long subscriberIndex, long companyId, OrderByComparator<QrCodeHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchQrCodeHistoryException
    {
        return getPersistence().findBySubscriberIndex_First(subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first qr code history in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching qr code history, or <code>null</code> if a matching qr
     *         code history could not be found
     */
    public static QrCodeHistory fetchBySubscriberIndex_First(Long subscriberIndex, long companyId, OrderByComparator<QrCodeHistory> orderByComparator)
    {
        return getPersistence().fetchBySubscriberIndex_First(subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last qr code history in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching qr code history
     * @throws NoSuchQrCodeHistoryException if a matching qr code history could not be
     *             found
     */
    public static QrCodeHistory findBySubscriberIndex_Last(Long subscriberIndex, long companyId, OrderByComparator<QrCodeHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchQrCodeHistoryException
    {
        return getPersistence().findBySubscriberIndex_Last(subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last qr code history in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching qr code history, or <code>null</code> if a matching qr
     *         code history could not be found
     */
    public static QrCodeHistory fetchBySubscriberIndex_Last(Long subscriberIndex, long companyId, OrderByComparator<QrCodeHistory> orderByComparator)
    {
        return getPersistence().fetchBySubscriberIndex_Last(subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Returns the qr code histories before and after the current qr code history in the
     * ordered set where subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param qrCodeHistoryIndex the primary key of the current qr code history
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next qr code history
     * @throws NoSuchQrCodeHistoryException if a qr code history with the primary key
     *             could not be found
     */
    public static QrCodeHistory[] findBySubscriberIndex_PrevAndNext(long qrCodeHistoryIndex, Long subscriberIndex, long companyId,
            OrderByComparator<QrCodeHistory> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchQrCodeHistoryException
    {
        return getPersistence().findBySubscriberIndex_PrevAndNext(qrCodeHistoryIndex, subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the qr code histories where subscriberIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     */
    public static void removeBySubscriberIndex(Long subscriberIndex, long companyId)
    {
        getPersistence().removeBySubscriberIndex(subscriberIndex, companyId);
    }


    /**
     * Returns the number of qr code histories where subscriberIndex = &#63; and companyId
     * = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching qr code histories
     */
    public static int countBySubscriberIndex(Long subscriberIndex, long companyId)
    {
        return getPersistence().countBySubscriberIndex(subscriberIndex, companyId);
    }


    /**
     * Returns all the qr code histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching qr code histories
     */
    public static List<QrCodeHistory> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the qr code histories where companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @return the range of matching qr code histories
     */
    public static List<QrCodeHistory> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the qr code histories where companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching qr code histories
     */
    public static List<QrCodeHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<QrCodeHistory> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the qr code histories where companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching qr code histories
     */
    public static List<QrCodeHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<QrCodeHistory> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first qr code history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching qr code history
     * @throws NoSuchQrCodeHistoryException if a matching qr code history could not be
     *             found
     */
    public static QrCodeHistory findByCompanyId_First(long companyId, OrderByComparator<QrCodeHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchQrCodeHistoryException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first qr code history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching qr code history, or <code>null</code> if a matching qr
     *         code history could not be found
     */
    public static QrCodeHistory fetchByCompanyId_First(long companyId, OrderByComparator<QrCodeHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last qr code history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching qr code history
     * @throws NoSuchQrCodeHistoryException if a matching qr code history could not be
     *             found
     */
    public static QrCodeHistory findByCompanyId_Last(long companyId, OrderByComparator<QrCodeHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchQrCodeHistoryException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last qr code history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching qr code history, or <code>null</code> if a matching qr
     *         code history could not be found
     */
    public static QrCodeHistory fetchByCompanyId_Last(long companyId, OrderByComparator<QrCodeHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the qr code histories before and after the current qr code history in the
     * ordered set where companyId = &#63;.
     *
     * @param qrCodeHistoryIndex the primary key of the current qr code history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next qr code history
     * @throws NoSuchQrCodeHistoryException if a qr code history with the primary key
     *             could not be found
     */
    public static QrCodeHistory[] findByCompanyId_PrevAndNext(long qrCodeHistoryIndex, long companyId,
            OrderByComparator<QrCodeHistory> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchQrCodeHistoryException
    {
        return getPersistence().findByCompanyId_PrevAndNext(qrCodeHistoryIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the qr code histories where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of qr code histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching qr code histories
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the qr code history in the entity cache if it is enabled.
     *
     * @param qrCodeHistory the qr code history
     */
    public static void cacheResult(QrCodeHistory qrCodeHistory)
    {
        getPersistence().cacheResult(qrCodeHistory);
    }


    /**
     * Caches the qr code histories in the entity cache if it is enabled.
     *
     * @param qrCodeHistories the qr code histories
     */
    public static void cacheResult(List<QrCodeHistory> qrCodeHistories)
    {
        getPersistence().cacheResult(qrCodeHistories);
    }


    /**
     * Creates a new qr code history with the primary key. Does not add the qr code
     * history to the database.
     *
     * @param qrCodeHistoryIndex the primary key for the new qr code history
     * @return the new qr code history
     */
    public static QrCodeHistory create(long qrCodeHistoryIndex)
    {
        return getPersistence().create(qrCodeHistoryIndex);
    }


    /**
     * Removes the qr code history with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param qrCodeHistoryIndex the primary key of the qr code history
     * @return the qr code history that was removed
     * @throws NoSuchQrCodeHistoryException if a qr code history with the primary key
     *             could not be found
     */
    public static QrCodeHistory remove(long qrCodeHistoryIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchQrCodeHistoryException
    {
        return getPersistence().remove(qrCodeHistoryIndex);
    }


    public static QrCodeHistory updateImpl(QrCodeHistory qrCodeHistory)
    {
        return getPersistence().updateImpl(qrCodeHistory);
    }


    /**
     * Returns the qr code history with the primary key or throws a
     * <code>NoSuchQrCodeHistoryException</code> if it could not be found.
     *
     * @param qrCodeHistoryIndex the primary key of the qr code history
     * @return the qr code history
     * @throws NoSuchQrCodeHistoryException if a qr code history with the primary key
     *             could not be found
     */
    public static QrCodeHistory findByPrimaryKey(long qrCodeHistoryIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchQrCodeHistoryException
    {
        return getPersistence().findByPrimaryKey(qrCodeHistoryIndex);
    }


    /**
     * Returns the qr code history with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param qrCodeHistoryIndex the primary key of the qr code history
     * @return the qr code history, or <code>null</code> if a qr code history with the
     *         primary key could not be found
     */
    public static QrCodeHistory fetchByPrimaryKey(long qrCodeHistoryIndex)
    {
        return getPersistence().fetchByPrimaryKey(qrCodeHistoryIndex);
    }


    /**
     * Returns all the qr code histories.
     *
     * @return the qr code histories
     */
    public static List<QrCodeHistory> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<QrCodeHistory> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<QrCodeHistory> findAll(int start, int end, OrderByComparator<QrCodeHistory> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<QrCodeHistory> findAll(int start, int end, OrderByComparator<QrCodeHistory> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the qr code histories from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of qr code histories.
     *
     * @return the number of qr code histories
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static QrCodeHistoryPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<QrCodeHistoryPersistence, QrCodeHistoryPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(QrCodeHistoryPersistence.class);
        ServiceTracker<QrCodeHistoryPersistence, QrCodeHistoryPersistence> serviceTracker = new ServiceTracker<QrCodeHistoryPersistence, QrCodeHistoryPersistence>(
                bundle.getBundleContext(), QrCodeHistoryPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}
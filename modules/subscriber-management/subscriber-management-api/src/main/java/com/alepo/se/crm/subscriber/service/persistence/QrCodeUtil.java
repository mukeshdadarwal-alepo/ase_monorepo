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

import com.alepo.se.crm.subscriber.model.QrCode;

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
 * The persistence utility for the qr code service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.QrCodePersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see QrCodePersistence
 * @generated
 */
public class QrCodeUtil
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
    public static void clearCache(QrCode qrCode)
    {
        getPersistence().clearCache(qrCode);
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
    public static Map<Serializable, QrCode> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<QrCode> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<QrCode> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<QrCode> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<QrCode> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static QrCode update(QrCode qrCode)
    {
        return getPersistence().update(qrCode);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static QrCode update(QrCode qrCode, ServiceContext serviceContext)
    {
        return getPersistence().update(qrCode, serviceContext);
    }


    /**
     * Returns the qr code where subscriberIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchQrCodeException</code> if it could not be found.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching qr code
     * @throws NoSuchQrCodeException if a matching qr code could not be found
     */
    public static QrCode findBySubscriberIndex(Long subscriberIndex, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchQrCodeException
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex, companyId);
    }


    /**
     * Returns the qr code where subscriberIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching qr code, or <code>null</code> if a matching qr code could not
     *         be found
     */
    public static QrCode fetchBySubscriberIndex(Long subscriberIndex, long companyId)
    {
        return getPersistence().fetchBySubscriberIndex(subscriberIndex, companyId);
    }


    /**
     * Returns the qr code where subscriberIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching qr code, or <code>null</code> if a matching qr code could not
     *         be found
     */
    public static QrCode fetchBySubscriberIndex(Long subscriberIndex, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchBySubscriberIndex(subscriberIndex, companyId, useFinderCache);
    }


    /**
     * Removes the qr code where subscriberIndex = &#63; and companyId = &#63; from the
     * database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the qr code that was removed
     */
    public static QrCode removeBySubscriberIndex(Long subscriberIndex, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchQrCodeException
    {
        return getPersistence().removeBySubscriberIndex(subscriberIndex, companyId);
    }


    /**
     * Returns the number of qr codes where subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching qr codes
     */
    public static int countBySubscriberIndex(Long subscriberIndex, long companyId)
    {
        return getPersistence().countBySubscriberIndex(subscriberIndex, companyId);
    }


    /**
     * Returns all the qr codes where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching qr codes
     */
    public static List<QrCode> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the qr codes where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of qr codes
     * @param end the upper bound of the range of qr codes (not inclusive)
     * @return the range of matching qr codes
     */
    public static List<QrCode> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the qr codes where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of qr codes
     * @param end the upper bound of the range of qr codes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching qr codes
     */
    public static List<QrCode> findByCompanyId(long companyId, int start, int end, OrderByComparator<QrCode> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the qr codes where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of qr codes
     * @param end the upper bound of the range of qr codes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching qr codes
     */
    public static List<QrCode> findByCompanyId(long companyId, int start, int end, OrderByComparator<QrCode> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first qr code in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching qr code
     * @throws NoSuchQrCodeException if a matching qr code could not be found
     */
    public static QrCode findByCompanyId_First(long companyId, OrderByComparator<QrCode> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchQrCodeException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first qr code in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching qr code, or <code>null</code> if a matching qr code
     *         could not be found
     */
    public static QrCode fetchByCompanyId_First(long companyId, OrderByComparator<QrCode> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last qr code in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching qr code
     * @throws NoSuchQrCodeException if a matching qr code could not be found
     */
    public static QrCode findByCompanyId_Last(long companyId, OrderByComparator<QrCode> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchQrCodeException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last qr code in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching qr code, or <code>null</code> if a matching qr code could
     *         not be found
     */
    public static QrCode fetchByCompanyId_Last(long companyId, OrderByComparator<QrCode> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the qr codes before and after the current qr code in the ordered set where
     * companyId = &#63;.
     *
     * @param qrCodeIndex the primary key of the current qr code
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next qr code
     * @throws NoSuchQrCodeException if a qr code with the primary key could not be found
     */
    public static QrCode[] findByCompanyId_PrevAndNext(long qrCodeIndex, long companyId, OrderByComparator<QrCode> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchQrCodeException
    {
        return getPersistence().findByCompanyId_PrevAndNext(qrCodeIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the qr codes where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of qr codes where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching qr codes
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Returns the qr code where subscriberIndex = &#63; and entity = &#63; and
     * entityIndex = &#63; or throws a <code>NoSuchQrCodeException</code> if it could not
     * be found.
     *
     * @param subscriberIndex the subscriber index
     * @param entity the entity
     * @param entityIndex the entity index
     * @return the matching qr code
     * @throws NoSuchQrCodeException if a matching qr code could not be found
     */
    public static QrCode findBysubscriberAndEntity(Long subscriberIndex, String entity, Long entityIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchQrCodeException
    {
        return getPersistence().findBysubscriberAndEntity(subscriberIndex, entity, entityIndex);
    }


    /**
     * Returns the qr code where subscriberIndex = &#63; and entity = &#63; and
     * entityIndex = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param entity the entity
     * @param entityIndex the entity index
     * @return the matching qr code, or <code>null</code> if a matching qr code could not
     *         be found
     */
    public static QrCode fetchBysubscriberAndEntity(Long subscriberIndex, String entity, Long entityIndex)
    {
        return getPersistence().fetchBysubscriberAndEntity(subscriberIndex, entity, entityIndex);
    }


    /**
     * Returns the qr code where subscriberIndex = &#63; and entity = &#63; and
     * entityIndex = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param entity the entity
     * @param entityIndex the entity index
     * @param useFinderCache whether to use the finder cache
     * @return the matching qr code, or <code>null</code> if a matching qr code could not
     *         be found
     */
    public static QrCode fetchBysubscriberAndEntity(Long subscriberIndex, String entity, Long entityIndex, boolean useFinderCache)
    {
        return getPersistence().fetchBysubscriberAndEntity(subscriberIndex, entity, entityIndex, useFinderCache);
    }


    /**
     * Removes the qr code where subscriberIndex = &#63; and entity = &#63; and
     * entityIndex = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param entity the entity
     * @param entityIndex the entity index
     * @return the qr code that was removed
     */
    public static QrCode removeBysubscriberAndEntity(Long subscriberIndex, String entity, Long entityIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchQrCodeException
    {
        return getPersistence().removeBysubscriberAndEntity(subscriberIndex, entity, entityIndex);
    }


    /**
     * Returns the number of qr codes where subscriberIndex = &#63; and entity = &#63; and
     * entityIndex = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param entity the entity
     * @param entityIndex the entity index
     * @return the number of matching qr codes
     */
    public static int countBysubscriberAndEntity(Long subscriberIndex, String entity, Long entityIndex)
    {
        return getPersistence().countBysubscriberAndEntity(subscriberIndex, entity, entityIndex);
    }


    /**
     * Caches the qr code in the entity cache if it is enabled.
     *
     * @param qrCode the qr code
     */
    public static void cacheResult(QrCode qrCode)
    {
        getPersistence().cacheResult(qrCode);
    }


    /**
     * Caches the qr codes in the entity cache if it is enabled.
     *
     * @param qrCodes the qr codes
     */
    public static void cacheResult(List<QrCode> qrCodes)
    {
        getPersistence().cacheResult(qrCodes);
    }


    /**
     * Creates a new qr code with the primary key. Does not add the qr code to the
     * database.
     *
     * @param qrCodeIndex the primary key for the new qr code
     * @return the new qr code
     */
    public static QrCode create(long qrCodeIndex)
    {
        return getPersistence().create(qrCodeIndex);
    }


    /**
     * Removes the qr code with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param qrCodeIndex the primary key of the qr code
     * @return the qr code that was removed
     * @throws NoSuchQrCodeException if a qr code with the primary key could not be found
     */
    public static QrCode remove(long qrCodeIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchQrCodeException
    {
        return getPersistence().remove(qrCodeIndex);
    }


    public static QrCode updateImpl(QrCode qrCode)
    {
        return getPersistence().updateImpl(qrCode);
    }


    /**
     * Returns the qr code with the primary key or throws a
     * <code>NoSuchQrCodeException</code> if it could not be found.
     *
     * @param qrCodeIndex the primary key of the qr code
     * @return the qr code
     * @throws NoSuchQrCodeException if a qr code with the primary key could not be found
     */
    public static QrCode findByPrimaryKey(long qrCodeIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchQrCodeException
    {
        return getPersistence().findByPrimaryKey(qrCodeIndex);
    }


    /**
     * Returns the qr code with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param qrCodeIndex the primary key of the qr code
     * @return the qr code, or <code>null</code> if a qr code with the primary key could
     *         not be found
     */
    public static QrCode fetchByPrimaryKey(long qrCodeIndex)
    {
        return getPersistence().fetchByPrimaryKey(qrCodeIndex);
    }


    /**
     * Returns all the qr codes.
     *
     * @return the qr codes
     */
    public static List<QrCode> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the qr codes.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of qr codes
     * @param end the upper bound of the range of qr codes (not inclusive)
     * @return the range of qr codes
     */
    public static List<QrCode> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the qr codes.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of qr codes
     * @param end the upper bound of the range of qr codes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of qr codes
     */
    public static List<QrCode> findAll(int start, int end, OrderByComparator<QrCode> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the qr codes.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of qr codes
     * @param end the upper bound of the range of qr codes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of qr codes
     */
    public static List<QrCode> findAll(int start, int end, OrderByComparator<QrCode> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the qr codes from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of qr codes.
     *
     * @return the number of qr codes
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static QrCodePersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<QrCodePersistence, QrCodePersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(QrCodePersistence.class);
        ServiceTracker<QrCodePersistence, QrCodePersistence> serviceTracker = new ServiceTracker<QrCodePersistence, QrCodePersistence>(
                bundle.getBundleContext(), QrCodePersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}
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

import com.alepo.se.crm.subscriber.model.RefillHistoryLog;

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
 * The persistence utility for the refill history log service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.RefillHistoryLogPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RefillHistoryLogPersistence
 * @generated
 */
public class RefillHistoryLogUtil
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
    public static void clearCache(RefillHistoryLog refillHistoryLog)
    {
        getPersistence().clearCache(refillHistoryLog);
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
    public static Map<Serializable, RefillHistoryLog> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<RefillHistoryLog> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<RefillHistoryLog> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<RefillHistoryLog> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<RefillHistoryLog> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static RefillHistoryLog update(RefillHistoryLog refillHistoryLog)
    {
        return getPersistence().update(refillHistoryLog);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static RefillHistoryLog update(RefillHistoryLog refillHistoryLog, ServiceContext serviceContext)
    {
        return getPersistence().update(refillHistoryLog, serviceContext);
    }


    /**
     * Returns all the refill history logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching refill history logs
     */
    public static List<RefillHistoryLog> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the refill history logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RefillHistoryLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of refill history logs
     * @param end the upper bound of the range of refill history logs (not inclusive)
     * @return the range of matching refill history logs
     */
    public static List<RefillHistoryLog> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the refill history logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RefillHistoryLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of refill history logs
     * @param end the upper bound of the range of refill history logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching refill history logs
     */
    public static List<RefillHistoryLog> findByCompanyId(long companyId, int start, int end, OrderByComparator<RefillHistoryLog> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the refill history logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RefillHistoryLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of refill history logs
     * @param end the upper bound of the range of refill history logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching refill history logs
     */
    public static List<RefillHistoryLog> findByCompanyId(long companyId, int start, int end, OrderByComparator<RefillHistoryLog> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first refill history log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching refill history log
     * @throws NoSuchRefillHistoryLogException if a matching refill history log could not
     *             be found
     */
    public static RefillHistoryLog findByCompanyId_First(long companyId, OrderByComparator<RefillHistoryLog> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRefillHistoryLogException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first refill history log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching refill history log, or <code>null</code> if a matching
     *         refill history log could not be found
     */
    public static RefillHistoryLog fetchByCompanyId_First(long companyId, OrderByComparator<RefillHistoryLog> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last refill history log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching refill history log
     * @throws NoSuchRefillHistoryLogException if a matching refill history log could not
     *             be found
     */
    public static RefillHistoryLog findByCompanyId_Last(long companyId, OrderByComparator<RefillHistoryLog> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRefillHistoryLogException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last refill history log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching refill history log, or <code>null</code> if a matching
     *         refill history log could not be found
     */
    public static RefillHistoryLog fetchByCompanyId_Last(long companyId, OrderByComparator<RefillHistoryLog> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the refill history logs before and after the current refill history log in
     * the ordered set where companyId = &#63;.
     *
     * @param refillhistoryindex the primary key of the current refill history log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next refill history log
     * @throws NoSuchRefillHistoryLogException if a refill history log with the primary
     *             key could not be found
     */
    public static RefillHistoryLog[] findByCompanyId_PrevAndNext(long refillhistoryindex, long companyId,
            OrderByComparator<RefillHistoryLog> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchRefillHistoryLogException
    {
        return getPersistence().findByCompanyId_PrevAndNext(refillhistoryindex, companyId, orderByComparator);
    }


    /**
     * Removes all the refill history logs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of refill history logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching refill history logs
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the refill history log in the entity cache if it is enabled.
     *
     * @param refillHistoryLog the refill history log
     */
    public static void cacheResult(RefillHistoryLog refillHistoryLog)
    {
        getPersistence().cacheResult(refillHistoryLog);
    }


    /**
     * Caches the refill history logs in the entity cache if it is enabled.
     *
     * @param refillHistoryLogs the refill history logs
     */
    public static void cacheResult(List<RefillHistoryLog> refillHistoryLogs)
    {
        getPersistence().cacheResult(refillHistoryLogs);
    }


    /**
     * Creates a new refill history log with the primary key. Does not add the refill
     * history log to the database.
     *
     * @param refillhistoryindex the primary key for the new refill history log
     * @return the new refill history log
     */
    public static RefillHistoryLog create(long refillhistoryindex)
    {
        return getPersistence().create(refillhistoryindex);
    }


    /**
     * Removes the refill history log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param refillhistoryindex the primary key of the refill history log
     * @return the refill history log that was removed
     * @throws NoSuchRefillHistoryLogException if a refill history log with the primary
     *             key could not be found
     */
    public static RefillHistoryLog remove(long refillhistoryindex) throws com.alepo.se.crm.subscriber.exception.NoSuchRefillHistoryLogException
    {
        return getPersistence().remove(refillhistoryindex);
    }


    public static RefillHistoryLog updateImpl(RefillHistoryLog refillHistoryLog)
    {
        return getPersistence().updateImpl(refillHistoryLog);
    }


    /**
     * Returns the refill history log with the primary key or throws a
     * <code>NoSuchRefillHistoryLogException</code> if it could not be found.
     *
     * @param refillhistoryindex the primary key of the refill history log
     * @return the refill history log
     * @throws NoSuchRefillHistoryLogException if a refill history log with the primary
     *             key could not be found
     */
    public static RefillHistoryLog findByPrimaryKey(long refillhistoryindex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRefillHistoryLogException
    {
        return getPersistence().findByPrimaryKey(refillhistoryindex);
    }


    /**
     * Returns the refill history log with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param refillhistoryindex the primary key of the refill history log
     * @return the refill history log, or <code>null</code> if a refill history log with
     *         the primary key could not be found
     */
    public static RefillHistoryLog fetchByPrimaryKey(long refillhistoryindex)
    {
        return getPersistence().fetchByPrimaryKey(refillhistoryindex);
    }


    /**
     * Returns all the refill history logs.
     *
     * @return the refill history logs
     */
    public static List<RefillHistoryLog> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the refill history logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RefillHistoryLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of refill history logs
     * @param end the upper bound of the range of refill history logs (not inclusive)
     * @return the range of refill history logs
     */
    public static List<RefillHistoryLog> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the refill history logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RefillHistoryLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of refill history logs
     * @param end the upper bound of the range of refill history logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of refill history logs
     */
    public static List<RefillHistoryLog> findAll(int start, int end, OrderByComparator<RefillHistoryLog> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the refill history logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RefillHistoryLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of refill history logs
     * @param end the upper bound of the range of refill history logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of refill history logs
     */
    public static List<RefillHistoryLog> findAll(int start, int end, OrderByComparator<RefillHistoryLog> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the refill history logs from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of refill history logs.
     *
     * @return the number of refill history logs
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static RefillHistoryLogPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<RefillHistoryLogPersistence, RefillHistoryLogPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(RefillHistoryLogPersistence.class);
        ServiceTracker<RefillHistoryLogPersistence, RefillHistoryLogPersistence> serviceTracker = new ServiceTracker<RefillHistoryLogPersistence, RefillHistoryLogPersistence>(
                bundle.getBundleContext(), RefillHistoryLogPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}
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
package com.alepo.se.crm.provisioning.service.persistence;

import com.alepo.se.crm.provisioning.model.ExternalTransactionLog;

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
 * The persistence utility for the external transaction log service. This utility wraps
 * <code>com.alepo.se.crm.provisioning.service.persistence.impl.ExternalTransactionLogPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ExternalTransactionLogPersistence
 * @generated
 */
public class ExternalTransactionLogUtil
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
    public static void clearCache(ExternalTransactionLog externalTransactionLog)
    {
        getPersistence().clearCache(externalTransactionLog);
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
    public static Map<Serializable, ExternalTransactionLog> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ExternalTransactionLog> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ExternalTransactionLog> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ExternalTransactionLog> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ExternalTransactionLog> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ExternalTransactionLog update(ExternalTransactionLog externalTransactionLog)
    {
        return getPersistence().update(externalTransactionLog);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ExternalTransactionLog update(ExternalTransactionLog externalTransactionLog, ServiceContext serviceContext)
    {
        return getPersistence().update(externalTransactionLog, serviceContext);
    }


    /**
     * Returns all the external transaction logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching external transaction logs
     */
    public static List<ExternalTransactionLog> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the external transaction logs where companyId = &#63;.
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
     * <code>ExternalTransactionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of external transaction logs
     * @param end the upper bound of the range of external transaction logs (not
     *            inclusive)
     * @return the range of matching external transaction logs
     */
    public static List<ExternalTransactionLog> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the external transaction logs where companyId =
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
     * <code>ExternalTransactionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of external transaction logs
     * @param end the upper bound of the range of external transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching external transaction logs
     */
    public static List<ExternalTransactionLog> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ExternalTransactionLog> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the external transaction logs where companyId =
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
     * <code>ExternalTransactionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of external transaction logs
     * @param end the upper bound of the range of external transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching external transaction logs
     */
    public static List<ExternalTransactionLog> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ExternalTransactionLog> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first external transaction log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching external transaction log
     * @throws NoSuchExternalTransactionLogException if a matching external transaction
     *             log could not be found
     */
    public static ExternalTransactionLog findByCompanyId_First(long companyId, OrderByComparator<ExternalTransactionLog> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchExternalTransactionLogException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first external transaction log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching external transaction log, or <code>null</code> if a
     *         matching external transaction log could not be found
     */
    public static ExternalTransactionLog fetchByCompanyId_First(long companyId, OrderByComparator<ExternalTransactionLog> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last external transaction log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching external transaction log
     * @throws NoSuchExternalTransactionLogException if a matching external transaction
     *             log could not be found
     */
    public static ExternalTransactionLog findByCompanyId_Last(long companyId, OrderByComparator<ExternalTransactionLog> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchExternalTransactionLogException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last external transaction log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching external transaction log, or <code>null</code> if a
     *         matching external transaction log could not be found
     */
    public static ExternalTransactionLog fetchByCompanyId_Last(long companyId, OrderByComparator<ExternalTransactionLog> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the external transaction logs before and after the current external
     * transaction log in the ordered set where companyId = &#63;.
     *
     * @param transactionLogIndex the primary key of the current external transaction log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next external transaction log
     * @throws NoSuchExternalTransactionLogException if a external transaction log with
     *             the primary key could not be found
     */
    public static ExternalTransactionLog[] findByCompanyId_PrevAndNext(int transactionLogIndex, long companyId,
            OrderByComparator<ExternalTransactionLog> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchExternalTransactionLogException
    {
        return getPersistence().findByCompanyId_PrevAndNext(transactionLogIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the external transaction logs where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of external transaction logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching external transaction logs
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the external transaction log in the entity cache if it is enabled.
     *
     * @param externalTransactionLog the external transaction log
     */
    public static void cacheResult(ExternalTransactionLog externalTransactionLog)
    {
        getPersistence().cacheResult(externalTransactionLog);
    }


    /**
     * Caches the external transaction logs in the entity cache if it is enabled.
     *
     * @param externalTransactionLogs the external transaction logs
     */
    public static void cacheResult(List<ExternalTransactionLog> externalTransactionLogs)
    {
        getPersistence().cacheResult(externalTransactionLogs);
    }


    /**
     * Creates a new external transaction log with the primary key. Does not add the
     * external transaction log to the database.
     *
     * @param transactionLogIndex the primary key for the new external transaction log
     * @return the new external transaction log
     */
    public static ExternalTransactionLog create(int transactionLogIndex)
    {
        return getPersistence().create(transactionLogIndex);
    }


    /**
     * Removes the external transaction log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param transactionLogIndex the primary key of the external transaction log
     * @return the external transaction log that was removed
     * @throws NoSuchExternalTransactionLogException if a external transaction log with
     *             the primary key could not be found
     */
    public static ExternalTransactionLog remove(int transactionLogIndex)
            throws com.alepo.se.crm.provisioning.exception.NoSuchExternalTransactionLogException
    {
        return getPersistence().remove(transactionLogIndex);
    }


    public static ExternalTransactionLog updateImpl(ExternalTransactionLog externalTransactionLog)
    {
        return getPersistence().updateImpl(externalTransactionLog);
    }


    /**
     * Returns the external transaction log with the primary key or throws a
     * <code>NoSuchExternalTransactionLogException</code> if it could not be found.
     *
     * @param transactionLogIndex the primary key of the external transaction log
     * @return the external transaction log
     * @throws NoSuchExternalTransactionLogException if a external transaction log with
     *             the primary key could not be found
     */
    public static ExternalTransactionLog findByPrimaryKey(int transactionLogIndex)
            throws com.alepo.se.crm.provisioning.exception.NoSuchExternalTransactionLogException
    {
        return getPersistence().findByPrimaryKey(transactionLogIndex);
    }


    /**
     * Returns the external transaction log with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param transactionLogIndex the primary key of the external transaction log
     * @return the external transaction log, or <code>null</code> if a external
     *         transaction log with the primary key could not be found
     */
    public static ExternalTransactionLog fetchByPrimaryKey(int transactionLogIndex)
    {
        return getPersistence().fetchByPrimaryKey(transactionLogIndex);
    }


    /**
     * Returns all the external transaction logs.
     *
     * @return the external transaction logs
     */
    public static List<ExternalTransactionLog> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the external transaction logs.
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
     * <code>ExternalTransactionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of external transaction logs
     * @param end the upper bound of the range of external transaction logs (not
     *            inclusive)
     * @return the range of external transaction logs
     */
    public static List<ExternalTransactionLog> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the external transaction logs.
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
     * <code>ExternalTransactionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of external transaction logs
     * @param end the upper bound of the range of external transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of external transaction logs
     */
    public static List<ExternalTransactionLog> findAll(int start, int end, OrderByComparator<ExternalTransactionLog> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the external transaction logs.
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
     * <code>ExternalTransactionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of external transaction logs
     * @param end the upper bound of the range of external transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of external transaction logs
     */
    public static List<ExternalTransactionLog> findAll(int start, int end, OrderByComparator<ExternalTransactionLog> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the external transaction logs from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of external transaction logs.
     *
     * @return the number of external transaction logs
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ExternalTransactionLogPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ExternalTransactionLogPersistence, ExternalTransactionLogPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ExternalTransactionLogPersistence.class);
        ServiceTracker<ExternalTransactionLogPersistence, ExternalTransactionLogPersistence> serviceTracker = new ServiceTracker<ExternalTransactionLogPersistence, ExternalTransactionLogPersistence>(
                bundle.getBundleContext(), ExternalTransactionLogPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}
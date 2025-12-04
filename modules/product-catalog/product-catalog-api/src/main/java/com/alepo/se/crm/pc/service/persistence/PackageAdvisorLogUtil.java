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
package com.alepo.se.crm.pc.service.persistence;

import com.alepo.se.crm.pc.model.PackageAdvisorLog;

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
 * The persistence utility for the package advisor log service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.PackageAdvisorLogPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PackageAdvisorLogPersistence
 * @generated
 */
public class PackageAdvisorLogUtil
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
    public static void clearCache(PackageAdvisorLog packageAdvisorLog)
    {
        getPersistence().clearCache(packageAdvisorLog);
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
    public static Map<Serializable, PackageAdvisorLog> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<PackageAdvisorLog> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<PackageAdvisorLog> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<PackageAdvisorLog> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<PackageAdvisorLog> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static PackageAdvisorLog update(PackageAdvisorLog packageAdvisorLog)
    {
        return getPersistence().update(packageAdvisorLog);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static PackageAdvisorLog update(PackageAdvisorLog packageAdvisorLog, ServiceContext serviceContext)
    {
        return getPersistence().update(packageAdvisorLog, serviceContext);
    }


    /**
     * Returns all the package advisor logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching package advisor logs
     */
    public static List<PackageAdvisorLog> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the package advisor logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PackageAdvisorLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of package advisor logs
     * @param end the upper bound of the range of package advisor logs (not inclusive)
     * @return the range of matching package advisor logs
     */
    public static List<PackageAdvisorLog> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the package advisor logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PackageAdvisorLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of package advisor logs
     * @param end the upper bound of the range of package advisor logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching package advisor logs
     */
    public static List<PackageAdvisorLog> findByCompanyId(long companyId, int start, int end, OrderByComparator<PackageAdvisorLog> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the package advisor logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PackageAdvisorLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of package advisor logs
     * @param end the upper bound of the range of package advisor logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching package advisor logs
     */
    public static List<PackageAdvisorLog> findByCompanyId(long companyId, int start, int end, OrderByComparator<PackageAdvisorLog> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first package advisor log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching package advisor log
     * @throws NoSuchPackageAdvisorLogException if a matching package advisor log could
     *             not be found
     */
    public static PackageAdvisorLog findByCompanyId_First(long companyId, OrderByComparator<PackageAdvisorLog> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPackageAdvisorLogException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first package advisor log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching package advisor log, or <code>null</code> if a matching
     *         package advisor log could not be found
     */
    public static PackageAdvisorLog fetchByCompanyId_First(long companyId, OrderByComparator<PackageAdvisorLog> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last package advisor log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching package advisor log
     * @throws NoSuchPackageAdvisorLogException if a matching package advisor log could
     *             not be found
     */
    public static PackageAdvisorLog findByCompanyId_Last(long companyId, OrderByComparator<PackageAdvisorLog> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPackageAdvisorLogException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last package advisor log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching package advisor log, or <code>null</code> if a matching
     *         package advisor log could not be found
     */
    public static PackageAdvisorLog fetchByCompanyId_Last(long companyId, OrderByComparator<PackageAdvisorLog> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the package advisor logs before and after the current package advisor log
     * in the ordered set where companyId = &#63;.
     *
     * @param packageAdvisorLogIndex the primary key of the current package advisor log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next package advisor log
     * @throws NoSuchPackageAdvisorLogException if a package advisor log with the primary
     *             key could not be found
     */
    public static PackageAdvisorLog[] findByCompanyId_PrevAndNext(long packageAdvisorLogIndex, long companyId,
            OrderByComparator<PackageAdvisorLog> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPackageAdvisorLogException
    {
        return getPersistence().findByCompanyId_PrevAndNext(packageAdvisorLogIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the package advisor logs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of package advisor logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching package advisor logs
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the package advisor log in the entity cache if it is enabled.
     *
     * @param packageAdvisorLog the package advisor log
     */
    public static void cacheResult(PackageAdvisorLog packageAdvisorLog)
    {
        getPersistence().cacheResult(packageAdvisorLog);
    }


    /**
     * Caches the package advisor logs in the entity cache if it is enabled.
     *
     * @param packageAdvisorLogs the package advisor logs
     */
    public static void cacheResult(List<PackageAdvisorLog> packageAdvisorLogs)
    {
        getPersistence().cacheResult(packageAdvisorLogs);
    }


    /**
     * Creates a new package advisor log with the primary key. Does not add the package
     * advisor log to the database.
     *
     * @param packageAdvisorLogIndex the primary key for the new package advisor log
     * @return the new package advisor log
     */
    public static PackageAdvisorLog create(long packageAdvisorLogIndex)
    {
        return getPersistence().create(packageAdvisorLogIndex);
    }


    /**
     * Removes the package advisor log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param packageAdvisorLogIndex the primary key of the package advisor log
     * @return the package advisor log that was removed
     * @throws NoSuchPackageAdvisorLogException if a package advisor log with the primary
     *             key could not be found
     */
    public static PackageAdvisorLog remove(long packageAdvisorLogIndex) throws com.alepo.se.crm.pc.exception.NoSuchPackageAdvisorLogException
    {
        return getPersistence().remove(packageAdvisorLogIndex);
    }


    public static PackageAdvisorLog updateImpl(PackageAdvisorLog packageAdvisorLog)
    {
        return getPersistence().updateImpl(packageAdvisorLog);
    }


    /**
     * Returns the package advisor log with the primary key or throws a
     * <code>NoSuchPackageAdvisorLogException</code> if it could not be found.
     *
     * @param packageAdvisorLogIndex the primary key of the package advisor log
     * @return the package advisor log
     * @throws NoSuchPackageAdvisorLogException if a package advisor log with the primary
     *             key could not be found
     */
    public static PackageAdvisorLog findByPrimaryKey(long packageAdvisorLogIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchPackageAdvisorLogException
    {
        return getPersistence().findByPrimaryKey(packageAdvisorLogIndex);
    }


    /**
     * Returns the package advisor log with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param packageAdvisorLogIndex the primary key of the package advisor log
     * @return the package advisor log, or <code>null</code> if a package advisor log with
     *         the primary key could not be found
     */
    public static PackageAdvisorLog fetchByPrimaryKey(long packageAdvisorLogIndex)
    {
        return getPersistence().fetchByPrimaryKey(packageAdvisorLogIndex);
    }


    /**
     * Returns all the package advisor logs.
     *
     * @return the package advisor logs
     */
    public static List<PackageAdvisorLog> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the package advisor logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PackageAdvisorLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of package advisor logs
     * @param end the upper bound of the range of package advisor logs (not inclusive)
     * @return the range of package advisor logs
     */
    public static List<PackageAdvisorLog> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the package advisor logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PackageAdvisorLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of package advisor logs
     * @param end the upper bound of the range of package advisor logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of package advisor logs
     */
    public static List<PackageAdvisorLog> findAll(int start, int end, OrderByComparator<PackageAdvisorLog> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the package advisor logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PackageAdvisorLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of package advisor logs
     * @param end the upper bound of the range of package advisor logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of package advisor logs
     */
    public static List<PackageAdvisorLog> findAll(int start, int end, OrderByComparator<PackageAdvisorLog> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the package advisor logs from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of package advisor logs.
     *
     * @return the number of package advisor logs
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PackageAdvisorLogPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PackageAdvisorLogPersistence, PackageAdvisorLogPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PackageAdvisorLogPersistence.class);
        ServiceTracker<PackageAdvisorLogPersistence, PackageAdvisorLogPersistence> serviceTracker = new ServiceTracker<PackageAdvisorLogPersistence, PackageAdvisorLogPersistence>(
                bundle.getBundleContext(), PackageAdvisorLogPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}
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

import com.alepo.se.crm.pc.model.PackageAdvisorActivityLog;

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
 * The persistence utility for the package advisor activity log service. This utility
 * wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.PackageAdvisorActivityLogPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PackageAdvisorActivityLogPersistence
 * @generated
 */
public class PackageAdvisorActivityLogUtil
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
    public static void clearCache(PackageAdvisorActivityLog packageAdvisorActivityLog)
    {
        getPersistence().clearCache(packageAdvisorActivityLog);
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
    public static Map<Serializable, PackageAdvisorActivityLog> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<PackageAdvisorActivityLog> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<PackageAdvisorActivityLog> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<PackageAdvisorActivityLog> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<PackageAdvisorActivityLog> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static PackageAdvisorActivityLog update(PackageAdvisorActivityLog packageAdvisorActivityLog)
    {
        return getPersistence().update(packageAdvisorActivityLog);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static PackageAdvisorActivityLog update(PackageAdvisorActivityLog packageAdvisorActivityLog, ServiceContext serviceContext)
    {
        return getPersistence().update(packageAdvisorActivityLog, serviceContext);
    }


    /**
     * Returns all the package advisor activity logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching package advisor activity logs
     */
    public static List<PackageAdvisorActivityLog> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the package advisor activity logs where companyId = &#63;.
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
     * <code>PackageAdvisorActivityLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of package advisor activity logs
     * @param end the upper bound of the range of package advisor activity logs (not
     *            inclusive)
     * @return the range of matching package advisor activity logs
     */
    public static List<PackageAdvisorActivityLog> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the package advisor activity logs where companyId =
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
     * <code>PackageAdvisorActivityLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of package advisor activity logs
     * @param end the upper bound of the range of package advisor activity logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching package advisor activity logs
     */
    public static List<PackageAdvisorActivityLog> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PackageAdvisorActivityLog> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the package advisor activity logs where companyId =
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
     * <code>PackageAdvisorActivityLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of package advisor activity logs
     * @param end the upper bound of the range of package advisor activity logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching package advisor activity logs
     */
    public static List<PackageAdvisorActivityLog> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PackageAdvisorActivityLog> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first package advisor activity log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching package advisor activity log
     * @throws NoSuchPackageAdvisorActivityLogException if a matching package advisor
     *             activity log could not be found
     */
    public static PackageAdvisorActivityLog findByCompanyId_First(long companyId, OrderByComparator<PackageAdvisorActivityLog> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPackageAdvisorActivityLogException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first package advisor activity log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching package advisor activity log, or <code>null</code> if a
     *         matching package advisor activity log could not be found
     */
    public static PackageAdvisorActivityLog fetchByCompanyId_First(long companyId, OrderByComparator<PackageAdvisorActivityLog> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last package advisor activity log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching package advisor activity log
     * @throws NoSuchPackageAdvisorActivityLogException if a matching package advisor
     *             activity log could not be found
     */
    public static PackageAdvisorActivityLog findByCompanyId_Last(long companyId, OrderByComparator<PackageAdvisorActivityLog> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPackageAdvisorActivityLogException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last package advisor activity log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching package advisor activity log, or <code>null</code> if a
     *         matching package advisor activity log could not be found
     */
    public static PackageAdvisorActivityLog fetchByCompanyId_Last(long companyId, OrderByComparator<PackageAdvisorActivityLog> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the package advisor activity logs before and after the current package
     * advisor activity log in the ordered set where companyId = &#63;.
     *
     * @param packageAdvisorActivityLogID the primary key of the current package advisor
     *            activity log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next package advisor activity log
     * @throws NoSuchPackageAdvisorActivityLogException if a package advisor activity log
     *             with the primary key could not be found
     */
    public static PackageAdvisorActivityLog[] findByCompanyId_PrevAndNext(long packageAdvisorActivityLogID, long companyId,
            OrderByComparator<PackageAdvisorActivityLog> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPackageAdvisorActivityLogException
    {
        return getPersistence().findByCompanyId_PrevAndNext(packageAdvisorActivityLogID, companyId, orderByComparator);
    }


    /**
     * Removes all the package advisor activity logs where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of package advisor activity logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching package advisor activity logs
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the package advisor activity log in the entity cache if it is enabled.
     *
     * @param packageAdvisorActivityLog the package advisor activity log
     */
    public static void cacheResult(PackageAdvisorActivityLog packageAdvisorActivityLog)
    {
        getPersistence().cacheResult(packageAdvisorActivityLog);
    }


    /**
     * Caches the package advisor activity logs in the entity cache if it is enabled.
     *
     * @param packageAdvisorActivityLogs the package advisor activity logs
     */
    public static void cacheResult(List<PackageAdvisorActivityLog> packageAdvisorActivityLogs)
    {
        getPersistence().cacheResult(packageAdvisorActivityLogs);
    }


    /**
     * Creates a new package advisor activity log with the primary key. Does not add the
     * package advisor activity log to the database.
     *
     * @param packageAdvisorActivityLogID the primary key for the new package advisor
     *            activity log
     * @return the new package advisor activity log
     */
    public static PackageAdvisorActivityLog create(long packageAdvisorActivityLogID)
    {
        return getPersistence().create(packageAdvisorActivityLogID);
    }


    /**
     * Removes the package advisor activity log with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param packageAdvisorActivityLogID the primary key of the package advisor activity
     *            log
     * @return the package advisor activity log that was removed
     * @throws NoSuchPackageAdvisorActivityLogException if a package advisor activity log
     *             with the primary key could not be found
     */
    public static PackageAdvisorActivityLog remove(long packageAdvisorActivityLogID)
            throws com.alepo.se.crm.pc.exception.NoSuchPackageAdvisorActivityLogException
    {
        return getPersistence().remove(packageAdvisorActivityLogID);
    }


    public static PackageAdvisorActivityLog updateImpl(PackageAdvisorActivityLog packageAdvisorActivityLog)
    {
        return getPersistence().updateImpl(packageAdvisorActivityLog);
    }


    /**
     * Returns the package advisor activity log with the primary key or throws a
     * <code>NoSuchPackageAdvisorActivityLogException</code> if it could not be found.
     *
     * @param packageAdvisorActivityLogID the primary key of the package advisor activity
     *            log
     * @return the package advisor activity log
     * @throws NoSuchPackageAdvisorActivityLogException if a package advisor activity log
     *             with the primary key could not be found
     */
    public static PackageAdvisorActivityLog findByPrimaryKey(long packageAdvisorActivityLogID)
            throws com.alepo.se.crm.pc.exception.NoSuchPackageAdvisorActivityLogException
    {
        return getPersistence().findByPrimaryKey(packageAdvisorActivityLogID);
    }


    /**
     * Returns the package advisor activity log with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param packageAdvisorActivityLogID the primary key of the package advisor activity
     *            log
     * @return the package advisor activity log, or <code>null</code> if a package advisor
     *         activity log with the primary key could not be found
     */
    public static PackageAdvisorActivityLog fetchByPrimaryKey(long packageAdvisorActivityLogID)
    {
        return getPersistence().fetchByPrimaryKey(packageAdvisorActivityLogID);
    }


    /**
     * Returns all the package advisor activity logs.
     *
     * @return the package advisor activity logs
     */
    public static List<PackageAdvisorActivityLog> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the package advisor activity logs.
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
     * <code>PackageAdvisorActivityLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of package advisor activity logs
     * @param end the upper bound of the range of package advisor activity logs (not
     *            inclusive)
     * @return the range of package advisor activity logs
     */
    public static List<PackageAdvisorActivityLog> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the package advisor activity logs.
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
     * <code>PackageAdvisorActivityLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of package advisor activity logs
     * @param end the upper bound of the range of package advisor activity logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of package advisor activity logs
     */
    public static List<PackageAdvisorActivityLog> findAll(int start, int end, OrderByComparator<PackageAdvisorActivityLog> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the package advisor activity logs.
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
     * <code>PackageAdvisorActivityLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of package advisor activity logs
     * @param end the upper bound of the range of package advisor activity logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of package advisor activity logs
     */
    public static List<PackageAdvisorActivityLog> findAll(int start, int end, OrderByComparator<PackageAdvisorActivityLog> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the package advisor activity logs from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of package advisor activity logs.
     *
     * @return the number of package advisor activity logs
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PackageAdvisorActivityLogPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PackageAdvisorActivityLogPersistence, PackageAdvisorActivityLogPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PackageAdvisorActivityLogPersistence.class);
        ServiceTracker<PackageAdvisorActivityLogPersistence, PackageAdvisorActivityLogPersistence> serviceTracker = new ServiceTracker<PackageAdvisorActivityLogPersistence, PackageAdvisorActivityLogPersistence>(
                bundle.getBundleContext(), PackageAdvisorActivityLogPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}
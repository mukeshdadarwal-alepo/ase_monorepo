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
package com.alepo.se.config.management.service.persistence;

import com.alepo.se.config.management.model.LogPath;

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
 * The persistence utility for the log path service. This utility wraps
 * <code>com.alepo.se.config.management.service.persistence.impl.LogPathPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see LogPathPersistence
 * @generated
 */
public class LogPathUtil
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
    public static void clearCache(LogPath logPath)
    {
        getPersistence().clearCache(logPath);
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
    public static Map<Serializable, LogPath> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<LogPath> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<LogPath> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<LogPath> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<LogPath> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static LogPath update(LogPath logPath)
    {
        return getPersistence().update(logPath);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static LogPath update(LogPath logPath, ServiceContext serviceContext)
    {
        return getPersistence().update(logPath, serviceContext);
    }


    /**
     * Returns all the log paths where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching log paths
     */
    public static List<LogPath> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the log paths where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LogPathModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of log paths
     * @param end the upper bound of the range of log paths (not inclusive)
     * @return the range of matching log paths
     */
    public static List<LogPath> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the log paths where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LogPathModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of log paths
     * @param end the upper bound of the range of log paths (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching log paths
     */
    public static List<LogPath> findByCompanyId(long companyId, int start, int end, OrderByComparator<LogPath> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the log paths where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LogPathModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of log paths
     * @param end the upper bound of the range of log paths (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching log paths
     */
    public static List<LogPath> findByCompanyId(long companyId, int start, int end, OrderByComparator<LogPath> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first log path in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching log path
     * @throws NoSuchLogPathException if a matching log path could not be found
     */
    public static LogPath findByCompanyId_First(long companyId, OrderByComparator<LogPath> orderByComparator)
            throws com.alepo.se.config.management.exception.NoSuchLogPathException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first log path in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching log path, or <code>null</code> if a matching log path
     *         could not be found
     */
    public static LogPath fetchByCompanyId_First(long companyId, OrderByComparator<LogPath> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last log path in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching log path
     * @throws NoSuchLogPathException if a matching log path could not be found
     */
    public static LogPath findByCompanyId_Last(long companyId, OrderByComparator<LogPath> orderByComparator)
            throws com.alepo.se.config.management.exception.NoSuchLogPathException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last log path in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching log path, or <code>null</code> if a matching log path
     *         could not be found
     */
    public static LogPath fetchByCompanyId_Last(long companyId, OrderByComparator<LogPath> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the log paths before and after the current log path in the ordered set
     * where companyId = &#63;.
     *
     * @param recId the primary key of the current log path
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next log path
     * @throws NoSuchLogPathException if a log path with the primary key could not be
     *             found
     */
    public static LogPath[] findByCompanyId_PrevAndNext(long recId, long companyId, OrderByComparator<LogPath> orderByComparator)
            throws com.alepo.se.config.management.exception.NoSuchLogPathException
    {
        return getPersistence().findByCompanyId_PrevAndNext(recId, companyId, orderByComparator);
    }


    /**
     * Removes all the log paths where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of log paths where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching log paths
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the log path in the entity cache if it is enabled.
     *
     * @param logPath the log path
     */
    public static void cacheResult(LogPath logPath)
    {
        getPersistence().cacheResult(logPath);
    }


    /**
     * Caches the log paths in the entity cache if it is enabled.
     *
     * @param logPaths the log paths
     */
    public static void cacheResult(List<LogPath> logPaths)
    {
        getPersistence().cacheResult(logPaths);
    }


    /**
     * Creates a new log path with the primary key. Does not add the log path to the
     * database.
     *
     * @param recId the primary key for the new log path
     * @return the new log path
     */
    public static LogPath create(long recId)
    {
        return getPersistence().create(recId);
    }


    /**
     * Removes the log path with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param recId the primary key of the log path
     * @return the log path that was removed
     * @throws NoSuchLogPathException if a log path with the primary key could not be
     *             found
     */
    public static LogPath remove(long recId) throws com.alepo.se.config.management.exception.NoSuchLogPathException
    {
        return getPersistence().remove(recId);
    }


    public static LogPath updateImpl(LogPath logPath)
    {
        return getPersistence().updateImpl(logPath);
    }


    /**
     * Returns the log path with the primary key or throws a
     * <code>NoSuchLogPathException</code> if it could not be found.
     *
     * @param recId the primary key of the log path
     * @return the log path
     * @throws NoSuchLogPathException if a log path with the primary key could not be
     *             found
     */
    public static LogPath findByPrimaryKey(long recId) throws com.alepo.se.config.management.exception.NoSuchLogPathException
    {
        return getPersistence().findByPrimaryKey(recId);
    }


    /**
     * Returns the log path with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param recId the primary key of the log path
     * @return the log path, or <code>null</code> if a log path with the primary key could
     *         not be found
     */
    public static LogPath fetchByPrimaryKey(long recId)
    {
        return getPersistence().fetchByPrimaryKey(recId);
    }


    /**
     * Returns all the log paths.
     *
     * @return the log paths
     */
    public static List<LogPath> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the log paths.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LogPathModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of log paths
     * @param end the upper bound of the range of log paths (not inclusive)
     * @return the range of log paths
     */
    public static List<LogPath> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the log paths.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LogPathModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of log paths
     * @param end the upper bound of the range of log paths (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of log paths
     */
    public static List<LogPath> findAll(int start, int end, OrderByComparator<LogPath> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the log paths.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LogPathModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of log paths
     * @param end the upper bound of the range of log paths (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of log paths
     */
    public static List<LogPath> findAll(int start, int end, OrderByComparator<LogPath> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the log paths from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of log paths.
     *
     * @return the number of log paths
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static LogPathPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<LogPathPersistence, LogPathPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(LogPathPersistence.class);
        ServiceTracker<LogPathPersistence, LogPathPersistence> serviceTracker = new ServiceTracker<LogPathPersistence, LogPathPersistence>(
                bundle.getBundleContext(), LogPathPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}
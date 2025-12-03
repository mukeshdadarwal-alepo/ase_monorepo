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
package com.alepo.se.administrator.service.persistence;

import com.alepo.se.administrator.model.LogedInTableauClientIp;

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
 * The persistence utility for the loged in tableau client ip service. This utility wraps
 * <code>com.alepo.se.administrator.service.persistence.impl.LogedInTableauClientIpPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see LogedInTableauClientIpPersistence
 * @generated
 */
public class LogedInTableauClientIpUtil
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
    public static void clearCache(LogedInTableauClientIp logedInTableauClientIp)
    {
        getPersistence().clearCache(logedInTableauClientIp);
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
    public static Map<Serializable, LogedInTableauClientIp> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<LogedInTableauClientIp> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<LogedInTableauClientIp> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<LogedInTableauClientIp> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<LogedInTableauClientIp> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static LogedInTableauClientIp update(LogedInTableauClientIp logedInTableauClientIp)
    {
        return getPersistence().update(logedInTableauClientIp);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static LogedInTableauClientIp update(LogedInTableauClientIp logedInTableauClientIp, ServiceContext serviceContext)
    {
        return getPersistence().update(logedInTableauClientIp, serviceContext);
    }


    /**
     * Returns the loged in tableau client ip where clientIp = &#63; and companyId = &#63;
     * or throws a <code>NoSuchLogedInTableauClientIpException</code> if it could not be
     * found.
     *
     * @param clientIp the client ip
     * @param companyId the company ID
     * @return the matching loged in tableau client ip
     * @throws NoSuchLogedInTableauClientIpException if a matching loged in tableau client
     *             ip could not be found
     */
    public static LogedInTableauClientIp findByClientIp(String clientIp, long companyId)
            throws com.alepo.se.administrator.exception.NoSuchLogedInTableauClientIpException
    {
        return getPersistence().findByClientIp(clientIp, companyId);
    }


    /**
     * Returns the loged in tableau client ip where clientIp = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param clientIp the client ip
     * @param companyId the company ID
     * @return the matching loged in tableau client ip, or <code>null</code> if a matching
     *         loged in tableau client ip could not be found
     */
    public static LogedInTableauClientIp fetchByClientIp(String clientIp, long companyId)
    {
        return getPersistence().fetchByClientIp(clientIp, companyId);
    }


    /**
     * Returns the loged in tableau client ip where clientIp = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param clientIp the client ip
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching loged in tableau client ip, or <code>null</code> if a matching
     *         loged in tableau client ip could not be found
     */
    public static LogedInTableauClientIp fetchByClientIp(String clientIp, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByClientIp(clientIp, companyId, useFinderCache);
    }


    /**
     * Removes the loged in tableau client ip where clientIp = &#63; and companyId = &#63;
     * from the database.
     *
     * @param clientIp the client ip
     * @param companyId the company ID
     * @return the loged in tableau client ip that was removed
     */
    public static LogedInTableauClientIp removeByClientIp(String clientIp, long companyId)
            throws com.alepo.se.administrator.exception.NoSuchLogedInTableauClientIpException
    {
        return getPersistence().removeByClientIp(clientIp, companyId);
    }


    /**
     * Returns the number of loged in tableau client ips where clientIp = &#63; and
     * companyId = &#63;.
     *
     * @param clientIp the client ip
     * @param companyId the company ID
     * @return the number of matching loged in tableau client ips
     */
    public static int countByClientIp(String clientIp, long companyId)
    {
        return getPersistence().countByClientIp(clientIp, companyId);
    }


    /**
     * Returns all the loged in tableau client ips where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching loged in tableau client ips
     */
    public static List<LogedInTableauClientIp> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the loged in tableau client ips where companyId = &#63;.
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
     * <code>LogedInTableauClientIpModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of loged in tableau client ips
     * @param end the upper bound of the range of loged in tableau client ips (not
     *            inclusive)
     * @return the range of matching loged in tableau client ips
     */
    public static List<LogedInTableauClientIp> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the loged in tableau client ips where companyId =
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
     * <code>LogedInTableauClientIpModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of loged in tableau client ips
     * @param end the upper bound of the range of loged in tableau client ips (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching loged in tableau client ips
     */
    public static List<LogedInTableauClientIp> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<LogedInTableauClientIp> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the loged in tableau client ips where companyId =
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
     * <code>LogedInTableauClientIpModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of loged in tableau client ips
     * @param end the upper bound of the range of loged in tableau client ips (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching loged in tableau client ips
     */
    public static List<LogedInTableauClientIp> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<LogedInTableauClientIp> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first loged in tableau client ip in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching loged in tableau client ip
     * @throws NoSuchLogedInTableauClientIpException if a matching loged in tableau client
     *             ip could not be found
     */
    public static LogedInTableauClientIp findByCompanyId_First(long companyId, OrderByComparator<LogedInTableauClientIp> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchLogedInTableauClientIpException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first loged in tableau client ip in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching loged in tableau client ip, or <code>null</code> if a
     *         matching loged in tableau client ip could not be found
     */
    public static LogedInTableauClientIp fetchByCompanyId_First(long companyId, OrderByComparator<LogedInTableauClientIp> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last loged in tableau client ip in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching loged in tableau client ip
     * @throws NoSuchLogedInTableauClientIpException if a matching loged in tableau client
     *             ip could not be found
     */
    public static LogedInTableauClientIp findByCompanyId_Last(long companyId, OrderByComparator<LogedInTableauClientIp> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchLogedInTableauClientIpException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last loged in tableau client ip in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching loged in tableau client ip, or <code>null</code> if a
     *         matching loged in tableau client ip could not be found
     */
    public static LogedInTableauClientIp fetchByCompanyId_Last(long companyId, OrderByComparator<LogedInTableauClientIp> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the loged in tableau client ips before and after the current loged in
     * tableau client ip in the ordered set where companyId = &#63;.
     *
     * @param clientIp the primary key of the current loged in tableau client ip
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next loged in tableau client ip
     * @throws NoSuchLogedInTableauClientIpException if a loged in tableau client ip with
     *             the primary key could not be found
     */
    public static LogedInTableauClientIp[] findByCompanyId_PrevAndNext(String clientIp, long companyId,
            OrderByComparator<LogedInTableauClientIp> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchLogedInTableauClientIpException
    {
        return getPersistence().findByCompanyId_PrevAndNext(clientIp, companyId, orderByComparator);
    }


    /**
     * Removes all the loged in tableau client ips where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of loged in tableau client ips where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching loged in tableau client ips
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the loged in tableau client ip in the entity cache if it is enabled.
     *
     * @param logedInTableauClientIp the loged in tableau client ip
     */
    public static void cacheResult(LogedInTableauClientIp logedInTableauClientIp)
    {
        getPersistence().cacheResult(logedInTableauClientIp);
    }


    /**
     * Caches the loged in tableau client ips in the entity cache if it is enabled.
     *
     * @param logedInTableauClientIps the loged in tableau client ips
     */
    public static void cacheResult(List<LogedInTableauClientIp> logedInTableauClientIps)
    {
        getPersistence().cacheResult(logedInTableauClientIps);
    }


    /**
     * Creates a new loged in tableau client ip with the primary key. Does not add the
     * loged in tableau client ip to the database.
     *
     * @param clientIp the primary key for the new loged in tableau client ip
     * @return the new loged in tableau client ip
     */
    public static LogedInTableauClientIp create(String clientIp)
    {
        return getPersistence().create(clientIp);
    }


    /**
     * Removes the loged in tableau client ip with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param clientIp the primary key of the loged in tableau client ip
     * @return the loged in tableau client ip that was removed
     * @throws NoSuchLogedInTableauClientIpException if a loged in tableau client ip with
     *             the primary key could not be found
     */
    public static LogedInTableauClientIp remove(String clientIp) throws com.alepo.se.administrator.exception.NoSuchLogedInTableauClientIpException
    {
        return getPersistence().remove(clientIp);
    }


    public static LogedInTableauClientIp updateImpl(LogedInTableauClientIp logedInTableauClientIp)
    {
        return getPersistence().updateImpl(logedInTableauClientIp);
    }


    /**
     * Returns the loged in tableau client ip with the primary key or throws a
     * <code>NoSuchLogedInTableauClientIpException</code> if it could not be found.
     *
     * @param clientIp the primary key of the loged in tableau client ip
     * @return the loged in tableau client ip
     * @throws NoSuchLogedInTableauClientIpException if a loged in tableau client ip with
     *             the primary key could not be found
     */
    public static LogedInTableauClientIp findByPrimaryKey(String clientIp)
            throws com.alepo.se.administrator.exception.NoSuchLogedInTableauClientIpException
    {
        return getPersistence().findByPrimaryKey(clientIp);
    }


    /**
     * Returns the loged in tableau client ip with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param clientIp the primary key of the loged in tableau client ip
     * @return the loged in tableau client ip, or <code>null</code> if a loged in tableau
     *         client ip with the primary key could not be found
     */
    public static LogedInTableauClientIp fetchByPrimaryKey(String clientIp)
    {
        return getPersistence().fetchByPrimaryKey(clientIp);
    }


    /**
     * Returns all the loged in tableau client ips.
     *
     * @return the loged in tableau client ips
     */
    public static List<LogedInTableauClientIp> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the loged in tableau client ips.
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
     * <code>LogedInTableauClientIpModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of loged in tableau client ips
     * @param end the upper bound of the range of loged in tableau client ips (not
     *            inclusive)
     * @return the range of loged in tableau client ips
     */
    public static List<LogedInTableauClientIp> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the loged in tableau client ips.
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
     * <code>LogedInTableauClientIpModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of loged in tableau client ips
     * @param end the upper bound of the range of loged in tableau client ips (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of loged in tableau client ips
     */
    public static List<LogedInTableauClientIp> findAll(int start, int end, OrderByComparator<LogedInTableauClientIp> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the loged in tableau client ips.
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
     * <code>LogedInTableauClientIpModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of loged in tableau client ips
     * @param end the upper bound of the range of loged in tableau client ips (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of loged in tableau client ips
     */
    public static List<LogedInTableauClientIp> findAll(int start, int end, OrderByComparator<LogedInTableauClientIp> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the loged in tableau client ips from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of loged in tableau client ips.
     *
     * @return the number of loged in tableau client ips
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static LogedInTableauClientIpPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<LogedInTableauClientIpPersistence, LogedInTableauClientIpPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(LogedInTableauClientIpPersistence.class);
        ServiceTracker<LogedInTableauClientIpPersistence, LogedInTableauClientIpPersistence> serviceTracker = new ServiceTracker<LogedInTableauClientIpPersistence, LogedInTableauClientIpPersistence>(
                bundle.getBundleContext(), LogedInTableauClientIpPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}
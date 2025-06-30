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

import com.alepo.se.crm.provisioning.model.ProvisioningRetryLogs;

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
 * The persistence utility for the provisioning retry logs service. This utility wraps
 * <code>com.alepo.se.crm.provisioning.service.persistence.impl.ProvisioningRetryLogsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningRetryLogsPersistence
 * @generated
 */
public class ProvisioningRetryLogsUtil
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
    public static void clearCache(ProvisioningRetryLogs provisioningRetryLogs)
    {
        getPersistence().clearCache(provisioningRetryLogs);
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
    public static Map<Serializable, ProvisioningRetryLogs> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ProvisioningRetryLogs> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ProvisioningRetryLogs> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ProvisioningRetryLogs> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ProvisioningRetryLogs> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ProvisioningRetryLogs update(ProvisioningRetryLogs provisioningRetryLogs)
    {
        return getPersistence().update(provisioningRetryLogs);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ProvisioningRetryLogs update(ProvisioningRetryLogs provisioningRetryLogs, ServiceContext serviceContext)
    {
        return getPersistence().update(provisioningRetryLogs, serviceContext);
    }


    /**
     * Returns all the provisioning retry logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching provisioning retry logses
     */
    public static List<ProvisioningRetryLogs> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the provisioning retry logses where companyId = &#63;.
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
     * <code>ProvisioningRetryLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning retry logses
     * @param end the upper bound of the range of provisioning retry logses (not
     *            inclusive)
     * @return the range of matching provisioning retry logses
     */
    public static List<ProvisioningRetryLogs> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the provisioning retry logses where companyId =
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
     * <code>ProvisioningRetryLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning retry logses
     * @param end the upper bound of the range of provisioning retry logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning retry logses
     */
    public static List<ProvisioningRetryLogs> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ProvisioningRetryLogs> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the provisioning retry logses where companyId =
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
     * <code>ProvisioningRetryLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning retry logses
     * @param end the upper bound of the range of provisioning retry logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning retry logses
     */
    public static List<ProvisioningRetryLogs> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ProvisioningRetryLogs> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first provisioning retry logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning retry logs
     * @throws NoSuchProvisioningRetryLogsException if a matching provisioning retry logs
     *             could not be found
     */
    public static ProvisioningRetryLogs findByCompanyId_First(long companyId, OrderByComparator<ProvisioningRetryLogs> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningRetryLogsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first provisioning retry logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning retry logs, or <code>null</code> if a
     *         matching provisioning retry logs could not be found
     */
    public static ProvisioningRetryLogs fetchByCompanyId_First(long companyId, OrderByComparator<ProvisioningRetryLogs> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning retry logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning retry logs
     * @throws NoSuchProvisioningRetryLogsException if a matching provisioning retry logs
     *             could not be found
     */
    public static ProvisioningRetryLogs findByCompanyId_Last(long companyId, OrderByComparator<ProvisioningRetryLogs> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningRetryLogsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning retry logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning retry logs, or <code>null</code> if a
     *         matching provisioning retry logs could not be found
     */
    public static ProvisioningRetryLogs fetchByCompanyId_Last(long companyId, OrderByComparator<ProvisioningRetryLogs> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the provisioning retry logses before and after the current provisioning
     * retry logs in the ordered set where companyId = &#63;.
     *
     * @param provisioningRetryLogIndex the primary key of the current provisioning retry
     *            logs
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning retry logs
     * @throws NoSuchProvisioningRetryLogsException if a provisioning retry logs with the
     *             primary key could not be found
     */
    public static ProvisioningRetryLogs[] findByCompanyId_PrevAndNext(long provisioningRetryLogIndex, long companyId,
            OrderByComparator<ProvisioningRetryLogs> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningRetryLogsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(provisioningRetryLogIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the provisioning retry logses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of provisioning retry logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching provisioning retry logses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the provisioning retry logs in the entity cache if it is enabled.
     *
     * @param provisioningRetryLogs the provisioning retry logs
     */
    public static void cacheResult(ProvisioningRetryLogs provisioningRetryLogs)
    {
        getPersistence().cacheResult(provisioningRetryLogs);
    }


    /**
     * Caches the provisioning retry logses in the entity cache if it is enabled.
     *
     * @param provisioningRetryLogses the provisioning retry logses
     */
    public static void cacheResult(List<ProvisioningRetryLogs> provisioningRetryLogses)
    {
        getPersistence().cacheResult(provisioningRetryLogses);
    }


    /**
     * Creates a new provisioning retry logs with the primary key. Does not add the
     * provisioning retry logs to the database.
     *
     * @param provisioningRetryLogIndex the primary key for the new provisioning retry
     *            logs
     * @return the new provisioning retry logs
     */
    public static ProvisioningRetryLogs create(long provisioningRetryLogIndex)
    {
        return getPersistence().create(provisioningRetryLogIndex);
    }


    /**
     * Removes the provisioning retry logs with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param provisioningRetryLogIndex the primary key of the provisioning retry logs
     * @return the provisioning retry logs that was removed
     * @throws NoSuchProvisioningRetryLogsException if a provisioning retry logs with the
     *             primary key could not be found
     */
    public static ProvisioningRetryLogs remove(long provisioningRetryLogIndex)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningRetryLogsException
    {
        return getPersistence().remove(provisioningRetryLogIndex);
    }


    public static ProvisioningRetryLogs updateImpl(ProvisioningRetryLogs provisioningRetryLogs)
    {
        return getPersistence().updateImpl(provisioningRetryLogs);
    }


    /**
     * Returns the provisioning retry logs with the primary key or throws a
     * <code>NoSuchProvisioningRetryLogsException</code> if it could not be found.
     *
     * @param provisioningRetryLogIndex the primary key of the provisioning retry logs
     * @return the provisioning retry logs
     * @throws NoSuchProvisioningRetryLogsException if a provisioning retry logs with the
     *             primary key could not be found
     */
    public static ProvisioningRetryLogs findByPrimaryKey(long provisioningRetryLogIndex)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningRetryLogsException
    {
        return getPersistence().findByPrimaryKey(provisioningRetryLogIndex);
    }


    /**
     * Returns the provisioning retry logs with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param provisioningRetryLogIndex the primary key of the provisioning retry logs
     * @return the provisioning retry logs, or <code>null</code> if a provisioning retry
     *         logs with the primary key could not be found
     */
    public static ProvisioningRetryLogs fetchByPrimaryKey(long provisioningRetryLogIndex)
    {
        return getPersistence().fetchByPrimaryKey(provisioningRetryLogIndex);
    }


    /**
     * Returns all the provisioning retry logses.
     *
     * @return the provisioning retry logses
     */
    public static List<ProvisioningRetryLogs> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the provisioning retry logses.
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
     * <code>ProvisioningRetryLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning retry logses
     * @param end the upper bound of the range of provisioning retry logses (not
     *            inclusive)
     * @return the range of provisioning retry logses
     */
    public static List<ProvisioningRetryLogs> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the provisioning retry logses.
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
     * <code>ProvisioningRetryLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning retry logses
     * @param end the upper bound of the range of provisioning retry logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of provisioning retry logses
     */
    public static List<ProvisioningRetryLogs> findAll(int start, int end, OrderByComparator<ProvisioningRetryLogs> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the provisioning retry logses.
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
     * <code>ProvisioningRetryLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning retry logses
     * @param end the upper bound of the range of provisioning retry logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of provisioning retry logses
     */
    public static List<ProvisioningRetryLogs> findAll(int start, int end, OrderByComparator<ProvisioningRetryLogs> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the provisioning retry logses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of provisioning retry logses.
     *
     * @return the number of provisioning retry logses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ProvisioningRetryLogsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ProvisioningRetryLogsPersistence, ProvisioningRetryLogsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ProvisioningRetryLogsPersistence.class);
        ServiceTracker<ProvisioningRetryLogsPersistence, ProvisioningRetryLogsPersistence> serviceTracker = new ServiceTracker<ProvisioningRetryLogsPersistence, ProvisioningRetryLogsPersistence>(
                bundle.getBundleContext(), ProvisioningRetryLogsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}
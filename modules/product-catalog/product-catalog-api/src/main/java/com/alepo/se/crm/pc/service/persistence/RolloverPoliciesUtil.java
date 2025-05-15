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

import com.alepo.se.crm.pc.model.RolloverPolicies;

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
 * The persistence utility for the rollover policies service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.RolloverPoliciesPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RolloverPoliciesPersistence
 * @generated
 */
public class RolloverPoliciesUtil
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
    public static void clearCache(RolloverPolicies rolloverPolicies)
    {
        getPersistence().clearCache(rolloverPolicies);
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
    public static Map<Serializable, RolloverPolicies> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<RolloverPolicies> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<RolloverPolicies> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<RolloverPolicies> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<RolloverPolicies> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static RolloverPolicies update(RolloverPolicies rolloverPolicies)
    {
        return getPersistence().update(rolloverPolicies);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static RolloverPolicies update(RolloverPolicies rolloverPolicies, ServiceContext serviceContext)
    {
        return getPersistence().update(rolloverPolicies, serviceContext);
    }


    /**
     * Returns the rollover policies where rolloverPolicyName = &#63; and companyId =
     * &#63; or throws a <code>NoSuchRolloverPoliciesException</code> if it could not be
     * found.
     *
     * @param rolloverPolicyName the rollover policy name
     * @param companyId the company ID
     * @return the matching rollover policies
     * @throws NoSuchRolloverPoliciesException if a matching rollover policies could not
     *             be found
     */
    public static RolloverPolicies findByRolloverPoliciesName(String rolloverPolicyName, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchRolloverPoliciesException
    {
        return getPersistence().findByRolloverPoliciesName(rolloverPolicyName, companyId);
    }


    /**
     * Returns the rollover policies where rolloverPolicyName = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param rolloverPolicyName the rollover policy name
     * @param companyId the company ID
     * @return the matching rollover policies, or <code>null</code> if a matching rollover
     *         policies could not be found
     */
    public static RolloverPolicies fetchByRolloverPoliciesName(String rolloverPolicyName, long companyId)
    {
        return getPersistence().fetchByRolloverPoliciesName(rolloverPolicyName, companyId);
    }


    /**
     * Returns the rollover policies where rolloverPolicyName = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param rolloverPolicyName the rollover policy name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching rollover policies, or <code>null</code> if a matching rollover
     *         policies could not be found
     */
    public static RolloverPolicies fetchByRolloverPoliciesName(String rolloverPolicyName, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByRolloverPoliciesName(rolloverPolicyName, companyId, useFinderCache);
    }


    /**
     * Removes the rollover policies where rolloverPolicyName = &#63; and companyId =
     * &#63; from the database.
     *
     * @param rolloverPolicyName the rollover policy name
     * @param companyId the company ID
     * @return the rollover policies that was removed
     */
    public static RolloverPolicies removeByRolloverPoliciesName(String rolloverPolicyName, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchRolloverPoliciesException
    {
        return getPersistence().removeByRolloverPoliciesName(rolloverPolicyName, companyId);
    }


    /**
     * Returns the number of rollover policieses where rolloverPolicyName = &#63; and
     * companyId = &#63;.
     *
     * @param rolloverPolicyName the rollover policy name
     * @param companyId the company ID
     * @return the number of matching rollover policieses
     */
    public static int countByRolloverPoliciesName(String rolloverPolicyName, long companyId)
    {
        return getPersistence().countByRolloverPoliciesName(rolloverPolicyName, companyId);
    }


    /**
     * Returns all the rollover policieses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching rollover policieses
     */
    public static List<RolloverPolicies> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the rollover policieses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RolloverPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rollover policieses
     * @param end the upper bound of the range of rollover policieses (not inclusive)
     * @return the range of matching rollover policieses
     */
    public static List<RolloverPolicies> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the rollover policieses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RolloverPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rollover policieses
     * @param end the upper bound of the range of rollover policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rollover policieses
     */
    public static List<RolloverPolicies> findByCompanyId(long companyId, int start, int end, OrderByComparator<RolloverPolicies> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the rollover policieses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RolloverPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rollover policieses
     * @param end the upper bound of the range of rollover policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching rollover policieses
     */
    public static List<RolloverPolicies> findByCompanyId(long companyId, int start, int end, OrderByComparator<RolloverPolicies> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first rollover policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rollover policies
     * @throws NoSuchRolloverPoliciesException if a matching rollover policies could not
     *             be found
     */
    public static RolloverPolicies findByCompanyId_First(long companyId, OrderByComparator<RolloverPolicies> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchRolloverPoliciesException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first rollover policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rollover policies, or <code>null</code> if a matching
     *         rollover policies could not be found
     */
    public static RolloverPolicies fetchByCompanyId_First(long companyId, OrderByComparator<RolloverPolicies> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last rollover policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rollover policies
     * @throws NoSuchRolloverPoliciesException if a matching rollover policies could not
     *             be found
     */
    public static RolloverPolicies findByCompanyId_Last(long companyId, OrderByComparator<RolloverPolicies> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchRolloverPoliciesException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last rollover policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rollover policies, or <code>null</code> if a matching
     *         rollover policies could not be found
     */
    public static RolloverPolicies fetchByCompanyId_Last(long companyId, OrderByComparator<RolloverPolicies> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the rollover policieses before and after the current rollover policies in
     * the ordered set where companyId = &#63;.
     *
     * @param rolloverPolicyIndex the primary key of the current rollover policies
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next rollover policies
     * @throws NoSuchRolloverPoliciesException if a rollover policies with the primary key
     *             could not be found
     */
    public static RolloverPolicies[] findByCompanyId_PrevAndNext(long rolloverPolicyIndex, long companyId,
            OrderByComparator<RolloverPolicies> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchRolloverPoliciesException
    {
        return getPersistence().findByCompanyId_PrevAndNext(rolloverPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the rollover policieses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of rollover policieses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching rollover policieses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the rollover policies in the entity cache if it is enabled.
     *
     * @param rolloverPolicies the rollover policies
     */
    public static void cacheResult(RolloverPolicies rolloverPolicies)
    {
        getPersistence().cacheResult(rolloverPolicies);
    }


    /**
     * Caches the rollover policieses in the entity cache if it is enabled.
     *
     * @param rolloverPolicieses the rollover policieses
     */
    public static void cacheResult(List<RolloverPolicies> rolloverPolicieses)
    {
        getPersistence().cacheResult(rolloverPolicieses);
    }


    /**
     * Creates a new rollover policies with the primary key. Does not add the rollover
     * policies to the database.
     *
     * @param rolloverPolicyIndex the primary key for the new rollover policies
     * @return the new rollover policies
     */
    public static RolloverPolicies create(long rolloverPolicyIndex)
    {
        return getPersistence().create(rolloverPolicyIndex);
    }


    /**
     * Removes the rollover policies with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param rolloverPolicyIndex the primary key of the rollover policies
     * @return the rollover policies that was removed
     * @throws NoSuchRolloverPoliciesException if a rollover policies with the primary key
     *             could not be found
     */
    public static RolloverPolicies remove(long rolloverPolicyIndex) throws com.alepo.se.crm.pc.exception.NoSuchRolloverPoliciesException
    {
        return getPersistence().remove(rolloverPolicyIndex);
    }


    public static RolloverPolicies updateImpl(RolloverPolicies rolloverPolicies)
    {
        return getPersistence().updateImpl(rolloverPolicies);
    }


    /**
     * Returns the rollover policies with the primary key or throws a
     * <code>NoSuchRolloverPoliciesException</code> if it could not be found.
     *
     * @param rolloverPolicyIndex the primary key of the rollover policies
     * @return the rollover policies
     * @throws NoSuchRolloverPoliciesException if a rollover policies with the primary key
     *             could not be found
     */
    public static RolloverPolicies findByPrimaryKey(long rolloverPolicyIndex) throws com.alepo.se.crm.pc.exception.NoSuchRolloverPoliciesException
    {
        return getPersistence().findByPrimaryKey(rolloverPolicyIndex);
    }


    /**
     * Returns the rollover policies with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param rolloverPolicyIndex the primary key of the rollover policies
     * @return the rollover policies, or <code>null</code> if a rollover policies with the
     *         primary key could not be found
     */
    public static RolloverPolicies fetchByPrimaryKey(long rolloverPolicyIndex)
    {
        return getPersistence().fetchByPrimaryKey(rolloverPolicyIndex);
    }


    /**
     * Returns all the rollover policieses.
     *
     * @return the rollover policieses
     */
    public static List<RolloverPolicies> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the rollover policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RolloverPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rollover policieses
     * @param end the upper bound of the range of rollover policieses (not inclusive)
     * @return the range of rollover policieses
     */
    public static List<RolloverPolicies> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the rollover policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RolloverPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rollover policieses
     * @param end the upper bound of the range of rollover policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of rollover policieses
     */
    public static List<RolloverPolicies> findAll(int start, int end, OrderByComparator<RolloverPolicies> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the rollover policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RolloverPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rollover policieses
     * @param end the upper bound of the range of rollover policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of rollover policieses
     */
    public static List<RolloverPolicies> findAll(int start, int end, OrderByComparator<RolloverPolicies> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the rollover policieses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of rollover policieses.
     *
     * @return the number of rollover policieses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static RolloverPoliciesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<RolloverPoliciesPersistence, RolloverPoliciesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(RolloverPoliciesPersistence.class);
        ServiceTracker<RolloverPoliciesPersistence, RolloverPoliciesPersistence> serviceTracker = new ServiceTracker<RolloverPoliciesPersistence, RolloverPoliciesPersistence>(
                bundle.getBundleContext(), RolloverPoliciesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}
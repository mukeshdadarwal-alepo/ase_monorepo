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

import com.alepo.se.crm.pc.model.FreezeAccountPolicy;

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
 * The persistence utility for the freeze account policy service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.FreezeAccountPolicyPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see FreezeAccountPolicyPersistence
 * @generated
 */
public class FreezeAccountPolicyUtil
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
    public static void clearCache(FreezeAccountPolicy freezeAccountPolicy)
    {
        getPersistence().clearCache(freezeAccountPolicy);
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
    public static Map<Serializable, FreezeAccountPolicy> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<FreezeAccountPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<FreezeAccountPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<FreezeAccountPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<FreezeAccountPolicy> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static FreezeAccountPolicy update(FreezeAccountPolicy freezeAccountPolicy)
    {
        return getPersistence().update(freezeAccountPolicy);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static FreezeAccountPolicy update(FreezeAccountPolicy freezeAccountPolicy, ServiceContext serviceContext)
    {
        return getPersistence().update(freezeAccountPolicy, serviceContext);
    }


    /**
     * Returns the freeze account policy where freezeAccountPolicyName = &#63; and
     * companyId = &#63; or throws a <code>NoSuchFreezeAccountPolicyException</code> if it
     * could not be found.
     *
     * @param freezeAccountPolicyName the freeze account policy name
     * @param companyId the company ID
     * @return the matching freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a matching freeze account policy
     *             could not be found
     */
    public static FreezeAccountPolicy findByFreezeAccountPolicyName(String freezeAccountPolicyName, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchFreezeAccountPolicyException
    {
        return getPersistence().findByFreezeAccountPolicyName(freezeAccountPolicyName, companyId);
    }


    /**
     * Returns the freeze account policy where freezeAccountPolicyName = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param freezeAccountPolicyName the freeze account policy name
     * @param companyId the company ID
     * @return the matching freeze account policy, or <code>null</code> if a matching
     *         freeze account policy could not be found
     */
    public static FreezeAccountPolicy fetchByFreezeAccountPolicyName(String freezeAccountPolicyName, long companyId)
    {
        return getPersistence().fetchByFreezeAccountPolicyName(freezeAccountPolicyName, companyId);
    }


    /**
     * Returns the freeze account policy where freezeAccountPolicyName = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found, optionally
     * using the finder cache.
     *
     * @param freezeAccountPolicyName the freeze account policy name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching freeze account policy, or <code>null</code> if a matching
     *         freeze account policy could not be found
     */
    public static FreezeAccountPolicy fetchByFreezeAccountPolicyName(String freezeAccountPolicyName, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByFreezeAccountPolicyName(freezeAccountPolicyName, companyId, useFinderCache);
    }


    /**
     * Removes the freeze account policy where freezeAccountPolicyName = &#63; and
     * companyId = &#63; from the database.
     *
     * @param freezeAccountPolicyName the freeze account policy name
     * @param companyId the company ID
     * @return the freeze account policy that was removed
     */
    public static FreezeAccountPolicy removeByFreezeAccountPolicyName(String freezeAccountPolicyName, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchFreezeAccountPolicyException
    {
        return getPersistence().removeByFreezeAccountPolicyName(freezeAccountPolicyName, companyId);
    }


    /**
     * Returns the number of freeze account policies where freezeAccountPolicyName = &#63;
     * and companyId = &#63;.
     *
     * @param freezeAccountPolicyName the freeze account policy name
     * @param companyId the company ID
     * @return the number of matching freeze account policies
     */
    public static int countByFreezeAccountPolicyName(String freezeAccountPolicyName, long companyId)
    {
        return getPersistence().countByFreezeAccountPolicyName(freezeAccountPolicyName, companyId);
    }


    /**
     * Returns all the freeze account policies where active = &#63; and companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @return the matching freeze account policies
     */
    public static List<FreezeAccountPolicy> findByActiveFreezePolicies(boolean active, long companyId)
    {
        return getPersistence().findByActiveFreezePolicies(active, companyId);
    }


    /**
     * Returns a range of all the freeze account policies where active = &#63; and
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
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param active the active
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @return the range of matching freeze account policies
     */
    public static List<FreezeAccountPolicy> findByActiveFreezePolicies(boolean active, long companyId, int start, int end)
    {
        return getPersistence().findByActiveFreezePolicies(active, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the freeze account policies where active = &#63;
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
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param active the active
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching freeze account policies
     */
    public static List<FreezeAccountPolicy> findByActiveFreezePolicies(boolean active, long companyId, int start, int end,
            OrderByComparator<FreezeAccountPolicy> orderByComparator)
    {
        return getPersistence().findByActiveFreezePolicies(active, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the freeze account policies where active = &#63;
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
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param active the active
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching freeze account policies
     */
    public static List<FreezeAccountPolicy> findByActiveFreezePolicies(boolean active, long companyId, int start, int end,
            OrderByComparator<FreezeAccountPolicy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByActiveFreezePolicies(active, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first freeze account policy in the ordered set where active = &#63; and
     * companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a matching freeze account policy
     *             could not be found
     */
    public static FreezeAccountPolicy findByActiveFreezePolicies_First(boolean active, long companyId,
            OrderByComparator<FreezeAccountPolicy> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchFreezeAccountPolicyException
    {
        return getPersistence().findByActiveFreezePolicies_First(active, companyId, orderByComparator);
    }


    /**
     * Returns the first freeze account policy in the ordered set where active = &#63; and
     * companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze account policy, or <code>null</code> if a
     *         matching freeze account policy could not be found
     */
    public static FreezeAccountPolicy fetchByActiveFreezePolicies_First(boolean active, long companyId,
            OrderByComparator<FreezeAccountPolicy> orderByComparator)
    {
        return getPersistence().fetchByActiveFreezePolicies_First(active, companyId, orderByComparator);
    }


    /**
     * Returns the last freeze account policy in the ordered set where active = &#63; and
     * companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a matching freeze account policy
     *             could not be found
     */
    public static FreezeAccountPolicy findByActiveFreezePolicies_Last(boolean active, long companyId,
            OrderByComparator<FreezeAccountPolicy> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchFreezeAccountPolicyException
    {
        return getPersistence().findByActiveFreezePolicies_Last(active, companyId, orderByComparator);
    }


    /**
     * Returns the last freeze account policy in the ordered set where active = &#63; and
     * companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze account policy, or <code>null</code> if a matching
     *         freeze account policy could not be found
     */
    public static FreezeAccountPolicy fetchByActiveFreezePolicies_Last(boolean active, long companyId,
            OrderByComparator<FreezeAccountPolicy> orderByComparator)
    {
        return getPersistence().fetchByActiveFreezePolicies_Last(active, companyId, orderByComparator);
    }


    /**
     * Returns the freeze account policies before and after the current freeze account
     * policy in the ordered set where active = &#63; and companyId = &#63;.
     *
     * @param freezeAccountPolicyIndex the primary key of the current freeze account
     *            policy
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a freeze account policy with the
     *             primary key could not be found
     */
    public static FreezeAccountPolicy[] findByActiveFreezePolicies_PrevAndNext(long freezeAccountPolicyIndex, boolean active, long companyId,
            OrderByComparator<FreezeAccountPolicy> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchFreezeAccountPolicyException
    {
        return getPersistence().findByActiveFreezePolicies_PrevAndNext(freezeAccountPolicyIndex, active, companyId, orderByComparator);
    }


    /**
     * Removes all the freeze account policies where active = &#63; and companyId = &#63;
     * from the database.
     *
     * @param active the active
     * @param companyId the company ID
     */
    public static void removeByActiveFreezePolicies(boolean active, long companyId)
    {
        getPersistence().removeByActiveFreezePolicies(active, companyId);
    }


    /**
     * Returns the number of freeze account policies where active = &#63; and companyId =
     * &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @return the number of matching freeze account policies
     */
    public static int countByActiveFreezePolicies(boolean active, long companyId)
    {
        return getPersistence().countByActiveFreezePolicies(active, companyId);
    }


    /**
     * Returns all the freeze account policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching freeze account policies
     */
    public static List<FreezeAccountPolicy> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the freeze account policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @return the range of matching freeze account policies
     */
    public static List<FreezeAccountPolicy> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the freeze account policies where companyId =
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
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching freeze account policies
     */
    public static List<FreezeAccountPolicy> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<FreezeAccountPolicy> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the freeze account policies where companyId =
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
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching freeze account policies
     */
    public static List<FreezeAccountPolicy> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<FreezeAccountPolicy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first freeze account policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a matching freeze account policy
     *             could not be found
     */
    public static FreezeAccountPolicy findByCompanyId_First(long companyId, OrderByComparator<FreezeAccountPolicy> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchFreezeAccountPolicyException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first freeze account policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze account policy, or <code>null</code> if a
     *         matching freeze account policy could not be found
     */
    public static FreezeAccountPolicy fetchByCompanyId_First(long companyId, OrderByComparator<FreezeAccountPolicy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last freeze account policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a matching freeze account policy
     *             could not be found
     */
    public static FreezeAccountPolicy findByCompanyId_Last(long companyId, OrderByComparator<FreezeAccountPolicy> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchFreezeAccountPolicyException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last freeze account policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze account policy, or <code>null</code> if a matching
     *         freeze account policy could not be found
     */
    public static FreezeAccountPolicy fetchByCompanyId_Last(long companyId, OrderByComparator<FreezeAccountPolicy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the freeze account policies before and after the current freeze account
     * policy in the ordered set where companyId = &#63;.
     *
     * @param freezeAccountPolicyIndex the primary key of the current freeze account
     *            policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a freeze account policy with the
     *             primary key could not be found
     */
    public static FreezeAccountPolicy[] findByCompanyId_PrevAndNext(long freezeAccountPolicyIndex, long companyId,
            OrderByComparator<FreezeAccountPolicy> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchFreezeAccountPolicyException
    {
        return getPersistence().findByCompanyId_PrevAndNext(freezeAccountPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the freeze account policies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of freeze account policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching freeze account policies
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the freeze account policy in the entity cache if it is enabled.
     *
     * @param freezeAccountPolicy the freeze account policy
     */
    public static void cacheResult(FreezeAccountPolicy freezeAccountPolicy)
    {
        getPersistence().cacheResult(freezeAccountPolicy);
    }


    /**
     * Caches the freeze account policies in the entity cache if it is enabled.
     *
     * @param freezeAccountPolicies the freeze account policies
     */
    public static void cacheResult(List<FreezeAccountPolicy> freezeAccountPolicies)
    {
        getPersistence().cacheResult(freezeAccountPolicies);
    }


    /**
     * Creates a new freeze account policy with the primary key. Does not add the freeze
     * account policy to the database.
     *
     * @param freezeAccountPolicyIndex the primary key for the new freeze account policy
     * @return the new freeze account policy
     */
    public static FreezeAccountPolicy create(long freezeAccountPolicyIndex)
    {
        return getPersistence().create(freezeAccountPolicyIndex);
    }


    /**
     * Removes the freeze account policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param freezeAccountPolicyIndex the primary key of the freeze account policy
     * @return the freeze account policy that was removed
     * @throws NoSuchFreezeAccountPolicyException if a freeze account policy with the
     *             primary key could not be found
     */
    public static FreezeAccountPolicy remove(long freezeAccountPolicyIndex) throws com.alepo.se.crm.pc.exception.NoSuchFreezeAccountPolicyException
    {
        return getPersistence().remove(freezeAccountPolicyIndex);
    }


    public static FreezeAccountPolicy updateImpl(FreezeAccountPolicy freezeAccountPolicy)
    {
        return getPersistence().updateImpl(freezeAccountPolicy);
    }


    /**
     * Returns the freeze account policy with the primary key or throws a
     * <code>NoSuchFreezeAccountPolicyException</code> if it could not be found.
     *
     * @param freezeAccountPolicyIndex the primary key of the freeze account policy
     * @return the freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a freeze account policy with the
     *             primary key could not be found
     */
    public static FreezeAccountPolicy findByPrimaryKey(long freezeAccountPolicyIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchFreezeAccountPolicyException
    {
        return getPersistence().findByPrimaryKey(freezeAccountPolicyIndex);
    }


    /**
     * Returns the freeze account policy with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param freezeAccountPolicyIndex the primary key of the freeze account policy
     * @return the freeze account policy, or <code>null</code> if a freeze account policy
     *         with the primary key could not be found
     */
    public static FreezeAccountPolicy fetchByPrimaryKey(long freezeAccountPolicyIndex)
    {
        return getPersistence().fetchByPrimaryKey(freezeAccountPolicyIndex);
    }


    /**
     * Returns all the freeze account policies.
     *
     * @return the freeze account policies
     */
    public static List<FreezeAccountPolicy> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the freeze account policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @return the range of freeze account policies
     */
    public static List<FreezeAccountPolicy> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the freeze account policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of freeze account policies
     */
    public static List<FreezeAccountPolicy> findAll(int start, int end, OrderByComparator<FreezeAccountPolicy> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the freeze account policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of freeze account policies
     */
    public static List<FreezeAccountPolicy> findAll(int start, int end, OrderByComparator<FreezeAccountPolicy> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the freeze account policies from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of freeze account policies.
     *
     * @return the number of freeze account policies
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static FreezeAccountPolicyPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<FreezeAccountPolicyPersistence, FreezeAccountPolicyPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(FreezeAccountPolicyPersistence.class);
        ServiceTracker<FreezeAccountPolicyPersistence, FreezeAccountPolicyPersistence> serviceTracker = new ServiceTracker<FreezeAccountPolicyPersistence, FreezeAccountPolicyPersistence>(
                bundle.getBundleContext(), FreezeAccountPolicyPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}
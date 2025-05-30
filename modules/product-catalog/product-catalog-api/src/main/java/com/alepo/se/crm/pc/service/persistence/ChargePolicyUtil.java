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

import com.alepo.se.crm.pc.model.ChargePolicy;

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
 * The persistence utility for the charge policy service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.ChargePolicyPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ChargePolicyPersistence
 * @generated
 */
public class ChargePolicyUtil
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
    public static void clearCache(ChargePolicy chargePolicy)
    {
        getPersistence().clearCache(chargePolicy);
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
    public static Map<Serializable, ChargePolicy> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ChargePolicy> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ChargePolicy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ChargePolicy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ChargePolicy> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ChargePolicy update(ChargePolicy chargePolicy)
    {
        return getPersistence().update(chargePolicy);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ChargePolicy update(ChargePolicy chargePolicy, ServiceContext serviceContext)
    {
        return getPersistence().update(chargePolicy, serviceContext);
    }


    /**
     * Returns the charge policy where chargePolicyName = &#63; and companyId = &#63; or
     * throws a <code>NoSuchChargePolicyException</code> if it could not be found.
     *
     * @param chargePolicyName the charge policy name
     * @param companyId the company ID
     * @return the matching charge policy
     * @throws NoSuchChargePolicyException if a matching charge policy could not be found
     */
    public static ChargePolicy findByChargePolicyName(String chargePolicyName, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchChargePolicyException
    {
        return getPersistence().findByChargePolicyName(chargePolicyName, companyId);
    }


    /**
     * Returns the charge policy where chargePolicyName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param chargePolicyName the charge policy name
     * @param companyId the company ID
     * @return the matching charge policy, or <code>null</code> if a matching charge
     *         policy could not be found
     */
    public static ChargePolicy fetchByChargePolicyName(String chargePolicyName, long companyId)
    {
        return getPersistence().fetchByChargePolicyName(chargePolicyName, companyId);
    }


    /**
     * Returns the charge policy where chargePolicyName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param chargePolicyName the charge policy name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching charge policy, or <code>null</code> if a matching charge
     *         policy could not be found
     */
    public static ChargePolicy fetchByChargePolicyName(String chargePolicyName, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByChargePolicyName(chargePolicyName, companyId, useFinderCache);
    }


    /**
     * Removes the charge policy where chargePolicyName = &#63; and companyId = &#63; from
     * the database.
     *
     * @param chargePolicyName the charge policy name
     * @param companyId the company ID
     * @return the charge policy that was removed
     */
    public static ChargePolicy removeByChargePolicyName(String chargePolicyName, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchChargePolicyException
    {
        return getPersistence().removeByChargePolicyName(chargePolicyName, companyId);
    }


    /**
     * Returns the number of charge policies where chargePolicyName = &#63; and companyId
     * = &#63;.
     *
     * @param chargePolicyName the charge policy name
     * @param companyId the company ID
     * @return the number of matching charge policies
     */
    public static int countByChargePolicyName(String chargePolicyName, long companyId)
    {
        return getPersistence().countByChargePolicyName(chargePolicyName, companyId);
    }


    /**
     * Returns all the charge policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching charge policies
     */
    public static List<ChargePolicy> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the charge policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargePolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of charge policies
     * @param end the upper bound of the range of charge policies (not inclusive)
     * @return the range of matching charge policies
     */
    public static List<ChargePolicy> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the charge policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargePolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of charge policies
     * @param end the upper bound of the range of charge policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching charge policies
     */
    public static List<ChargePolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<ChargePolicy> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the charge policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargePolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of charge policies
     * @param end the upper bound of the range of charge policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching charge policies
     */
    public static List<ChargePolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<ChargePolicy> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first charge policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching charge policy
     * @throws NoSuchChargePolicyException if a matching charge policy could not be found
     */
    public static ChargePolicy findByCompanyId_First(long companyId, OrderByComparator<ChargePolicy> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchChargePolicyException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first charge policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching charge policy, or <code>null</code> if a matching charge
     *         policy could not be found
     */
    public static ChargePolicy fetchByCompanyId_First(long companyId, OrderByComparator<ChargePolicy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last charge policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching charge policy
     * @throws NoSuchChargePolicyException if a matching charge policy could not be found
     */
    public static ChargePolicy findByCompanyId_Last(long companyId, OrderByComparator<ChargePolicy> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchChargePolicyException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last charge policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching charge policy, or <code>null</code> if a matching charge
     *         policy could not be found
     */
    public static ChargePolicy fetchByCompanyId_Last(long companyId, OrderByComparator<ChargePolicy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the charge policies before and after the current charge policy in the
     * ordered set where companyId = &#63;.
     *
     * @param chargePolicyIndex the primary key of the current charge policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next charge policy
     * @throws NoSuchChargePolicyException if a charge policy with the primary key could
     *             not be found
     */
    public static ChargePolicy[] findByCompanyId_PrevAndNext(long chargePolicyIndex, long companyId,
            OrderByComparator<ChargePolicy> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchChargePolicyException
    {
        return getPersistence().findByCompanyId_PrevAndNext(chargePolicyIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the charge policies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of charge policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching charge policies
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the charge policy in the entity cache if it is enabled.
     *
     * @param chargePolicy the charge policy
     */
    public static void cacheResult(ChargePolicy chargePolicy)
    {
        getPersistence().cacheResult(chargePolicy);
    }


    /**
     * Caches the charge policies in the entity cache if it is enabled.
     *
     * @param chargePolicies the charge policies
     */
    public static void cacheResult(List<ChargePolicy> chargePolicies)
    {
        getPersistence().cacheResult(chargePolicies);
    }


    /**
     * Creates a new charge policy with the primary key. Does not add the charge policy to
     * the database.
     *
     * @param chargePolicyIndex the primary key for the new charge policy
     * @return the new charge policy
     */
    public static ChargePolicy create(long chargePolicyIndex)
    {
        return getPersistence().create(chargePolicyIndex);
    }


    /**
     * Removes the charge policy with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param chargePolicyIndex the primary key of the charge policy
     * @return the charge policy that was removed
     * @throws NoSuchChargePolicyException if a charge policy with the primary key could
     *             not be found
     */
    public static ChargePolicy remove(long chargePolicyIndex) throws com.alepo.se.crm.pc.exception.NoSuchChargePolicyException
    {
        return getPersistence().remove(chargePolicyIndex);
    }


    public static ChargePolicy updateImpl(ChargePolicy chargePolicy)
    {
        return getPersistence().updateImpl(chargePolicy);
    }


    /**
     * Returns the charge policy with the primary key or throws a
     * <code>NoSuchChargePolicyException</code> if it could not be found.
     *
     * @param chargePolicyIndex the primary key of the charge policy
     * @return the charge policy
     * @throws NoSuchChargePolicyException if a charge policy with the primary key could
     *             not be found
     */
    public static ChargePolicy findByPrimaryKey(long chargePolicyIndex) throws com.alepo.se.crm.pc.exception.NoSuchChargePolicyException
    {
        return getPersistence().findByPrimaryKey(chargePolicyIndex);
    }


    /**
     * Returns the charge policy with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param chargePolicyIndex the primary key of the charge policy
     * @return the charge policy, or <code>null</code> if a charge policy with the primary
     *         key could not be found
     */
    public static ChargePolicy fetchByPrimaryKey(long chargePolicyIndex)
    {
        return getPersistence().fetchByPrimaryKey(chargePolicyIndex);
    }


    /**
     * Returns all the charge policies.
     *
     * @return the charge policies
     */
    public static List<ChargePolicy> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the charge policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargePolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of charge policies
     * @param end the upper bound of the range of charge policies (not inclusive)
     * @return the range of charge policies
     */
    public static List<ChargePolicy> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the charge policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargePolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of charge policies
     * @param end the upper bound of the range of charge policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of charge policies
     */
    public static List<ChargePolicy> findAll(int start, int end, OrderByComparator<ChargePolicy> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the charge policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargePolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of charge policies
     * @param end the upper bound of the range of charge policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of charge policies
     */
    public static List<ChargePolicy> findAll(int start, int end, OrderByComparator<ChargePolicy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the charge policies from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of charge policies.
     *
     * @return the number of charge policies
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ChargePolicyPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ChargePolicyPersistence, ChargePolicyPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ChargePolicyPersistence.class);
        ServiceTracker<ChargePolicyPersistence, ChargePolicyPersistence> serviceTracker = new ServiceTracker<ChargePolicyPersistence, ChargePolicyPersistence>(
                bundle.getBundleContext(), ChargePolicyPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}
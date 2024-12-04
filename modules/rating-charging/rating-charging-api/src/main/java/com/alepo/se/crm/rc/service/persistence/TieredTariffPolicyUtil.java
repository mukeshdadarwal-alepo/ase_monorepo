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
package com.alepo.se.crm.rc.service.persistence;

import com.alepo.se.crm.rc.model.TieredTariffPolicy;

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
 * The persistence utility for the tiered tariff policy service. This utility wraps
 * <code>com.alepo.se.crm.rc.service.persistence.impl.TieredTariffPolicyPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TieredTariffPolicyPersistence
 * @generated
 */
public class TieredTariffPolicyUtil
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
    public static void clearCache(TieredTariffPolicy tieredTariffPolicy)
    {
        getPersistence().clearCache(tieredTariffPolicy);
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
    public static Map<Serializable, TieredTariffPolicy> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<TieredTariffPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<TieredTariffPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<TieredTariffPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<TieredTariffPolicy> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static TieredTariffPolicy update(TieredTariffPolicy tieredTariffPolicy)
    {
        return getPersistence().update(tieredTariffPolicy);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static TieredTariffPolicy update(TieredTariffPolicy tieredTariffPolicy, ServiceContext serviceContext)
    {
        return getPersistence().update(tieredTariffPolicy, serviceContext);
    }


    /**
     * Returns all the tiered tariff policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching tiered tariff policies
     */
    public static List<TieredTariffPolicy> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the tiered tariff policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tiered tariff policies
     * @param end the upper bound of the range of tiered tariff policies (not inclusive)
     * @return the range of matching tiered tariff policies
     */
    public static List<TieredTariffPolicy> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the tiered tariff policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tiered tariff policies
     * @param end the upper bound of the range of tiered tariff policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tiered tariff policies
     */
    public static List<TieredTariffPolicy> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<TieredTariffPolicy> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the tiered tariff policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tiered tariff policies
     * @param end the upper bound of the range of tiered tariff policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tiered tariff policies
     */
    public static List<TieredTariffPolicy> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<TieredTariffPolicy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first tiered tariff policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tiered tariff policy
     * @throws NoSuchTieredTariffPolicyException if a matching tiered tariff policy could
     *             not be found
     */
    public static TieredTariffPolicy findByCompanyId_First(long companyId, OrderByComparator<TieredTariffPolicy> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchTieredTariffPolicyException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first tiered tariff policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tiered tariff policy, or <code>null</code> if a matching
     *         tiered tariff policy could not be found
     */
    public static TieredTariffPolicy fetchByCompanyId_First(long companyId, OrderByComparator<TieredTariffPolicy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last tiered tariff policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tiered tariff policy
     * @throws NoSuchTieredTariffPolicyException if a matching tiered tariff policy could
     *             not be found
     */
    public static TieredTariffPolicy findByCompanyId_Last(long companyId, OrderByComparator<TieredTariffPolicy> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchTieredTariffPolicyException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last tiered tariff policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tiered tariff policy, or <code>null</code> if a matching
     *         tiered tariff policy could not be found
     */
    public static TieredTariffPolicy fetchByCompanyId_Last(long companyId, OrderByComparator<TieredTariffPolicy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the tiered tariff policies before and after the current tiered tariff
     * policy in the ordered set where companyId = &#63;.
     *
     * @param tieredTariffPolicyIndex the primary key of the current tiered tariff policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tiered tariff policy
     * @throws NoSuchTieredTariffPolicyException if a tiered tariff policy with the
     *             primary key could not be found
     */
    public static TieredTariffPolicy[] findByCompanyId_PrevAndNext(long tieredTariffPolicyIndex, long companyId,
            OrderByComparator<TieredTariffPolicy> orderByComparator) throws com.alepo.se.crm.rc.exception.NoSuchTieredTariffPolicyException
    {
        return getPersistence().findByCompanyId_PrevAndNext(tieredTariffPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the tiered tariff policies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of tiered tariff policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching tiered tariff policies
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the tiered tariff policy in the entity cache if it is enabled.
     *
     * @param tieredTariffPolicy the tiered tariff policy
     */
    public static void cacheResult(TieredTariffPolicy tieredTariffPolicy)
    {
        getPersistence().cacheResult(tieredTariffPolicy);
    }


    /**
     * Caches the tiered tariff policies in the entity cache if it is enabled.
     *
     * @param tieredTariffPolicies the tiered tariff policies
     */
    public static void cacheResult(List<TieredTariffPolicy> tieredTariffPolicies)
    {
        getPersistence().cacheResult(tieredTariffPolicies);
    }


    /**
     * Creates a new tiered tariff policy with the primary key. Does not add the tiered
     * tariff policy to the database.
     *
     * @param tieredTariffPolicyIndex the primary key for the new tiered tariff policy
     * @return the new tiered tariff policy
     */
    public static TieredTariffPolicy create(long tieredTariffPolicyIndex)
    {
        return getPersistence().create(tieredTariffPolicyIndex);
    }


    /**
     * Removes the tiered tariff policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param tieredTariffPolicyIndex the primary key of the tiered tariff policy
     * @return the tiered tariff policy that was removed
     * @throws NoSuchTieredTariffPolicyException if a tiered tariff policy with the
     *             primary key could not be found
     */
    public static TieredTariffPolicy remove(long tieredTariffPolicyIndex) throws com.alepo.se.crm.rc.exception.NoSuchTieredTariffPolicyException
    {
        return getPersistence().remove(tieredTariffPolicyIndex);
    }


    public static TieredTariffPolicy updateImpl(TieredTariffPolicy tieredTariffPolicy)
    {
        return getPersistence().updateImpl(tieredTariffPolicy);
    }


    /**
     * Returns the tiered tariff policy with the primary key or throws a
     * <code>NoSuchTieredTariffPolicyException</code> if it could not be found.
     *
     * @param tieredTariffPolicyIndex the primary key of the tiered tariff policy
     * @return the tiered tariff policy
     * @throws NoSuchTieredTariffPolicyException if a tiered tariff policy with the
     *             primary key could not be found
     */
    public static TieredTariffPolicy findByPrimaryKey(long tieredTariffPolicyIndex)
            throws com.alepo.se.crm.rc.exception.NoSuchTieredTariffPolicyException
    {
        return getPersistence().findByPrimaryKey(tieredTariffPolicyIndex);
    }


    /**
     * Returns the tiered tariff policy with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param tieredTariffPolicyIndex the primary key of the tiered tariff policy
     * @return the tiered tariff policy, or <code>null</code> if a tiered tariff policy
     *         with the primary key could not be found
     */
    public static TieredTariffPolicy fetchByPrimaryKey(long tieredTariffPolicyIndex)
    {
        return getPersistence().fetchByPrimaryKey(tieredTariffPolicyIndex);
    }


    /**
     * Returns all the tiered tariff policies.
     *
     * @return the tiered tariff policies
     */
    public static List<TieredTariffPolicy> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the tiered tariff policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariff policies
     * @param end the upper bound of the range of tiered tariff policies (not inclusive)
     * @return the range of tiered tariff policies
     */
    public static List<TieredTariffPolicy> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the tiered tariff policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariff policies
     * @param end the upper bound of the range of tiered tariff policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of tiered tariff policies
     */
    public static List<TieredTariffPolicy> findAll(int start, int end, OrderByComparator<TieredTariffPolicy> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the tiered tariff policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariff policies
     * @param end the upper bound of the range of tiered tariff policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of tiered tariff policies
     */
    public static List<TieredTariffPolicy> findAll(int start, int end, OrderByComparator<TieredTariffPolicy> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the tiered tariff policies from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of tiered tariff policies.
     *
     * @return the number of tiered tariff policies
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static TieredTariffPolicyPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<TieredTariffPolicyPersistence, TieredTariffPolicyPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(TieredTariffPolicyPersistence.class);
        ServiceTracker<TieredTariffPolicyPersistence, TieredTariffPolicyPersistence> serviceTracker = new ServiceTracker<TieredTariffPolicyPersistence, TieredTariffPolicyPersistence>(
                bundle.getBundleContext(), TieredTariffPolicyPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}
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

import com.alepo.se.crm.pc.model.PromotionalPolicy;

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
 * The persistence utility for the promotional policy service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.PromotionalPolicyPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PromotionalPolicyPersistence
 * @generated
 */
public class PromotionalPolicyUtil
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
    public static void clearCache(PromotionalPolicy promotionalPolicy)
    {
        getPersistence().clearCache(promotionalPolicy);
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
    public static Map<Serializable, PromotionalPolicy> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<PromotionalPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<PromotionalPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<PromotionalPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<PromotionalPolicy> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static PromotionalPolicy update(PromotionalPolicy promotionalPolicy)
    {
        return getPersistence().update(promotionalPolicy);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static PromotionalPolicy update(PromotionalPolicy promotionalPolicy, ServiceContext serviceContext)
    {
        return getPersistence().update(promotionalPolicy, serviceContext);
    }


    /**
     * Returns all the promotional policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching promotional policies
     */
    public static List<PromotionalPolicy> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the promotional policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of promotional policies
     * @param end the upper bound of the range of promotional policies (not inclusive)
     * @return the range of matching promotional policies
     */
    public static List<PromotionalPolicy> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the promotional policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of promotional policies
     * @param end the upper bound of the range of promotional policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching promotional policies
     */
    public static List<PromotionalPolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<PromotionalPolicy> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the promotional policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of promotional policies
     * @param end the upper bound of the range of promotional policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching promotional policies
     */
    public static List<PromotionalPolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<PromotionalPolicy> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first promotional policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching promotional policy
     * @throws NoSuchPromotionalPolicyException if a matching promotional policy could not
     *             be found
     */
    public static PromotionalPolicy findByCompanyId_First(long companyId, OrderByComparator<PromotionalPolicy> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPromotionalPolicyException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first promotional policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching promotional policy, or <code>null</code> if a matching
     *         promotional policy could not be found
     */
    public static PromotionalPolicy fetchByCompanyId_First(long companyId, OrderByComparator<PromotionalPolicy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last promotional policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching promotional policy
     * @throws NoSuchPromotionalPolicyException if a matching promotional policy could not
     *             be found
     */
    public static PromotionalPolicy findByCompanyId_Last(long companyId, OrderByComparator<PromotionalPolicy> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPromotionalPolicyException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last promotional policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching promotional policy, or <code>null</code> if a matching
     *         promotional policy could not be found
     */
    public static PromotionalPolicy fetchByCompanyId_Last(long companyId, OrderByComparator<PromotionalPolicy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the promotional policies before and after the current promotional policy in
     * the ordered set where companyId = &#63;.
     *
     * @param promotionalPolicyIndex the primary key of the current promotional policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next promotional policy
     * @throws NoSuchPromotionalPolicyException if a promotional policy with the primary
     *             key could not be found
     */
    public static PromotionalPolicy[] findByCompanyId_PrevAndNext(long promotionalPolicyIndex, long companyId,
            OrderByComparator<PromotionalPolicy> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPromotionalPolicyException
    {
        return getPersistence().findByCompanyId_PrevAndNext(promotionalPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the promotional policies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of promotional policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching promotional policies
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the promotional policy in the entity cache if it is enabled.
     *
     * @param promotionalPolicy the promotional policy
     */
    public static void cacheResult(PromotionalPolicy promotionalPolicy)
    {
        getPersistence().cacheResult(promotionalPolicy);
    }


    /**
     * Caches the promotional policies in the entity cache if it is enabled.
     *
     * @param promotionalPolicies the promotional policies
     */
    public static void cacheResult(List<PromotionalPolicy> promotionalPolicies)
    {
        getPersistence().cacheResult(promotionalPolicies);
    }


    /**
     * Creates a new promotional policy with the primary key. Does not add the promotional
     * policy to the database.
     *
     * @param promotionalPolicyIndex the primary key for the new promotional policy
     * @return the new promotional policy
     */
    public static PromotionalPolicy create(long promotionalPolicyIndex)
    {
        return getPersistence().create(promotionalPolicyIndex);
    }


    /**
     * Removes the promotional policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param promotionalPolicyIndex the primary key of the promotional policy
     * @return the promotional policy that was removed
     * @throws NoSuchPromotionalPolicyException if a promotional policy with the primary
     *             key could not be found
     */
    public static PromotionalPolicy remove(long promotionalPolicyIndex) throws com.alepo.se.crm.pc.exception.NoSuchPromotionalPolicyException
    {
        return getPersistence().remove(promotionalPolicyIndex);
    }


    public static PromotionalPolicy updateImpl(PromotionalPolicy promotionalPolicy)
    {
        return getPersistence().updateImpl(promotionalPolicy);
    }


    /**
     * Returns the promotional policy with the primary key or throws a
     * <code>NoSuchPromotionalPolicyException</code> if it could not be found.
     *
     * @param promotionalPolicyIndex the primary key of the promotional policy
     * @return the promotional policy
     * @throws NoSuchPromotionalPolicyException if a promotional policy with the primary
     *             key could not be found
     */
    public static PromotionalPolicy findByPrimaryKey(long promotionalPolicyIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchPromotionalPolicyException
    {
        return getPersistence().findByPrimaryKey(promotionalPolicyIndex);
    }


    /**
     * Returns the promotional policy with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param promotionalPolicyIndex the primary key of the promotional policy
     * @return the promotional policy, or <code>null</code> if a promotional policy with
     *         the primary key could not be found
     */
    public static PromotionalPolicy fetchByPrimaryKey(long promotionalPolicyIndex)
    {
        return getPersistence().fetchByPrimaryKey(promotionalPolicyIndex);
    }


    /**
     * Returns all the promotional policies.
     *
     * @return the promotional policies
     */
    public static List<PromotionalPolicy> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the promotional policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of promotional policies
     * @param end the upper bound of the range of promotional policies (not inclusive)
     * @return the range of promotional policies
     */
    public static List<PromotionalPolicy> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the promotional policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of promotional policies
     * @param end the upper bound of the range of promotional policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of promotional policies
     */
    public static List<PromotionalPolicy> findAll(int start, int end, OrderByComparator<PromotionalPolicy> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the promotional policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of promotional policies
     * @param end the upper bound of the range of promotional policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of promotional policies
     */
    public static List<PromotionalPolicy> findAll(int start, int end, OrderByComparator<PromotionalPolicy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the promotional policies from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of promotional policies.
     *
     * @return the number of promotional policies
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PromotionalPolicyPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PromotionalPolicyPersistence, PromotionalPolicyPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PromotionalPolicyPersistence.class);
        ServiceTracker<PromotionalPolicyPersistence, PromotionalPolicyPersistence> serviceTracker = new ServiceTracker<PromotionalPolicyPersistence, PromotionalPolicyPersistence>(
                bundle.getBundleContext(), PromotionalPolicyPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}
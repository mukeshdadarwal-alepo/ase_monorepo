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

import com.alepo.se.crm.pc.model.CreditTransferPolicy;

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
 * The persistence utility for the credit transfer policy service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.CreditTransferPolicyPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferPolicyPersistence
 * @generated
 */
public class CreditTransferPolicyUtil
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
    public static void clearCache(CreditTransferPolicy creditTransferPolicy)
    {
        getPersistence().clearCache(creditTransferPolicy);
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
    public static Map<Serializable, CreditTransferPolicy> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<CreditTransferPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<CreditTransferPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<CreditTransferPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<CreditTransferPolicy> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static CreditTransferPolicy update(CreditTransferPolicy creditTransferPolicy)
    {
        return getPersistence().update(creditTransferPolicy);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static CreditTransferPolicy update(CreditTransferPolicy creditTransferPolicy, ServiceContext serviceContext)
    {
        return getPersistence().update(creditTransferPolicy, serviceContext);
    }


    /**
     * Returns the credit transfer policy where allowedPlanIndex = &#63; and destPlanIndex
     * = &#63; and companyId = &#63; or throws a
     * <code>NoSuchCreditTransferPolicyException</code> if it could not be found.
     *
     * @param allowedPlanIndex the allowed plan index
     * @param destPlanIndex the dest plan index
     * @param companyId the company ID
     * @return the matching credit transfer policy
     * @throws NoSuchCreditTransferPolicyException if a matching credit transfer policy
     *             could not be found
     */
    public static CreditTransferPolicy findByGifterAndGifteePlan(String allowedPlanIndex, String destPlanIndex, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchCreditTransferPolicyException
    {
        return getPersistence().findByGifterAndGifteePlan(allowedPlanIndex, destPlanIndex, companyId);
    }


    /**
     * Returns the credit transfer policy where allowedPlanIndex = &#63; and destPlanIndex
     * = &#63; and companyId = &#63; or returns <code>null</code> if it could not be
     * found. Uses the finder cache.
     *
     * @param allowedPlanIndex the allowed plan index
     * @param destPlanIndex the dest plan index
     * @param companyId the company ID
     * @return the matching credit transfer policy, or <code>null</code> if a matching
     *         credit transfer policy could not be found
     */
    public static CreditTransferPolicy fetchByGifterAndGifteePlan(String allowedPlanIndex, String destPlanIndex, long companyId)
    {
        return getPersistence().fetchByGifterAndGifteePlan(allowedPlanIndex, destPlanIndex, companyId);
    }


    /**
     * Returns the credit transfer policy where allowedPlanIndex = &#63; and destPlanIndex
     * = &#63; and companyId = &#63; or returns <code>null</code> if it could not be
     * found, optionally using the finder cache.
     *
     * @param allowedPlanIndex the allowed plan index
     * @param destPlanIndex the dest plan index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching credit transfer policy, or <code>null</code> if a matching
     *         credit transfer policy could not be found
     */
    public static CreditTransferPolicy fetchByGifterAndGifteePlan(String allowedPlanIndex, String destPlanIndex, long companyId,
            boolean useFinderCache)
    {
        return getPersistence().fetchByGifterAndGifteePlan(allowedPlanIndex, destPlanIndex, companyId, useFinderCache);
    }


    /**
     * Removes the credit transfer policy where allowedPlanIndex = &#63; and destPlanIndex
     * = &#63; and companyId = &#63; from the database.
     *
     * @param allowedPlanIndex the allowed plan index
     * @param destPlanIndex the dest plan index
     * @param companyId the company ID
     * @return the credit transfer policy that was removed
     */
    public static CreditTransferPolicy removeByGifterAndGifteePlan(String allowedPlanIndex, String destPlanIndex, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchCreditTransferPolicyException
    {
        return getPersistence().removeByGifterAndGifteePlan(allowedPlanIndex, destPlanIndex, companyId);
    }


    /**
     * Returns the number of credit transfer policies where allowedPlanIndex = &#63; and
     * destPlanIndex = &#63; and companyId = &#63;.
     *
     * @param allowedPlanIndex the allowed plan index
     * @param destPlanIndex the dest plan index
     * @param companyId the company ID
     * @return the number of matching credit transfer policies
     */
    public static int countByGifterAndGifteePlan(String allowedPlanIndex, String destPlanIndex, long companyId)
    {
        return getPersistence().countByGifterAndGifteePlan(allowedPlanIndex, destPlanIndex, companyId);
    }


    /**
     * Returns all the credit transfer policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching credit transfer policies
     */
    public static List<CreditTransferPolicy> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the credit transfer policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of credit transfer policies
     * @param end the upper bound of the range of credit transfer policies (not inclusive)
     * @return the range of matching credit transfer policies
     */
    public static List<CreditTransferPolicy> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the credit transfer policies where companyId =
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
     * include the default ORDER BY logic from <code>CreditTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of credit transfer policies
     * @param end the upper bound of the range of credit transfer policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching credit transfer policies
     */
    public static List<CreditTransferPolicy> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<CreditTransferPolicy> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the credit transfer policies where companyId =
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
     * include the default ORDER BY logic from <code>CreditTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of credit transfer policies
     * @param end the upper bound of the range of credit transfer policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching credit transfer policies
     */
    public static List<CreditTransferPolicy> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<CreditTransferPolicy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first credit transfer policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching credit transfer policy
     * @throws NoSuchCreditTransferPolicyException if a matching credit transfer policy
     *             could not be found
     */
    public static CreditTransferPolicy findByCompanyId_First(long companyId, OrderByComparator<CreditTransferPolicy> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchCreditTransferPolicyException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first credit transfer policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching credit transfer policy, or <code>null</code> if a
     *         matching credit transfer policy could not be found
     */
    public static CreditTransferPolicy fetchByCompanyId_First(long companyId, OrderByComparator<CreditTransferPolicy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last credit transfer policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching credit transfer policy
     * @throws NoSuchCreditTransferPolicyException if a matching credit transfer policy
     *             could not be found
     */
    public static CreditTransferPolicy findByCompanyId_Last(long companyId, OrderByComparator<CreditTransferPolicy> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchCreditTransferPolicyException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last credit transfer policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching credit transfer policy, or <code>null</code> if a
     *         matching credit transfer policy could not be found
     */
    public static CreditTransferPolicy fetchByCompanyId_Last(long companyId, OrderByComparator<CreditTransferPolicy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the credit transfer policies before and after the current credit transfer
     * policy in the ordered set where companyId = &#63;.
     *
     * @param creditTransferPolicyIndex the primary key of the current credit transfer
     *            policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next credit transfer policy
     * @throws NoSuchCreditTransferPolicyException if a credit transfer policy with the
     *             primary key could not be found
     */
    public static CreditTransferPolicy[] findByCompanyId_PrevAndNext(long creditTransferPolicyIndex, long companyId,
            OrderByComparator<CreditTransferPolicy> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchCreditTransferPolicyException
    {
        return getPersistence().findByCompanyId_PrevAndNext(creditTransferPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the credit transfer policies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of credit transfer policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching credit transfer policies
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the credit transfer policy in the entity cache if it is enabled.
     *
     * @param creditTransferPolicy the credit transfer policy
     */
    public static void cacheResult(CreditTransferPolicy creditTransferPolicy)
    {
        getPersistence().cacheResult(creditTransferPolicy);
    }


    /**
     * Caches the credit transfer policies in the entity cache if it is enabled.
     *
     * @param creditTransferPolicies the credit transfer policies
     */
    public static void cacheResult(List<CreditTransferPolicy> creditTransferPolicies)
    {
        getPersistence().cacheResult(creditTransferPolicies);
    }


    /**
     * Creates a new credit transfer policy with the primary key. Does not add the credit
     * transfer policy to the database.
     *
     * @param creditTransferPolicyIndex the primary key for the new credit transfer policy
     * @return the new credit transfer policy
     */
    public static CreditTransferPolicy create(long creditTransferPolicyIndex)
    {
        return getPersistence().create(creditTransferPolicyIndex);
    }


    /**
     * Removes the credit transfer policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param creditTransferPolicyIndex the primary key of the credit transfer policy
     * @return the credit transfer policy that was removed
     * @throws NoSuchCreditTransferPolicyException if a credit transfer policy with the
     *             primary key could not be found
     */
    public static CreditTransferPolicy remove(long creditTransferPolicyIndex) throws com.alepo.se.crm.pc.exception.NoSuchCreditTransferPolicyException
    {
        return getPersistence().remove(creditTransferPolicyIndex);
    }


    public static CreditTransferPolicy updateImpl(CreditTransferPolicy creditTransferPolicy)
    {
        return getPersistence().updateImpl(creditTransferPolicy);
    }


    /**
     * Returns the credit transfer policy with the primary key or throws a
     * <code>NoSuchCreditTransferPolicyException</code> if it could not be found.
     *
     * @param creditTransferPolicyIndex the primary key of the credit transfer policy
     * @return the credit transfer policy
     * @throws NoSuchCreditTransferPolicyException if a credit transfer policy with the
     *             primary key could not be found
     */
    public static CreditTransferPolicy findByPrimaryKey(long creditTransferPolicyIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchCreditTransferPolicyException
    {
        return getPersistence().findByPrimaryKey(creditTransferPolicyIndex);
    }


    /**
     * Returns the credit transfer policy with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param creditTransferPolicyIndex the primary key of the credit transfer policy
     * @return the credit transfer policy, or <code>null</code> if a credit transfer
     *         policy with the primary key could not be found
     */
    public static CreditTransferPolicy fetchByPrimaryKey(long creditTransferPolicyIndex)
    {
        return getPersistence().fetchByPrimaryKey(creditTransferPolicyIndex);
    }


    /**
     * Returns all the credit transfer policies.
     *
     * @return the credit transfer policies
     */
    public static List<CreditTransferPolicy> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the credit transfer policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer policies
     * @param end the upper bound of the range of credit transfer policies (not inclusive)
     * @return the range of credit transfer policies
     */
    public static List<CreditTransferPolicy> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the credit transfer policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer policies
     * @param end the upper bound of the range of credit transfer policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of credit transfer policies
     */
    public static List<CreditTransferPolicy> findAll(int start, int end, OrderByComparator<CreditTransferPolicy> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the credit transfer policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer policies
     * @param end the upper bound of the range of credit transfer policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of credit transfer policies
     */
    public static List<CreditTransferPolicy> findAll(int start, int end, OrderByComparator<CreditTransferPolicy> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the credit transfer policies from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of credit transfer policies.
     *
     * @return the number of credit transfer policies
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static CreditTransferPolicyPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<CreditTransferPolicyPersistence, CreditTransferPolicyPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(CreditTransferPolicyPersistence.class);
        ServiceTracker<CreditTransferPolicyPersistence, CreditTransferPolicyPersistence> serviceTracker = new ServiceTracker<CreditTransferPolicyPersistence, CreditTransferPolicyPersistence>(
                bundle.getBundleContext(), CreditTransferPolicyPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}
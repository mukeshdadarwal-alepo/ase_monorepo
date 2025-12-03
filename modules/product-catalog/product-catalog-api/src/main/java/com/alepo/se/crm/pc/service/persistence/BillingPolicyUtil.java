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

import com.alepo.se.crm.pc.model.BillingPolicy;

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
 * The persistence utility for the billing policy service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.BillingPolicyPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillingPolicyPersistence
 * @generated
 */
public class BillingPolicyUtil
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
    public static void clearCache(BillingPolicy billingPolicy)
    {
        getPersistence().clearCache(billingPolicy);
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
    public static Map<Serializable, BillingPolicy> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<BillingPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<BillingPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<BillingPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<BillingPolicy> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static BillingPolicy update(BillingPolicy billingPolicy)
    {
        return getPersistence().update(billingPolicy);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static BillingPolicy update(BillingPolicy billingPolicy, ServiceContext serviceContext)
    {
        return getPersistence().update(billingPolicy, serviceContext);
    }


    /**
     * Returns all the billing policies where taxPolicyIndex = &#63; and companyId =
     * &#63;.
     *
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     * @return the matching billing policies
     */
    public static List<BillingPolicy> findBytaxTypeIndex(int taxPolicyIndex, long companyId)
    {
        return getPersistence().findBytaxTypeIndex(taxPolicyIndex, companyId);
    }


    /**
     * Returns a range of all the billing policies where taxPolicyIndex = &#63; and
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
     * include the default ORDER BY logic from <code>BillingPolicyModelImpl</code>.
     * </p>
     *
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @return the range of matching billing policies
     */
    public static List<BillingPolicy> findBytaxTypeIndex(int taxPolicyIndex, long companyId, int start, int end)
    {
        return getPersistence().findBytaxTypeIndex(taxPolicyIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the billing policies where taxPolicyIndex = &#63;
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
     * include the default ORDER BY logic from <code>BillingPolicyModelImpl</code>.
     * </p>
     *
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching billing policies
     */
    public static List<BillingPolicy> findBytaxTypeIndex(int taxPolicyIndex, long companyId, int start, int end,
            OrderByComparator<BillingPolicy> orderByComparator)
    {
        return getPersistence().findBytaxTypeIndex(taxPolicyIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the billing policies where taxPolicyIndex = &#63;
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
     * include the default ORDER BY logic from <code>BillingPolicyModelImpl</code>.
     * </p>
     *
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching billing policies
     */
    public static List<BillingPolicy> findBytaxTypeIndex(int taxPolicyIndex, long companyId, int start, int end,
            OrderByComparator<BillingPolicy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBytaxTypeIndex(taxPolicyIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first billing policy in the ordered set where taxPolicyIndex = &#63;
     * and companyId = &#63;.
     *
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching billing policy
     * @throws NoSuchBillingPolicyException if a matching billing policy could not be
     *             found
     */
    public static BillingPolicy findBytaxTypeIndex_First(int taxPolicyIndex, long companyId, OrderByComparator<BillingPolicy> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchBillingPolicyException
    {
        return getPersistence().findBytaxTypeIndex_First(taxPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first billing policy in the ordered set where taxPolicyIndex = &#63;
     * and companyId = &#63;.
     *
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching billing policy, or <code>null</code> if a matching
     *         billing policy could not be found
     */
    public static BillingPolicy fetchBytaxTypeIndex_First(int taxPolicyIndex, long companyId, OrderByComparator<BillingPolicy> orderByComparator)
    {
        return getPersistence().fetchBytaxTypeIndex_First(taxPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last billing policy in the ordered set where taxPolicyIndex = &#63; and
     * companyId = &#63;.
     *
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching billing policy
     * @throws NoSuchBillingPolicyException if a matching billing policy could not be
     *             found
     */
    public static BillingPolicy findBytaxTypeIndex_Last(int taxPolicyIndex, long companyId, OrderByComparator<BillingPolicy> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchBillingPolicyException
    {
        return getPersistence().findBytaxTypeIndex_Last(taxPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last billing policy in the ordered set where taxPolicyIndex = &#63; and
     * companyId = &#63;.
     *
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching billing policy, or <code>null</code> if a matching
     *         billing policy could not be found
     */
    public static BillingPolicy fetchBytaxTypeIndex_Last(int taxPolicyIndex, long companyId, OrderByComparator<BillingPolicy> orderByComparator)
    {
        return getPersistence().fetchBytaxTypeIndex_Last(taxPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Returns the billing policies before and after the current billing policy in the
     * ordered set where taxPolicyIndex = &#63; and companyId = &#63;.
     *
     * @param billingPolicyIndex the primary key of the current billing policy
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next billing policy
     * @throws NoSuchBillingPolicyException if a billing policy with the primary key could
     *             not be found
     */
    public static BillingPolicy[] findBytaxTypeIndex_PrevAndNext(long billingPolicyIndex, int taxPolicyIndex, long companyId,
            OrderByComparator<BillingPolicy> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchBillingPolicyException
    {
        return getPersistence().findBytaxTypeIndex_PrevAndNext(billingPolicyIndex, taxPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the billing policies where taxPolicyIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     */
    public static void removeBytaxTypeIndex(int taxPolicyIndex, long companyId)
    {
        getPersistence().removeBytaxTypeIndex(taxPolicyIndex, companyId);
    }


    /**
     * Returns the number of billing policies where taxPolicyIndex = &#63; and companyId =
     * &#63;.
     *
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     * @return the number of matching billing policies
     */
    public static int countBytaxTypeIndex(int taxPolicyIndex, long companyId)
    {
        return getPersistence().countBytaxTypeIndex(taxPolicyIndex, companyId);
    }


    /**
     * Returns the billing policy where billingPolicyName = &#63; and companyId = &#63; or
     * throws a <code>NoSuchBillingPolicyException</code> if it could not be found.
     *
     * @param billingPolicyName the billing policy name
     * @param companyId the company ID
     * @return the matching billing policy
     * @throws NoSuchBillingPolicyException if a matching billing policy could not be
     *             found
     */
    public static BillingPolicy findByBillingPolicyName(String billingPolicyName, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchBillingPolicyException
    {
        return getPersistence().findByBillingPolicyName(billingPolicyName, companyId);
    }


    /**
     * Returns the billing policy where billingPolicyName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param billingPolicyName the billing policy name
     * @param companyId the company ID
     * @return the matching billing policy, or <code>null</code> if a matching billing
     *         policy could not be found
     */
    public static BillingPolicy fetchByBillingPolicyName(String billingPolicyName, long companyId)
    {
        return getPersistence().fetchByBillingPolicyName(billingPolicyName, companyId);
    }


    /**
     * Returns the billing policy where billingPolicyName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param billingPolicyName the billing policy name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching billing policy, or <code>null</code> if a matching billing
     *         policy could not be found
     */
    public static BillingPolicy fetchByBillingPolicyName(String billingPolicyName, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByBillingPolicyName(billingPolicyName, companyId, useFinderCache);
    }


    /**
     * Removes the billing policy where billingPolicyName = &#63; and companyId = &#63;
     * from the database.
     *
     * @param billingPolicyName the billing policy name
     * @param companyId the company ID
     * @return the billing policy that was removed
     */
    public static BillingPolicy removeByBillingPolicyName(String billingPolicyName, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchBillingPolicyException
    {
        return getPersistence().removeByBillingPolicyName(billingPolicyName, companyId);
    }


    /**
     * Returns the number of billing policies where billingPolicyName = &#63; and
     * companyId = &#63;.
     *
     * @param billingPolicyName the billing policy name
     * @param companyId the company ID
     * @return the number of matching billing policies
     */
    public static int countByBillingPolicyName(String billingPolicyName, long companyId)
    {
        return getPersistence().countByBillingPolicyName(billingPolicyName, companyId);
    }


    /**
     * Returns all the billing policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching billing policies
     */
    public static List<BillingPolicy> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the billing policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillingPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @return the range of matching billing policies
     */
    public static List<BillingPolicy> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the billing policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillingPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching billing policies
     */
    public static List<BillingPolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<BillingPolicy> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the billing policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillingPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching billing policies
     */
    public static List<BillingPolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<BillingPolicy> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first billing policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching billing policy
     * @throws NoSuchBillingPolicyException if a matching billing policy could not be
     *             found
     */
    public static BillingPolicy findByCompanyId_First(long companyId, OrderByComparator<BillingPolicy> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchBillingPolicyException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first billing policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching billing policy, or <code>null</code> if a matching
     *         billing policy could not be found
     */
    public static BillingPolicy fetchByCompanyId_First(long companyId, OrderByComparator<BillingPolicy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last billing policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching billing policy
     * @throws NoSuchBillingPolicyException if a matching billing policy could not be
     *             found
     */
    public static BillingPolicy findByCompanyId_Last(long companyId, OrderByComparator<BillingPolicy> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchBillingPolicyException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last billing policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching billing policy, or <code>null</code> if a matching
     *         billing policy could not be found
     */
    public static BillingPolicy fetchByCompanyId_Last(long companyId, OrderByComparator<BillingPolicy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the billing policies before and after the current billing policy in the
     * ordered set where companyId = &#63;.
     *
     * @param billingPolicyIndex the primary key of the current billing policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next billing policy
     * @throws NoSuchBillingPolicyException if a billing policy with the primary key could
     *             not be found
     */
    public static BillingPolicy[] findByCompanyId_PrevAndNext(long billingPolicyIndex, long companyId,
            OrderByComparator<BillingPolicy> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchBillingPolicyException
    {
        return getPersistence().findByCompanyId_PrevAndNext(billingPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the billing policies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of billing policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching billing policies
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the billing policy in the entity cache if it is enabled.
     *
     * @param billingPolicy the billing policy
     */
    public static void cacheResult(BillingPolicy billingPolicy)
    {
        getPersistence().cacheResult(billingPolicy);
    }


    /**
     * Caches the billing policies in the entity cache if it is enabled.
     *
     * @param billingPolicies the billing policies
     */
    public static void cacheResult(List<BillingPolicy> billingPolicies)
    {
        getPersistence().cacheResult(billingPolicies);
    }


    /**
     * Creates a new billing policy with the primary key. Does not add the billing policy
     * to the database.
     *
     * @param billingPolicyIndex the primary key for the new billing policy
     * @return the new billing policy
     */
    public static BillingPolicy create(long billingPolicyIndex)
    {
        return getPersistence().create(billingPolicyIndex);
    }


    /**
     * Removes the billing policy with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param billingPolicyIndex the primary key of the billing policy
     * @return the billing policy that was removed
     * @throws NoSuchBillingPolicyException if a billing policy with the primary key could
     *             not be found
     */
    public static BillingPolicy remove(long billingPolicyIndex) throws com.alepo.se.crm.pc.exception.NoSuchBillingPolicyException
    {
        return getPersistence().remove(billingPolicyIndex);
    }


    public static BillingPolicy updateImpl(BillingPolicy billingPolicy)
    {
        return getPersistence().updateImpl(billingPolicy);
    }


    /**
     * Returns the billing policy with the primary key or throws a
     * <code>NoSuchBillingPolicyException</code> if it could not be found.
     *
     * @param billingPolicyIndex the primary key of the billing policy
     * @return the billing policy
     * @throws NoSuchBillingPolicyException if a billing policy with the primary key could
     *             not be found
     */
    public static BillingPolicy findByPrimaryKey(long billingPolicyIndex) throws com.alepo.se.crm.pc.exception.NoSuchBillingPolicyException
    {
        return getPersistence().findByPrimaryKey(billingPolicyIndex);
    }


    /**
     * Returns the billing policy with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param billingPolicyIndex the primary key of the billing policy
     * @return the billing policy, or <code>null</code> if a billing policy with the
     *         primary key could not be found
     */
    public static BillingPolicy fetchByPrimaryKey(long billingPolicyIndex)
    {
        return getPersistence().fetchByPrimaryKey(billingPolicyIndex);
    }


    /**
     * Returns all the billing policies.
     *
     * @return the billing policies
     */
    public static List<BillingPolicy> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the billing policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillingPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @return the range of billing policies
     */
    public static List<BillingPolicy> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the billing policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillingPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of billing policies
     */
    public static List<BillingPolicy> findAll(int start, int end, OrderByComparator<BillingPolicy> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the billing policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillingPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of billing policies
     */
    public static List<BillingPolicy> findAll(int start, int end, OrderByComparator<BillingPolicy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the billing policies from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of billing policies.
     *
     * @return the number of billing policies
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static BillingPolicyPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<BillingPolicyPersistence, BillingPolicyPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(BillingPolicyPersistence.class);
        ServiceTracker<BillingPolicyPersistence, BillingPolicyPersistence> serviceTracker = new ServiceTracker<BillingPolicyPersistence, BillingPolicyPersistence>(
                bundle.getBundleContext(), BillingPolicyPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}
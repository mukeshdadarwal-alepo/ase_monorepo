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

import com.alepo.se.crm.pc.exception.NoSuchBillingPolicyException;
import com.alepo.se.crm.pc.model.BillingPolicy;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the billing policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillingPolicyUtil
 * @generated
 */
@ProviderType
public interface BillingPolicyPersistence extends BasePersistence<BillingPolicy>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * BillingPolicyUtil} to access the billing policy persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the billing policies where taxPolicyIndex = &#63;.
     *
     * @param taxPolicyIndex the tax policy index
     * @return the matching billing policies
     */
    public java.util.List<BillingPolicy> findBytaxTypeIndex(int taxPolicyIndex);


    /**
     * Returns a range of all the billing policies where taxPolicyIndex = &#63;.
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
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @return the range of matching billing policies
     */
    public java.util.List<BillingPolicy> findBytaxTypeIndex(int taxPolicyIndex, int start, int end);


    /**
     * Returns an ordered range of all the billing policies where taxPolicyIndex = &#63;.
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
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching billing policies
     */
    public java.util.List<BillingPolicy> findBytaxTypeIndex(int taxPolicyIndex, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillingPolicy> orderByComparator);


    /**
     * Returns an ordered range of all the billing policies where taxPolicyIndex = &#63;.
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
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching billing policies
     */
    public java.util.List<BillingPolicy> findBytaxTypeIndex(int taxPolicyIndex, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillingPolicy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first billing policy in the ordered set where taxPolicyIndex = &#63;.
     *
     * @param taxPolicyIndex the tax policy index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching billing policy
     * @throws NoSuchBillingPolicyException if a matching billing policy could not be
     *             found
     */
    public BillingPolicy findBytaxTypeIndex_First(int taxPolicyIndex,
            com.liferay.portal.kernel.util.OrderByComparator<BillingPolicy> orderByComparator) throws NoSuchBillingPolicyException;


    /**
     * Returns the first billing policy in the ordered set where taxPolicyIndex = &#63;.
     *
     * @param taxPolicyIndex the tax policy index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching billing policy, or <code>null</code> if a matching
     *         billing policy could not be found
     */
    public BillingPolicy fetchBytaxTypeIndex_First(int taxPolicyIndex,
            com.liferay.portal.kernel.util.OrderByComparator<BillingPolicy> orderByComparator);


    /**
     * Returns the last billing policy in the ordered set where taxPolicyIndex = &#63;.
     *
     * @param taxPolicyIndex the tax policy index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching billing policy
     * @throws NoSuchBillingPolicyException if a matching billing policy could not be
     *             found
     */
    public BillingPolicy findBytaxTypeIndex_Last(int taxPolicyIndex,
            com.liferay.portal.kernel.util.OrderByComparator<BillingPolicy> orderByComparator) throws NoSuchBillingPolicyException;


    /**
     * Returns the last billing policy in the ordered set where taxPolicyIndex = &#63;.
     *
     * @param taxPolicyIndex the tax policy index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching billing policy, or <code>null</code> if a matching
     *         billing policy could not be found
     */
    public BillingPolicy fetchBytaxTypeIndex_Last(int taxPolicyIndex,
            com.liferay.portal.kernel.util.OrderByComparator<BillingPolicy> orderByComparator);


    /**
     * Returns the billing policies before and after the current billing policy in the
     * ordered set where taxPolicyIndex = &#63;.
     *
     * @param billingPolicyIndex the primary key of the current billing policy
     * @param taxPolicyIndex the tax policy index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next billing policy
     * @throws NoSuchBillingPolicyException if a billing policy with the primary key could
     *             not be found
     */
    public BillingPolicy[] findBytaxTypeIndex_PrevAndNext(long billingPolicyIndex, int taxPolicyIndex,
            com.liferay.portal.kernel.util.OrderByComparator<BillingPolicy> orderByComparator) throws NoSuchBillingPolicyException;


    /**
     * Removes all the billing policies where taxPolicyIndex = &#63; from the database.
     *
     * @param taxPolicyIndex the tax policy index
     */
    public void removeBytaxTypeIndex(int taxPolicyIndex);


    /**
     * Returns the number of billing policies where taxPolicyIndex = &#63;.
     *
     * @param taxPolicyIndex the tax policy index
     * @return the number of matching billing policies
     */
    public int countBytaxTypeIndex(int taxPolicyIndex);


    /**
     * Returns the billing policy where billingPolicyName = &#63; or throws a
     * <code>NoSuchBillingPolicyException</code> if it could not be found.
     *
     * @param billingPolicyName the billing policy name
     * @return the matching billing policy
     * @throws NoSuchBillingPolicyException if a matching billing policy could not be
     *             found
     */
    public BillingPolicy findByBillingPolicyName(String billingPolicyName) throws NoSuchBillingPolicyException;


    /**
     * Returns the billing policy where billingPolicyName = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param billingPolicyName the billing policy name
     * @return the matching billing policy, or <code>null</code> if a matching billing
     *         policy could not be found
     */
    public BillingPolicy fetchByBillingPolicyName(String billingPolicyName);


    /**
     * Returns the billing policy where billingPolicyName = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param billingPolicyName the billing policy name
     * @param useFinderCache whether to use the finder cache
     * @return the matching billing policy, or <code>null</code> if a matching billing
     *         policy could not be found
     */
    public BillingPolicy fetchByBillingPolicyName(String billingPolicyName, boolean useFinderCache);


    /**
     * Removes the billing policy where billingPolicyName = &#63; from the database.
     *
     * @param billingPolicyName the billing policy name
     * @return the billing policy that was removed
     */
    public BillingPolicy removeByBillingPolicyName(String billingPolicyName) throws NoSuchBillingPolicyException;


    /**
     * Returns the number of billing policies where billingPolicyName = &#63;.
     *
     * @param billingPolicyName the billing policy name
     * @return the number of matching billing policies
     */
    public int countByBillingPolicyName(String billingPolicyName);


    /**
     * Caches the billing policy in the entity cache if it is enabled.
     *
     * @param billingPolicy the billing policy
     */
    public void cacheResult(BillingPolicy billingPolicy);


    /**
     * Caches the billing policies in the entity cache if it is enabled.
     *
     * @param billingPolicies the billing policies
     */
    public void cacheResult(java.util.List<BillingPolicy> billingPolicies);


    /**
     * Creates a new billing policy with the primary key. Does not add the billing policy
     * to the database.
     *
     * @param billingPolicyIndex the primary key for the new billing policy
     * @return the new billing policy
     */
    public BillingPolicy create(long billingPolicyIndex);


    /**
     * Removes the billing policy with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param billingPolicyIndex the primary key of the billing policy
     * @return the billing policy that was removed
     * @throws NoSuchBillingPolicyException if a billing policy with the primary key could
     *             not be found
     */
    public BillingPolicy remove(long billingPolicyIndex) throws NoSuchBillingPolicyException;


    public BillingPolicy updateImpl(BillingPolicy billingPolicy);


    /**
     * Returns the billing policy with the primary key or throws a
     * <code>NoSuchBillingPolicyException</code> if it could not be found.
     *
     * @param billingPolicyIndex the primary key of the billing policy
     * @return the billing policy
     * @throws NoSuchBillingPolicyException if a billing policy with the primary key could
     *             not be found
     */
    public BillingPolicy findByPrimaryKey(long billingPolicyIndex) throws NoSuchBillingPolicyException;


    /**
     * Returns the billing policy with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param billingPolicyIndex the primary key of the billing policy
     * @return the billing policy, or <code>null</code> if a billing policy with the
     *         primary key could not be found
     */
    public BillingPolicy fetchByPrimaryKey(long billingPolicyIndex);


    /**
     * Returns all the billing policies.
     *
     * @return the billing policies
     */
    public java.util.List<BillingPolicy> findAll();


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
    public java.util.List<BillingPolicy> findAll(int start, int end);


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
    public java.util.List<BillingPolicy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillingPolicy> orderByComparator);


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
    public java.util.List<BillingPolicy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillingPolicy> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the billing policies from the database.
     */
    public void removeAll();


    /**
     * Returns the number of billing policies.
     *
     * @return the number of billing policies
     */
    public int countAll();
}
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

import com.alepo.se.crm.pc.exception.NoSuchCreditTransferPolicyException;
import com.alepo.se.crm.pc.model.CreditTransferPolicy;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the credit transfer policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferPolicyUtil
 * @generated
 */
@ProviderType
public interface CreditTransferPolicyPersistence extends BasePersistence<CreditTransferPolicy>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * CreditTransferPolicyUtil} to access the credit transfer policy persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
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
    public CreditTransferPolicy findByGifterAndGifteePlan(String allowedPlanIndex, String destPlanIndex, long companyId)
            throws NoSuchCreditTransferPolicyException;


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
    public CreditTransferPolicy fetchByGifterAndGifteePlan(String allowedPlanIndex, String destPlanIndex, long companyId);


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
    public CreditTransferPolicy fetchByGifterAndGifteePlan(String allowedPlanIndex, String destPlanIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the credit transfer policy where allowedPlanIndex = &#63; and destPlanIndex
     * = &#63; and companyId = &#63; from the database.
     *
     * @param allowedPlanIndex the allowed plan index
     * @param destPlanIndex the dest plan index
     * @param companyId the company ID
     * @return the credit transfer policy that was removed
     */
    public CreditTransferPolicy removeByGifterAndGifteePlan(String allowedPlanIndex, String destPlanIndex, long companyId)
            throws NoSuchCreditTransferPolicyException;


    /**
     * Returns the number of credit transfer policies where allowedPlanIndex = &#63; and
     * destPlanIndex = &#63; and companyId = &#63;.
     *
     * @param allowedPlanIndex the allowed plan index
     * @param destPlanIndex the dest plan index
     * @param companyId the company ID
     * @return the number of matching credit transfer policies
     */
    public int countByGifterAndGifteePlan(String allowedPlanIndex, String destPlanIndex, long companyId);


    /**
     * Returns all the credit transfer policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching credit transfer policies
     */
    public java.util.List<CreditTransferPolicy> findByCompanyId(long companyId);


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
    public java.util.List<CreditTransferPolicy> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<CreditTransferPolicy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferPolicy> orderByComparator);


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
    public java.util.List<CreditTransferPolicy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferPolicy> orderByComparator, boolean useFinderCache);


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
    public CreditTransferPolicy findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferPolicy> orderByComparator) throws NoSuchCreditTransferPolicyException;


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
    public CreditTransferPolicy fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferPolicy> orderByComparator);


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
    public CreditTransferPolicy findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferPolicy> orderByComparator) throws NoSuchCreditTransferPolicyException;


    /**
     * Returns the last credit transfer policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching credit transfer policy, or <code>null</code> if a
     *         matching credit transfer policy could not be found
     */
    public CreditTransferPolicy fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferPolicy> orderByComparator);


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
    public CreditTransferPolicy[] findByCompanyId_PrevAndNext(long creditTransferPolicyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferPolicy> orderByComparator) throws NoSuchCreditTransferPolicyException;


    /**
     * Removes all the credit transfer policies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of credit transfer policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching credit transfer policies
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the credit transfer policy in the entity cache if it is enabled.
     *
     * @param creditTransferPolicy the credit transfer policy
     */
    public void cacheResult(CreditTransferPolicy creditTransferPolicy);


    /**
     * Caches the credit transfer policies in the entity cache if it is enabled.
     *
     * @param creditTransferPolicies the credit transfer policies
     */
    public void cacheResult(java.util.List<CreditTransferPolicy> creditTransferPolicies);


    /**
     * Creates a new credit transfer policy with the primary key. Does not add the credit
     * transfer policy to the database.
     *
     * @param creditTransferPolicyIndex the primary key for the new credit transfer policy
     * @return the new credit transfer policy
     */
    public CreditTransferPolicy create(long creditTransferPolicyIndex);


    /**
     * Removes the credit transfer policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param creditTransferPolicyIndex the primary key of the credit transfer policy
     * @return the credit transfer policy that was removed
     * @throws NoSuchCreditTransferPolicyException if a credit transfer policy with the
     *             primary key could not be found
     */
    public CreditTransferPolicy remove(long creditTransferPolicyIndex) throws NoSuchCreditTransferPolicyException;


    public CreditTransferPolicy updateImpl(CreditTransferPolicy creditTransferPolicy);


    /**
     * Returns the credit transfer policy with the primary key or throws a
     * <code>NoSuchCreditTransferPolicyException</code> if it could not be found.
     *
     * @param creditTransferPolicyIndex the primary key of the credit transfer policy
     * @return the credit transfer policy
     * @throws NoSuchCreditTransferPolicyException if a credit transfer policy with the
     *             primary key could not be found
     */
    public CreditTransferPolicy findByPrimaryKey(long creditTransferPolicyIndex) throws NoSuchCreditTransferPolicyException;


    /**
     * Returns the credit transfer policy with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param creditTransferPolicyIndex the primary key of the credit transfer policy
     * @return the credit transfer policy, or <code>null</code> if a credit transfer
     *         policy with the primary key could not be found
     */
    public CreditTransferPolicy fetchByPrimaryKey(long creditTransferPolicyIndex);


    /**
     * Returns all the credit transfer policies.
     *
     * @return the credit transfer policies
     */
    public java.util.List<CreditTransferPolicy> findAll();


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
    public java.util.List<CreditTransferPolicy> findAll(int start, int end);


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
    public java.util.List<CreditTransferPolicy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferPolicy> orderByComparator);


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
    public java.util.List<CreditTransferPolicy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferPolicy> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the credit transfer policies from the database.
     */
    public void removeAll();


    /**
     * Returns the number of credit transfer policies.
     *
     * @return the number of credit transfer policies
     */
    public int countAll();
}
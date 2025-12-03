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

import com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyException;
import com.alepo.se.crm.pc.model.PaymentPromotionPolicy;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the payment promotion policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PaymentPromotionPolicyUtil
 * @generated
 */
@ProviderType
public interface PaymentPromotionPolicyPersistence extends BasePersistence<PaymentPromotionPolicy>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PaymentPromotionPolicyUtil} to access the payment promotion policy persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns the payment promotion policy where paymentMethod = &#63; and companyId =
     * &#63; or throws a <code>NoSuchPaymentPromotionPolicyException</code> if it could
     * not be found.
     *
     * @param paymentMethod the payment method
     * @param companyId the company ID
     * @return the matching payment promotion policy
     * @throws NoSuchPaymentPromotionPolicyException if a matching payment promotion
     *             policy could not be found
     */
    public PaymentPromotionPolicy findByPaymentMethod(long paymentMethod, long companyId) throws NoSuchPaymentPromotionPolicyException;


    /**
     * Returns the payment promotion policy where paymentMethod = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param paymentMethod the payment method
     * @param companyId the company ID
     * @return the matching payment promotion policy, or <code>null</code> if a matching
     *         payment promotion policy could not be found
     */
    public PaymentPromotionPolicy fetchByPaymentMethod(long paymentMethod, long companyId);


    /**
     * Returns the payment promotion policy where paymentMethod = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param paymentMethod the payment method
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching payment promotion policy, or <code>null</code> if a matching
     *         payment promotion policy could not be found
     */
    public PaymentPromotionPolicy fetchByPaymentMethod(long paymentMethod, long companyId, boolean useFinderCache);


    /**
     * Removes the payment promotion policy where paymentMethod = &#63; and companyId =
     * &#63; from the database.
     *
     * @param paymentMethod the payment method
     * @param companyId the company ID
     * @return the payment promotion policy that was removed
     */
    public PaymentPromotionPolicy removeByPaymentMethod(long paymentMethod, long companyId) throws NoSuchPaymentPromotionPolicyException;


    /**
     * Returns the number of payment promotion policies where paymentMethod = &#63; and
     * companyId = &#63;.
     *
     * @param paymentMethod the payment method
     * @param companyId the company ID
     * @return the number of matching payment promotion policies
     */
    public int countByPaymentMethod(long paymentMethod, long companyId);


    /**
     * Returns all the payment promotion policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching payment promotion policies
     */
    public java.util.List<PaymentPromotionPolicy> findByCompanyId(long companyId);


    /**
     * Returns a range of all the payment promotion policies where companyId = &#63;.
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
     * <code>PaymentPromotionPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policies
     * @param end the upper bound of the range of payment promotion policies (not
     *            inclusive)
     * @return the range of matching payment promotion policies
     */
    public java.util.List<PaymentPromotionPolicy> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the payment promotion policies where companyId =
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
     * <code>PaymentPromotionPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policies
     * @param end the upper bound of the range of payment promotion policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching payment promotion policies
     */
    public java.util.List<PaymentPromotionPolicy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicy> orderByComparator);


    /**
     * Returns an ordered range of all the payment promotion policies where companyId =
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
     * <code>PaymentPromotionPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policies
     * @param end the upper bound of the range of payment promotion policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching payment promotion policies
     */
    public java.util.List<PaymentPromotionPolicy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first payment promotion policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment promotion policy
     * @throws NoSuchPaymentPromotionPolicyException if a matching payment promotion
     *             policy could not be found
     */
    public PaymentPromotionPolicy findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicy> orderByComparator) throws NoSuchPaymentPromotionPolicyException;


    /**
     * Returns the first payment promotion policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment promotion policy, or <code>null</code> if a
     *         matching payment promotion policy could not be found
     */
    public PaymentPromotionPolicy fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicy> orderByComparator);


    /**
     * Returns the last payment promotion policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment promotion policy
     * @throws NoSuchPaymentPromotionPolicyException if a matching payment promotion
     *             policy could not be found
     */
    public PaymentPromotionPolicy findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicy> orderByComparator) throws NoSuchPaymentPromotionPolicyException;


    /**
     * Returns the last payment promotion policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment promotion policy, or <code>null</code> if a
     *         matching payment promotion policy could not be found
     */
    public PaymentPromotionPolicy fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicy> orderByComparator);


    /**
     * Returns the payment promotion policies before and after the current payment
     * promotion policy in the ordered set where companyId = &#63;.
     *
     * @param promotionIndex the primary key of the current payment promotion policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payment promotion policy
     * @throws NoSuchPaymentPromotionPolicyException if a payment promotion policy with
     *             the primary key could not be found
     */
    public PaymentPromotionPolicy[] findByCompanyId_PrevAndNext(long promotionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicy> orderByComparator) throws NoSuchPaymentPromotionPolicyException;


    /**
     * Removes all the payment promotion policies where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of payment promotion policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching payment promotion policies
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the payment promotion policy in the entity cache if it is enabled.
     *
     * @param paymentPromotionPolicy the payment promotion policy
     */
    public void cacheResult(PaymentPromotionPolicy paymentPromotionPolicy);


    /**
     * Caches the payment promotion policies in the entity cache if it is enabled.
     *
     * @param paymentPromotionPolicies the payment promotion policies
     */
    public void cacheResult(java.util.List<PaymentPromotionPolicy> paymentPromotionPolicies);


    /**
     * Creates a new payment promotion policy with the primary key. Does not add the
     * payment promotion policy to the database.
     *
     * @param promotionIndex the primary key for the new payment promotion policy
     * @return the new payment promotion policy
     */
    public PaymentPromotionPolicy create(long promotionIndex);


    /**
     * Removes the payment promotion policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param promotionIndex the primary key of the payment promotion policy
     * @return the payment promotion policy that was removed
     * @throws NoSuchPaymentPromotionPolicyException if a payment promotion policy with
     *             the primary key could not be found
     */
    public PaymentPromotionPolicy remove(long promotionIndex) throws NoSuchPaymentPromotionPolicyException;


    public PaymentPromotionPolicy updateImpl(PaymentPromotionPolicy paymentPromotionPolicy);


    /**
     * Returns the payment promotion policy with the primary key or throws a
     * <code>NoSuchPaymentPromotionPolicyException</code> if it could not be found.
     *
     * @param promotionIndex the primary key of the payment promotion policy
     * @return the payment promotion policy
     * @throws NoSuchPaymentPromotionPolicyException if a payment promotion policy with
     *             the primary key could not be found
     */
    public PaymentPromotionPolicy findByPrimaryKey(long promotionIndex) throws NoSuchPaymentPromotionPolicyException;


    /**
     * Returns the payment promotion policy with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param promotionIndex the primary key of the payment promotion policy
     * @return the payment promotion policy, or <code>null</code> if a payment promotion
     *         policy with the primary key could not be found
     */
    public PaymentPromotionPolicy fetchByPrimaryKey(long promotionIndex);


    /**
     * Returns all the payment promotion policies.
     *
     * @return the payment promotion policies
     */
    public java.util.List<PaymentPromotionPolicy> findAll();


    /**
     * Returns a range of all the payment promotion policies.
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
     * <code>PaymentPromotionPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment promotion policies
     * @param end the upper bound of the range of payment promotion policies (not
     *            inclusive)
     * @return the range of payment promotion policies
     */
    public java.util.List<PaymentPromotionPolicy> findAll(int start, int end);


    /**
     * Returns an ordered range of all the payment promotion policies.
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
     * <code>PaymentPromotionPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment promotion policies
     * @param end the upper bound of the range of payment promotion policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of payment promotion policies
     */
    public java.util.List<PaymentPromotionPolicy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicy> orderByComparator);


    /**
     * Returns an ordered range of all the payment promotion policies.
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
     * <code>PaymentPromotionPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment promotion policies
     * @param end the upper bound of the range of payment promotion policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of payment promotion policies
     */
    public java.util.List<PaymentPromotionPolicy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicy> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the payment promotion policies from the database.
     */
    public void removeAll();


    /**
     * Returns the number of payment promotion policies.
     *
     * @return the number of payment promotion policies
     */
    public int countAll();
}
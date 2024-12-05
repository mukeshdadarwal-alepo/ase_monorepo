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

import com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyDetailException;
import com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the payment promotion policy detail service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PaymentPromotionPolicyDetailUtil
 * @generated
 */
@ProviderType
public interface PaymentPromotionPolicyDetailPersistence extends BasePersistence<PaymentPromotionPolicyDetail>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PaymentPromotionPolicyDetailUtil} to access the payment promotion policy detail
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this interface.
     */
    /**
     * Returns all the payment promotion policy details where promotionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @return the matching payment promotion policy details
     */
    public java.util.List<PaymentPromotionPolicyDetail> findByPromotionIndex(long promotionIndex, long companyId);


    /**
     * Returns a range of all the payment promotion policy details where promotionIndex =
     * &#63; and companyId = &#63;.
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
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @return the range of matching payment promotion policy details
     */
    public java.util.List<PaymentPromotionPolicyDetail> findByPromotionIndex(long promotionIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the payment promotion policy details where
     * promotionIndex = &#63; and companyId = &#63;.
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
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching payment promotion policy details
     */
    public java.util.List<PaymentPromotionPolicyDetail> findByPromotionIndex(long promotionIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator);


    /**
     * Returns an ordered range of all the payment promotion policy details where
     * promotionIndex = &#63; and companyId = &#63;.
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
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching payment promotion policy details
     */
    public java.util.List<PaymentPromotionPolicyDetail> findByPromotionIndex(long promotionIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first payment promotion policy detail in the ordered set where
     * promotionIndex = &#63; and companyId = &#63;.
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a matching payment promotion
     *             policy detail could not be found
     */
    public PaymentPromotionPolicyDetail findByPromotionIndex_First(long promotionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
            throws NoSuchPaymentPromotionPolicyDetailException;


    /**
     * Returns the first payment promotion policy detail in the ordered set where
     * promotionIndex = &#63; and companyId = &#63;.
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment promotion policy detail, or <code>null</code> if
     *         a matching payment promotion policy detail could not be found
     */
    public PaymentPromotionPolicyDetail fetchByPromotionIndex_First(long promotionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator);


    /**
     * Returns the last payment promotion policy detail in the ordered set where
     * promotionIndex = &#63; and companyId = &#63;.
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a matching payment promotion
     *             policy detail could not be found
     */
    public PaymentPromotionPolicyDetail findByPromotionIndex_Last(long promotionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
            throws NoSuchPaymentPromotionPolicyDetailException;


    /**
     * Returns the last payment promotion policy detail in the ordered set where
     * promotionIndex = &#63; and companyId = &#63;.
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment promotion policy detail, or <code>null</code> if
     *         a matching payment promotion policy detail could not be found
     */
    public PaymentPromotionPolicyDetail fetchByPromotionIndex_Last(long promotionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator);


    /**
     * Returns the payment promotion policy details before and after the current payment
     * promotion policy detail in the ordered set where promotionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param promotionDetailIndex the primary key of the current payment promotion policy
     *            detail
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a payment promotion policy
     *             detail with the primary key could not be found
     */
    public PaymentPromotionPolicyDetail[] findByPromotionIndex_PrevAndNext(long promotionDetailIndex, long promotionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
            throws NoSuchPaymentPromotionPolicyDetailException;


    /**
     * Removes all the payment promotion policy details where promotionIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     */
    public void removeByPromotionIndex(long promotionIndex, long companyId);


    /**
     * Returns the number of payment promotion policy details where promotionIndex = &#63;
     * and companyId = &#63;.
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @return the number of matching payment promotion policy details
     */
    public int countByPromotionIndex(long promotionIndex, long companyId);


    /**
     * Returns the payment promotion policy detail where promotionDetailIndex = &#63; and
     * promotionIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchPaymentPromotionPolicyDetailException</code> if it could not be found.
     *
     * @param promotionDetailIndex the promotion detail index
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @return the matching payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a matching payment promotion
     *             policy detail could not be found
     */
    public PaymentPromotionPolicyDetail findByPromotionAndDetail(long promotionDetailIndex, long promotionIndex, long companyId)
            throws NoSuchPaymentPromotionPolicyDetailException;


    /**
     * Returns the payment promotion policy detail where promotionDetailIndex = &#63; and
     * promotionIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param promotionDetailIndex the promotion detail index
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @return the matching payment promotion policy detail, or <code>null</code> if a
     *         matching payment promotion policy detail could not be found
     */
    public PaymentPromotionPolicyDetail fetchByPromotionAndDetail(long promotionDetailIndex, long promotionIndex, long companyId);


    /**
     * Returns the payment promotion policy detail where promotionDetailIndex = &#63; and
     * promotionIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param promotionDetailIndex the promotion detail index
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching payment promotion policy detail, or <code>null</code> if a
     *         matching payment promotion policy detail could not be found
     */
    public PaymentPromotionPolicyDetail fetchByPromotionAndDetail(long promotionDetailIndex, long promotionIndex, long companyId,
            boolean useFinderCache);


    /**
     * Removes the payment promotion policy detail where promotionDetailIndex = &#63; and
     * promotionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param promotionDetailIndex the promotion detail index
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @return the payment promotion policy detail that was removed
     */
    public PaymentPromotionPolicyDetail removeByPromotionAndDetail(long promotionDetailIndex, long promotionIndex, long companyId)
            throws NoSuchPaymentPromotionPolicyDetailException;


    /**
     * Returns the number of payment promotion policy details where promotionDetailIndex =
     * &#63; and promotionIndex = &#63; and companyId = &#63;.
     *
     * @param promotionDetailIndex the promotion detail index
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @return the number of matching payment promotion policy details
     */
    public int countByPromotionAndDetail(long promotionDetailIndex, long promotionIndex, long companyId);


    /**
     * Returns all the payment promotion policy details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching payment promotion policy details
     */
    public java.util.List<PaymentPromotionPolicyDetail> findByCompanyId(long companyId);


    /**
     * Returns a range of all the payment promotion policy details where companyId =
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
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @return the range of matching payment promotion policy details
     */
    public java.util.List<PaymentPromotionPolicyDetail> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the payment promotion policy details where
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
     * include the default ORDER BY logic from
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching payment promotion policy details
     */
    public java.util.List<PaymentPromotionPolicyDetail> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator);


    /**
     * Returns an ordered range of all the payment promotion policy details where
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
     * include the default ORDER BY logic from
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching payment promotion policy details
     */
    public java.util.List<PaymentPromotionPolicyDetail> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first payment promotion policy detail in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a matching payment promotion
     *             policy detail could not be found
     */
    public PaymentPromotionPolicyDetail findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
            throws NoSuchPaymentPromotionPolicyDetailException;


    /**
     * Returns the first payment promotion policy detail in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment promotion policy detail, or <code>null</code> if
     *         a matching payment promotion policy detail could not be found
     */
    public PaymentPromotionPolicyDetail fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator);


    /**
     * Returns the last payment promotion policy detail in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a matching payment promotion
     *             policy detail could not be found
     */
    public PaymentPromotionPolicyDetail findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
            throws NoSuchPaymentPromotionPolicyDetailException;


    /**
     * Returns the last payment promotion policy detail in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment promotion policy detail, or <code>null</code> if
     *         a matching payment promotion policy detail could not be found
     */
    public PaymentPromotionPolicyDetail fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator);


    /**
     * Returns the payment promotion policy details before and after the current payment
     * promotion policy detail in the ordered set where companyId = &#63;.
     *
     * @param promotionDetailIndex the primary key of the current payment promotion policy
     *            detail
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a payment promotion policy
     *             detail with the primary key could not be found
     */
    public PaymentPromotionPolicyDetail[] findByCompanyId_PrevAndNext(long promotionDetailIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
            throws NoSuchPaymentPromotionPolicyDetailException;


    /**
     * Removes all the payment promotion policy details where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of payment promotion policy details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching payment promotion policy details
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the payment promotion policy detail in the entity cache if it is enabled.
     *
     * @param paymentPromotionPolicyDetail the payment promotion policy detail
     */
    public void cacheResult(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail);


    /**
     * Caches the payment promotion policy details in the entity cache if it is enabled.
     *
     * @param paymentPromotionPolicyDetails the payment promotion policy details
     */
    public void cacheResult(java.util.List<PaymentPromotionPolicyDetail> paymentPromotionPolicyDetails);


    /**
     * Creates a new payment promotion policy detail with the primary key. Does not add
     * the payment promotion policy detail to the database.
     *
     * @param promotionDetailIndex the primary key for the new payment promotion policy
     *            detail
     * @return the new payment promotion policy detail
     */
    public PaymentPromotionPolicyDetail create(long promotionDetailIndex);


    /**
     * Removes the payment promotion policy detail with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param promotionDetailIndex the primary key of the payment promotion policy detail
     * @return the payment promotion policy detail that was removed
     * @throws NoSuchPaymentPromotionPolicyDetailException if a payment promotion policy
     *             detail with the primary key could not be found
     */
    public PaymentPromotionPolicyDetail remove(long promotionDetailIndex) throws NoSuchPaymentPromotionPolicyDetailException;


    public PaymentPromotionPolicyDetail updateImpl(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail);


    /**
     * Returns the payment promotion policy detail with the primary key or throws a
     * <code>NoSuchPaymentPromotionPolicyDetailException</code> if it could not be found.
     *
     * @param promotionDetailIndex the primary key of the payment promotion policy detail
     * @return the payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a payment promotion policy
     *             detail with the primary key could not be found
     */
    public PaymentPromotionPolicyDetail findByPrimaryKey(long promotionDetailIndex) throws NoSuchPaymentPromotionPolicyDetailException;


    /**
     * Returns the payment promotion policy detail with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param promotionDetailIndex the primary key of the payment promotion policy detail
     * @return the payment promotion policy detail, or <code>null</code> if a payment
     *         promotion policy detail with the primary key could not be found
     */
    public PaymentPromotionPolicyDetail fetchByPrimaryKey(long promotionDetailIndex);


    /**
     * Returns all the payment promotion policy details.
     *
     * @return the payment promotion policy details
     */
    public java.util.List<PaymentPromotionPolicyDetail> findAll();


    /**
     * Returns a range of all the payment promotion policy details.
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
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @return the range of payment promotion policy details
     */
    public java.util.List<PaymentPromotionPolicyDetail> findAll(int start, int end);


    /**
     * Returns an ordered range of all the payment promotion policy details.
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
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of payment promotion policy details
     */
    public java.util.List<PaymentPromotionPolicyDetail> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator);


    /**
     * Returns an ordered range of all the payment promotion policy details.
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
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of payment promotion policy details
     */
    public java.util.List<PaymentPromotionPolicyDetail> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the payment promotion policy details from the database.
     */
    public void removeAll();


    /**
     * Returns the number of payment promotion policy details.
     *
     * @return the number of payment promotion policy details
     */
    public int countAll();
}
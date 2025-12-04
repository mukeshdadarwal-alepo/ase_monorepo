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
package com.alepo.se.crm.billing.service.persistence;

import com.alepo.se.crm.billing.exception.NoSuchPaymentAllocationException;
import com.alepo.se.crm.billing.model.PaymentAllocation;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the payment allocation service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PaymentAllocationUtil
 * @generated
 */
@ProviderType
public interface PaymentAllocationPersistence extends BasePersistence<PaymentAllocation>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PaymentAllocationUtil} to access the payment allocation persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the payment allocations where paymentIndex = &#63; and companyId =
     * &#63;.
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @return the matching payment allocations
     */
    public java.util.List<PaymentAllocation> findByAllocatedPaymentDetails(long paymentIndex, long companyId);


    /**
     * Returns a range of all the payment allocations where paymentIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PaymentAllocationModelImpl</code>.
     * </p>
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment allocations
     * @param end the upper bound of the range of payment allocations (not inclusive)
     * @return the range of matching payment allocations
     */
    public java.util.List<PaymentAllocation> findByAllocatedPaymentDetails(long paymentIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the payment allocations where paymentIndex = &#63;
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
     * include the default ORDER BY logic from <code>PaymentAllocationModelImpl</code>.
     * </p>
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment allocations
     * @param end the upper bound of the range of payment allocations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching payment allocations
     */
    public java.util.List<PaymentAllocation> findByAllocatedPaymentDetails(long paymentIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentAllocation> orderByComparator);


    /**
     * Returns an ordered range of all the payment allocations where paymentIndex = &#63;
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
     * include the default ORDER BY logic from <code>PaymentAllocationModelImpl</code>.
     * </p>
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment allocations
     * @param end the upper bound of the range of payment allocations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching payment allocations
     */
    public java.util.List<PaymentAllocation> findByAllocatedPaymentDetails(long paymentIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentAllocation> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first payment allocation in the ordered set where paymentIndex = &#63;
     * and companyId = &#63;.
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment allocation
     * @throws NoSuchPaymentAllocationException if a matching payment allocation could not
     *             be found
     */
    public PaymentAllocation findByAllocatedPaymentDetails_First(long paymentIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentAllocation> orderByComparator) throws NoSuchPaymentAllocationException;


    /**
     * Returns the first payment allocation in the ordered set where paymentIndex = &#63;
     * and companyId = &#63;.
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment allocation, or <code>null</code> if a matching
     *         payment allocation could not be found
     */
    public PaymentAllocation fetchByAllocatedPaymentDetails_First(long paymentIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentAllocation> orderByComparator);


    /**
     * Returns the last payment allocation in the ordered set where paymentIndex = &#63;
     * and companyId = &#63;.
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment allocation
     * @throws NoSuchPaymentAllocationException if a matching payment allocation could not
     *             be found
     */
    public PaymentAllocation findByAllocatedPaymentDetails_Last(long paymentIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentAllocation> orderByComparator) throws NoSuchPaymentAllocationException;


    /**
     * Returns the last payment allocation in the ordered set where paymentIndex = &#63;
     * and companyId = &#63;.
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment allocation, or <code>null</code> if a matching
     *         payment allocation could not be found
     */
    public PaymentAllocation fetchByAllocatedPaymentDetails_Last(long paymentIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentAllocation> orderByComparator);


    /**
     * Returns the payment allocations before and after the current payment allocation in
     * the ordered set where paymentIndex = &#63; and companyId = &#63;.
     *
     * @param paymentAllocationIndex the primary key of the current payment allocation
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payment allocation
     * @throws NoSuchPaymentAllocationException if a payment allocation with the primary
     *             key could not be found
     */
    public PaymentAllocation[] findByAllocatedPaymentDetails_PrevAndNext(long paymentAllocationIndex, long paymentIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentAllocation> orderByComparator) throws NoSuchPaymentAllocationException;


    /**
     * Removes all the payment allocations where paymentIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     */
    public void removeByAllocatedPaymentDetails(long paymentIndex, long companyId);


    /**
     * Returns the number of payment allocations where paymentIndex = &#63; and companyId
     * = &#63;.
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @return the number of matching payment allocations
     */
    public int countByAllocatedPaymentDetails(long paymentIndex, long companyId);


    /**
     * Returns all the payment allocations where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching payment allocations
     */
    public java.util.List<PaymentAllocation> findByCompanyId(long companyId);


    /**
     * Returns a range of all the payment allocations where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentAllocationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment allocations
     * @param end the upper bound of the range of payment allocations (not inclusive)
     * @return the range of matching payment allocations
     */
    public java.util.List<PaymentAllocation> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the payment allocations where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentAllocationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment allocations
     * @param end the upper bound of the range of payment allocations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching payment allocations
     */
    public java.util.List<PaymentAllocation> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentAllocation> orderByComparator);


    /**
     * Returns an ordered range of all the payment allocations where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentAllocationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment allocations
     * @param end the upper bound of the range of payment allocations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching payment allocations
     */
    public java.util.List<PaymentAllocation> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentAllocation> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first payment allocation in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment allocation
     * @throws NoSuchPaymentAllocationException if a matching payment allocation could not
     *             be found
     */
    public PaymentAllocation findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentAllocation> orderByComparator) throws NoSuchPaymentAllocationException;


    /**
     * Returns the first payment allocation in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment allocation, or <code>null</code> if a matching
     *         payment allocation could not be found
     */
    public PaymentAllocation fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentAllocation> orderByComparator);


    /**
     * Returns the last payment allocation in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment allocation
     * @throws NoSuchPaymentAllocationException if a matching payment allocation could not
     *             be found
     */
    public PaymentAllocation findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentAllocation> orderByComparator) throws NoSuchPaymentAllocationException;


    /**
     * Returns the last payment allocation in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment allocation, or <code>null</code> if a matching
     *         payment allocation could not be found
     */
    public PaymentAllocation fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentAllocation> orderByComparator);


    /**
     * Returns the payment allocations before and after the current payment allocation in
     * the ordered set where companyId = &#63;.
     *
     * @param paymentAllocationIndex the primary key of the current payment allocation
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payment allocation
     * @throws NoSuchPaymentAllocationException if a payment allocation with the primary
     *             key could not be found
     */
    public PaymentAllocation[] findByCompanyId_PrevAndNext(long paymentAllocationIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentAllocation> orderByComparator) throws NoSuchPaymentAllocationException;


    /**
     * Removes all the payment allocations where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of payment allocations where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching payment allocations
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the payment allocation in the entity cache if it is enabled.
     *
     * @param paymentAllocation the payment allocation
     */
    public void cacheResult(PaymentAllocation paymentAllocation);


    /**
     * Caches the payment allocations in the entity cache if it is enabled.
     *
     * @param paymentAllocations the payment allocations
     */
    public void cacheResult(java.util.List<PaymentAllocation> paymentAllocations);


    /**
     * Creates a new payment allocation with the primary key. Does not add the payment
     * allocation to the database.
     *
     * @param paymentAllocationIndex the primary key for the new payment allocation
     * @return the new payment allocation
     */
    public PaymentAllocation create(long paymentAllocationIndex);


    /**
     * Removes the payment allocation with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param paymentAllocationIndex the primary key of the payment allocation
     * @return the payment allocation that was removed
     * @throws NoSuchPaymentAllocationException if a payment allocation with the primary
     *             key could not be found
     */
    public PaymentAllocation remove(long paymentAllocationIndex) throws NoSuchPaymentAllocationException;


    public PaymentAllocation updateImpl(PaymentAllocation paymentAllocation);


    /**
     * Returns the payment allocation with the primary key or throws a
     * <code>NoSuchPaymentAllocationException</code> if it could not be found.
     *
     * @param paymentAllocationIndex the primary key of the payment allocation
     * @return the payment allocation
     * @throws NoSuchPaymentAllocationException if a payment allocation with the primary
     *             key could not be found
     */
    public PaymentAllocation findByPrimaryKey(long paymentAllocationIndex) throws NoSuchPaymentAllocationException;


    /**
     * Returns the payment allocation with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param paymentAllocationIndex the primary key of the payment allocation
     * @return the payment allocation, or <code>null</code> if a payment allocation with
     *         the primary key could not be found
     */
    public PaymentAllocation fetchByPrimaryKey(long paymentAllocationIndex);


    /**
     * Returns all the payment allocations.
     *
     * @return the payment allocations
     */
    public java.util.List<PaymentAllocation> findAll();


    /**
     * Returns a range of all the payment allocations.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentAllocationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment allocations
     * @param end the upper bound of the range of payment allocations (not inclusive)
     * @return the range of payment allocations
     */
    public java.util.List<PaymentAllocation> findAll(int start, int end);


    /**
     * Returns an ordered range of all the payment allocations.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentAllocationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment allocations
     * @param end the upper bound of the range of payment allocations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of payment allocations
     */
    public java.util.List<PaymentAllocation> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentAllocation> orderByComparator);


    /**
     * Returns an ordered range of all the payment allocations.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentAllocationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment allocations
     * @param end the upper bound of the range of payment allocations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of payment allocations
     */
    public java.util.List<PaymentAllocation> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PaymentAllocation> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the payment allocations from the database.
     */
    public void removeAll();


    /**
     * Returns the number of payment allocations.
     *
     * @return the number of payment allocations
     */
    public int countAll();
}
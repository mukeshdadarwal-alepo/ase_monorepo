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

import com.alepo.se.crm.billing.model.PaymentAllocation;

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
 * The persistence utility for the payment allocation service. This utility wraps
 * <code>com.alepo.se.crm.billing.service.persistence.impl.PaymentAllocationPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PaymentAllocationPersistence
 * @generated
 */
public class PaymentAllocationUtil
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
    public static void clearCache(PaymentAllocation paymentAllocation)
    {
        getPersistence().clearCache(paymentAllocation);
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
    public static Map<Serializable, PaymentAllocation> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<PaymentAllocation> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<PaymentAllocation> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<PaymentAllocation> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<PaymentAllocation> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static PaymentAllocation update(PaymentAllocation paymentAllocation)
    {
        return getPersistence().update(paymentAllocation);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static PaymentAllocation update(PaymentAllocation paymentAllocation, ServiceContext serviceContext)
    {
        return getPersistence().update(paymentAllocation, serviceContext);
    }


    /**
     * Returns all the payment allocations where paymentIndex = &#63; and companyId =
     * &#63;.
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @return the matching payment allocations
     */
    public static List<PaymentAllocation> findByAllocatedPaymentDetails(long paymentIndex, long companyId)
    {
        return getPersistence().findByAllocatedPaymentDetails(paymentIndex, companyId);
    }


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
    public static List<PaymentAllocation> findByAllocatedPaymentDetails(long paymentIndex, long companyId, int start, int end)
    {
        return getPersistence().findByAllocatedPaymentDetails(paymentIndex, companyId, start, end);
    }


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
    public static List<PaymentAllocation> findByAllocatedPaymentDetails(long paymentIndex, long companyId, int start, int end,
            OrderByComparator<PaymentAllocation> orderByComparator)
    {
        return getPersistence().findByAllocatedPaymentDetails(paymentIndex, companyId, start, end, orderByComparator);
    }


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
    public static List<PaymentAllocation> findByAllocatedPaymentDetails(long paymentIndex, long companyId, int start, int end,
            OrderByComparator<PaymentAllocation> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByAllocatedPaymentDetails(paymentIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static PaymentAllocation findByAllocatedPaymentDetails_First(long paymentIndex, long companyId,
            OrderByComparator<PaymentAllocation> orderByComparator) throws com.alepo.se.crm.billing.exception.NoSuchPaymentAllocationException
    {
        return getPersistence().findByAllocatedPaymentDetails_First(paymentIndex, companyId, orderByComparator);
    }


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
    public static PaymentAllocation fetchByAllocatedPaymentDetails_First(long paymentIndex, long companyId,
            OrderByComparator<PaymentAllocation> orderByComparator)
    {
        return getPersistence().fetchByAllocatedPaymentDetails_First(paymentIndex, companyId, orderByComparator);
    }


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
    public static PaymentAllocation findByAllocatedPaymentDetails_Last(long paymentIndex, long companyId,
            OrderByComparator<PaymentAllocation> orderByComparator) throws com.alepo.se.crm.billing.exception.NoSuchPaymentAllocationException
    {
        return getPersistence().findByAllocatedPaymentDetails_Last(paymentIndex, companyId, orderByComparator);
    }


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
    public static PaymentAllocation fetchByAllocatedPaymentDetails_Last(long paymentIndex, long companyId,
            OrderByComparator<PaymentAllocation> orderByComparator)
    {
        return getPersistence().fetchByAllocatedPaymentDetails_Last(paymentIndex, companyId, orderByComparator);
    }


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
    public static PaymentAllocation[] findByAllocatedPaymentDetails_PrevAndNext(long paymentAllocationIndex, long paymentIndex, long companyId,
            OrderByComparator<PaymentAllocation> orderByComparator) throws com.alepo.se.crm.billing.exception.NoSuchPaymentAllocationException
    {
        return getPersistence().findByAllocatedPaymentDetails_PrevAndNext(paymentAllocationIndex, paymentIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the payment allocations where paymentIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     */
    public static void removeByAllocatedPaymentDetails(long paymentIndex, long companyId)
    {
        getPersistence().removeByAllocatedPaymentDetails(paymentIndex, companyId);
    }


    /**
     * Returns the number of payment allocations where paymentIndex = &#63; and companyId
     * = &#63;.
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @return the number of matching payment allocations
     */
    public static int countByAllocatedPaymentDetails(long paymentIndex, long companyId)
    {
        return getPersistence().countByAllocatedPaymentDetails(paymentIndex, companyId);
    }


    /**
     * Returns all the payment allocations where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching payment allocations
     */
    public static List<PaymentAllocation> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<PaymentAllocation> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<PaymentAllocation> findByCompanyId(long companyId, int start, int end, OrderByComparator<PaymentAllocation> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<PaymentAllocation> findByCompanyId(long companyId, int start, int end, OrderByComparator<PaymentAllocation> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static PaymentAllocation findByCompanyId_First(long companyId, OrderByComparator<PaymentAllocation> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchPaymentAllocationException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first payment allocation in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment allocation, or <code>null</code> if a matching
     *         payment allocation could not be found
     */
    public static PaymentAllocation fetchByCompanyId_First(long companyId, OrderByComparator<PaymentAllocation> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static PaymentAllocation findByCompanyId_Last(long companyId, OrderByComparator<PaymentAllocation> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchPaymentAllocationException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last payment allocation in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment allocation, or <code>null</code> if a matching
     *         payment allocation could not be found
     */
    public static PaymentAllocation fetchByCompanyId_Last(long companyId, OrderByComparator<PaymentAllocation> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static PaymentAllocation[] findByCompanyId_PrevAndNext(long paymentAllocationIndex, long companyId,
            OrderByComparator<PaymentAllocation> orderByComparator) throws com.alepo.se.crm.billing.exception.NoSuchPaymentAllocationException
    {
        return getPersistence().findByCompanyId_PrevAndNext(paymentAllocationIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the payment allocations where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of payment allocations where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching payment allocations
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the payment allocation in the entity cache if it is enabled.
     *
     * @param paymentAllocation the payment allocation
     */
    public static void cacheResult(PaymentAllocation paymentAllocation)
    {
        getPersistence().cacheResult(paymentAllocation);
    }


    /**
     * Caches the payment allocations in the entity cache if it is enabled.
     *
     * @param paymentAllocations the payment allocations
     */
    public static void cacheResult(List<PaymentAllocation> paymentAllocations)
    {
        getPersistence().cacheResult(paymentAllocations);
    }


    /**
     * Creates a new payment allocation with the primary key. Does not add the payment
     * allocation to the database.
     *
     * @param paymentAllocationIndex the primary key for the new payment allocation
     * @return the new payment allocation
     */
    public static PaymentAllocation create(long paymentAllocationIndex)
    {
        return getPersistence().create(paymentAllocationIndex);
    }


    /**
     * Removes the payment allocation with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param paymentAllocationIndex the primary key of the payment allocation
     * @return the payment allocation that was removed
     * @throws NoSuchPaymentAllocationException if a payment allocation with the primary
     *             key could not be found
     */
    public static PaymentAllocation remove(long paymentAllocationIndex) throws com.alepo.se.crm.billing.exception.NoSuchPaymentAllocationException
    {
        return getPersistence().remove(paymentAllocationIndex);
    }


    public static PaymentAllocation updateImpl(PaymentAllocation paymentAllocation)
    {
        return getPersistence().updateImpl(paymentAllocation);
    }


    /**
     * Returns the payment allocation with the primary key or throws a
     * <code>NoSuchPaymentAllocationException</code> if it could not be found.
     *
     * @param paymentAllocationIndex the primary key of the payment allocation
     * @return the payment allocation
     * @throws NoSuchPaymentAllocationException if a payment allocation with the primary
     *             key could not be found
     */
    public static PaymentAllocation findByPrimaryKey(long paymentAllocationIndex)
            throws com.alepo.se.crm.billing.exception.NoSuchPaymentAllocationException
    {
        return getPersistence().findByPrimaryKey(paymentAllocationIndex);
    }


    /**
     * Returns the payment allocation with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param paymentAllocationIndex the primary key of the payment allocation
     * @return the payment allocation, or <code>null</code> if a payment allocation with
     *         the primary key could not be found
     */
    public static PaymentAllocation fetchByPrimaryKey(long paymentAllocationIndex)
    {
        return getPersistence().fetchByPrimaryKey(paymentAllocationIndex);
    }


    /**
     * Returns all the payment allocations.
     *
     * @return the payment allocations
     */
    public static List<PaymentAllocation> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<PaymentAllocation> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<PaymentAllocation> findAll(int start, int end, OrderByComparator<PaymentAllocation> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<PaymentAllocation> findAll(int start, int end, OrderByComparator<PaymentAllocation> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the payment allocations from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of payment allocations.
     *
     * @return the number of payment allocations
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PaymentAllocationPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PaymentAllocationPersistence, PaymentAllocationPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PaymentAllocationPersistence.class);
        ServiceTracker<PaymentAllocationPersistence, PaymentAllocationPersistence> serviceTracker = new ServiceTracker<PaymentAllocationPersistence, PaymentAllocationPersistence>(
                bundle.getBundleContext(), PaymentAllocationPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}
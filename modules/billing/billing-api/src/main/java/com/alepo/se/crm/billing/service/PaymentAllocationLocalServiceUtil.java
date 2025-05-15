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
package com.alepo.se.crm.billing.service;

import com.alepo.se.crm.billing.model.PaymentAllocation;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for PaymentAllocation. This utility wraps
 * <code>com.alepo.se.crm.billing.service.impl.PaymentAllocationLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see PaymentAllocationLocalService
 * @generated
 */
public class PaymentAllocationLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.billing.service.impl.PaymentAllocationLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Allocates a specified amount to an aging payment. This method is used to manage the
     * allocation of funds to bills that are past due, which is part of the accounts
     * receivable aging process.
     *
     * @param payment The payment to which the allocation is being made.
     * @param bill The bill that is receiving the payment allocation.
     * @param amountToAllocate The amount of money to allocate to the bill.
     * @return The PaymentAllocation instance representing the allocation.
     * @throws SystemException If an error occurs during the allocation
     *             process. @AIGeneratedComment.
     */
    public static PaymentAllocation addAgingPaymentAllocation(com.alepo.se.crm.billing.model.Payments payment,
            com.alepo.se.crm.billing.model.Bills bill, double amountToAllocate) throws SystemException
    {
        return getService().addAgingPaymentAllocation(payment, bill, amountToAllocate);
    }


    /**
     * Adds a debited payment allocation for a user. This method creates a
     * PaymentAllocation instance and associates it with the user's payment, specifying
     * the amount allocated and the index of the debit payment.
     *
     * @param userIndex The index of the user.
     * @param paymentNumber The payment number to which the allocation should be added.
     * @param allocatedAmount The amount that is being allocated to the payment.
     * @param debitPaymentIndex The index of the debit payment associated with the
     *            allocation.
     * @return The newly created PaymentAllocation instance. @AIGeneratedComment.
     */
    public static PaymentAllocation addForDebitedPaymentAllocation(long userIndex, long paymentNumber, double allocatedAmount, long debitPaymentIndex)
            throws SystemException
    {
        return getService().addForDebitedPaymentAllocation(userIndex, paymentNumber, allocatedAmount, debitPaymentIndex);
    }


    /**
     * Adds the payment allocation to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentAllocationLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param paymentAllocation the payment allocation
     * @return the payment allocation that was added
     */
    public static PaymentAllocation addPaymentAllocation(PaymentAllocation paymentAllocation)
    {
        return getService().addPaymentAllocation(paymentAllocation);
    }


    /**
     * Processes payment allocations based on the number of rentals, using the provided
     * payment data and a JSON object. This method ensures that each rental is associated
     * with a corresponding payment allocation.
     *
     * @param payment The payment for which allocations are to be added.
     * @param noOfRentals The number of rentals to consider for payment allocation.
     * @param json The JSON object containing additional data required for allocation.
     * @return A list of PaymentAllocation instances created for the given number of
     *         rentals. @AIGeneratedComment.
     */
    public static List<PaymentAllocation> addPaymentAllocationByNoOfRentals(com.alepo.se.crm.billing.model.Payments payment, int noOfRentals,
            com.liferay.portal.kernel.json.JSONObject json) throws NumberFormatException, PortalException, SystemException
    {
        return getService().addPaymentAllocationByNoOfRentals(payment, noOfRentals, json);
    }


    /**
     * Creates a new payment allocation with the primary key. Does not add the payment
     * allocation to the database.
     *
     * @param paymentAllocationIndex the primary key for the new payment allocation
     * @return the new payment allocation
     */
    public static PaymentAllocation createPaymentAllocation(long paymentAllocationIndex)
    {
        return getService().createPaymentAllocation(paymentAllocationIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the payment allocation with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentAllocationLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param paymentAllocationIndex the primary key of the payment allocation
     * @return the payment allocation that was removed
     * @throws PortalException if a payment allocation with the primary key could not be
     *             found
     */
    public static PaymentAllocation deletePaymentAllocation(long paymentAllocationIndex) throws PortalException
    {
        return getService().deletePaymentAllocation(paymentAllocationIndex);
    }


    /**
     * Deletes the payment allocation from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentAllocationLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param paymentAllocation the payment allocation
     * @return the payment allocation that was removed
     */
    public static PaymentAllocation deletePaymentAllocation(PaymentAllocation paymentAllocation)
    {
        return getService().deletePaymentAllocation(paymentAllocation);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
    }


    /**
     * Performs a dynamic query on the database and returns a range of the matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.billing.model.impl.PaymentAllocationModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
    }


    /**
     * Performs a dynamic query on the database and returns an ordered range of the
     * matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.billing.model.impl.PaymentAllocationModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static PaymentAllocation fetchPaymentAllocation(long paymentAllocationIndex)
    {
        return getService().fetchPaymentAllocation(paymentAllocationIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Retrieves the total amount of advance payment made by the subscriber identified by
     * the subscriber index.
     *
     * @param subscriberIndex The unique index of the subscriber for whom the advance
     *            payment is to be retrieved.
     * @return The total amount of advance payment for the specified
     *         subscriber. @AIGeneratedComment.
     */
    public static double getAdvancePayment(Long subscriberIndex)
    {
        return getService().getAdvancePayment(subscriberIndex);
    }


    public static List<PaymentAllocation> getAllocatedPaymentsDetails(long paymentNumber)
    {
        return getService().getAllocatedPaymentsDetails(paymentNumber);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * Returns the payment allocation with the primary key.
     *
     * @param paymentAllocationIndex the primary key of the payment allocation
     * @return the payment allocation
     * @throws PortalException if a payment allocation with the primary key could not be
     *             found
     */
    public static PaymentAllocation getPaymentAllocation(long paymentAllocationIndex) throws PortalException
    {
        return getService().getPaymentAllocation(paymentAllocationIndex);
    }


    /**
     * Returns a range of all the payment allocations.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.billing.model.impl.PaymentAllocationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment allocations
     * @param end the upper bound of the range of payment allocations (not inclusive)
     * @return the range of payment allocations
     */
    public static List<PaymentAllocation> getPaymentAllocations(int start, int end)
    {
        return getService().getPaymentAllocations(start, end);
    }


    /**
     * Returns the number of payment allocations.
     *
     * @return the number of payment allocations
     */
    public static int getPaymentAllocationsCount()
    {
        return getService().getPaymentAllocationsCount();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the payment allocation in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentAllocationLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param paymentAllocation the payment allocation
     * @return the payment allocation that was updated
     */
    public static PaymentAllocation updatePaymentAllocation(PaymentAllocation paymentAllocation)
    {
        return getService().updatePaymentAllocation(paymentAllocation);
    }


    public static PaymentAllocationLocalService getService()
    {
        return _service;
    }

    private static volatile PaymentAllocationLocalService _service;
}
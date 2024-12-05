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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link PaymentAllocationLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PaymentAllocationLocalService
 * @generated
 */
public class PaymentAllocationLocalServiceWrapper implements PaymentAllocationLocalService, ServiceWrapper<PaymentAllocationLocalService>
{

    public PaymentAllocationLocalServiceWrapper(PaymentAllocationLocalService paymentAllocationLocalService)
    {
        _paymentAllocationLocalService = paymentAllocationLocalService;
    }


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
    @Override
    public com.alepo.se.crm.billing.model.PaymentAllocation addAgingPaymentAllocation(com.alepo.se.crm.billing.model.Payments payment,
            com.alepo.se.crm.billing.model.Bills bill, double amountToAllocate) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _paymentAllocationLocalService.addAgingPaymentAllocation(payment, bill, amountToAllocate);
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
    @Override
    public com.alepo.se.crm.billing.model.PaymentAllocation addForDebitedPaymentAllocation(long userIndex, long paymentNumber, double allocatedAmount,
            long debitPaymentIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _paymentAllocationLocalService.addForDebitedPaymentAllocation(userIndex, paymentNumber, allocatedAmount, debitPaymentIndex);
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
    @Override
    public com.alepo.se.crm.billing.model.PaymentAllocation addPaymentAllocation(com.alepo.se.crm.billing.model.PaymentAllocation paymentAllocation)
    {
        return _paymentAllocationLocalService.addPaymentAllocation(paymentAllocation);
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
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.PaymentAllocation> addPaymentAllocationByNoOfRentals(
            com.alepo.se.crm.billing.model.Payments payment, int noOfRentals, com.liferay.portal.kernel.json.JSONObject json)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException, NumberFormatException
    {
        return _paymentAllocationLocalService.addPaymentAllocationByNoOfRentals(payment, noOfRentals, json);
    }


    /**
     * Creates a new payment allocation with the primary key. Does not add the payment
     * allocation to the database.
     *
     * @param paymentAllocationIndex the primary key for the new payment allocation
     * @return the new payment allocation
     */
    @Override
    public com.alepo.se.crm.billing.model.PaymentAllocation createPaymentAllocation(long paymentAllocationIndex)
    {
        return _paymentAllocationLocalService.createPaymentAllocation(paymentAllocationIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentAllocationLocalService.createPersistedModel(primaryKeyObj);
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
    @Override
    public com.alepo.se.crm.billing.model.PaymentAllocation deletePaymentAllocation(long paymentAllocationIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentAllocationLocalService.deletePaymentAllocation(paymentAllocationIndex);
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
    @Override
    public com.alepo.se.crm.billing.model.PaymentAllocation deletePaymentAllocation(
            com.alepo.se.crm.billing.model.PaymentAllocation paymentAllocation)
    {
        return _paymentAllocationLocalService.deletePaymentAllocation(paymentAllocation);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentAllocationLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _paymentAllocationLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _paymentAllocationLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _paymentAllocationLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _paymentAllocationLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _paymentAllocationLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _paymentAllocationLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _paymentAllocationLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.billing.model.PaymentAllocation fetchPaymentAllocation(long paymentAllocationIndex)
    {
        return _paymentAllocationLocalService.fetchPaymentAllocation(paymentAllocationIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _paymentAllocationLocalService.getActionableDynamicQuery();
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
    @Override
    public double getAdvancePayment(Long subscriberIndex)
    {
        return _paymentAllocationLocalService.getAdvancePayment(subscriberIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.billing.model.PaymentAllocation> getAllocatedPaymentsDetails(long paymentNumber)
    {
        return _paymentAllocationLocalService.getAllocatedPaymentsDetails(paymentNumber);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _paymentAllocationLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _paymentAllocationLocalService.getOSGiServiceIdentifier();
    }


    /**
     * Returns the payment allocation with the primary key.
     *
     * @param paymentAllocationIndex the primary key of the payment allocation
     * @return the payment allocation
     * @throws PortalException if a payment allocation with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.billing.model.PaymentAllocation getPaymentAllocation(long paymentAllocationIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentAllocationLocalService.getPaymentAllocation(paymentAllocationIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.PaymentAllocation> getPaymentAllocations(int start, int end)
    {
        return _paymentAllocationLocalService.getPaymentAllocations(start, end);
    }


    /**
     * Returns the number of payment allocations.
     *
     * @return the number of payment allocations
     */
    @Override
    public int getPaymentAllocationsCount()
    {
        return _paymentAllocationLocalService.getPaymentAllocationsCount();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentAllocationLocalService.getPersistedModel(primaryKeyObj);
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
    @Override
    public com.alepo.se.crm.billing.model.PaymentAllocation updatePaymentAllocation(
            com.alepo.se.crm.billing.model.PaymentAllocation paymentAllocation)
    {
        return _paymentAllocationLocalService.updatePaymentAllocation(paymentAllocation);
    }


    @Override
    public PaymentAllocationLocalService getWrappedService()
    {
        return _paymentAllocationLocalService;
    }


    @Override
    public void setWrappedService(PaymentAllocationLocalService paymentAllocationLocalService)
    {
        _paymentAllocationLocalService = paymentAllocationLocalService;
    }

    private PaymentAllocationLocalService _paymentAllocationLocalService;
}
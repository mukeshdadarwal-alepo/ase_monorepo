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

import com.alepo.se.crm.billing.model.Payments;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;


/**
 * Provides the local service utility for Payments. This utility wraps
 * <code>com.alepo.se.crm.billing.service.impl.PaymentsLocalServiceImpl</code> and is an
 * access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see PaymentsLocalService
 * @generated
 */
public class PaymentsLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.billing.service.impl.PaymentsLocalServiceImpl</code> and
     * rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds a payment record for a subscriber. It includes details such as the amount,
     * transaction type, payment method, and associated fees. The payment can be fully
     * allocated, partially allocated, or unallocated based on the UnAllocatedAmount.
     *
     * @param amount The amount of the payment.
     * @param subscriberIndex The index of the subscriber making the payment.
     * @param loginUserScreenName The screen name of the user logged in and recording the
     *            payment.
     * @param description A description of the payment.
     * @param transactionType The type of transaction.
     * @param method The method of payment.
     * @param transactionFee The transaction fee applied to the payment.
     * @param UnAllocatedAmount The amount of the payment that remains unallocated.
     * @throws SystemException if there is an error during the payment addition.
     * @throws AlepoRollBackException if there is a failure in transaction and rollback is
     *             required. @AIGeneratedComment.
     */
    public static void addPayments(double amount, long subscriberIndex, String loginUserScreenName, String description, String transactionType,
            int method, float transactionFee, double UnAllocatedAmount)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        getService().addPayments(amount, subscriberIndex, loginUserScreenName, description, transactionType, method, transactionFee,
                UnAllocatedAmount);
    }


    /**
     * Adds the payments to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param payments the payments
     * @return the payments that was added
     */
    public static Payments addPayments(Payments payments)
    {
        return getService().addPayments(payments);
    }


    /**
     * Processes an aging post-payment by allocating the payment to the appropriate
     * invoices based on the provided allocation map. It updates the payment and invoice
     * records accordingly.
     *
     * @param payment The payment to be processed.
     * @param allocateedInvoiceAmountMap A map indicating how the payment should be
     *            allocated to invoices.
     * @param loginUserScreenName The screen name of the user logged in and processing the
     *            payment.
     * @param description A description of the transaction.
     * @param transactionType The type of transaction being processed.
     * @return The updated Payments object after allocation.
     * @throws AlepoRollBackException if there is a transaction failure necessitating a
     *             rollback.
     * @throws SystemException if there is an error during payment processing.
     * @throws PortalException if there is an issue with the portal's configuration or
     *             state. @AIGeneratedComment.
     */
    public static Payments agingPostPayment(Payments payment, Map<String, Double> allocateedInvoiceAmountMap, String loginUserScreenName,
            String description, String transactionType)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().agingPostPayment(payment, allocateedInvoiceAmountMap, loginUserScreenName, description, transactionType);
    }


    /**
     * Creates a new payments with the primary key. Does not add the payments to the
     * database.
     *
     * @param paymentNumber the primary key for the new payments
     * @return the new payments
     */
    public static Payments createPayments(long paymentNumber)
    {
        return getService().createPayments(paymentNumber);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the payments with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param paymentNumber the primary key of the payments
     * @return the payments that was removed
     * @throws PortalException if a payments with the primary key could not be found
     */
    public static Payments deletePayments(long paymentNumber) throws PortalException
    {
        return getService().deletePayments(paymentNumber);
    }


    /**
     * Deletes the payments from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param payments the payments
     * @return the payments that was removed
     */
    public static Payments deletePayments(Payments payments)
    {
        return getService().deletePayments(payments);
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
     * <code>com.alepo.se.crm.billing.model.impl.PaymentsModelImpl</code>.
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
     * <code>com.alepo.se.crm.billing.model.impl.PaymentsModelImpl</code>.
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


    public static Payments fetchPayments(long paymentNumber)
    {
        return getService().fetchPayments(paymentNumber);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Retrieves the most recent payment made by a subscriber.
     *
     * @param subscriberIndex The index of the subscriber whose last payment is to be
     *            retrieved.
     * @return The latest Payments object if a payment exists, or null if the subscriber
     *         has no payments. @AIGeneratedComment.
     */
    public static Payments getLastPayment(long subscriberIndex)
    {
        return getService().getLastPayment(subscriberIndex);
    }


    /**
     * Retrieves a list of negative unallocated payments for a given subscriber. Negative
     * unallocated payments represent debts or amounts owed by the subscriber.
     *
     * @param subscriberIndex The index of the subscriber whose negative unallocated
     *            payments are to be retrieved.
     * @return A list of Payments objects representing the subscriber's debts.
     * @throws SystemException if there is an error accessing the
     *             data. @AIGeneratedComment.
     */
    public static List<Payments> getNegativeUnallocatedPayments(long subscriberIndex) throws SystemException
    {
        return getService().getNegativeUnallocatedPayments(subscriberIndex);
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
     * Returns the payments with the primary key.
     *
     * @param paymentNumber the primary key of the payments
     * @return the payments
     * @throws PortalException if a payments with the primary key could not be found
     */
    public static Payments getPayments(long paymentNumber) throws PortalException
    {
        return getService().getPayments(paymentNumber);
    }


    /**
     * Returns a range of all the paymentses.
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
     * <code>com.alepo.se.crm.billing.model.impl.PaymentsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @return the range of paymentses
     */
    public static List<Payments> getPaymentses(int start, int end)
    {
        return getService().getPaymentses(start, end);
    }


    /**
     * Returns the number of paymentses.
     *
     * @return the number of paymentses
     */
    public static int getPaymentsesCount()
    {
        return getService().getPaymentsesCount();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    public static List<Payments> getReversalPaymentsNumberList(long reversalPaymentNumber)
    {
        return getService().getReversalPaymentsNumberList(reversalPaymentNumber);
    }


    /**
     * Retrieves a list of unallocated payments for a given subscriber. Unallocated
     * payments are payments that have not yet been assigned to any invoice or debt.
     *
     * @param subscriberIndex The index of the subscriber whose unallocated payments are
     *            to be retrieved.
     * @return A list of Payments objects representing the subscriber's unallocated
     *         payments.
     * @throws SystemException if there is an error accessing the
     *             data. @AIGeneratedComment.
     */
    public static List<Payments> getUnallocatedPayments(long subscriberIndex) throws SystemException
    {
        return getService().getUnallocatedPayments(subscriberIndex);
    }


    /**
     * Posts a payment to the system. This method handles the recording of a payment
     * transaction, potentially using a voucher card as the payment method.
     *
     * @param payment The payment to be posted.
     * @param loginUserScreenName The screen name of the user logged in and posting the
     *            payment.
     * @param description A description of the payment.
     * @param voucherCardId The ID of the voucher card used, if applicable.
     * @param transactionType The type of transaction being posted.
     * @return The Payments object representing the posted payment. @AIGeneratedComment.
     */
    public static Payments postPayment(Payments payment, String loginUserScreenName, String description, String voucherCardId, String transactionType)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().postPayment(payment, loginUserScreenName, description, voucherCardId, transactionType);
    }


    /**
     * Posts a payment against a specific invoice. This method allows for full or partial
     * payment of an invoice and handles currency conversion if necessary.
     *
     * @param payment The payment to be posted.
     * @param invoiceNumber The invoice number to which the payment is to be applied.
     * @param loginUserScreenName The screen name of the user logged in and posting the
     *            payment.
     * @param description A description of the payment.
     * @param transactionType The type of transaction being posted.
     * @param paymentCurrency The currency of the payment.
     * @param partialInvoicePayment A flag indicating if the payment is a partial payment
     *            of the invoice.
     * @param partialPaymentAmount The amount to be paid if it is a partial payment.
     * @return The Payments object representing the posted payment.
     * @throws AlepoRollBackException if there is a transaction failure necessitating a
     *             rollback.
     * @throws SystemException if there is an error during payment
     *             processing. @AIGeneratedComment.
     */
    public static Payments postPaymentByInvoice(Payments payment, long invoiceNumber, String loginUserScreenName, String description,
            String transactionType, String paymentCurrency, boolean partialInvoicePayment, double partialPaymentAmount)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().postPaymentByInvoice(payment, invoiceNumber, loginUserScreenName, description, transactionType, paymentCurrency,
                partialInvoicePayment, partialPaymentAmount);
    }


    /**
     * Settles a negative unallocated payment for a subscriber. It applies the specified
     * amount towards reducing the subscriber's debt starting from the current payment
     * number.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param currentPaymentNumber The payment number from which to start debt reduction.
     * @param amount The amount to settle the debt.
     * @return The remaining debt amount after settlement.
     * @throws SystemException if there is an error during the debt reduction
     *             process. @AIGeneratedComment.
     */
    public static double settleNegativeUnallocatedPayment(long subscriberIndex, long currentPaymentNumber, double amount) throws SystemException
    {
        return getService().settleNegativeUnallocatedPayment(subscriberIndex, currentPaymentNumber, amount);
    }


    /**
     * Settles a positive unallocated payment for a subscriber. It applies the specified
     * amount towards the subscriber's unallocated payments starting from the current
     * payment number.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param currentPaymentNumber The payment number from which to start settlement.
     * @param amount The amount to settle.
     * @return The remaining unallocated amount after settlement.
     * @throws SystemException if there is an error during the settlement
     *             process. @AIGeneratedComment.
     */
    public static double settlePostiveUnallocatedPayment(long subscriberIndex, long currentPaymentNumber, double amount) throws SystemException
    {
        return getService().settlePostiveUnallocatedPayment(subscriberIndex, currentPaymentNumber, amount);
    }


    /**
     * Updates the payments in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PaymentsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param payments the payments
     * @return the payments that was updated
     */
    public static Payments updatePayments(Payments payments)
    {
        return getService().updatePayments(payments);
    }


    public static PaymentsLocalService getService()
    {
        return _service;
    }

    private static volatile PaymentsLocalService _service;
}
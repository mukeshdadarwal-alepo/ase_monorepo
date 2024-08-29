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

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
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
     * This method persists payments into the db.
     *
     * @param amount
     * @param subscriberIndex
     * @param loginUserScreenName
     * @param description
     * @param transactionType
     * @param method
     * @throws SystemException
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
     * Executes the post payment against a specific amount.
     *
     * @param payment the payment
     * @param allocateedInvoiceAmountMap Map object
     * @param loginUserScreenName login screen name
     * @param description payment description
     * @param transactionType the transaction type
     * @return the payments
     * @throws AlepoRollBackException the alepo rollback exception
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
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


    public static Payments getLastPayment(long subscriberIndex)
    {
        return getService().getLastPayment(subscriberIndex);
    }


    /**
     * fetch payments of the subscribers having unallocated payment amount.
     *
     * @param subscriberIndex
     * @return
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


    /**
     * fetch payments of the subscribers having unallocated payment amount.
     *
     * @param subscriberIndex
     * @return
     */
    public static List<Payments> getUnallocatedPayments(long subscriberIndex) throws SystemException
    {
        return getService().getUnallocatedPayments(subscriberIndex);
    }


    /**
     * Executes the post payment against a specific amount.
     *
     * @param payment the payment
     * @param loginUserScreenName the login user screen name
     * @param description the description
     * @param voucherCardId the voucher card id
     * @param transactionType the transaction type
     * @return the payments
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    public static Payments postPayment(Payments payment, String loginUserScreenName, String description, String voucherCardId, String transactionType)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().postPayment(payment, loginUserScreenName, description, voucherCardId, transactionType);
    }


    public static Payments postPaymentByInvoice(Payments payment, long invoiceNumber, String loginUserScreenName, String description,
            String transactionType, String paymentCurrency, boolean partialInvoicePayment, double partialPaymentAmount)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().postPaymentByInvoice(payment, invoiceNumber, loginUserScreenName, description, transactionType, paymentCurrency,
                partialInvoicePayment, partialPaymentAmount);
    }


    public static double settleNegativeUnallocatedPayment(long subscriberIndex, long currentPaymentNumber, double amount) throws SystemException
    {
        return getService().settleNegativeUnallocatedPayment(subscriberIndex, currentPaymentNumber, amount);
    }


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
    
    public static List<Payments> getReversalPaymentsNumberList(long l)
    {
        return _service.getReversalPaymentsNumberList(l);
    }
}
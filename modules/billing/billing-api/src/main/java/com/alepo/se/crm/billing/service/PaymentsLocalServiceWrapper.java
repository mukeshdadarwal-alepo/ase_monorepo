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
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.service.ServiceWrapper;

import java.util.List;


/**
 * Provides a wrapper for {@link PaymentsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PaymentsLocalService
 * @generated
 */
public class PaymentsLocalServiceWrapper implements PaymentsLocalService, ServiceWrapper<PaymentsLocalService>
{

    public PaymentsLocalServiceWrapper(PaymentsLocalService paymentsLocalService)
    {
        _paymentsLocalService = paymentsLocalService;
    }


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
    @Override
    public void addPayments(double amount, long subscriberIndex, String loginUserScreenName, String description, String transactionType, int method,
            float transactionFee, double UnAllocatedAmount)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        _paymentsLocalService.addPayments(amount, subscriberIndex, loginUserScreenName, description, transactionType, method, transactionFee,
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
    @Override
    public com.alepo.se.crm.billing.model.Payments addPayments(com.alepo.se.crm.billing.model.Payments payments)
    {
        return _paymentsLocalService.addPayments(payments);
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
    @Override
    public com.alepo.se.crm.billing.model.Payments agingPostPayment(com.alepo.se.crm.billing.model.Payments payment,
            java.util.Map<String, Double> allocateedInvoiceAmountMap, String loginUserScreenName, String description, String transactionType)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _paymentsLocalService.agingPostPayment(payment, allocateedInvoiceAmountMap, loginUserScreenName, description, transactionType);
    }


    /**
     * Creates a new payments with the primary key. Does not add the payments to the
     * database.
     *
     * @param paymentNumber the primary key for the new payments
     * @return the new payments
     */
    @Override
    public com.alepo.se.crm.billing.model.Payments createPayments(long paymentNumber)
    {
        return _paymentsLocalService.createPayments(paymentNumber);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentsLocalService.createPersistedModel(primaryKeyObj);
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
    @Override
    public com.alepo.se.crm.billing.model.Payments deletePayments(long paymentNumber) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentsLocalService.deletePayments(paymentNumber);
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
    @Override
    public com.alepo.se.crm.billing.model.Payments deletePayments(com.alepo.se.crm.billing.model.Payments payments)
    {
        return _paymentsLocalService.deletePayments(payments);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentsLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _paymentsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _paymentsLocalService.dynamicQuery();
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
        return _paymentsLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _paymentsLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _paymentsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _paymentsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _paymentsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.billing.model.Payments fetchPayments(long paymentNumber)
    {
        return _paymentsLocalService.fetchPayments(paymentNumber);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _paymentsLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _paymentsLocalService.getIndexableActionableDynamicQuery();
    }


    @Override
    public com.alepo.se.crm.billing.model.Payments getLastPayment(long subscriberIndex)
    {
        return _paymentsLocalService.getLastPayment(subscriberIndex);
    }


    /**
     * fetch payments of the subscribers having unallocated payment amount.
     *
     * @param subscriberIndex
     * @return
     */
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.Payments> getNegativeUnallocatedPayments(long subscriberIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _paymentsLocalService.getNegativeUnallocatedPayments(subscriberIndex);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _paymentsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * Returns the payments with the primary key.
     *
     * @param paymentNumber the primary key of the payments
     * @return the payments
     * @throws PortalException if a payments with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.billing.model.Payments getPayments(long paymentNumber) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentsLocalService.getPayments(paymentNumber);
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
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.Payments> getPaymentses(int start, int end)
    {
        return _paymentsLocalService.getPaymentses(start, end);
    }


    /**
     * Returns the number of paymentses.
     *
     * @return the number of paymentses
     */
    @Override
    public int getPaymentsesCount()
    {
        return _paymentsLocalService.getPaymentsesCount();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _paymentsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * fetch payments of the subscribers having unallocated payment amount.
     *
     * @param subscriberIndex
     * @return
     */
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.Payments> getUnallocatedPayments(long subscriberIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _paymentsLocalService.getUnallocatedPayments(subscriberIndex);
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
    @Override
    public com.alepo.se.crm.billing.model.Payments postPayment(com.alepo.se.crm.billing.model.Payments payment, String loginUserScreenName,
            String description, String voucherCardId, String transactionType)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _paymentsLocalService.postPayment(payment, loginUserScreenName, description, voucherCardId, transactionType);
    }


    @Override
    public com.alepo.se.crm.billing.model.Payments postPaymentByInvoice(com.alepo.se.crm.billing.model.Payments payment, long invoiceNumber,
            String loginUserScreenName, String description, String transactionType, String paymentCurrency, boolean partialInvoicePayment,
            double partialPaymentAmount)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _paymentsLocalService.postPaymentByInvoice(payment, invoiceNumber, loginUserScreenName, description, transactionType, paymentCurrency,
                partialInvoicePayment, partialPaymentAmount);
    }


    @Override
    public double settleNegativeUnallocatedPayment(long subscriberIndex, long currentPaymentNumber, double amount)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _paymentsLocalService.settleNegativeUnallocatedPayment(subscriberIndex, currentPaymentNumber, amount);
    }


    @Override
    public double settlePostiveUnallocatedPayment(long subscriberIndex, long currentPaymentNumber, double amount)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _paymentsLocalService.settlePostiveUnallocatedPayment(subscriberIndex, currentPaymentNumber, amount);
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
    @Override
    public com.alepo.se.crm.billing.model.Payments updatePayments(com.alepo.se.crm.billing.model.Payments payments)
    {
        return _paymentsLocalService.updatePayments(payments);
    }


    @Override
    public PaymentsLocalService getWrappedService()
    {
        return _paymentsLocalService;
    }
    
    @Override
    public List<Payments> getReversalPaymentsNumberList(long paymentNumber)
    {
        return _paymentsLocalService.getReversalPaymentsNumberList(paymentNumber);
    }


    @Override
    public void setWrappedService(PaymentsLocalService paymentsLocalService)
    {
        _paymentsLocalService = paymentsLocalService;
    }

    private PaymentsLocalService _paymentsLocalService;
}
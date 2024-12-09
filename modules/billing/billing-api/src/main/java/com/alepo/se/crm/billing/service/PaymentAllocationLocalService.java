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
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.model.PaymentAllocation;
import com.alepo.se.crm.billing.model.Payments;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.service.BaseLocalService;
import com.liferay.portal.kernel.service.PersistedModelLocalService;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Propagation;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for PaymentAllocation. Methods of this service
 * will not have security checks based on the propagated JAAS credentials because this
 * service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see PaymentAllocationLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface PaymentAllocationLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.billing.service.impl.PaymentAllocationLocalServiceImpl</
     * code> and rerun ServiceBuilder to automatically copy the method declarations to
     * this interface. Consume the payment allocation local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * PaymentAllocationLocalServiceUtil} if injection and service tracking are not
     * available.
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
    public PaymentAllocation addAgingPaymentAllocation(Payments payment, Bills bill, double amountToAllocate) throws SystemException;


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
    public PaymentAllocation addForDebitedPaymentAllocation(long userIndex, long paymentNumber, double allocatedAmount, long debitPaymentIndex)
            throws SystemException;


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
    @Indexable(type = IndexableType.REINDEX)
    public PaymentAllocation addPaymentAllocation(PaymentAllocation paymentAllocation);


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
    public List<PaymentAllocation> addPaymentAllocationByNoOfRentals(Payments payment, int noOfRentals, JSONObject json)
            throws NumberFormatException, PortalException, SystemException;


    /**
     * Creates a new payment allocation with the primary key. Does not add the payment
     * allocation to the database.
     *
     * @param paymentAllocationIndex the primary key for the new payment allocation
     * @return the new payment allocation
     */
    @Transactional(enabled = false)
    public PaymentAllocation createPaymentAllocation(long paymentAllocationIndex);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public PaymentAllocation deletePaymentAllocation(long paymentAllocationIndex) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public PaymentAllocation deletePaymentAllocation(PaymentAllocation paymentAllocation);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> T dslQuery(DSLQuery dslQuery);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public DynamicQuery dynamicQuery();


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery, Projection projection);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PaymentAllocation fetchPaymentAllocation(long paymentAllocationIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    /**
     * Retrieves the total amount of advance payment made by the subscriber identified by
     * the subscriber index.
     *
     * @param subscriberIndex The unique index of the subscriber for whom the advance
     *            payment is to be retrieved.
     * @return The total amount of advance payment for the specified
     *         subscriber. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public double getAdvancePayment(Long subscriberIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<PaymentAllocation> getAllocatedPaymentsDetails(long paymentNumber);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public String getOSGiServiceIdentifier();


    /**
     * Returns the payment allocation with the primary key.
     *
     * @param paymentAllocationIndex the primary key of the payment allocation
     * @return the payment allocation
     * @throws PortalException if a payment allocation with the primary key could not be
     *             found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PaymentAllocation getPaymentAllocation(long paymentAllocationIndex) throws PortalException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<PaymentAllocation> getPaymentAllocations(int start, int end);


    /**
     * Returns the number of payment allocations.
     *
     * @return the number of payment allocations
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getPaymentAllocationsCount();


    /**
     * @throws PortalException
     */
    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException;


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
    @Indexable(type = IndexableType.REINDEX)
    public PaymentAllocation updatePaymentAllocation(PaymentAllocation paymentAllocation);
}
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
 * Provides a wrapper for {@link BillsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see BillsLocalService
 * @generated
 */
public class BillsLocalServiceWrapper implements BillsLocalService, ServiceWrapper<BillsLocalService>
{

    public BillsLocalServiceWrapper(BillsLocalService billsLocalService)
    {
        _billsLocalService = billsLocalService;
    }


    /**
     * Adds the bills to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillsLocalServiceImpl for overloaded versions
     * of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bills the bills
     * @return the bills that was added
     */
    @Override
    public com.alepo.se.crm.billing.model.Bills addBills(com.alepo.se.crm.billing.model.Bills bills)
    {
        return _billsLocalService.addBills(bills);
    }


    /**
     * Checks if a payment for the given bill has already been processed to prevent
     * duplicate processing.
     *
     * @param bill The bill to check for processed payment.
     * @param userIndex The index of the user associated with the bill.
     * @throws AlepoRollBackException If the payment has already been processed and an
     *             error needs to be signaled. @AIGeneratedComment.
     */
    @Override
    public void checkIfPaymentAlreadyProcessed(com.alepo.se.crm.billing.model.Bills bill, long userIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        _billsLocalService.checkIfPaymentAlreadyProcessed(bill, userIndex);
    }


    /**
     * Creates a new bills with the primary key. Does not add the bills to the database.
     *
     * @param billIndex the primary key for the new bills
     * @return the new bills
     */
    @Override
    public com.alepo.se.crm.billing.model.Bills createBills(long billIndex)
    {
        return _billsLocalService.createBills(billIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the bills from the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillsLocalServiceImpl for overloaded versions
     * of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bills the bills
     * @return the bills that was removed
     */
    @Override
    public com.alepo.se.crm.billing.model.Bills deleteBills(com.alepo.se.crm.billing.model.Bills bills)
    {
        return _billsLocalService.deleteBills(bills);
    }


    /**
     * Deletes the bills with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillsLocalServiceImpl for overloaded versions
     * of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billIndex the primary key of the bills
     * @return the bills that was removed
     * @throws PortalException if a bills with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.billing.model.Bills deleteBills(long billIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billsLocalService.deleteBills(billIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billsLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _billsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _billsLocalService.dynamicQuery();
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
        return _billsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.billing.model.impl.BillsModelImpl</code>.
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
        return _billsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.billing.model.impl.BillsModelImpl</code>.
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
        return _billsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _billsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _billsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.billing.model.Bills fetchBills(long billIndex)
    {
        return _billsLocalService.fetchBills(billIndex);
    }


    /**
     * Fetches all bills associated with a specific subscriber index.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @return A list of Bills objects for the specified subscriber index.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system error while retrieving the
     *             bills. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.Bills> fetchBillsBySubscriberIndex(long subscriberIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _billsLocalService.fetchBillsBySubscriberIndex(subscriberIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _billsLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves the amount due for a bill identified by the bill index.
     *
     * @param billIndex The index of the bill.
     * @param userIndex The index of the user associated with the bill.
     * @return The amount due for the specified bill.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system error while retrieving the bill
     *             amount. @AIGeneratedComment.
     */
    @Override
    public float getBillAmount(Long billIndex, long userIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _billsLocalService.getBillAmount(billIndex, userIndex);
    }


    /**
     * Returns the bills with the primary key.
     *
     * @param billIndex the primary key of the bills
     * @return the bills
     * @throws PortalException if a bills with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.billing.model.Bills getBills(long billIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billsLocalService.getBills(billIndex);
    }


    /**
     * Retrieves a specific bill using its bill index and the user index.
     *
     * @param billIndex The index of the bill to retrieve.
     * @param userIndex The index of the user associated with the bill.
     * @return The requested Bills object or null if the bill cannot be found.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system error while retrieving the
     *             bill. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.billing.model.Bills getBills(Long billIndex, long userIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _billsLocalService.getBills(billIndex, userIndex);
    }


    /**
     * Returns a range of all the billses.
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
     * <code>com.alepo.se.crm.billing.model.impl.BillsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @return the range of billses
     */
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.Bills> getBillses(int start, int end)
    {
        return _billsLocalService.getBillses(start, end);
    }


    /**
     * Returns the number of billses.
     *
     * @return the number of billses
     */
    @Override
    public int getBillsesCount()
    {
        return _billsLocalService.getBillsesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _billsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Retrieves the most recent bill for a given subscriber index.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @return The last Bills object generated for the subscriber or null if no bills are
     *         found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.billing.model.Bills getLastBill(long subscriberIndex)
    {
        return _billsLocalService.getLastBill(subscriberIndex);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _billsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * Retrieves a list of outstanding invoices for a subscriber identified by the user
     * index.
     *
     * @param userIndex The unique identifier for the subscriber.
     * @return A list of outstanding Bills objects for the subscriber.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system error while retrieving the
     *             invoices. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.Bills> getOutstandingInvociesOfSubscriber(long userIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _billsLocalService.getOutstandingInvociesOfSubscriber(userIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _billsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Retrieves a list of unpaid bills for a given subscriber index.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @return A list of Bills objects representing unpaid bills for the subscriber.
     * @throws SystemException If there is a system error while retrieving the
     *             bills. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.Bills> getUnPaidBills(long subscriberIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _billsLocalService.getUnPaidBills(subscriberIndex);
    }


    /**
     * Updates the bills in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillsLocalServiceImpl for overloaded versions
     * of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bills the bills
     * @return the bills that was updated
     */
    @Override
    public com.alepo.se.crm.billing.model.Bills updateBills(com.alepo.se.crm.billing.model.Bills bills)
    {
        return _billsLocalService.updateBills(bills);
    }


    @Override
    public BillsLocalService getWrappedService()
    {
        return _billsLocalService;
    }


    @Override
    public void setWrappedService(BillsLocalService billsLocalService)
    {
        _billsLocalService = billsLocalService;
    }

    private BillsLocalService _billsLocalService;
}
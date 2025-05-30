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

import com.alepo.se.crm.billing.model.Bills;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for Bills. This utility wraps
 * <code>com.alepo.se.crm.billing.service.impl.BillsLocalServiceImpl</code> and is an
 * access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see BillsLocalService
 * @generated
 */
public class BillsLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.billing.service.impl.BillsLocalServiceImpl</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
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
    public static Bills addBills(Bills bills)
    {
        return getService().addBills(bills);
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
    public static void checkIfPaymentAlreadyProcessed(Bills bill, long userIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        getService().checkIfPaymentAlreadyProcessed(bill, userIndex);
    }


    /**
     * Creates a new bills with the primary key. Does not add the bills to the database.
     *
     * @param billIndex the primary key for the new bills
     * @return the new bills
     */
    public static Bills createBills(long billIndex)
    {
        return getService().createBills(billIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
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
    public static Bills deleteBills(Bills bills)
    {
        return getService().deleteBills(bills);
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
    public static Bills deleteBills(long billIndex) throws PortalException
    {
        return getService().deleteBills(billIndex);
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
     * <code>com.alepo.se.crm.billing.model.impl.BillsModelImpl</code>.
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


    public static Bills fetchBills(long billIndex)
    {
        return getService().fetchBills(billIndex);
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
    public static List<Bills> fetchBillsBySubscriberIndex(long subscriberIndex) throws PortalException, SystemException
    {
        return getService().fetchBillsBySubscriberIndex(subscriberIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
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
    public static float getBillAmount(Long billIndex, long userIndex) throws PortalException, SystemException
    {
        return getService().getBillAmount(billIndex, userIndex);
    }


    /**
     * Returns the bills with the primary key.
     *
     * @param billIndex the primary key of the bills
     * @return the bills
     * @throws PortalException if a bills with the primary key could not be found
     */
    public static Bills getBills(long billIndex) throws PortalException
    {
        return getService().getBills(billIndex);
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
    public static Bills getBills(Long billIndex, long userIndex) throws PortalException, SystemException
    {
        return getService().getBills(billIndex, userIndex);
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
    public static List<Bills> getBillses(int start, int end)
    {
        return getService().getBillses(start, end);
    }


    /**
     * Returns the number of billses.
     *
     * @return the number of billses
     */
    public static int getBillsesCount()
    {
        return getService().getBillsesCount();
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Retrieves the most recent bill for a given subscriber index.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @return The last Bills object generated for the subscriber or null if no bills are
     *         found. @AIGeneratedComment.
     */
    public static Bills getLastBill(long subscriberIndex)
    {
        return getService().getLastBill(subscriberIndex);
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
     * Retrieves a list of outstanding invoices for a subscriber identified by the user
     * index.
     *
     * @param userIndex The unique identifier for the subscriber.
     * @return A list of outstanding Bills objects for the subscriber.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system error while retrieving the
     *             invoices. @AIGeneratedComment.
     */
    public static List<Bills> getOutstandingInvociesOfSubscriber(long userIndex) throws PortalException, SystemException
    {
        return getService().getOutstandingInvociesOfSubscriber(userIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Retrieves a list of unpaid bills for a given subscriber index.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @return A list of Bills objects representing unpaid bills for the subscriber.
     * @throws SystemException If there is a system error while retrieving the
     *             bills. @AIGeneratedComment.
     */
    public static List<Bills> getUnPaidBills(long subscriberIndex) throws SystemException
    {
        return getService().getUnPaidBills(subscriberIndex);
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
    public static Bills updateBills(Bills bills)
    {
        return getService().updateBills(bills);
    }


    public static BillsLocalService getService()
    {
        return _service;
    }

    private static volatile BillsLocalService _service;
}
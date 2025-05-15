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
package com.alepo.se.crm.inventory.service;

import com.alepo.se.crm.inventory.model.SalesOrderDetail;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for SalesOrderDetail. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.impl.SalesOrderDetailLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SalesOrderDetailLocalService
 * @generated
 */
public class SalesOrderDetailLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.inventory.service.impl.SalesOrderDetailLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the sales order detail to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SalesOrderDetailLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param salesOrderDetail the sales order detail
     * @return the sales order detail that was added
     */
    public static SalesOrderDetail addSalesOrderDetail(SalesOrderDetail salesOrderDetail)
    {
        return getService().addSalesOrderDetail(salesOrderDetail);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new sales order detail with the primary key. Does not add the sales order
     * detail to the database.
     *
     * @param salesOrderDetailIndex the primary key for the new sales order detail
     * @return the new sales order detail
     */
    public static SalesOrderDetail createSalesOrderDetail(long salesOrderDetailIndex)
    {
        return getService().createSalesOrderDetail(salesOrderDetailIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the sales order detail with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SalesOrderDetailLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param salesOrderDetailIndex the primary key of the sales order detail
     * @return the sales order detail that was removed
     * @throws PortalException if a sales order detail with the primary key could not be
     *             found
     */
    public static SalesOrderDetail deleteSalesOrderDetail(long salesOrderDetailIndex) throws PortalException
    {
        return getService().deleteSalesOrderDetail(salesOrderDetailIndex);
    }


    /**
     * Deletes the sales order detail from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SalesOrderDetailLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param salesOrderDetail the sales order detail
     * @return the sales order detail that was removed
     */
    public static SalesOrderDetail deleteSalesOrderDetail(SalesOrderDetail salesOrderDetail)
    {
        return getService().deleteSalesOrderDetail(salesOrderDetail);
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
     * <code>com.alepo.se.crm.inventory.model.impl.SalesOrderDetailModelImpl</code>.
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
     * <code>com.alepo.se.crm.inventory.model.impl.SalesOrderDetailModelImpl</code>.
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


    public static SalesOrderDetail fetchSalesOrderDetail(long salesOrderDetailIndex)
    {
        return getService().fetchSalesOrderDetail(salesOrderDetailIndex);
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
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the sales order detail with the primary key.
     *
     * @param salesOrderDetailIndex the primary key of the sales order detail
     * @return the sales order detail
     * @throws PortalException if a sales order detail with the primary key could not be
     *             found
     */
    public static SalesOrderDetail getSalesOrderDetail(long salesOrderDetailIndex) throws PortalException
    {
        return getService().getSalesOrderDetail(salesOrderDetailIndex);
    }


    /**
     * Retrieves a list of SalesOrderDetail instances associated with a specific sales
     * order index. This method is used to obtain all details for a given sales order,
     * such as the items purchased, quantities, and prices.
     *
     * @param salesOrderIndex The index of the sales order for which details are to be
     *            retrieved.
     * @return A list of SalesOrderDetail records for the specified sales order index. If
     *         no details are found, an empty list is returned. @AIGeneratedComment.
     */
    public static List<SalesOrderDetail> getSalesOrderDetailBySalesOrderIndex(Long salesOrderIndex)
    {
        return getService().getSalesOrderDetailBySalesOrderIndex(salesOrderIndex);
    }


    /**
     * Retrieves a specific SalesOrderDetail instance by matching both the sales order
     * index and the serial number. This method is typically used to fetch a single sales
     * order detail record when both the order index and the unique serial number of the
     * item are known.
     *
     * @param salesOrderIndex The index of the sales order.
     * @param serialNumber The serial number of the item within the sales order.
     * @return The SalesOrderDetail that matches the given sales order index and serial
     *         number, or null if no match is found. @AIGeneratedComment.
     */
    public static SalesOrderDetail getSalesOrderDetailBySalesOrderIndexAndSerialNumber(Long salesOrderIndex, String serialNumber)
    {
        return getService().getSalesOrderDetailBySalesOrderIndexAndSerialNumber(salesOrderIndex, serialNumber);
    }


    /**
     * Returns a range of all the sales order details.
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
     * <code>com.alepo.se.crm.inventory.model.impl.SalesOrderDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales order details
     * @param end the upper bound of the range of sales order details (not inclusive)
     * @return the range of sales order details
     */
    public static List<SalesOrderDetail> getSalesOrderDetails(int start, int end)
    {
        return getService().getSalesOrderDetails(start, end);
    }


    /**
     * Returns the number of sales order details.
     *
     * @return the number of sales order details
     */
    public static int getSalesOrderDetailsCount()
    {
        return getService().getSalesOrderDetailsCount();
    }


    /**
     * Retrieves a list of undispached SalesOrderDetail instances for a given affiliate
     * and system user. This method is useful for identifying orders that have been placed
     * but not yet sent out for delivery, allowing for further processing or follow-up.
     *
     * @param affiliateIndex The index of the affiliate under which the orders were
     *            placed.
     * @param systemUserIndex The index of the system user responsible for the orders.
     * @return A list of undispached SalesOrderDetail records for the specified affiliate
     *         and system user indices. @AIGeneratedComment.
     */
    public static List<SalesOrderDetail> getUnDispatchedOrderDetailForSystemUser(Long affiliateIndex, Long systemUserIndex)
    {
        return getService().getUnDispatchedOrderDetailForSystemUser(affiliateIndex, systemUserIndex);
    }


    /**
     * Updates the sales order detail in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SalesOrderDetailLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param salesOrderDetail the sales order detail
     * @return the sales order detail that was updated
     */
    public static SalesOrderDetail updateSalesOrderDetail(SalesOrderDetail salesOrderDetail)
    {
        return getService().updateSalesOrderDetail(salesOrderDetail);
    }


    public static SalesOrderDetailLocalService getService()
    {
        return _service;
    }

    private static volatile SalesOrderDetailLocalService _service;
}
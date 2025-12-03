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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link SalesOrderDetailLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SalesOrderDetailLocalService
 * @generated
 */
public class SalesOrderDetailLocalServiceWrapper implements SalesOrderDetailLocalService, ServiceWrapper<SalesOrderDetailLocalService>
{

    public SalesOrderDetailLocalServiceWrapper(SalesOrderDetailLocalService salesOrderDetailLocalService)
    {
        _salesOrderDetailLocalService = salesOrderDetailLocalService;
    }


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
    @Override
    public com.alepo.se.crm.inventory.model.SalesOrderDetail addSalesOrderDetail(com.alepo.se.crm.inventory.model.SalesOrderDetail salesOrderDetail)
    {
        return _salesOrderDetailLocalService.addSalesOrderDetail(salesOrderDetail);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _salesOrderDetailLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new sales order detail with the primary key. Does not add the sales order
     * detail to the database.
     *
     * @param salesOrderDetailIndex the primary key for the new sales order detail
     * @return the new sales order detail
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesOrderDetail createSalesOrderDetail(long salesOrderDetailIndex)
    {
        return _salesOrderDetailLocalService.createSalesOrderDetail(salesOrderDetailIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _salesOrderDetailLocalService.deletePersistedModel(persistedModel);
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
    @Override
    public com.alepo.se.crm.inventory.model.SalesOrderDetail deleteSalesOrderDetail(long salesOrderDetailIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _salesOrderDetailLocalService.deleteSalesOrderDetail(salesOrderDetailIndex);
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
    @Override
    public com.alepo.se.crm.inventory.model.SalesOrderDetail deleteSalesOrderDetail(
            com.alepo.se.crm.inventory.model.SalesOrderDetail salesOrderDetail)
    {
        return _salesOrderDetailLocalService.deleteSalesOrderDetail(salesOrderDetail);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _salesOrderDetailLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _salesOrderDetailLocalService.dynamicQuery();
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
        return _salesOrderDetailLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _salesOrderDetailLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _salesOrderDetailLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _salesOrderDetailLocalService.dynamicQueryCount(dynamicQuery);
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
        return _salesOrderDetailLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.inventory.model.SalesOrderDetail fetchSalesOrderDetail(long salesOrderDetailIndex)
    {
        return _salesOrderDetailLocalService.fetchSalesOrderDetail(salesOrderDetailIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _salesOrderDetailLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _salesOrderDetailLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _salesOrderDetailLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _salesOrderDetailLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the sales order detail with the primary key.
     *
     * @param salesOrderDetailIndex the primary key of the sales order detail
     * @return the sales order detail
     * @throws PortalException if a sales order detail with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesOrderDetail getSalesOrderDetail(long salesOrderDetailIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _salesOrderDetailLocalService.getSalesOrderDetail(salesOrderDetailIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.SalesOrderDetail> getSalesOrderDetailBySalesOrderIndex(Long salesOrderIndex)
    {
        return _salesOrderDetailLocalService.getSalesOrderDetailBySalesOrderIndex(salesOrderIndex);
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
    @Override
    public com.alepo.se.crm.inventory.model.SalesOrderDetail getSalesOrderDetailBySalesOrderIndexAndSerialNumber(Long salesOrderIndex,
            String serialNumber)
    {
        return _salesOrderDetailLocalService.getSalesOrderDetailBySalesOrderIndexAndSerialNumber(salesOrderIndex, serialNumber);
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
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.SalesOrderDetail> getSalesOrderDetails(int start, int end)
    {
        return _salesOrderDetailLocalService.getSalesOrderDetails(start, end);
    }


    /**
     * Returns the number of sales order details.
     *
     * @return the number of sales order details
     */
    @Override
    public int getSalesOrderDetailsCount()
    {
        return _salesOrderDetailLocalService.getSalesOrderDetailsCount();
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
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.SalesOrderDetail> getUnDispatchedOrderDetailForSystemUser(Long affiliateIndex,
            Long systemUserIndex)
    {
        return _salesOrderDetailLocalService.getUnDispatchedOrderDetailForSystemUser(affiliateIndex, systemUserIndex);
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
    @Override
    public com.alepo.se.crm.inventory.model.SalesOrderDetail updateSalesOrderDetail(
            com.alepo.se.crm.inventory.model.SalesOrderDetail salesOrderDetail)
    {
        return _salesOrderDetailLocalService.updateSalesOrderDetail(salesOrderDetail);
    }


    @Override
    public SalesOrderDetailLocalService getWrappedService()
    {
        return _salesOrderDetailLocalService;
    }


    @Override
    public void setWrappedService(SalesOrderDetailLocalService salesOrderDetailLocalService)
    {
        _salesOrderDetailLocalService = salesOrderDetailLocalService;
    }

    private SalesOrderDetailLocalService _salesOrderDetailLocalService;
}
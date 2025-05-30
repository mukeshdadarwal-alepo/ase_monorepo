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
 * Provides a wrapper for {@link SalesOrderLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SalesOrderLocalService
 * @generated
 */
public class SalesOrderLocalServiceWrapper implements SalesOrderLocalService, ServiceWrapper<SalesOrderLocalService>
{

    public SalesOrderLocalServiceWrapper(SalesOrderLocalService salesOrderLocalService)
    {
        _salesOrderLocalService = salesOrderLocalService;
    }


    /**
     * Adds the sales order to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SalesOrderLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param salesOrder the sales order
     * @return the sales order that was added
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesOrder addSalesOrder(com.alepo.se.crm.inventory.model.SalesOrder salesOrder)
    {
        return _salesOrderLocalService.addSalesOrder(salesOrder);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _salesOrderLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new sales order with the primary key. Does not add the sales order to the
     * database.
     *
     * @param salesOrderIndex the primary key for the new sales order
     * @return the new sales order
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesOrder createSalesOrder(long salesOrderIndex)
    {
        return _salesOrderLocalService.createSalesOrder(salesOrderIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _salesOrderLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the sales order with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SalesOrderLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param salesOrderIndex the primary key of the sales order
     * @return the sales order that was removed
     * @throws PortalException if a sales order with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesOrder deleteSalesOrder(long salesOrderIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _salesOrderLocalService.deleteSalesOrder(salesOrderIndex);
    }


    /**
     * Deletes the sales order from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SalesOrderLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param salesOrder the sales order
     * @return the sales order that was removed
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesOrder deleteSalesOrder(com.alepo.se.crm.inventory.model.SalesOrder salesOrder)
    {
        return _salesOrderLocalService.deleteSalesOrder(salesOrder);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _salesOrderLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _salesOrderLocalService.dynamicQuery();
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
        return _salesOrderLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.inventory.model.impl.SalesOrderModelImpl</code>.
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
        return _salesOrderLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.inventory.model.impl.SalesOrderModelImpl</code>.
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
        return _salesOrderLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _salesOrderLocalService.dynamicQueryCount(dynamicQuery);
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
        return _salesOrderLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.inventory.model.SalesOrder fetchSalesOrder(long salesOrderIndex)
    {
        return _salesOrderLocalService.fetchSalesOrder(salesOrderIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _salesOrderLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _salesOrderLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _salesOrderLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _salesOrderLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the sales order with the primary key.
     *
     * @param salesOrderIndex the primary key of the sales order
     * @return the sales order
     * @throws PortalException if a sales order with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesOrder getSalesOrder(long salesOrderIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _salesOrderLocalService.getSalesOrder(salesOrderIndex);
    }


    /**
     * Returns a range of all the sales orders.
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
     * <code>com.alepo.se.crm.inventory.model.impl.SalesOrderModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sales orders
     * @param end the upper bound of the range of sales orders (not inclusive)
     * @return the range of sales orders
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.SalesOrder> getSalesOrders(int start, int end)
    {
        return _salesOrderLocalService.getSalesOrders(start, end);
    }


    /**
     * Returns the number of sales orders.
     *
     * @return the number of sales orders
     */
    @Override
    public int getSalesOrdersCount()
    {
        return _salesOrderLocalService.getSalesOrdersCount();
    }


    /**
     * Retrieves the first undispached sales order for a given affiliate and system user.
     *
     * This method searches for orders that have not yet been dispatched, associated with
     * a specific affiliate and system user. If no such order exists, it returns null.
     *
     * @param affiliateIndex The index of the affiliate to match the order with.
     * @param systemUserIndex The index of the system user to match the order with.
     * @return The SalesOrder object if found, otherwise null. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesOrder getUnDispatchedOrderByAffiliateAndSystemUser(Long affiliateIndex, Long systemUserIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchSalesOrderException, com.liferay.portal.kernel.exception.SystemException
    {
        return _salesOrderLocalService.getUnDispatchedOrderByAffiliateAndSystemUser(affiliateIndex, systemUserIndex);
    }


    /**
     * Updates the sales order in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SalesOrderLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param salesOrder the sales order
     * @return the sales order that was updated
     */
    @Override
    public com.alepo.se.crm.inventory.model.SalesOrder updateSalesOrder(com.alepo.se.crm.inventory.model.SalesOrder salesOrder)
    {
        return _salesOrderLocalService.updateSalesOrder(salesOrder);
    }


    @Override
    public SalesOrderLocalService getWrappedService()
    {
        return _salesOrderLocalService;
    }


    @Override
    public void setWrappedService(SalesOrderLocalService salesOrderLocalService)
    {
        _salesOrderLocalService = salesOrderLocalService;
    }

    private SalesOrderLocalService _salesOrderLocalService;
}
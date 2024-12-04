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
 * Provides a wrapper for {@link StockTransferItemsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferItemsLocalService
 * @generated
 */
public class StockTransferItemsLocalServiceWrapper implements ServiceWrapper<StockTransferItemsLocalService>, StockTransferItemsLocalService
{

    public StockTransferItemsLocalServiceWrapper(StockTransferItemsLocalService stockTransferItemsLocalService)
    {
        _stockTransferItemsLocalService = stockTransferItemsLocalService;
    }


    /**
     * Adds the stock transfer items to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferItemsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param stockTransferItems the stock transfer items
     * @return the stock transfer items that was added
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferItems addStockTransferItems(
            com.alepo.se.crm.inventory.model.StockTransferItems stockTransferItems)
    {
        return _stockTransferItemsLocalService.addStockTransferItems(stockTransferItems);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferItemsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new stock transfer items with the primary key. Does not add the stock
     * transfer items to the database.
     *
     * @param transferItemIndex the primary key for the new stock transfer items
     * @return the new stock transfer items
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferItems createStockTransferItems(long transferItemIndex)
    {
        return _stockTransferItemsLocalService.createStockTransferItems(transferItemIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferItemsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the stock transfer items with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferItemsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param transferItemIndex the primary key of the stock transfer items
     * @return the stock transfer items that was removed
     * @throws PortalException if a stock transfer items with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferItems deleteStockTransferItems(long transferItemIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferItemsLocalService.deleteStockTransferItems(transferItemIndex);
    }


    /**
     * Deletes the stock transfer items from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferItemsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param stockTransferItems the stock transfer items
     * @return the stock transfer items that was removed
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferItems deleteStockTransferItems(
            com.alepo.se.crm.inventory.model.StockTransferItems stockTransferItems)
    {
        return _stockTransferItemsLocalService.deleteStockTransferItems(stockTransferItems);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _stockTransferItemsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _stockTransferItemsLocalService.dynamicQuery();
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
        return _stockTransferItemsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.inventory.model.impl.StockTransferItemsModelImpl</code>.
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
        return _stockTransferItemsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.inventory.model.impl.StockTransferItemsModelImpl</code>.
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
        return _stockTransferItemsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _stockTransferItemsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _stockTransferItemsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.inventory.model.StockTransferItems fetchStockTransferItems(long transferItemIndex)
    {
        return _stockTransferItemsLocalService.fetchStockTransferItems(transferItemIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _stockTransferItemsLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of StockTransferItems associated with a given transfer note index.
     *
     * @param noteIndex The index of the transfer note to search for related stock
     *            transfer items.
     * @return A list of StockTransferItems corresponding to the specified note index.
     * @throws SystemException if there is an error accessing the data
     *             source. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.StockTransferItems> getByTransferNoteIndex(long noteIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _stockTransferItemsLocalService.getByTransferNoteIndex(noteIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _stockTransferItemsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _stockTransferItemsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferItemsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the stock transfer items with the primary key.
     *
     * @param transferItemIndex the primary key of the stock transfer items
     * @return the stock transfer items
     * @throws PortalException if a stock transfer items with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferItems getStockTransferItems(long transferItemIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferItemsLocalService.getStockTransferItems(transferItemIndex);
    }


    /**
     * Returns a range of all the stock transfer itemses.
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
     * <code>com.alepo.se.crm.inventory.model.impl.StockTransferItemsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer itemses
     * @param end the upper bound of the range of stock transfer itemses (not inclusive)
     * @return the range of stock transfer itemses
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.StockTransferItems> getStockTransferItemses(int start, int end)
    {
        return _stockTransferItemsLocalService.getStockTransferItemses(start, end);
    }


    /**
     * Returns the number of stock transfer itemses.
     *
     * @return the number of stock transfer itemses
     */
    @Override
    public int getStockTransferItemsesCount()
    {
        return _stockTransferItemsLocalService.getStockTransferItemsesCount();
    }


    /**
     * Updates the stock transfer items in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferItemsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param stockTransferItems the stock transfer items
     * @return the stock transfer items that was updated
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferItems updateStockTransferItems(
            com.alepo.se.crm.inventory.model.StockTransferItems stockTransferItems)
    {
        return _stockTransferItemsLocalService.updateStockTransferItems(stockTransferItems);
    }


    @Override
    public StockTransferItemsLocalService getWrappedService()
    {
        return _stockTransferItemsLocalService;
    }


    @Override
    public void setWrappedService(StockTransferItemsLocalService stockTransferItemsLocalService)
    {
        _stockTransferItemsLocalService = stockTransferItemsLocalService;
    }

    private StockTransferItemsLocalService _stockTransferItemsLocalService;
}
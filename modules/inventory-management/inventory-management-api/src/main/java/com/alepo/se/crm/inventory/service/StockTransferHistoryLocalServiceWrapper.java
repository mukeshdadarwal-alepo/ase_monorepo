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

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link StockTransferHistoryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferHistoryLocalService
 * @generated
 */
public class StockTransferHistoryLocalServiceWrapper implements ServiceWrapper<StockTransferHistoryLocalService>, StockTransferHistoryLocalService
{

    public StockTransferHistoryLocalServiceWrapper(StockTransferHistoryLocalService stockTransferHistoryLocalService)
    {
        _stockTransferHistoryLocalService = stockTransferHistoryLocalService;
    }


    /**
     * Adds the stock transfer history to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param stockTransferHistory the stock transfer history
     * @return the stock transfer history that was added
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferHistory addStockTransferHistory(
            com.alepo.se.crm.inventory.model.StockTransferHistory stockTransferHistory)
    {
        return _stockTransferHistoryLocalService.addStockTransferHistory(stockTransferHistory);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferHistoryLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new stock transfer history with the primary key. Does not add the stock
     * transfer history to the database.
     *
     * @param id the primary key for the new stock transfer history
     * @return the new stock transfer history
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferHistory createStockTransferHistory(long id)
    {
        return _stockTransferHistoryLocalService.createStockTransferHistory(id);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferHistoryLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the stock transfer history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param id the primary key of the stock transfer history
     * @return the stock transfer history that was removed
     * @throws PortalException if a stock transfer history with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferHistory deleteStockTransferHistory(long id)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferHistoryLocalService.deleteStockTransferHistory(id);
    }


    /**
     * Deletes the stock transfer history from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param stockTransferHistory the stock transfer history
     * @return the stock transfer history that was removed
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferHistory deleteStockTransferHistory(
            com.alepo.se.crm.inventory.model.StockTransferHistory stockTransferHistory)
    {
        return _stockTransferHistoryLocalService.deleteStockTransferHistory(stockTransferHistory);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _stockTransferHistoryLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _stockTransferHistoryLocalService.dynamicQuery();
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
        return _stockTransferHistoryLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.inventory.model.impl.StockTransferHistoryModelImpl</code>.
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
        return _stockTransferHistoryLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.inventory.model.impl.StockTransferHistoryModelImpl</code>.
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
        return _stockTransferHistoryLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _stockTransferHistoryLocalService.dynamicQueryCount(dynamicQuery);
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
        return _stockTransferHistoryLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.inventory.model.StockTransferHistory fetchStockTransferHistory(long id)
    {
        return _stockTransferHistoryLocalService.fetchStockTransferHistory(id);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _stockTransferHistoryLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _stockTransferHistoryLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _stockTransferHistoryLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferHistoryLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns a range of all the stock transfer histories.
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
     * <code>com.alepo.se.crm.inventory.model.impl.StockTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer histories
     * @param end the upper bound of the range of stock transfer histories (not inclusive)
     * @return the range of stock transfer histories
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.StockTransferHistory> getStockTransferHistories(int start, int end)
    {
        return _stockTransferHistoryLocalService.getStockTransferHistories(start, end);
    }


    /**
     * Returns the number of stock transfer histories.
     *
     * @return the number of stock transfer histories
     */
    @Override
    public int getStockTransferHistoriesCount()
    {
        return _stockTransferHistoryLocalService.getStockTransferHistoriesCount();
    }


    /**
     * Returns the stock transfer history with the primary key.
     *
     * @param id the primary key of the stock transfer history
     * @return the stock transfer history
     * @throws PortalException if a stock transfer history with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferHistory getStockTransferHistory(long id)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferHistoryLocalService.getStockTransferHistory(id);
    }


    /**
     * Updates the stock transfer history in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param stockTransferHistory the stock transfer history
     * @return the stock transfer history that was updated
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferHistory updateStockTransferHistory(
            com.alepo.se.crm.inventory.model.StockTransferHistory stockTransferHistory)
    {
        return _stockTransferHistoryLocalService.updateStockTransferHistory(stockTransferHistory);
    }


    @Override
    public StockTransferHistoryLocalService getWrappedService()
    {
        return _stockTransferHistoryLocalService;
    }


    @Override
    public void setWrappedService(StockTransferHistoryLocalService stockTransferHistoryLocalService)
    {
        _stockTransferHistoryLocalService = stockTransferHistoryLocalService;
    }

    private StockTransferHistoryLocalService _stockTransferHistoryLocalService;
}
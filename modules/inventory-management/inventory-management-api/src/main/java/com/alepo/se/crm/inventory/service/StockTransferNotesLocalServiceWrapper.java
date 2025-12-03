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
 * Provides a wrapper for {@link StockTransferNotesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferNotesLocalService
 * @generated
 */
public class StockTransferNotesLocalServiceWrapper implements ServiceWrapper<StockTransferNotesLocalService>, StockTransferNotesLocalService
{

    public StockTransferNotesLocalServiceWrapper(StockTransferNotesLocalService stockTransferNotesLocalService)
    {
        _stockTransferNotesLocalService = stockTransferNotesLocalService;
    }


    /**
     * Adds the stock transfer notes to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferNotesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param stockTransferNotes the stock transfer notes
     * @return the stock transfer notes that was added
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferNotes addStockTransferNotes(
            com.alepo.se.crm.inventory.model.StockTransferNotes stockTransferNotes)
    {
        return _stockTransferNotesLocalService.addStockTransferNotes(stockTransferNotes);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferNotesLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new stock transfer notes with the primary key. Does not add the stock
     * transfer notes to the database.
     *
     * @param noteIndex the primary key for the new stock transfer notes
     * @return the new stock transfer notes
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferNotes createStockTransferNotes(long noteIndex)
    {
        return _stockTransferNotesLocalService.createStockTransferNotes(noteIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferNotesLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the stock transfer notes with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferNotesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param noteIndex the primary key of the stock transfer notes
     * @return the stock transfer notes that was removed
     * @throws PortalException if a stock transfer notes with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferNotes deleteStockTransferNotes(long noteIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferNotesLocalService.deleteStockTransferNotes(noteIndex);
    }


    /**
     * Deletes the stock transfer notes from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferNotesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param stockTransferNotes the stock transfer notes
     * @return the stock transfer notes that was removed
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferNotes deleteStockTransferNotes(
            com.alepo.se.crm.inventory.model.StockTransferNotes stockTransferNotes)
    {
        return _stockTransferNotesLocalService.deleteStockTransferNotes(stockTransferNotes);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _stockTransferNotesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _stockTransferNotesLocalService.dynamicQuery();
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
        return _stockTransferNotesLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.inventory.model.impl.StockTransferNotesModelImpl</code>.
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
        return _stockTransferNotesLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.inventory.model.impl.StockTransferNotesModelImpl</code>.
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
        return _stockTransferNotesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _stockTransferNotesLocalService.dynamicQueryCount(dynamicQuery);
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
        return _stockTransferNotesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.inventory.model.StockTransferNotes fetchStockTransferNotes(long noteIndex)
    {
        return _stockTransferNotesLocalService.fetchStockTransferNotes(noteIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _stockTransferNotesLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of stock transfer notes for a given affiliate.
     *
     * @param affiliateName The name of the affiliate whose stock transfer notes are to be
     *            retrieved.
     * @return A list of StockTransferNotes associated with the specified affiliate name.
     * @throws SystemException if there is an issue accessing the
     *             data. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.StockTransferNotes> getAffiliateStocks(String affiliateName)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _stockTransferNotesLocalService.getAffiliateStocks(affiliateName);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _stockTransferNotesLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _stockTransferNotesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferNotesLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the stock transfer notes with the primary key.
     *
     * @param noteIndex the primary key of the stock transfer notes
     * @return the stock transfer notes
     * @throws PortalException if a stock transfer notes with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferNotes getStockTransferNotes(long noteIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferNotesLocalService.getStockTransferNotes(noteIndex);
    }


    /**
     * Returns a range of all the stock transfer noteses.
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
     * <code>com.alepo.se.crm.inventory.model.impl.StockTransferNotesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer noteses
     * @param end the upper bound of the range of stock transfer noteses (not inclusive)
     * @return the range of stock transfer noteses
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.StockTransferNotes> getStockTransferNoteses(int start, int end)
    {
        return _stockTransferNotesLocalService.getStockTransferNoteses(start, end);
    }


    /**
     * Returns the number of stock transfer noteses.
     *
     * @return the number of stock transfer noteses
     */
    @Override
    public int getStockTransferNotesesCount()
    {
        return _stockTransferNotesLocalService.getStockTransferNotesesCount();
    }


    /**
     * Updates the stock transfer notes in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferNotesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param stockTransferNotes the stock transfer notes
     * @return the stock transfer notes that was updated
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferNotes updateStockTransferNotes(
            com.alepo.se.crm.inventory.model.StockTransferNotes stockTransferNotes)
    {
        return _stockTransferNotesLocalService.updateStockTransferNotes(stockTransferNotes);
    }


    @Override
    public StockTransferNotesLocalService getWrappedService()
    {
        return _stockTransferNotesLocalService;
    }


    @Override
    public void setWrappedService(StockTransferNotesLocalService stockTransferNotesLocalService)
    {
        _stockTransferNotesLocalService = stockTransferNotesLocalService;
    }

    private StockTransferNotesLocalService _stockTransferNotesLocalService;
}
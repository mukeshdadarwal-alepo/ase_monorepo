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
 * Provides a wrapper for {@link InventoryRepositoryHistoryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see InventoryRepositoryHistoryLocalService
 * @generated
 */
public class InventoryRepositoryHistoryLocalServiceWrapper
        implements
            InventoryRepositoryHistoryLocalService,
            ServiceWrapper<InventoryRepositoryHistoryLocalService>
{

    public InventoryRepositoryHistoryLocalServiceWrapper(InventoryRepositoryHistoryLocalService inventoryRepositoryHistoryLocalService)
    {
        _inventoryRepositoryHistoryLocalService = inventoryRepositoryHistoryLocalService;
    }


    /**
     * Adds the inventory repository history to the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryRepositoryHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryRepositoryHistory the inventory repository history
     * @return the inventory repository history that was added
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepositoryHistory addInventoryRepositoryHistory(
            com.alepo.se.crm.inventory.model.InventoryRepositoryHistory inventoryRepositoryHistory)
    {
        return _inventoryRepositoryHistoryLocalService.addInventoryRepositoryHistory(inventoryRepositoryHistory);
    }


    /**
     * Creates a new inventory repository history with the primary key. Does not add the
     * inventory repository history to the database.
     *
     * @param inventoryRepositoryHistoryIndex the primary key for the new inventory
     *            repository history
     * @return the new inventory repository history
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepositoryHistory createInventoryRepositoryHistory(long inventoryRepositoryHistoryIndex)
    {
        return _inventoryRepositoryHistoryLocalService.createInventoryRepositoryHistory(inventoryRepositoryHistoryIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryRepositoryHistoryLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the inventory repository history from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryRepositoryHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryRepositoryHistory the inventory repository history
     * @return the inventory repository history that was removed
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepositoryHistory deleteInventoryRepositoryHistory(
            com.alepo.se.crm.inventory.model.InventoryRepositoryHistory inventoryRepositoryHistory)
    {
        return _inventoryRepositoryHistoryLocalService.deleteInventoryRepositoryHistory(inventoryRepositoryHistory);
    }


    /**
     * Deletes the inventory repository history with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryRepositoryHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryRepositoryHistoryIndex the primary key of the inventory repository
     *            history
     * @return the inventory repository history that was removed
     * @throws PortalException if a inventory repository history with the primary key
     *             could not be found
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepositoryHistory deleteInventoryRepositoryHistory(long inventoryRepositoryHistoryIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryRepositoryHistoryLocalService.deleteInventoryRepositoryHistory(inventoryRepositoryHistoryIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryRepositoryHistoryLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _inventoryRepositoryHistoryLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _inventoryRepositoryHistoryLocalService.dynamicQuery();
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
        return _inventoryRepositoryHistoryLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryRepositoryHistoryModelImpl</code>.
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
        return _inventoryRepositoryHistoryLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryRepositoryHistoryModelImpl</code>.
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
        return _inventoryRepositoryHistoryLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _inventoryRepositoryHistoryLocalService.dynamicQueryCount(dynamicQuery);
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
        return _inventoryRepositoryHistoryLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepositoryHistory fetchInventoryRepositoryHistory(long inventoryRepositoryHistoryIndex)
    {
        return _inventoryRepositoryHistoryLocalService.fetchInventoryRepositoryHistory(inventoryRepositoryHistoryIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _inventoryRepositoryHistoryLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _inventoryRepositoryHistoryLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns a range of all the inventory repository histories.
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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryRepositoryHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory repository histories
     * @param end the upper bound of the range of inventory repository histories (not
     *            inclusive)
     * @return the range of inventory repository histories
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepositoryHistory> getInventoryRepositoryHistories(int start, int end)
    {
        return _inventoryRepositoryHistoryLocalService.getInventoryRepositoryHistories(start, end);
    }


    /**
     * Returns the number of inventory repository histories.
     *
     * @return the number of inventory repository histories
     */
    @Override
    public int getInventoryRepositoryHistoriesCount()
    {
        return _inventoryRepositoryHistoryLocalService.getInventoryRepositoryHistoriesCount();
    }


    /**
     * Returns the inventory repository history with the primary key.
     *
     * @param inventoryRepositoryHistoryIndex the primary key of the inventory repository
     *            history
     * @return the inventory repository history
     * @throws PortalException if a inventory repository history with the primary key
     *             could not be found
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepositoryHistory getInventoryRepositoryHistory(long inventoryRepositoryHistoryIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryRepositoryHistoryLocalService.getInventoryRepositoryHistory(inventoryRepositoryHistoryIndex);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _inventoryRepositoryHistoryLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryRepositoryHistoryLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the inventory repository history in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryRepositoryHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryRepositoryHistory the inventory repository history
     * @return the inventory repository history that was updated
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepositoryHistory updateInventoryRepositoryHistory(
            com.alepo.se.crm.inventory.model.InventoryRepositoryHistory inventoryRepositoryHistory)
    {
        return _inventoryRepositoryHistoryLocalService.updateInventoryRepositoryHistory(inventoryRepositoryHistory);
    }


    @Override
    public InventoryRepositoryHistoryLocalService getWrappedService()
    {
        return _inventoryRepositoryHistoryLocalService;
    }


    @Override
    public void setWrappedService(InventoryRepositoryHistoryLocalService inventoryRepositoryHistoryLocalService)
    {
        _inventoryRepositoryHistoryLocalService = inventoryRepositoryHistoryLocalService;
    }

    private InventoryRepositoryHistoryLocalService _inventoryRepositoryHistoryLocalService;
}
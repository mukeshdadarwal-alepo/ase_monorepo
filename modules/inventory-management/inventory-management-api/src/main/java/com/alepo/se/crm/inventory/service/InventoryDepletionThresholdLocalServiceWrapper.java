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
 * Provides a wrapper for {@link InventoryDepletionThresholdLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see InventoryDepletionThresholdLocalService
 * @generated
 */
public class InventoryDepletionThresholdLocalServiceWrapper
        implements
            InventoryDepletionThresholdLocalService,
            ServiceWrapper<InventoryDepletionThresholdLocalService>
{

    public InventoryDepletionThresholdLocalServiceWrapper(InventoryDepletionThresholdLocalService inventoryDepletionThresholdLocalService)
    {
        _inventoryDepletionThresholdLocalService = inventoryDepletionThresholdLocalService;
    }


    /**
     * Adds the inventory depletion threshold to the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryDepletionThresholdLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryDepletionThreshold the inventory depletion threshold
     * @return the inventory depletion threshold that was added
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryDepletionThreshold addInventoryDepletionThreshold(
            com.alepo.se.crm.inventory.model.InventoryDepletionThreshold inventoryDepletionThreshold)
    {
        return _inventoryDepletionThresholdLocalService.addInventoryDepletionThreshold(inventoryDepletionThreshold);
    }


    /**
     * Creates a new inventory depletion threshold with the primary key. Does not add the
     * inventory depletion threshold to the database.
     *
     * @param thresholdIndex the primary key for the new inventory depletion threshold
     * @return the new inventory depletion threshold
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryDepletionThreshold createInventoryDepletionThreshold(long thresholdIndex)
    {
        return _inventoryDepletionThresholdLocalService.createInventoryDepletionThreshold(thresholdIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryDepletionThresholdLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the inventory depletion threshold from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryDepletionThresholdLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryDepletionThreshold the inventory depletion threshold
     * @return the inventory depletion threshold that was removed
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryDepletionThreshold deleteInventoryDepletionThreshold(
            com.alepo.se.crm.inventory.model.InventoryDepletionThreshold inventoryDepletionThreshold)
    {
        return _inventoryDepletionThresholdLocalService.deleteInventoryDepletionThreshold(inventoryDepletionThreshold);
    }


    /**
     * Deletes the inventory depletion threshold with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryDepletionThresholdLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param thresholdIndex the primary key of the inventory depletion threshold
     * @return the inventory depletion threshold that was removed
     * @throws PortalException if a inventory depletion threshold with the primary key
     *             could not be found
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryDepletionThreshold deleteInventoryDepletionThreshold(long thresholdIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryDepletionThresholdLocalService.deleteInventoryDepletionThreshold(thresholdIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryDepletionThresholdLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _inventoryDepletionThresholdLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _inventoryDepletionThresholdLocalService.dynamicQuery();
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
        return _inventoryDepletionThresholdLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryDepletionThresholdModelImpl</code>.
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
        return _inventoryDepletionThresholdLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryDepletionThresholdModelImpl</code>.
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
        return _inventoryDepletionThresholdLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _inventoryDepletionThresholdLocalService.dynamicQueryCount(dynamicQuery);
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
        return _inventoryDepletionThresholdLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.inventory.model.InventoryDepletionThreshold fetchInventoryDepletionThreshold(long thresholdIndex)
    {
        return _inventoryDepletionThresholdLocalService.fetchInventoryDepletionThreshold(thresholdIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _inventoryDepletionThresholdLocalService.getActionableDynamicQuery();
    }


    /**
     * Fetches a list of InventoryDepletionThreshold objects associated with a specific
     * affiliate index.
     *
     * @param affiliateIndex The index of the affiliate for which inventory depletion
     *            thresholds are to be fetched.
     * @return A list of InventoryDepletionThreshold objects for the given affiliate
     *         index. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryDepletionThreshold> getByAffiliateIndex(long affiliateIndex)
    {
        return _inventoryDepletionThresholdLocalService.getByAffiliateIndex(affiliateIndex);
    }


    /**
     * Retrieves a map of inventory type indexes to their corresponding depletion
     * threshold values for a given affiliate.
     *
     * @param affiliateIndex The index of the affiliate for which the depletion thresholds
     *            are to be retrieved.
     * @return A map where the keys are inventory type indexes and the values are the
     *         associated depletion threshold values. @AIGeneratedComment.
     */
    @Override
    public java.util.Map<Long, Long> getDepletionThresholdList(long affiliateIndex)
    {
        return _inventoryDepletionThresholdLocalService.getDepletionThresholdList(affiliateIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _inventoryDepletionThresholdLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the inventory depletion threshold with the primary key.
     *
     * @param thresholdIndex the primary key of the inventory depletion threshold
     * @return the inventory depletion threshold
     * @throws PortalException if a inventory depletion threshold with the primary key
     *             could not be found
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryDepletionThreshold getInventoryDepletionThreshold(long thresholdIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryDepletionThresholdLocalService.getInventoryDepletionThreshold(thresholdIndex);
    }


    /**
     * Retrieves a specific InventoryDepletionThreshold based on the affiliate index and
     * inventory type index.
     *
     * @param affiliateIndex The index of the affiliate.
     * @param inventoryTypeIndex The index of the inventory type.
     * @return The InventoryDepletionThreshold object corresponding to the given indexes,
     *         or null if not found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryDepletionThreshold getInventoryDepletionThreshold(long affiliateIndex, long inventoryTypeIndex)
    {
        return _inventoryDepletionThresholdLocalService.getInventoryDepletionThreshold(affiliateIndex, inventoryTypeIndex);
    }


    /**
     * Returns a range of all the inventory depletion thresholds.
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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @return the range of inventory depletion thresholds
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryDepletionThreshold> getInventoryDepletionThresholds(int start, int end)
    {
        return _inventoryDepletionThresholdLocalService.getInventoryDepletionThresholds(start, end);
    }


    /**
     * Returns the number of inventory depletion thresholds.
     *
     * @return the number of inventory depletion thresholds
     */
    @Override
    public int getInventoryDepletionThresholdsCount()
    {
        return _inventoryDepletionThresholdLocalService.getInventoryDepletionThresholdsCount();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _inventoryDepletionThresholdLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryDepletionThresholdLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the inventory depletion threshold in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryDepletionThresholdLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryDepletionThreshold the inventory depletion threshold
     * @return the inventory depletion threshold that was updated
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryDepletionThreshold updateInventoryDepletionThreshold(
            com.alepo.se.crm.inventory.model.InventoryDepletionThreshold inventoryDepletionThreshold)
    {
        return _inventoryDepletionThresholdLocalService.updateInventoryDepletionThreshold(inventoryDepletionThreshold);
    }


    @Override
    public InventoryDepletionThresholdLocalService getWrappedService()
    {
        return _inventoryDepletionThresholdLocalService;
    }


    @Override
    public void setWrappedService(InventoryDepletionThresholdLocalService inventoryDepletionThresholdLocalService)
    {
        _inventoryDepletionThresholdLocalService = inventoryDepletionThresholdLocalService;
    }

    private InventoryDepletionThresholdLocalService _inventoryDepletionThresholdLocalService;
}
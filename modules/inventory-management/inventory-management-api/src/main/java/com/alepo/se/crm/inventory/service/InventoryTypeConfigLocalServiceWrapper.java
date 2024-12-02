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
 * Provides a wrapper for {@link InventoryTypeConfigLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see InventoryTypeConfigLocalService
 * @generated
 */
public class InventoryTypeConfigLocalServiceWrapper implements InventoryTypeConfigLocalService, ServiceWrapper<InventoryTypeConfigLocalService>
{

    public InventoryTypeConfigLocalServiceWrapper(InventoryTypeConfigLocalService inventoryTypeConfigLocalService)
    {
        _inventoryTypeConfigLocalService = inventoryTypeConfigLocalService;
    }


    /**
     * Adds the inventory type config to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryTypeConfigLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryTypeConfig the inventory type config
     * @return the inventory type config that was added
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryTypeConfig addInventoryTypeConfig(
            com.alepo.se.crm.inventory.model.InventoryTypeConfig inventoryTypeConfig)
    {
        return _inventoryTypeConfigLocalService.addInventoryTypeConfig(inventoryTypeConfig);
    }


    /**
     * Creates a new inventory type config with the primary key. Does not add the
     * inventory type config to the database.
     *
     * @param configIndex the primary key for the new inventory type config
     * @return the new inventory type config
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryTypeConfig createInventoryTypeConfig(long configIndex)
    {
        return _inventoryTypeConfigLocalService.createInventoryTypeConfig(configIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryTypeConfigLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the inventory type config from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryTypeConfigLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryTypeConfig the inventory type config
     * @return the inventory type config that was removed
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryTypeConfig deleteInventoryTypeConfig(
            com.alepo.se.crm.inventory.model.InventoryTypeConfig inventoryTypeConfig)
    {
        return _inventoryTypeConfigLocalService.deleteInventoryTypeConfig(inventoryTypeConfig);
    }


    /**
     * Deletes the inventory type config with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryTypeConfigLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param configIndex the primary key of the inventory type config
     * @return the inventory type config that was removed
     * @throws PortalException if a inventory type config with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryTypeConfig deleteInventoryTypeConfig(long configIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryTypeConfigLocalService.deleteInventoryTypeConfig(configIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryTypeConfigLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _inventoryTypeConfigLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _inventoryTypeConfigLocalService.dynamicQuery();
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
        return _inventoryTypeConfigLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryTypeConfigModelImpl</code>.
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
        return _inventoryTypeConfigLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryTypeConfigModelImpl</code>.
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
        return _inventoryTypeConfigLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _inventoryTypeConfigLocalService.dynamicQueryCount(dynamicQuery);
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
        return _inventoryTypeConfigLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.inventory.model.InventoryTypeConfig fetchInventoryTypeConfig(long configIndex)
    {
        return _inventoryTypeConfigLocalService.fetchInventoryTypeConfig(configIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _inventoryTypeConfigLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves the configuration settings for a specific inventory type index.
     *
     * @param inventoryTypeIndex The index of the inventory type whose configuration is
     *            being requested.
     * @return The InventoryTypeConfig object containing the configuration for the
     *         specified inventory type index. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryTypeConfig getConfigByInventoryTypeIndex(Long inventoryTypeIndex)
    {
        return _inventoryTypeConfigLocalService.getConfigByInventoryTypeIndex(inventoryTypeIndex);
    }


    /**
     * Obtains the discount policy for a given inventory type index.
     *
     * @param inventoryTypeIndex The index of the inventory type whose discount policy is
     *            to be retrieved.
     * @return The DiscountPolicies object related to the specified inventory type index,
     *         or null if no policy is found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.DiscountPolicies getDiscountPolicyByInventoryTypeIndex(Long inventoryTypeIndex)
    {
        return _inventoryTypeConfigLocalService.getDiscountPolicyByInventoryTypeIndex(inventoryTypeIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _inventoryTypeConfigLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the inventory type config with the primary key.
     *
     * @param configIndex the primary key of the inventory type config
     * @return the inventory type config
     * @throws PortalException if a inventory type config with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryTypeConfig getInventoryTypeConfig(long configIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryTypeConfigLocalService.getInventoryTypeConfig(configIndex);
    }


    /**
     * Returns a range of all the inventory type configs.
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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryTypeConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory type configs
     * @param end the upper bound of the range of inventory type configs (not inclusive)
     * @return the range of inventory type configs
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryTypeConfig> getInventoryTypeConfigs(int start, int end)
    {
        return _inventoryTypeConfigLocalService.getInventoryTypeConfigs(start, end);
    }


    /**
     * Returns the number of inventory type configs.
     *
     * @return the number of inventory type configs
     */
    @Override
    public int getInventoryTypeConfigsCount()
    {
        return _inventoryTypeConfigLocalService.getInventoryTypeConfigsCount();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _inventoryTypeConfigLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryTypeConfigLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Retrieves a list of state tax types based on the provided inventory type index.
     *
     * @param inventoryTypeIndex The index of the inventory type used to filter state tax
     *            types.
     * @return A list of TaxTypes objects that correspond to the given inventory type
     *         index. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.TaxTypes> getStateTaxTypesByInventoryTypeIndex(Long inventoryTypeIndex)
    {
        return _inventoryTypeConfigLocalService.getStateTaxTypesByInventoryTypeIndex(inventoryTypeIndex);
    }


    /**
     * Fetches the tax types associated with a specific inventory type index.
     *
     * @param inventoryTypeIndex The index of the inventory type for which tax types are
     *            to be retrieved.
     * @return The TaxTypes object associated with the specified inventory type index, or
     *         null if not found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.TaxTypes getTaxTypesByInventoryTypeIndex(Long inventoryTypeIndex)
    {
        return _inventoryTypeConfigLocalService.getTaxTypesByInventoryTypeIndex(inventoryTypeIndex);
    }


    /**
     * Updates the inventory type config in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryTypeConfigLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryTypeConfig the inventory type config
     * @return the inventory type config that was updated
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryTypeConfig updateInventoryTypeConfig(
            com.alepo.se.crm.inventory.model.InventoryTypeConfig inventoryTypeConfig)
    {
        return _inventoryTypeConfigLocalService.updateInventoryTypeConfig(inventoryTypeConfig);
    }


    @Override
    public InventoryTypeConfigLocalService getWrappedService()
    {
        return _inventoryTypeConfigLocalService;
    }


    @Override
    public void setWrappedService(InventoryTypeConfigLocalService inventoryTypeConfigLocalService)
    {
        _inventoryTypeConfigLocalService = inventoryTypeConfigLocalService;
    }

    private InventoryTypeConfigLocalService _inventoryTypeConfigLocalService;
}
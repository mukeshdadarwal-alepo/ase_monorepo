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
 * Provides a wrapper for {@link InventoryTypeLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see InventoryTypeLocalService
 * @generated
 */
public class InventoryTypeLocalServiceWrapper implements InventoryTypeLocalService, ServiceWrapper<InventoryTypeLocalService>
{

    public InventoryTypeLocalServiceWrapper(InventoryTypeLocalService inventoryTypeLocalService)
    {
        _inventoryTypeLocalService = inventoryTypeLocalService;
    }


    /**
     * Adds the inventory type to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryTypeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryType the inventory type
     * @return the inventory type that was added
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryType addInventoryType(com.alepo.se.crm.inventory.model.InventoryType inventoryType)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryTypeLocalService.addInventoryType(inventoryType);
    }


    /**
     * Creates a new inventory type with the primary key. Does not add the inventory type
     * to the database.
     *
     * @param inventoryTypeIndex the primary key for the new inventory type
     * @return the new inventory type
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryType createInventoryType(long inventoryTypeIndex)
    {
        return _inventoryTypeLocalService.createInventoryType(inventoryTypeIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryTypeLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the inventory type from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryTypeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryType the inventory type
     * @return the inventory type that was removed
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryType deleteInventoryType(com.alepo.se.crm.inventory.model.InventoryType inventoryType)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryTypeLocalService.deleteInventoryType(inventoryType);
    }


    /**
     * Deletes the inventory type with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryTypeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryTypeIndex the primary key of the inventory type
     * @return the inventory type that was removed
     * @throws PortalException if a inventory type with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryType deleteInventoryType(long inventoryTypeIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryTypeLocalService.deleteInventoryType(inventoryTypeIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryTypeLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _inventoryTypeLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _inventoryTypeLocalService.dynamicQuery();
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
        return _inventoryTypeLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryTypeModelImpl</code>.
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
        return _inventoryTypeLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryTypeModelImpl</code>.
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
        return _inventoryTypeLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _inventoryTypeLocalService.dynamicQueryCount(dynamicQuery);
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
        return _inventoryTypeLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.inventory.model.InventoryType fetchInventoryType(long inventoryTypeIndex)
    {
        return _inventoryTypeLocalService.fetchInventoryType(inventoryTypeIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _inventoryTypeLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of all InventoryType objects that are marked with the specified
     * saleable tag.
     *
     * @param tagName The tag name to filter the InventoryType objects by.
     * @return A list of InventoryType objects that have the specified saleable tag.
     * @throws SystemException if there is a system error while retrieving the inventory
     *             types. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryType> getAllInventoryBySalableTag(String tagName)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryTypeLocalService.getAllInventoryBySalableTag(tagName);
    }


    /**
     * Retrieves a list of all InventoryType objects that are marked as saleable.
     *
     * @return A list of all saleable InventoryType objects.
     * @throws SystemException if there is a system error while retrieving the
     *             inventory. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryType> getAllSaleableInventory()
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryTypeLocalService.getAllSaleableInventory();
    }


    /**
     * Retrieves all unique tags associated with saleable inventory items.
     *
     * @return A set of unique tags from saleable inventory items.
     * @throws SystemException if there is a system error while retrieving the
     *             tags. @AIGeneratedComment.
     */
    @Override
    public java.util.Set<String> getAllSaleableTags() throws com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryTypeLocalService.getAllSaleableTags();
    }


    /**
     * Retrieves a list of InventoryType objects filtered by category and subcategory.
     *
     * @param category The category ID to filter by.
     * @param subCategory The subcategory ID to filter by.
     * @return A list of InventoryType objects that match the given category and
     *         subcategory.
     * @throws NoSuchInventoryTypeException if no InventoryType is found for the provided
     *             category and subcategory.
     * @throws SystemException if there is a system error while retrieving the
     *             data. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryType> getByCategoryAndSubcategory(int category, int subCategory)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryTypeLocalService.getByCategoryAndSubcategory(category, subCategory);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _inventoryTypeLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the inventory type with the primary key.
     *
     * @param inventoryTypeIndex the primary key of the inventory type
     * @return the inventory type
     * @throws PortalException if a inventory type with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryType getInventoryType(long inventoryTypeIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryTypeLocalService.getInventoryType(inventoryTypeIndex);
    }


    /**
     * Retrieves an InventoryType object based on the given inventory type name.
     *
     * @param inventoryTypeName The name of the inventory type to retrieve.
     * @return The InventoryType object associated with the given name.
     * @throws NoSuchInventoryTypeException if the inventory type name does not correspond
     *             to an existing inventory type.
     * @throws SystemException if there is a system-level error during
     *             retrieval. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryType getInventoryType(String inventoryTypeName)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryTypeLocalService.getInventoryType(inventoryTypeName);
    }


    /**
     * Returns a range of all the inventory types.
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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @return the range of inventory types
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryType> getInventoryTypes(int start, int end)
    {
        return _inventoryTypeLocalService.getInventoryTypes(start, end);
    }


    /**
     * Returns the number of inventory types.
     *
     * @return the number of inventory types
     */
    @Override
    public int getInventoryTypesCount()
    {
        return _inventoryTypeLocalService.getInventoryTypesCount();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _inventoryTypeLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryTypeLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Retrieves a list of saleable devices from the inventory.
     *
     * @return A list of InventoryType objects representing saleable devices.
     * @throws NoSuchInventoryTypeException if no saleable device InventoryType is found.
     * @throws SystemException if there is a system error while retrieving the
     *             devices. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryType> getSaleableDevices()
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryTypeLocalService.getSaleableDevices();
    }


    /**
     * Retrieves a list of saleable vouchers from the inventory.
     *
     * @return A list of InventoryType objects representing saleable vouchers.
     * @throws NoSuchInventoryTypeException if no saleable voucher InventoryType is found.
     * @throws SystemException if there is a system error while retrieving the
     *             vouchers. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryType> getSaleableVouchers()
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryTypeLocalService.getSaleableVouchers();
    }


    /**
     * Updates the inventory type in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryTypeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryType the inventory type
     * @return the inventory type that was updated
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryType updateInventoryType(com.alepo.se.crm.inventory.model.InventoryType inventoryType)
    {
        return _inventoryTypeLocalService.updateInventoryType(inventoryType);
    }


    @Override
    public InventoryTypeLocalService getWrappedService()
    {
        return _inventoryTypeLocalService;
    }


    @Override
    public void setWrappedService(InventoryTypeLocalService inventoryTypeLocalService)
    {
        _inventoryTypeLocalService = inventoryTypeLocalService;
    }

    private InventoryTypeLocalService _inventoryTypeLocalService;
}
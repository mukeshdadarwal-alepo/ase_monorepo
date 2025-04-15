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

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.service.ServiceWrapper;

import java.util.Map;


/**
 * Provides a wrapper for {@link InventoryRepositoryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see InventoryRepositoryLocalService
 * @generated
 */
public class InventoryRepositoryLocalServiceWrapper implements InventoryRepositoryLocalService, ServiceWrapper<InventoryRepositoryLocalService>
{

    public InventoryRepositoryLocalServiceWrapper(InventoryRepositoryLocalService inventoryRepositoryLocalService)
    {
        _inventoryRepositoryLocalService = inventoryRepositoryLocalService;
    }


    /**
     * Adds the inventory repository to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryRepositoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryRepository the inventory repository
     * @return the inventory repository that was added
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository addInventoryRepository(
            com.alepo.se.crm.inventory.model.InventoryRepository inventoryRepository) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.addInventoryRepository(inventoryRepository);
    }


    /**
     * Allocates an inventory item to a subscriber without specifying an affiliate.
     *
     * @param subscriberIndex The index of the subscriber to allocate the inventory to.
     * @param inventoryItem The inventory item to be allocated. @AIGeneratedComment.
     */
    @Override
    public void allocateInventory(long subscriberIndex, String inventoryItem)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _inventoryRepositoryLocalService.allocateInventory(subscriberIndex, inventoryItem);
    }


    /**
     * Allocates an inventory item to a subscriber, with an option to bypass status
     * checks.
     *
     * @param subscriberIndex The index of the subscriber to allocate the inventory to.
     * @param inventoryItem The inventory item to be allocated.
     * @param withOutStatusCheck If true, allocation will ignore status checks; otherwise,
     *            status checks are performed. @AIGeneratedComment.
     */
    @Override
    public void allocateInventory(long subscriberIndex, String inventoryItem, boolean withOutStatusCheck)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _inventoryRepositoryLocalService.allocateInventory(subscriberIndex, inventoryItem, withOutStatusCheck);
    }


    /**
     * Allocates an inventory item to a subscriber within a specific affiliate.
     *
     * @param subscriberIndex The index of the subscriber to allocate the inventory to.
     * @param inventoryItem The inventory item to be allocated.
     * @param affiliateIndex The index of the affiliate where the inventory is to be
     *            allocated. @AIGeneratedComment.
     */
    @Override
    public void allocateInventory(long subscriberIndex, String inventoryItem, int affiliateIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _inventoryRepositoryLocalService.allocateInventory(subscriberIndex, inventoryItem, affiliateIndex);
    }


    /**
     * Blocks the inventory associated with the provided InventoryRepository instance.
     *
     * @param repository The InventoryRepository instance whose inventory needs to be
     *            blocked.
     * @return The updated InventoryRepository instance with the inventory blocked.
     * @throws SystemException if there is a system-level error during the blocking
     *             process.
     * @throws PortalException if there is an issue specific to the portal operations
     *             during the blocking process. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository blockInventory(com.alepo.se.crm.inventory.model.InventoryRepository repository)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.blockInventory(repository);
    }


    /**
     * Creates a new inventory repository with the primary key. Does not add the inventory
     * repository to the database.
     *
     * @param inventoryRepositoryIndex the primary key for the new inventory repository
     * @return the new inventory repository
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository createInventoryRepository(long inventoryRepositoryIndex)
    {
        return _inventoryRepositoryLocalService.createInventoryRepository(inventoryRepositoryIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryRepositoryLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the inventory repository from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryRepositoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryRepository the inventory repository
     * @return the inventory repository that was removed
     * @throws AlepoRollBackException
     * @throws PortalException
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository deleteInventoryRepository(
            com.alepo.se.crm.inventory.model.InventoryRepository inventoryRepository)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.deleteInventoryRepository(inventoryRepository);
    }


    /**
     * Deletes the inventory repository with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryRepositoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryRepositoryIndex the primary key of the inventory repository
     * @return the inventory repository that was removed
     * @throws PortalException if a inventory repository with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository deleteInventoryRepository(long inventoryRepositoryIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryRepositoryLocalService.deleteInventoryRepository(inventoryRepositoryIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryRepositoryLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _inventoryRepositoryLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _inventoryRepositoryLocalService.dynamicQuery();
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
        return _inventoryRepositoryLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryRepositoryModelImpl</code>.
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
        return _inventoryRepositoryLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryRepositoryModelImpl</code>.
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
        return _inventoryRepositoryLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _inventoryRepositoryLocalService.dynamicQueryCount(dynamicQuery);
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
        return _inventoryRepositoryLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository fetchInventoryRepository(long inventoryRepositoryIndex)
    {
        return _inventoryRepositoryLocalService.fetchInventoryRepository(inventoryRepositoryIndex);
    }


    /**
     * Finds an inventory repository entry for a given inventory item identifier. This is
     * typically used to retrieve the details or status of a specific inventory item.
     *
     * @param inventoryItem The identifier of the inventory item to be found.
     * @return The InventoryRepository object associated with the given inventory item.
     * @throws SystemException If there is a system error during the operation.
     * @throws NoSuchInventoryRepositoryException If the inventory item cannot be found in
     *             the repository. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository findByInventoryItem(String inventoryItem)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.findByInventoryItem(inventoryItem);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _inventoryRepositoryLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of inventories associated with a specific affiliate name.
     *
     * @param affiliateName The name of the affiliate.
     * @return A list of InventoryRepository instances associated with the given affiliate
     *         name.
     * @throws SystemException If there is an issue accessing the system's inventory data.
     * @throws AlepoRollBackException If there is an issue that requires rolling back the
     *             transaction. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> getAffiliateInventories(String affiliateName)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getAffiliateInventories(affiliateName);
    }


    /**
     * Retrieves a map of all inventory items associated with a given subscriber index.
     *
     * @param subscriberIndex The index or identifier of the subscriber.
     * @return A HashMap containing the inventory items associated with the subscriber
     *         indexed by inventory item names.
     * @throws SystemException if there is a system-level error during the retrieval
     *             process.
     * @throws PortalException if there is an issue specific to the portal operations
     *             during the retrieval process. @AIGeneratedComment.
     */
    @Override
    public java.util.HashMap<String, String> getAllSubscriberInvetories(Long subscriberIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getAllSubscriberInvetories(subscriberIndex);
    }


    /**
     * Fetches a list of available and paired inventory items based on type and location.
     * This method is typically used to retrieve inventory items that are ready to be
     * allocated or sold.
     *
     * @param typeIndex The index representing the type of inventory.
     * @param location The location code where the inventory items are stored.
     * @return A list of InventoryRepository objects that are available and
     *         paired. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> getAvailableAndPairedInventoryList(int typeIndex, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getAvailableAndPairedInventoryList(typeIndex, location);
    }


    /**
     * Retrieves an available inventory item by its serial number and location. This
     * method is used to find a specific inventory item that is not currently on loan or
     * reserved.
     *
     * @param serialNumber The serial number of the inventory item.
     * @param location The location where the inventory item is stored.
     * @return The available inventory item or null if not found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getAvailableInventoryBySerialNumberAndLocation(String serialNumber, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getAvailableInventoryBySerialNumberAndLocation(serialNumber, location);
    }


    /**
     * Counts the number of available inventory items of a specific type in a given
     * location. This method is useful for inventory management and planning purposes.
     *
     * @param typeIndex The index representing the type of inventory.
     * @param location The location code where the inventory items are stored.
     * @return The count of available inventory items.
     * @throws SystemException If there is a system error during the operation.
     * @throws NoSuchInventoryRepositoryException If no inventory repository can be
     *             found. @AIGeneratedComment.
     */
    @Override
    public long getAvailableInventoryCount(int typeIndex, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getAvailableInventoryCount(typeIndex, location);
    }


    /**
     * Retrieves an inventory item by its type, serial number, and location. This method
     * is used to find a specific inventory item for inventory tracking and management.
     *
     * @param typeIndex The index representing the type of inventory.
     * @param serialNumber The unique serial number of the inventory item.
     * @param location The location where the inventory item is stored.
     * @return The InventoryRepository object if found, otherwise
     *         null. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getByInventoryTypeAndSerialNumber(int typeIndex, String serialNumber, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getByInventoryTypeAndSerialNumber(typeIndex, serialNumber, location);
    }


    /**
     * Retrieves an inventory item by its serial number and location without considering
     * the subscriber index. This is useful for inventory audits or location-based stock
     * checks.
     *
     * @param serialNumber The serial number of the inventory item.
     * @param location The location where the inventory item is stored.
     * @return The InventoryRepository object if found, or null
     *         otherwise. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getBySerialNumberAndLocation(String serialNumber, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getBySerialNumberAndLocation(serialNumber, location);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _inventoryRepositoryLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Retrieves an inventory item by its serial number from the repository. Exceptions
     * are thrown if the retrieval process encounters any issues.
     *
     * @param serialNumber The serial number of the inventory item to retrieve.
     * @return The InventoryRepository object if found, or null otherwise.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws PortalException If a portal-specific error occurs during
     *             retrieval. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getInventoryBySerialNumber(String serialNumber)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getInventoryBySerialNumber(serialNumber);
    }


    /**
     * Retrieves an inventory item by its serial number and status code. This method is
     * useful for filtering inventory items based on their current state.
     *
     * @param serialNumber The serial number of the inventory item.
     * @param status The status code of the inventory item.
     * @return The InventoryRepository object if found, or null otherwise.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws PortalException If a portal-specific error occurs during
     *             retrieval. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getInventoryBySerialNumberAndStatus(String serialNumber, int status)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getInventoryBySerialNumberAndStatus(serialNumber, status);
    }


    /**
     * Retrieves an inventory item by its serial number and the subscriber index. This
     * method is typically used when the location of the inventory is not a concern.
     *
     * @param serialNumber The serial number of the inventory item.
     * @param subscriberIndex The index of the subscriber associated with the inventory
     *            item.
     * @return The InventoryRepository object if found, or null
     *         otherwise. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getInventoryBySerialNumberAndSubscriberIndex(String serialNumber,
            long subscriberIndex) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getInventoryBySerialNumberAndSubscriberIndex(serialNumber, subscriberIndex);
    }


    /**
     * Fetches an inventory item from the repository based on serial number, location, and
     * subscriber index. This can be used to validate if an inventory item is assigned to
     * a specific subscriber at a given location.
     *
     * @param serialNumber The serial number of the inventory item.
     * @param location The location where the inventory item is stored.
     * @param subscriberIndex The index of the subscriber.
     * @return The InventoryRepository object if found, or null
     *         otherwise. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getInventoryBySerialNumberLocationAndSubscriberIndex(String serialNumber,
            String location, long subscriberIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getInventoryBySerialNumberLocationAndSubscriberIndex(serialNumber, location, subscriberIndex);
    }


    /**
     * Returns a range of all the inventory repositories.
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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @return the range of inventory repositories
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> getInventoryRepositories(int start, int end)
    {
        return _inventoryRepositoryLocalService.getInventoryRepositories(start, end);
    }


    /**
     * Returns the number of inventory repositories.
     *
     * @return the number of inventory repositories
     */
    @Override
    public int getInventoryRepositoriesCount()
    {
        return _inventoryRepositoryLocalService.getInventoryRepositoriesCount();
    }


    /**
     * Returns the inventory repository with the primary key.
     *
     * @param inventoryRepositoryIndex the primary key of the inventory repository
     * @return the inventory repository
     * @throws PortalException if a inventory repository with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getInventoryRepository(long inventoryRepositoryIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryRepositoryLocalService.getInventoryRepository(inventoryRepositoryIndex);
    }


    /**
     * Retrieves an InventoryRepository instance for the specified inventory item.
     *
     * @param inventoryItem The name or identifier of the inventory item.
     * @return The InventoryRepository instance corresponding to the given inventory item.
     * @throws SystemException if there is a system-level error during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getInventoryRepository(String inventoryItem)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getInventoryRepository(inventoryItem);
    }


    /**
     * Retrieves a list of inventory repositories by inventory type index. Throws a
     * SystemException if an error occurs during retrieval.
     *
     * @param inventoryTypeIndex The index of the inventory type to retrieve repositories
     *            for.
     * @return A list of InventoryRepository objects associated with the specified
     *         inventory type.
     * @throws SystemException If a system error occurs during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> getInventoryRepositoryByInventoryType(int inventoryTypeIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getInventoryRepositoryByInventoryType(inventoryTypeIndex);
    }


    /**
     * Retrieves the inventory repository for a specific subscriber and inventory type.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param inventoryTypeIndex The index of the inventory type.
     * @return The InventoryRepository associated with the given subscriber and inventory
     *         type. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getInventoryRepositoryBySubscriberAndInventory(long subscriberIndex,
            int inventoryTypeIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getInventoryRepositoryBySubscriberAndInventory(subscriberIndex, inventoryTypeIndex);
    }


    /**
     * Retrieves an InventoryRepository instance directly from the database for the
     * specified inventory item.
     *
     * @param inventoryItem The name or identifier of the inventory item to retrieve from
     *            the database.
     * @return The InventoryRepository instance corresponding to the given inventory item
     *         from the database.
     * @throws SystemException if there is a system-level error during the database
     *             retrieval process. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getInventoryRepositoryDB(String inventoryItem)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getInventoryRepositoryDB(inventoryItem);
    }


    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> getInventoryRepositoryListByCustomQuery(String queryId,
            java.util.Map<String, Object> filterClause, Map<String, String> placeholders)
    {
        return _inventoryRepositoryLocalService.getInventoryRepositoryListByCustomQuery(queryId, filterClause, placeholders);
    }


    /**
     * Determines the status of a specific inventory item.
     *
     * @param inventoryItem The identifier of the inventory item.
     * @return The status of the inventory item as a String.
     * @throws SystemException If there is an issue accessing the system's inventory
     *             data. @AIGeneratedComment.
     */
    @Override
    public String getInventoryStatus(String inventoryItem) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getInventoryStatus(inventoryItem);
    }


    /**
     * Retrieves a list of InventoryRepository instances that are allocated to a specific
     * subscriber.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @return A list of allocated InventoryRepository instances for the given subscriber
     *         index. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> getListOfAllocatedSubscriberInventories(long subscriberIndex)
    {
        return _inventoryRepositoryLocalService.getListOfAllocatedSubscriberInventories(subscriberIndex);
    }


    /**
     * Retrieves a list of blocked inventory repositories for a given subscriber.
     *
     * @param subscriberIndex The index of the subscriber to retrieve blocked inventories
     *            for.
     * @return A list of InventoryRepository objects that are blocked for the specified
     *         subscriber. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> getListOfBlockedSubscriberInventories(long subscriberIndex)
    {
        return _inventoryRepositoryLocalService.getListOfBlockedSubscriberInventories(subscriberIndex);
    }


    /**
     * Retrieves a list of InventoryRepository objects that are reserved for a given
     * subscriber index.
     *
     * @param subscriberIndex The index of the subscriber for whom the reserved
     *            inventories are to be retrieved.
     * @return A list of reserved InventoryRepository objects. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> getListOfReservedInventories(long subscriberIndex)
    {
        return _inventoryRepositoryLocalService.getListOfReservedInventories(subscriberIndex);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _inventoryRepositoryLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _inventoryRepositoryLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Selects a random available inventory item based on type and location. This method
     * is used when the specific allocation of inventory is not required to be
     * deterministic.
     *
     * @param typeIndex The index representing the type of inventory.
     * @param location The location code where the inventory items are stored.
     * @return An InventoryRepository object representing the randomly selected available
     *         item.
     * @throws SystemException If there is a system error during the operation.
     * @throws NoSuchInventoryRepositoryException If no inventory repository can be
     *             found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getRandomAvailableInventory(int typeIndex, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getRandomAvailableInventory(typeIndex, location);
    }


    /**
     * Selects a random available inventory item based on type and location, considering a
     * specific sale order. This method can be used to allocate inventory in a
     * non-deterministic fashion.
     *
     * @param typeIndex The index representing the type of inventory.
     * @param location The location code where the inventory items are stored.
     * @param saleOrderIndex The index of the sale order for inventory allocation.
     * @return An InventoryRepository object representing the randomly selected available
     *         item, or null if none are available. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getRandomAvailableInventory(int typeIndex, String location, long saleOrderIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getRandomAvailableInventory(typeIndex, location, saleOrderIndex);
    }


    /**
     * Fetches a list of subscriber's inventories filtered by inventory type.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @param inventoryTypeIndex The index representing the type of inventory.
     * @return A list of InventoryRepository instances matching the specified type for the
     *         given subscriber.
     * @throws SystemException If there is an issue accessing the system's inventory
     *             data. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> getSubscriberInventoryByType(long subscriberIndex,
            int inventoryTypeIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getSubscriberInventoryByType(subscriberIndex, inventoryTypeIndex);
    }


    /**
     * Determines if a specific inventory item is available for allocation to a
     * subscriber.
     *
     * @param inventoryItem The identifier of the inventory item.
     * @param subscriberIndex The unique index of the subscriber.
     * @return True if the inventory item is available, false otherwise.
     * @throws SystemException If there is an issue accessing the system's inventory data.
     * @throws NoSuchInventoryRepositoryException If the inventory repository does not
     *             exist. @AIGeneratedComment.
     */
    @Override
    public boolean isInventoryAvailable(String inventoryItem, Long subscriberIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.isInventoryAvailable(inventoryItem, subscriberIndex);
    }


    /**
     * Checks whether an inventory item is associated with a specific affiliate.
     *
     * @param inventoryItem The inventory item to check.
     * @param affiliateIndex The index of the affiliate to check against.
     * @return True if the inventory item is associated with the given affiliate, false
     *         otherwise.
     * @throws PortalException If an error occurs within the portal during the check.
     * @throws SystemException If a system error occurs during the
     *             check. @AIGeneratedComment.
     */
    @Override
    public boolean isInventoryOfAffiliate(String inventoryItem, int affiliateIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.isInventoryOfAffiliate(inventoryItem, affiliateIndex);
    }


    /**
     * Processes the bound inventory based on a default value and user index. Throws
     * exceptions if the inventory type is not found or a system error occurs.
     *
     * @param defaultValue The default value to use in processing.
     * @param userIndex The index of the user associated with the inventory.
     * @return A string result of the inventory processing.
     * @throws NoSuchInventoryTypeException If the inventory type does not exist.
     * @throws SystemException If a system error occurs during
     *             processing. @AIGeneratedComment.
     */
    @Override
    public String procesBoundelInventory(String defaultValue, long userIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.procesBoundelInventory(defaultValue, userIndex);
    }


    /**
     * Releases a single inventory item back to the available pool.
     *
     * @param inventoryItemToRelease The identifier of the inventory item to be released.
     * @throws SystemException If there is an issue accessing the system's inventory data.
     * @throws PortalException If there is an issue within the portal
     *             framework. @AIGeneratedComment.
     */
    @Override
    public void releaseInventory(String inventoryItemToRelease)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _inventoryRepositoryLocalService.releaseInventory(inventoryItemToRelease);
    }


    /**
     * Releases a reserved inventory item for the specified subscriber index. If any
     * system or rollback exceptions occur, they are propagated to the caller.
     *
     * @param subscriberIndex The index of the subscriber whose inventory item is to be
     *            released.
     * @param inventoryItem The inventory item to release.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If a rollback is necessary due to an
     *             error. @AIGeneratedComment.
     */
    @Override
    public void releaseReservedInventory(long subscriberIndex, String inventoryItem)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        _inventoryRepositoryLocalService.releaseReservedInventory(subscriberIndex, inventoryItem);
    }


    /**
     * Releases all inventories associated with a given subscriber.
     *
     * @param subscriberIndex The unique index of the subscriber whose inventories should
     *            be released.
     * @throws PortalException If there is an issue within the portal framework.
     * @throws SystemException If there is an issue accessing the system's inventory data.
     * @throws AlepoRollBackException If there is an issue that requires rolling back the
     *             transaction. @AIGeneratedComment.
     */
    @Override
    public void releaseUserInventories(long subscriberIndex) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _inventoryRepositoryLocalService.releaseUserInventories(subscriberIndex);
    }


    /**
     * Public API to reserve an inventory item for a subscriber. This method may invoke
     * private methods to perform the actual reservation process.
     *
     * @param subscriberIndex The index of the subscriber for whom the inventory is to be
     *            reserved.
     * @param inventoryItem The inventory item to be reserved. @AIGeneratedComment.
     */
    @Override
    public void reserveInventory(long subscriberIndex, String inventoryItem)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _inventoryRepositoryLocalService.reserveInventory(subscriberIndex, inventoryItem);
    }


    /**
     * Unblocks the inventory associated with the provided InventoryRepository instance.
     *
     * @param repository The InventoryRepository instance whose inventory needs to be
     *            unblocked.
     * @return The updated InventoryRepository instance with the inventory unblocked.
     * @throws SystemException if there is a system-level error during the unblocking
     *             process.
     * @throws PortalException if there is an issue specific to the portal operations
     *             during the unblocking process. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository unblockInventory(com.alepo.se.crm.inventory.model.InventoryRepository repository)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.unblockInventory(repository);
    }


    /**
     * Updates the status of an inventory repository and accepts the corresponding stock
     * transfer notes. This method is typically involved in the stock transfer process,
     * updating the inventory status accordingly.
     *
     * @param stockTransferNotes The stock transfer notes associated with the inventory
     *            update.
     * @param status The new status to be set for the inventory.
     * @throws SystemException If a system-level error occurs during the update.
     * @throws PortalException If a portal-specific error occurs during the
     *             update. @AIGeneratedComment.
     */
    @Override
    public void updateAndAcceptInventoryRepository(com.alepo.se.crm.inventory.model.StockTransferNotes stockTransferNotes, int status)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _inventoryRepositoryLocalService.updateAndAcceptInventoryRepository(stockTransferNotes, status);
    }


    /**
     * Updates the inventory repository in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InventoryRepositoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param inventoryRepository the inventory repository
     * @return the inventory repository that was updated
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository updateInventoryRepository(
            com.alepo.se.crm.inventory.model.InventoryRepository inventoryRepository) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.updateInventoryRepository(inventoryRepository);
    }


    @Override
    public InventoryRepositoryLocalService getWrappedService()
    {
        return _inventoryRepositoryLocalService;
    }


    @Override
    public void setWrappedService(InventoryRepositoryLocalService inventoryRepositoryLocalService)
    {
        _inventoryRepositoryLocalService = inventoryRepositoryLocalService;
    }

    private InventoryRepositoryLocalService _inventoryRepositoryLocalService;
}
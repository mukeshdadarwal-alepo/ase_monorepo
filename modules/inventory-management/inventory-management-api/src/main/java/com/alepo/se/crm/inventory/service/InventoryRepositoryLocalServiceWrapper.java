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
     * Allocates the inventory repository to a subscriber based on the availability of
     * inventory item.
     *
     * @param subscriberIndex the subscriber index
     * @param inventoryItem the inventory item
     * @return true or false
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws NoSuchInventoryRepositoryException the no such inventory repository
     *             exception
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
     * Determines the inventory status and allocates an inventory to the subscriber.
     *
     * @param subscriberIndex
     * @param inventoryItem
     * @param checkStatus
     * @throws SystemException
     * @throws NoSuchInventoryRepositoryException
     * @throws PortalException
     * @throws AlepoRollBackException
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
     * Allocates the inventory repository to a subscriber based on subscriber index,
     * inventory item and affiliate index.
     *
     * @param subscriberIndex the subscriber index
     * @param inventoryItem the inventory item
     * @param affiliateIndex the affiliate Index
     * @return true or false
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws NoSuchInventoryRepositoryException the no such inventory repository
     *             exception
     */
    @Override
    public void allocateInventory(long subscriberIndex, String inventoryItem, int affiliateIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _inventoryRepositoryLocalService.allocateInventory(subscriberIndex, inventoryItem, affiliateIndex);
    }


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
     * Returns the list of inventory and assigns it to the affiliate.
     *
     * @param affiliateName the affiliate name
     * @return List of inventory assign to affiliate
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> getAffiliateInventories(String affiliateName)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getAffiliateInventories(affiliateName);
    }


    /**
     * Returns the map of inventories allocated to subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @return Map of All subscriber inventory with there inventory type as key
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    @Override
    public java.util.HashMap<String, String> getAllSubscriberInvetories(Long subscriberIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getAllSubscriberInvetories(subscriberIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> getAvailableAndPairedInventoryList(int typeIndex, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getAvailableAndPairedInventoryList(typeIndex, location);
    }


    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getAvailableInventoryBySerialNumberAndLocation(String serialNumber, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getAvailableInventoryBySerialNumberAndLocation(serialNumber, location);
    }


    @Override
    public long getAvailableInventoryCount(int typeIndex, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getAvailableInventoryCount(typeIndex, location);
    }


    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getByInventoryTypeAndSerialNumber(int typeIndex, String serialNumber, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getByInventoryTypeAndSerialNumber(typeIndex, serialNumber, location);
    }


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


    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getInventoryBySerialNumber(String serialNumber)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getInventoryBySerialNumber(serialNumber);
    }


    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getInventoryBySerialNumberAndStatus(String serialNumber, int status)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getInventoryBySerialNumberAndStatus(serialNumber, status);
    }


    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getInventoryBySerialNumberAndSubscriberIndex(String serialNumber,
            long subscriberIndex) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getInventoryBySerialNumberAndSubscriberIndex(serialNumber, subscriberIndex);
    }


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


    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getInventoryRepository(String inventoryItem)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getInventoryRepository(inventoryItem);
    }


    /**
     * Returns the list of inventory repository based on inventory type.
     *
     * @param inventoryTypeIndex the inventory type index
     * @return list of inventory repository
     * @throws SystemException the system exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> getInventoryRepositoryByInventoryType(int inventoryTypeIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getInventoryRepositoryByInventoryType(inventoryTypeIndex);
    }


    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getInventoryRepositoryBySubscriberAndInventory(long subscriberIndex,
            int inventoryTypeIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getInventoryRepositoryBySubscriberAndInventory(subscriberIndex, inventoryTypeIndex);
    }


    /**
     * Returns the inventory repository based on inventory repository name.
     *
     * @param inventoryItem the inventory item
     * @return InventoryRepository
     * @throws SystemException the system exception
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
     * Returns the status of inventory, or "No status defined" if the value is null.
     *
     * @param inventoryItem the inventory item
     * @return inventory status (Available,Held,Allocated,Not working,Blocked)
     * @throws SystemException the system exception
     */
    @Override
    public String getInventoryStatus(String inventoryItem) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getInventoryStatus(inventoryItem);
    }


    /**
     * Returns the list of allocated subscriber inventory repository.
     *
     * @param subscriberIndex the subscriber index
     * @return the list of allocated subscriber inventories
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> getListOfAllocatedSubscriberInventories(long subscriberIndex)
    {
        return _inventoryRepositoryLocalService.getListOfAllocatedSubscriberInventories(subscriberIndex);
    }


    /**
     * Returns the list of blocked subscriber inventory repository.
     *
     * @param subscriberIndex the subscriber index
     * @return the list of blocked subscriber inventories
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> getListOfBlockedSubscriberInventories(long subscriberIndex)
    {
        return _inventoryRepositoryLocalService.getListOfBlockedSubscriberInventories(subscriberIndex);
    }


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


    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getRandomAvailableInventory(int typeIndex, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getRandomAvailableInventory(typeIndex, location);
    }


    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getRandomAvailableInventory(int typeIndex, String location, long saleOrderIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getRandomAvailableInventory(typeIndex, location, saleOrderIndex);
    }


    /**
     * Returns the list of subscriber inventory based on inventory type.
     *
     * @param subscriberIndex the subscriber index
     * @param inventoryTypeIndex the inventory type index
     * @return the subscriber inventory by type
     * @throws SystemException the system exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> getSubscriberInventoryByType(long subscriberIndex,
            int inventoryTypeIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.getSubscriberInventoryByType(subscriberIndex, inventoryTypeIndex);
    }


    /**
     * Determines whether the inventory repository is available for use.
     *
     * @param inventoryItem the inventory item
     * @return true or false
     * @throws SystemException the system exception
     * @throws NoSuchInventoryRepositoryException the no such inventory repository
     *             exception
     */
    @Override
    public boolean isInventoryAvailable(String inventoryItem, Long subscriberIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.isInventoryAvailable(inventoryItem, subscriberIndex);
    }


    /**
     * Determines whether the inventory is an affiliate inventory.
     *
     * @param inventoryItem
     * @param affiliateIndex
     * @return boolean
     * @throws PortalException
     * @throws SystemException
     */
    @Override
    public boolean isInventoryOfAffiliate(String inventoryItem, int affiliateIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.isInventoryOfAffiliate(inventoryItem, affiliateIndex);
    }


    @Override
    public String procesBoundelInventory(String defaultValue, long userIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.procesBoundelInventory(defaultValue, userIndex);
    }


    /**
     * Releases the allocated inventory associated with a subscriber.
     *
     * @param inventoryItemToRelease the inventory item to release
     * @throws SystemException the system exception
     * @throws PortalException
     * @throws AlepoRollBackException
     */
    @Override
    public void releaseInventory(String inventoryItemToRelease)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _inventoryRepositoryLocalService.releaseInventory(inventoryItemToRelease);
    }


    @Override
    public void releaseReservedInventory(long subscriberIndex, String inventoryItem)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        _inventoryRepositoryLocalService.releaseReservedInventory(subscriberIndex, inventoryItem);
    }


    /**
     * Releases the multiple inventories that are associated with the user.
     *
     * @param subscriberIndex the subscriber index
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public void releaseUserInventories(long subscriberIndex) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _inventoryRepositoryLocalService.releaseUserInventories(subscriberIndex);
    }


    @Override
    public void reserveInventory(long subscriberIndex, String inventoryItem)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _inventoryRepositoryLocalService.reserveInventory(subscriberIndex, inventoryItem);
    }


    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository unblockInventory(com.alepo.se.crm.inventory.model.InventoryRepository repository)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _inventoryRepositoryLocalService.unblockInventory(repository);
    }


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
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
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;
import java.util.Map;


/**
 * Provides the local service utility for InventoryRepository. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.impl.InventoryRepositoryLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see InventoryRepositoryLocalService
 * @generated
 */
public class InventoryRepositoryLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.inventory.service.impl.InventoryRepositoryLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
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
    public static InventoryRepository addInventoryRepository(InventoryRepository inventoryRepository) throws SystemException
    {
        return getService().addInventoryRepository(inventoryRepository);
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
    public static void allocateInventory(long subscriberIndex, String inventoryItem)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, PortalException, SystemException
    {
        getService().allocateInventory(subscriberIndex, inventoryItem);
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
    public static void allocateInventory(long subscriberIndex, String inventoryItem, boolean withOutStatusCheck)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, PortalException, SystemException
    {
        getService().allocateInventory(subscriberIndex, inventoryItem, withOutStatusCheck);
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
    public static void allocateInventory(long subscriberIndex, String inventoryItem, int affiliateIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, PortalException, SystemException
    {
        getService().allocateInventory(subscriberIndex, inventoryItem, affiliateIndex);
    }


    public static InventoryRepository blockInventory(InventoryRepository repository) throws PortalException, SystemException
    {
        return getService().blockInventory(repository);
    }


    /**
     * Creates a new inventory repository with the primary key. Does not add the inventory
     * repository to the database.
     *
     * @param inventoryRepositoryIndex the primary key for the new inventory repository
     * @return the new inventory repository
     */
    public static InventoryRepository createInventoryRepository(long inventoryRepositoryIndex)
    {
        return getService().createInventoryRepository(inventoryRepositoryIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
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
    public static InventoryRepository deleteInventoryRepository(InventoryRepository inventoryRepository)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().deleteInventoryRepository(inventoryRepository);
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
    public static InventoryRepository deleteInventoryRepository(long inventoryRepositoryIndex) throws PortalException
    {
        return getService().deleteInventoryRepository(inventoryRepositoryIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static InventoryRepository fetchInventoryRepository(long inventoryRepositoryIndex)
    {
        return getService().fetchInventoryRepository(inventoryRepositoryIndex);
    }


    public static InventoryRepository findByInventoryItem(String inventoryItem)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, SystemException
    {
        return getService().findByInventoryItem(inventoryItem);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Returns the list of inventory and assigns it to the affiliate.
     *
     * @param affiliateName the affiliate name
     * @return List of inventory assign to affiliate
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public static List<InventoryRepository> getAffiliateInventories(String affiliateName)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().getAffiliateInventories(affiliateName);
    }


    /**
     * Returns the map of inventories allocated to subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @return Map of All subscriber inventory with there inventory type as key
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    public static java.util.HashMap<String, String> getAllSubscriberInvetories(Long subscriberIndex) throws PortalException, SystemException
    {
        return getService().getAllSubscriberInvetories(subscriberIndex);
    }


    public static List<InventoryRepository> getAvailableAndPairedInventoryList(int typeIndex, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, SystemException
    {
        return getService().getAvailableAndPairedInventoryList(typeIndex, location);
    }


    public static InventoryRepository getAvailableInventoryBySerialNumberAndLocation(String serialNumber, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, SystemException
    {
        return getService().getAvailableInventoryBySerialNumberAndLocation(serialNumber, location);
    }


    public static long getAvailableInventoryCount(int typeIndex, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, SystemException
    {
        return getService().getAvailableInventoryCount(typeIndex, location);
    }


    public static InventoryRepository getByInventoryTypeAndSerialNumber(int typeIndex, String serialNumber, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, SystemException
    {
        return getService().getByInventoryTypeAndSerialNumber(typeIndex, serialNumber, location);
    }


    public static InventoryRepository getBySerialNumberAndLocation(String serialNumber, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, SystemException
    {
        return getService().getBySerialNumberAndLocation(serialNumber, location);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    public static InventoryRepository getInventoryBySerialNumber(String serialNumber) throws PortalException, SystemException
    {
        return getService().getInventoryBySerialNumber(serialNumber);
    }


    public static InventoryRepository getInventoryBySerialNumberAndStatus(String serialNumber, int status) throws PortalException, SystemException
    {
        return getService().getInventoryBySerialNumberAndStatus(serialNumber, status);
    }


    public static InventoryRepository getInventoryBySerialNumberAndSubscriberIndex(String serialNumber, long subscriberIndex)
            throws PortalException, SystemException
    {
        return getService().getInventoryBySerialNumberAndSubscriberIndex(serialNumber, subscriberIndex);
    }


    public static InventoryRepository getInventoryBySerialNumberLocationAndSubscriberIndex(String serialNumber, String location, long subscriberIndex)
            throws PortalException, SystemException
    {
        return getService().getInventoryBySerialNumberLocationAndSubscriberIndex(serialNumber, location, subscriberIndex);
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
    public static List<InventoryRepository> getInventoryRepositories(int start, int end)
    {
        return getService().getInventoryRepositories(start, end);
    }


    /**
     * Returns the number of inventory repositories.
     *
     * @return the number of inventory repositories
     */
    public static int getInventoryRepositoriesCount()
    {
        return getService().getInventoryRepositoriesCount();
    }


    /**
     * Returns the inventory repository with the primary key.
     *
     * @param inventoryRepositoryIndex the primary key of the inventory repository
     * @return the inventory repository
     * @throws PortalException if a inventory repository with the primary key could not be
     *             found
     */
    public static InventoryRepository getInventoryRepository(long inventoryRepositoryIndex) throws PortalException
    {
        return getService().getInventoryRepository(inventoryRepositoryIndex);
    }


    public static InventoryRepository getInventoryRepository(String inventoryItem) throws SystemException
    {
        return getService().getInventoryRepository(inventoryItem);
    }


    /**
     * Returns the list of inventory repository based on inventory type.
     *
     * @param inventoryTypeIndex the inventory type index
     * @return list of inventory repository
     * @throws SystemException the system exception
     */
    public static List<InventoryRepository> getInventoryRepositoryByInventoryType(int inventoryTypeIndex) throws SystemException
    {
        return getService().getInventoryRepositoryByInventoryType(inventoryTypeIndex);
    }


    public static InventoryRepository getInventoryRepositoryBySubscriberAndInventory(long subscriberIndex, int inventoryTypeIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, SystemException
    {
        return getService().getInventoryRepositoryBySubscriberAndInventory(subscriberIndex, inventoryTypeIndex);
    }


    /**
     * Returns the inventory repository based on inventory repository name.
     *
     * @param inventoryItem the inventory item
     * @return InventoryRepository
     * @throws SystemException the system exception
     */
    public static InventoryRepository getInventoryRepositoryDB(String inventoryItem) throws SystemException
    {
        return getService().getInventoryRepositoryDB(inventoryItem);
    }


    public static List<InventoryRepository> getInventoryRepositoryListByCustomQuery(String queryId, Map<String, Object> filterClause, Map<String, String> placeholders)
    {
        return getService().getInventoryRepositoryListByCustomQuery(queryId, filterClause, placeholders);
    }


    /**
     * Returns the status of inventory, or "No status defined" if the value is null.
     *
     * @param inventoryItem the inventory item
     * @return inventory status (Available,Held,Allocated,Not working,Blocked)
     * @throws SystemException the system exception
     */
    public static String getInventoryStatus(String inventoryItem) throws SystemException
    {
        return getService().getInventoryStatus(inventoryItem);
    }


    /**
     * Returns the list of allocated subscriber inventory repository.
     *
     * @param subscriberIndex the subscriber index
     * @return the list of allocated subscriber inventories
     */
    public static List<InventoryRepository> getListOfAllocatedSubscriberInventories(long subscriberIndex)
    {
        return getService().getListOfAllocatedSubscriberInventories(subscriberIndex);
    }


    /**
     * Returns the list of blocked subscriber inventory repository.
     *
     * @param subscriberIndex the subscriber index
     * @return the list of blocked subscriber inventories
     */
    public static List<InventoryRepository> getListOfBlockedSubscriberInventories(long subscriberIndex)
    {
        return getService().getListOfBlockedSubscriberInventories(subscriberIndex);
    }


    public static List<InventoryRepository> getListOfReservedInventories(long subscriberIndex)
    {
        return getService().getListOfReservedInventories(subscriberIndex);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    public static InventoryRepository getRandomAvailableInventory(int typeIndex, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, SystemException
    {
        return getService().getRandomAvailableInventory(typeIndex, location);
    }


    public static InventoryRepository getRandomAvailableInventory(int typeIndex, String location, long saleOrderIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, SystemException
    {
        return getService().getRandomAvailableInventory(typeIndex, location, saleOrderIndex);
    }


    /**
     * Returns the list of subscriber inventory based on inventory type.
     *
     * @param subscriberIndex the subscriber index
     * @param inventoryTypeIndex the inventory type index
     * @return the subscriber inventory by type
     * @throws SystemException the system exception
     */
    public static List<InventoryRepository> getSubscriberInventoryByType(long subscriberIndex, int inventoryTypeIndex) throws SystemException
    {
        return getService().getSubscriberInventoryByType(subscriberIndex, inventoryTypeIndex);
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
    public static boolean isInventoryAvailable(String inventoryItem, Long subscriberIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, SystemException
    {
        return getService().isInventoryAvailable(inventoryItem, subscriberIndex);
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
    public static boolean isInventoryOfAffiliate(String inventoryItem, int affiliateIndex) throws PortalException, SystemException
    {
        return getService().isInventoryOfAffiliate(inventoryItem, affiliateIndex);
    }


    public static String procesBoundelInventory(String defaultValue, long userIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException, SystemException
    {
        return getService().procesBoundelInventory(defaultValue, userIndex);
    }


    /**
     * Releases the allocated inventory associated with a subscriber.
     *
     * @param inventoryItemToRelease the inventory item to release
     * @throws SystemException the system exception
     * @throws PortalException
     * @throws AlepoRollBackException
     */
    public static void releaseInventory(String inventoryItemToRelease) throws PortalException, SystemException
    {
        getService().releaseInventory(inventoryItemToRelease);
    }


    public static void releaseReservedInventory(long subscriberIndex, String inventoryItem)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        getService().releaseReservedInventory(subscriberIndex, inventoryItem);
    }


    /**
     * Releases the multiple inventories that are associated with the user.
     *
     * @param subscriberIndex the subscriber index
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public static void releaseUserInventories(long subscriberIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().releaseUserInventories(subscriberIndex);
    }


    public static void reserveInventory(long subscriberIndex, String inventoryItem)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, PortalException, SystemException
    {
        getService().reserveInventory(subscriberIndex, inventoryItem);
    }


    public static InventoryRepository unblockInventory(InventoryRepository repository) throws PortalException, SystemException
    {
        return getService().unblockInventory(repository);
    }


    public static void updateAndAcceptInventoryRepository(com.alepo.se.crm.inventory.model.StockTransferNotes stockTransferNotes, int status)
            throws PortalException, SystemException
    {
        getService().updateAndAcceptInventoryRepository(stockTransferNotes, status);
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
    public static InventoryRepository updateInventoryRepository(InventoryRepository inventoryRepository) throws SystemException
    {
        return getService().updateInventoryRepository(inventoryRepository);
    }


    public static InventoryRepositoryLocalService getService()
    {
        return _service;
    }

    private static volatile InventoryRepositoryLocalService _service;
}
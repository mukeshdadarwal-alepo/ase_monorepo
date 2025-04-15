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
     * Allocates an inventory item to a subscriber without specifying an affiliate.
     *
     * @param subscriberIndex The index of the subscriber to allocate the inventory to.
     * @param inventoryItem The inventory item to be allocated. @AIGeneratedComment.
     */
    public static void allocateInventory(long subscriberIndex, String inventoryItem)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, PortalException, SystemException
    {
        getService().allocateInventory(subscriberIndex, inventoryItem);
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
    public static void allocateInventory(long subscriberIndex, String inventoryItem, boolean withOutStatusCheck)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, PortalException, SystemException
    {
        getService().allocateInventory(subscriberIndex, inventoryItem, withOutStatusCheck);
    }


    /**
     * Allocates an inventory item to a subscriber within a specific affiliate.
     *
     * @param subscriberIndex The index of the subscriber to allocate the inventory to.
     * @param inventoryItem The inventory item to be allocated.
     * @param affiliateIndex The index of the affiliate where the inventory is to be
     *            allocated. @AIGeneratedComment.
     */
    public static void allocateInventory(long subscriberIndex, String inventoryItem, int affiliateIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, PortalException, SystemException
    {
        getService().allocateInventory(subscriberIndex, inventoryItem, affiliateIndex);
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
     * Retrieves a list of inventories associated with a specific affiliate name.
     *
     * @param affiliateName The name of the affiliate.
     * @return A list of InventoryRepository instances associated with the given affiliate
     *         name.
     * @throws SystemException If there is an issue accessing the system's inventory data.
     * @throws AlepoRollBackException If there is an issue that requires rolling back the
     *             transaction. @AIGeneratedComment.
     */
    public static List<InventoryRepository> getAffiliateInventories(String affiliateName)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().getAffiliateInventories(affiliateName);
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
    public static java.util.HashMap<String, String> getAllSubscriberInvetories(Long subscriberIndex) throws PortalException, SystemException
    {
        return getService().getAllSubscriberInvetories(subscriberIndex);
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
    public static List<InventoryRepository> getAvailableAndPairedInventoryList(int typeIndex, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, SystemException
    {
        return getService().getAvailableAndPairedInventoryList(typeIndex, location);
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
    public static InventoryRepository getAvailableInventoryBySerialNumberAndLocation(String serialNumber, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, SystemException
    {
        return getService().getAvailableInventoryBySerialNumberAndLocation(serialNumber, location);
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
    public static long getAvailableInventoryCount(int typeIndex, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, SystemException
    {
        return getService().getAvailableInventoryCount(typeIndex, location);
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
    public static InventoryRepository getByInventoryTypeAndSerialNumber(int typeIndex, String serialNumber, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, SystemException
    {
        return getService().getByInventoryTypeAndSerialNumber(typeIndex, serialNumber, location);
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
    public static InventoryRepository getBySerialNumberAndLocation(String serialNumber, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, SystemException
    {
        return getService().getBySerialNumberAndLocation(serialNumber, location);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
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
    public static InventoryRepository getInventoryBySerialNumber(String serialNumber) throws PortalException, SystemException
    {
        return getService().getInventoryBySerialNumber(serialNumber);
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
    public static InventoryRepository getInventoryBySerialNumberAndStatus(String serialNumber, int status) throws PortalException, SystemException
    {
        return getService().getInventoryBySerialNumberAndStatus(serialNumber, status);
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
    public static InventoryRepository getInventoryBySerialNumberAndSubscriberIndex(String serialNumber, long subscriberIndex)
            throws PortalException, SystemException
    {
        return getService().getInventoryBySerialNumberAndSubscriberIndex(serialNumber, subscriberIndex);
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


    /**
     * Retrieves an InventoryRepository instance for the specified inventory item.
     *
     * @param inventoryItem The name or identifier of the inventory item.
     * @return The InventoryRepository instance corresponding to the given inventory item.
     * @throws SystemException if there is a system-level error during the retrieval
     *             process. @AIGeneratedComment.
     */
    public static InventoryRepository getInventoryRepository(String inventoryItem) throws SystemException
    {
        return getService().getInventoryRepository(inventoryItem);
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
    public static List<InventoryRepository> getInventoryRepositoryByInventoryType(int inventoryTypeIndex) throws SystemException
    {
        return getService().getInventoryRepositoryByInventoryType(inventoryTypeIndex);
    }


    /**
     * Retrieves the inventory repository for a specific subscriber and inventory type.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param inventoryTypeIndex The index of the inventory type.
     * @return The InventoryRepository associated with the given subscriber and inventory
     *         type. @AIGeneratedComment.
     */
    public static InventoryRepository getInventoryRepositoryBySubscriberAndInventory(long subscriberIndex, int inventoryTypeIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, SystemException
    {
        return getService().getInventoryRepositoryBySubscriberAndInventory(subscriberIndex, inventoryTypeIndex);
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
    public static InventoryRepository getInventoryRepositoryDB(String inventoryItem) throws SystemException
    {
        return getService().getInventoryRepositoryDB(inventoryItem);
    }


    public static List<InventoryRepository> getInventoryRepositoryListByCustomQuery(String queryId, Map<String, Object> filterClause, Map<String, String> placeholders)
    {
        return getService().getInventoryRepositoryListByCustomQuery(queryId, filterClause, placeholders);
    }


    /**
     * Determines the status of a specific inventory item.
     *
     * @param inventoryItem The identifier of the inventory item.
     * @return The status of the inventory item as a String.
     * @throws SystemException If there is an issue accessing the system's inventory
     *             data. @AIGeneratedComment.
     */
    public static String getInventoryStatus(String inventoryItem) throws SystemException
    {
        return getService().getInventoryStatus(inventoryItem);
    }


    /**
     * Retrieves a list of InventoryRepository instances that are allocated to a specific
     * subscriber.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @return A list of allocated InventoryRepository instances for the given subscriber
     *         index. @AIGeneratedComment.
     */
    public static List<InventoryRepository> getListOfAllocatedSubscriberInventories(long subscriberIndex)
    {
        return getService().getListOfAllocatedSubscriberInventories(subscriberIndex);
    }


    /**
     * Retrieves a list of blocked inventory repositories for a given subscriber.
     *
     * @param subscriberIndex The index of the subscriber to retrieve blocked inventories
     *            for.
     * @return A list of InventoryRepository objects that are blocked for the specified
     *         subscriber. @AIGeneratedComment.
     */
    public static List<InventoryRepository> getListOfBlockedSubscriberInventories(long subscriberIndex)
    {
        return getService().getListOfBlockedSubscriberInventories(subscriberIndex);
    }


    /**
     * Retrieves a list of InventoryRepository objects that are reserved for a given
     * subscriber index.
     *
     * @param subscriberIndex The index of the subscriber for whom the reserved
     *            inventories are to be retrieved.
     * @return A list of reserved InventoryRepository objects. @AIGeneratedComment.
     */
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
    public static InventoryRepository getRandomAvailableInventory(int typeIndex, String location)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, SystemException
    {
        return getService().getRandomAvailableInventory(typeIndex, location);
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
    public static InventoryRepository getRandomAvailableInventory(int typeIndex, String location, long saleOrderIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, SystemException
    {
        return getService().getRandomAvailableInventory(typeIndex, location, saleOrderIndex);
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
    public static List<InventoryRepository> getSubscriberInventoryByType(long subscriberIndex, int inventoryTypeIndex) throws SystemException
    {
        return getService().getSubscriberInventoryByType(subscriberIndex, inventoryTypeIndex);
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
    public static boolean isInventoryAvailable(String inventoryItem, Long subscriberIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, SystemException
    {
        return getService().isInventoryAvailable(inventoryItem, subscriberIndex);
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
    public static boolean isInventoryOfAffiliate(String inventoryItem, int affiliateIndex) throws PortalException, SystemException
    {
        return getService().isInventoryOfAffiliate(inventoryItem, affiliateIndex);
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
    public static String procesBoundelInventory(String defaultValue, long userIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException, SystemException
    {
        return getService().procesBoundelInventory(defaultValue, userIndex);
    }


    /**
     * Releases a single inventory item back to the available pool.
     *
     * @param inventoryItemToRelease The identifier of the inventory item to be released.
     * @throws SystemException If there is an issue accessing the system's inventory data.
     * @throws PortalException If there is an issue within the portal
     *             framework. @AIGeneratedComment.
     */
    public static void releaseInventory(String inventoryItemToRelease) throws PortalException, SystemException
    {
        getService().releaseInventory(inventoryItemToRelease);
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
    public static void releaseReservedInventory(long subscriberIndex, String inventoryItem)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        getService().releaseReservedInventory(subscriberIndex, inventoryItem);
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
    public static void releaseUserInventories(long subscriberIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().releaseUserInventories(subscriberIndex);
    }


    /**
     * Public API to reserve an inventory item for a subscriber. This method may invoke
     * private methods to perform the actual reservation process.
     *
     * @param subscriberIndex The index of the subscriber for whom the inventory is to be
     *            reserved.
     * @param inventoryItem The inventory item to be reserved. @AIGeneratedComment.
     */
    public static void reserveInventory(long subscriberIndex, String inventoryItem)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException, PortalException, SystemException
    {
        getService().reserveInventory(subscriberIndex, inventoryItem);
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
    public static InventoryRepository unblockInventory(InventoryRepository repository) throws PortalException, SystemException
    {
        return getService().unblockInventory(repository);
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
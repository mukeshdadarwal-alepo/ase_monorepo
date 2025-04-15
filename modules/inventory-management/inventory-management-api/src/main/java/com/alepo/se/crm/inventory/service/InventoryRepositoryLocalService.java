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
import com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.StockTransferNotes;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.service.BaseLocalService;
import com.liferay.portal.kernel.service.PersistedModelLocalService;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Propagation;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for InventoryRepository. Methods of this service
 * will not have security checks based on the propagated JAAS credentials because this
 * service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see InventoryRepositoryLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface InventoryRepositoryLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.inventory.service.impl.InventoryRepositoryLocalServiceImpl</
     * code> and rerun ServiceBuilder to automatically copy the method declarations to
     * this interface. Consume the inventory repository local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * InventoryRepositoryLocalServiceUtil} if injection and service tracking are not
     * available.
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
    @Indexable(type = IndexableType.REINDEX)
    public InventoryRepository addInventoryRepository(InventoryRepository inventoryRepository) throws SystemException;


    /**
     * Allocates an inventory item to a subscriber without specifying an affiliate.
     *
     * @param subscriberIndex The index of the subscriber to allocate the inventory to.
     * @param inventoryItem The inventory item to be allocated. @AIGeneratedComment.
     */
    public void allocateInventory(long subscriberIndex, String inventoryItem)
            throws AlepoRollBackException, NoSuchInventoryRepositoryException, PortalException, SystemException;


    /**
     * Allocates an inventory item to a subscriber, with an option to bypass status
     * checks.
     *
     * @param subscriberIndex The index of the subscriber to allocate the inventory to.
     * @param inventoryItem The inventory item to be allocated.
     * @param withOutStatusCheck If true, allocation will ignore status checks; otherwise,
     *            status checks are performed. @AIGeneratedComment.
     */
    public void allocateInventory(long subscriberIndex, String inventoryItem, boolean withOutStatusCheck)
            throws AlepoRollBackException, NoSuchInventoryRepositoryException, PortalException, SystemException;


    /**
     * Allocates an inventory item to a subscriber within a specific affiliate.
     *
     * @param subscriberIndex The index of the subscriber to allocate the inventory to.
     * @param inventoryItem The inventory item to be allocated.
     * @param affiliateIndex The index of the affiliate where the inventory is to be
     *            allocated. @AIGeneratedComment.
     */
    public void allocateInventory(long subscriberIndex, String inventoryItem, int affiliateIndex)
            throws AlepoRollBackException, NoSuchInventoryRepositoryException, PortalException, SystemException;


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
    public InventoryRepository blockInventory(InventoryRepository repository) throws PortalException, SystemException;


    /**
     * Creates a new inventory repository with the primary key. Does not add the inventory
     * repository to the database.
     *
     * @param inventoryRepositoryIndex the primary key for the new inventory repository
     * @return the new inventory repository
     */
    @Transactional(enabled = false)
    public InventoryRepository createInventoryRepository(long inventoryRepositoryIndex);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public InventoryRepository deleteInventoryRepository(InventoryRepository inventoryRepository)
            throws AlepoRollBackException, PortalException, SystemException;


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
    @Indexable(type = IndexableType.DELETE)
    public InventoryRepository deleteInventoryRepository(long inventoryRepositoryIndex) throws PortalException;


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> T dslQuery(DSLQuery dslQuery);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public DynamicQuery dynamicQuery();


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery, Projection projection);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository fetchInventoryRepository(long inventoryRepositoryIndex);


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
    public InventoryRepository findByInventoryItem(String inventoryItem) throws NoSuchInventoryRepositoryException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryRepository> getAffiliateInventories(String affiliateName) throws AlepoRollBackException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public HashMap<String, String> getAllSubscriberInvetories(Long subscriberIndex) throws PortalException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryRepository> getAvailableAndPairedInventoryList(int typeIndex, String location)
            throws NoSuchInventoryRepositoryException, SystemException;


    /**
     * Retrieves an available inventory item by its serial number and location. This
     * method is used to find a specific inventory item that is not currently on loan or
     * reserved.
     *
     * @param serialNumber The serial number of the inventory item.
     * @param location The location where the inventory item is stored.
     * @return The available inventory item or null if not found. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getAvailableInventoryBySerialNumberAndLocation(String serialNumber, String location)
            throws NoSuchInventoryRepositoryException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long getAvailableInventoryCount(int typeIndex, String location) throws NoSuchInventoryRepositoryException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getByInventoryTypeAndSerialNumber(int typeIndex, String serialNumber, String location)
            throws NoSuchInventoryRepositoryException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getBySerialNumberAndLocation(String serialNumber, String location)
            throws NoSuchInventoryRepositoryException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getInventoryBySerialNumber(String serialNumber) throws PortalException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getInventoryBySerialNumberAndStatus(String serialNumber, int status) throws PortalException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getInventoryBySerialNumberAndSubscriberIndex(String serialNumber, long subscriberIndex)
            throws PortalException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getInventoryBySerialNumberLocationAndSubscriberIndex(String serialNumber, String location, long subscriberIndex)
            throws PortalException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryRepository> getInventoryRepositories(int start, int end);


    /**
     * Returns the number of inventory repositories.
     *
     * @return the number of inventory repositories
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getInventoryRepositoriesCount();


    /**
     * Returns the inventory repository with the primary key.
     *
     * @param inventoryRepositoryIndex the primary key of the inventory repository
     * @return the inventory repository
     * @throws PortalException if a inventory repository with the primary key could not be
     *             found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getInventoryRepository(long inventoryRepositoryIndex) throws PortalException;


    /**
     * Retrieves an InventoryRepository instance for the specified inventory item.
     *
     * @param inventoryItem The name or identifier of the inventory item.
     * @return The InventoryRepository instance corresponding to the given inventory item.
     * @throws SystemException if there is a system-level error during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getInventoryRepository(String inventoryItem) throws SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryRepository> getInventoryRepositoryByInventoryType(int inventoryTypeIndex) throws SystemException;


    /**
     * Retrieves the inventory repository for a specific subscriber and inventory type.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param inventoryTypeIndex The index of the inventory type.
     * @return The InventoryRepository associated with the given subscriber and inventory
     *         type. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getInventoryRepositoryBySubscriberAndInventory(long subscriberIndex, int inventoryTypeIndex)
            throws NoSuchInventoryRepositoryException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getInventoryRepositoryDB(String inventoryItem) throws SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryRepository> getInventoryRepositoryListByCustomQuery(String queryId, Map<String, Object> filterClause,
            Map<String, String> placeholderValues);


    /**
     * Determines the status of a specific inventory item.
     *
     * @param inventoryItem The identifier of the inventory item.
     * @return The status of the inventory item as a String.
     * @throws SystemException If there is an issue accessing the system's inventory
     *             data. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public String getInventoryStatus(String inventoryItem) throws SystemException;


    /**
     * Retrieves a list of InventoryRepository instances that are allocated to a specific
     * subscriber.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @return A list of allocated InventoryRepository instances for the given subscriber
     *         index. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryRepository> getListOfAllocatedSubscriberInventories(long subscriberIndex);


    /**
     * Retrieves a list of blocked inventory repositories for a given subscriber.
     *
     * @param subscriberIndex The index of the subscriber to retrieve blocked inventories
     *            for.
     * @return A list of InventoryRepository objects that are blocked for the specified
     *         subscriber. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryRepository> getListOfBlockedSubscriberInventories(long subscriberIndex);


    /**
     * Retrieves a list of InventoryRepository objects that are reserved for a given
     * subscriber index.
     *
     * @param subscriberIndex The index of the subscriber for whom the reserved
     *            inventories are to be retrieved.
     * @return A list of reserved InventoryRepository objects. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryRepository> getListOfReservedInventories(long subscriberIndex);


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public String getOSGiServiceIdentifier();


    /**
     * @throws PortalException
     */
    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getRandomAvailableInventory(int typeIndex, String location) throws NoSuchInventoryRepositoryException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getRandomAvailableInventory(int typeIndex, String location, long saleOrderIndex)
            throws NoSuchInventoryRepositoryException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryRepository> getSubscriberInventoryByType(long subscriberIndex, int inventoryTypeIndex) throws SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isInventoryAvailable(String inventoryItem, Long subscriberIndex) throws NoSuchInventoryRepositoryException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isInventoryOfAffiliate(String inventoryItem, int affiliateIndex) throws PortalException, SystemException;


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
    public String procesBoundelInventory(String defaultValue, long userIndex) throws NoSuchInventoryTypeException, SystemException;


    /**
     * Releases a single inventory item back to the available pool.
     *
     * @param inventoryItemToRelease The identifier of the inventory item to be released.
     * @throws SystemException If there is an issue accessing the system's inventory data.
     * @throws PortalException If there is an issue within the portal
     *             framework. @AIGeneratedComment.
     */
    public void releaseInventory(String inventoryItemToRelease) throws PortalException, SystemException;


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
    public void releaseReservedInventory(long subscriberIndex, String inventoryItem) throws AlepoRollBackException, SystemException;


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
    public void releaseUserInventories(long subscriberIndex) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Public API to reserve an inventory item for a subscriber. This method may invoke
     * private methods to perform the actual reservation process.
     *
     * @param subscriberIndex The index of the subscriber for whom the inventory is to be
     *            reserved.
     * @param inventoryItem The inventory item to be reserved. @AIGeneratedComment.
     */
    public void reserveInventory(long subscriberIndex, String inventoryItem)
            throws AlepoRollBackException, NoSuchInventoryRepositoryException, PortalException, SystemException;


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
    public InventoryRepository unblockInventory(InventoryRepository repository) throws PortalException, SystemException;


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
    public void updateAndAcceptInventoryRepository(StockTransferNotes stockTransferNotes, int status) throws PortalException, SystemException;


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
    @Indexable(type = IndexableType.REINDEX)
    public InventoryRepository updateInventoryRepository(InventoryRepository inventoryRepository) throws SystemException;
}
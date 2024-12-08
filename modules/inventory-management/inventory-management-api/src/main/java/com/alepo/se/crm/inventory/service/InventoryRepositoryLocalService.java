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
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class})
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
    public void allocateInventory(long subscriberIndex, String inventoryItem)
            throws AlepoRollBackException, NoSuchInventoryRepositoryException, PortalException, SystemException;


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
    public void allocateInventory(long subscriberIndex, String inventoryItem, boolean withOutStatusCheck)
            throws AlepoRollBackException, NoSuchInventoryRepositoryException, PortalException, SystemException;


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
    public void allocateInventory(long subscriberIndex, String inventoryItem, int affiliateIndex)
            throws AlepoRollBackException, NoSuchInventoryRepositoryException, PortalException, SystemException;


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


    public InventoryRepository findByInventoryItem(String inventoryItem) throws NoSuchInventoryRepositoryException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    /**
     * Returns the list of inventory and assigns it to the affiliate.
     *
     * @param affiliateName the affiliate name
     * @return List of inventory assign to affiliate
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryRepository> getAffiliateInventories(String affiliateName) throws AlepoRollBackException, SystemException;


    /**
     * Returns the map of inventories allocated to subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @return Map of All subscriber inventory with there inventory type as key
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public HashMap<String, String> getAllSubscriberInvetories(Long subscriberIndex) throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryRepository> getAvailableAndPairedInventoryList(int typeIndex, String location)
            throws NoSuchInventoryRepositoryException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getAvailableInventoryBySerialNumberAndLocation(String serialNumber, String location)
            throws NoSuchInventoryRepositoryException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long getAvailableInventoryCount(int typeIndex, String location) throws NoSuchInventoryRepositoryException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getByInventoryTypeAndSerialNumber(int typeIndex, String serialNumber, String location)
            throws NoSuchInventoryRepositoryException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getBySerialNumberAndLocation(String serialNumber, String location)
            throws NoSuchInventoryRepositoryException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getInventoryBySerialNumber(String serialNumber) throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getInventoryBySerialNumberAndStatus(String serialNumber, int status) throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getInventoryBySerialNumberAndSubscriberIndex(String serialNumber, long subscriberIndex)
            throws PortalException, SystemException;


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


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getInventoryRepository(String inventoryItem) throws SystemException;


    /**
     * Returns the list of inventory repository based on inventory type.
     *
     * @param inventoryTypeIndex the inventory type index
     * @return list of inventory repository
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryRepository> getInventoryRepositoryByInventoryType(int inventoryTypeIndex) throws SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getInventoryRepositoryBySubscriberAndInventory(long subscriberIndex, int inventoryTypeIndex)
            throws NoSuchInventoryRepositoryException, SystemException;


    /**
     * Returns the inventory repository based on inventory repository name.
     *
     * @param inventoryItem the inventory item
     * @return InventoryRepository
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getInventoryRepositoryDB(String inventoryItem) throws SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryRepository> getInventoryRepositoryListByCustomQuery(String queryId, Map<String, Object> filterClause)
            throws ClassNotFoundException;


    /**
     * Returns the status of inventory, or "No status defined" if the value is null.
     *
     * @param inventoryItem the inventory item
     * @return inventory status (Available,Held,Allocated,Not working,Blocked)
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public String getInventoryStatus(String inventoryItem) throws SystemException;


    /**
     * Returns the list of allocated subscriber inventory repository.
     *
     * @param subscriberIndex the subscriber index
     * @return the list of allocated subscriber inventories
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryRepository> getListOfAllocatedSubscriberInventories(long subscriberIndex);


    /**
     * Returns the list of blocked subscriber inventory repository.
     *
     * @param subscriberIndex the subscriber index
     * @return the list of blocked subscriber inventories
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryRepository> getListOfBlockedSubscriberInventories(long subscriberIndex);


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


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getRandomAvailableInventory(int typeIndex, String location) throws NoSuchInventoryRepositoryException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getRandomAvailableInventory(int typeIndex, String location, long saleOrderIndex)
            throws NoSuchInventoryRepositoryException, SystemException;


    /**
     * Returns the list of subscriber inventory based on inventory type.
     *
     * @param subscriberIndex the subscriber index
     * @param inventoryTypeIndex the inventory type index
     * @return the subscriber inventory by type
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryRepository> getSubscriberInventoryByType(long subscriberIndex, int inventoryTypeIndex) throws SystemException;


    /**
     * Determines whether the inventory repository is available for use.
     *
     * @param inventoryItem the inventory item
     * @return true or false
     * @throws SystemException the system exception
     * @throws NoSuchInventoryRepositoryException the no such inventory repository
     *             exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isInventoryAvailable(String inventoryItem, Long subscriberIndex) throws NoSuchInventoryRepositoryException, SystemException;


    /**
     * Determines whether the inventory is an affiliate inventory.
     *
     * @param inventoryItem
     * @param affiliateIndex
     * @return boolean
     * @throws PortalException
     * @throws SystemException
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isInventoryOfAffiliate(String inventoryItem, int affiliateIndex) throws PortalException, SystemException;


    public String procesBoundelInventory(String defaultValue, long userIndex) throws NoSuchInventoryTypeException, SystemException;


    /**
     * Releases the allocated inventory associated with a subscriber.
     *
     * @param inventoryItemToRelease the inventory item to release
     * @throws SystemException the system exception
     * @throws PortalException
     * @throws AlepoRollBackException
     */
    public void releaseInventory(String inventoryItemToRelease) throws PortalException, SystemException;


    public void releaseReservedInventory(long subscriberIndex, String inventoryItem) throws AlepoRollBackException, SystemException;


    /**
     * Releases the multiple inventories that are associated with the user.
     *
     * @param subscriberIndex the subscriber index
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public void releaseUserInventories(long subscriberIndex) throws AlepoRollBackException, PortalException, SystemException;


    public void reserveInventory(long subscriberIndex, String inventoryItem)
            throws AlepoRollBackException, NoSuchInventoryRepositoryException, PortalException, SystemException;


    public InventoryRepository unblockInventory(InventoryRepository repository) throws PortalException, SystemException;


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
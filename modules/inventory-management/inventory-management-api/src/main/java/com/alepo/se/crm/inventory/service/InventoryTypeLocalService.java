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
import com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException;
import com.alepo.se.crm.inventory.model.InventoryType;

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

import java.util.List;
import java.util.Set;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for InventoryType. Methods of this service will
 * not have security checks based on the propagated JAAS credentials because this service
 * can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see InventoryTypeLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface InventoryTypeLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.inventory.service.impl.InventoryTypeLocalServiceImpl</code>
     * and rerun ServiceBuilder to automatically copy the method declarations to this
     * interface. Consume the inventory type local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * InventoryTypeLocalServiceUtil} if injection and service tracking are not available.
     */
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
    @Indexable(type = IndexableType.REINDEX)
    public InventoryType addInventoryType(InventoryType inventoryType) throws SystemException;


    /**
     * Creates a new inventory type with the primary key. Does not add the inventory type
     * to the database.
     *
     * @param inventoryTypeIndex the primary key for the new inventory type
     * @return the new inventory type
     */
    @Transactional(enabled = false)
    public InventoryType createInventoryType(long inventoryTypeIndex);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public InventoryType deleteInventoryType(InventoryType inventoryType) throws AlepoRollBackException, SystemException;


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
    @Indexable(type = IndexableType.DELETE)
    public InventoryType deleteInventoryType(long inventoryTypeIndex) throws PortalException;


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
     * <code>com.alepo.se.crm.inventory.model.impl.InventoryTypeModelImpl</code>.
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
    public InventoryType fetchInventoryType(long inventoryTypeIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    /**
     * Retrieves a list of all InventoryType objects that are marked with the specified
     * saleable tag.
     *
     * @param tagName The tag name to filter the InventoryType objects by.
     * @return A list of InventoryType objects that have the specified saleable tag.
     * @throws SystemException if there is a system error while retrieving the inventory
     *             types. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryType> getAllInventoryBySalableTag(String tagName) throws SystemException;


    /**
     * Retrieves a list of all InventoryType objects that are marked as saleable.
     *
     * @return A list of all saleable InventoryType objects.
     * @throws SystemException if there is a system error while retrieving the
     *             inventory. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryType> getAllSaleableInventory() throws SystemException;


    /**
     * Retrieves all unique tags associated with saleable inventory items.
     *
     * @return A set of unique tags from saleable inventory items.
     * @throws SystemException if there is a system error while retrieving the
     *             tags. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Set<String> getAllSaleableTags() throws SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryType> getByCategoryAndSubcategory(int category, int subCategory) throws NoSuchInventoryTypeException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


    /**
     * Returns the inventory type with the primary key.
     *
     * @param inventoryTypeIndex the primary key of the inventory type
     * @return the inventory type
     * @throws PortalException if a inventory type with the primary key could not be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryType getInventoryType(long inventoryTypeIndex) throws PortalException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryType getInventoryType(String inventoryTypeName) throws NoSuchInventoryTypeException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryType> getInventoryTypes(int start, int end);


    /**
     * Returns the number of inventory types.
     *
     * @return the number of inventory types
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getInventoryTypesCount();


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
     * Retrieves a list of saleable devices from the inventory.
     *
     * @return A list of InventoryType objects representing saleable devices.
     * @throws NoSuchInventoryTypeException if no saleable device InventoryType is found.
     * @throws SystemException if there is a system error while retrieving the
     *             devices. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryType> getSaleableDevices() throws NoSuchInventoryTypeException, SystemException;


    /**
     * Retrieves a list of saleable vouchers from the inventory.
     *
     * @return A list of InventoryType objects representing saleable vouchers.
     * @throws NoSuchInventoryTypeException if no saleable voucher InventoryType is found.
     * @throws SystemException if there is a system error while retrieving the
     *             vouchers. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<InventoryType> getSaleableVouchers() throws NoSuchInventoryTypeException, SystemException;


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
    @Indexable(type = IndexableType.REINDEX)
    public InventoryType updateInventoryType(InventoryType inventoryType);
}
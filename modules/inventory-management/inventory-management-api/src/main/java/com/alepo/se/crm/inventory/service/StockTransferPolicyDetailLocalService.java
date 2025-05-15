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
import com.alepo.se.crm.inventory.model.StockTransferPolicy;
import com.alepo.se.crm.inventory.model.StockTransferPolicyDetail;
import com.alepo.se.crm.inventory.service.persistence.StockTransferPolicyDetailPK;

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
import java.util.Map;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for StockTransferPolicyDetail. Methods of this
 * service will not have security checks based on the propagated JAAS credentials because
 * this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferPolicyDetailLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface StockTransferPolicyDetailLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.inventory.service.impl.
     * StockTransferPolicyDetailLocalServiceImpl</code> and rerun ServiceBuilder to
     * automatically copy the method declarations to this interface. Consume the stock
     * transfer policy detail local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * StockTransferPolicyDetailLocalServiceUtil} if injection and service tracking are
     * not available.
     */
    /**
     * Adds the stock transfer policy detail to the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferPolicyDetailLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param stockTransferPolicyDetail the stock transfer policy detail
     * @return the stock transfer policy detail that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    public StockTransferPolicyDetail addStockTransferPolicyDetail(StockTransferPolicyDetail stockTransferPolicyDetail);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new stock transfer policy detail with the primary key. Does not add the
     * stock transfer policy detail to the database.
     *
     * @param stockTransferPolicyDetailPK the primary key for the new stock transfer
     *            policy detail
     * @return the new stock transfer policy detail
     */
    @Transactional(enabled = false)
    public StockTransferPolicyDetail createStockTransferPolicyDetail(StockTransferPolicyDetailPK stockTransferPolicyDetailPK);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes a stock transfer policy and its associated details from the system. This
     * method ensures that all relevant records are removed when a policy is no longer
     * needed.
     *
     * @param policyIndex The index of the policy to be deleted.
     * @return The deleted StockTransferPolicy object.
     * @throws SystemException If a system-level error occurs during deletion.
     * @throws PortalException If a portal-specific error occurs during
     *             deletion. @AIGeneratedComment.
     */
    public StockTransferPolicy deletePolicyAndDetails(long policyIndex) throws PortalException, SystemException;


    /**
     * Deletes the stock transfer policy detail from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferPolicyDetailLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param stockTransferPolicyDetail the stock transfer policy detail
     * @return the stock transfer policy detail that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    public StockTransferPolicyDetail deleteStockTransferPolicyDetail(StockTransferPolicyDetail stockTransferPolicyDetail);


    /**
     * Deletes the stock transfer policy detail with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferPolicyDetailLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param stockTransferPolicyDetailPK the primary key of the stock transfer policy
     *            detail
     * @return the stock transfer policy detail that was removed
     * @throws PortalException if a stock transfer policy detail with the primary key
     *             could not be found
     */
    @Indexable(type = IndexableType.DELETE)
    public StockTransferPolicyDetail deleteStockTransferPolicyDetail(StockTransferPolicyDetailPK stockTransferPolicyDetailPK) throws PortalException;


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
     * <code>com.alepo.se.crm.inventory.model.impl.StockTransferPolicyDetailModelImpl</code>.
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
     * <code>com.alepo.se.crm.inventory.model.impl.StockTransferPolicyDetailModelImpl</code>.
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
    public StockTransferPolicyDetail fetchStockTransferPolicyDetail(StockTransferPolicyDetailPK stockTransferPolicyDetailPK);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


    /**
     * Retrieves a map of inventory type IDs to StockTransferPolicyDetail objects based on
     * a given policy index. This method is used to obtain cost details for different
     * inventory types under a specific policy.
     *
     * @param policyIndex The index of the policy for which to retrieve cost details.
     * @return A Map with keys being inventory type IDs and values being
     *         StockTransferPolicyDetail objects. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Map<Long, StockTransferPolicyDetail> getInventoryTypeWiseCostByPolicyIndex(long policyIndex);


    /**
     * Retrieves a map of inventory type IDs to StockTransferPolicyDetail objects based on
     * a given policy name. This method is used to obtain cost details for different
     * inventory types under a specified policy.
     *
     * @param policyName The name of the policy for which to retrieve cost details.
     * @param inventoryrepositoryIndex An array of inventory repository indexes used for
     *            the lookup.
     * @return A Map with keys being inventory type IDs and values being
     *         StockTransferPolicyDetail objects. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Map<Long, StockTransferPolicyDetail> getInventoryTypeWiseCostByPolicyName(String policyName, String[] inventoryrepositoryIndex);


    /**
     * Retrieves a map of inventory type IDs to StockTransferPolicyDetail objects for a
     * specific affiliate. This method is useful for analyzing the cost associated with
     * stock transfers for each inventory type within an affiliate.
     *
     * @param affiliateIndex The index of the affiliate for which to retrieve the cost
     *            details.
     * @return A Map with keys being inventory type IDs and values being
     *         StockTransferPolicyDetail objects. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Map<Long, StockTransferPolicyDetail> getInventoryTypeWiseCostForAffiliate(long affiliateIndex);


    /**
     * Retrieves a map of inventory type IDs to StockTransferPolicyDetail objects for a
     * specific affiliate and policy. This method is particularly useful for determining
     * the cost implications of stock transfers for an affiliate under a given policy.
     *
     * @param affiliateIndex The index of the affiliate for which to retrieve the cost
     *            details.
     * @param policyIndex The index of the policy applied to the affiliate.
     * @param inventoryrepositoryIndex An array of inventory repository indexes used for
     *            the lookup.
     * @return A Map with keys being inventory type IDs and values being
     *         StockTransferPolicyDetail objects. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Map<Long, StockTransferPolicyDetail> getInventoryTypeWiseCostForAffiliate(long affiliateIndex, long policyIndex,
            String[] inventoryrepositoryIndex);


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
     * Retrieves a list of StockTransferPolicyDetail objects associated with a given
     * policy index. This method is typically used to fetch all cost details related to a
     * particular stock transfer policy.
     *
     * @param policyIndex The index of the policy for which to retrieve the details.
     * @return A List of StockTransferPolicyDetail objects. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<StockTransferPolicyDetail> getPolicyDetailsByPolicyIndex(long policyIndex);


    /**
     * Returns the stock transfer policy detail with the primary key.
     *
     * @param stockTransferPolicyDetailPK the primary key of the stock transfer policy
     *            detail
     * @return the stock transfer policy detail
     * @throws PortalException if a stock transfer policy detail with the primary key
     *             could not be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public StockTransferPolicyDetail getStockTransferPolicyDetail(StockTransferPolicyDetailPK stockTransferPolicyDetailPK) throws PortalException;


    /**
     * Retrieves the StockTransferPolicyDetail for a specific policy and inventory type.
     * This method is used to get detailed cost information for stock transfers of a
     * particular inventory type under a given policy.
     *
     * @param policyIndex The index of the policy.
     * @param inventoryTypeIndex The index of the inventory type.
     * @return The StockTransferPolicyDetail object if found, otherwise
     *         null. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public StockTransferPolicyDetail getStockTransferPolicyDetailByPolicyAndInventory(long policyIndex, long inventoryTypeIndex);


    /**
     * Returns a range of all the stock transfer policy details.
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
     * <code>com.alepo.se.crm.inventory.model.impl.StockTransferPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer policy details
     * @param end the upper bound of the range of stock transfer policy details (not
     *            inclusive)
     * @return the range of stock transfer policy details
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<StockTransferPolicyDetail> getStockTransferPolicyDetails(int start, int end);


    /**
     * Returns the number of stock transfer policy details.
     *
     * @return the number of stock transfer policy details
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getStockTransferPolicyDetailsCount();


    /**
     * Updates the stock transfer policy detail in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferPolicyDetailLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param stockTransferPolicyDetail the stock transfer policy detail
     * @return the stock transfer policy detail that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public StockTransferPolicyDetail updateStockTransferPolicyDetail(StockTransferPolicyDetail stockTransferPolicyDetail);
}
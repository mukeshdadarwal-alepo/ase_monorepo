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

import com.alepo.se.crm.inventory.model.StockTransferPolicyDetail;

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
 * Provides the local service utility for StockTransferPolicyDetail. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.impl.StockTransferPolicyDetailLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferPolicyDetailLocalService
 * @generated
 */
public class StockTransferPolicyDetailLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.inventory.service.impl.
     * StockTransferPolicyDetailLocalServiceImpl</code> and rerun ServiceBuilder to
     * regenerate this class.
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
    public static StockTransferPolicyDetail addStockTransferPolicyDetail(StockTransferPolicyDetail stockTransferPolicyDetail)
    {
        return getService().addStockTransferPolicyDetail(stockTransferPolicyDetail);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new stock transfer policy detail with the primary key. Does not add the
     * stock transfer policy detail to the database.
     *
     * @param stockTransferPolicyDetailPK the primary key for the new stock transfer
     *            policy detail
     * @return the new stock transfer policy detail
     */
    public static StockTransferPolicyDetail createStockTransferPolicyDetail(
            com.alepo.se.crm.inventory.service.persistence.StockTransferPolicyDetailPK stockTransferPolicyDetailPK)
    {
        return getService().createStockTransferPolicyDetail(stockTransferPolicyDetailPK);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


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
    public static com.alepo.se.crm.inventory.model.StockTransferPolicy deletePolicyAndDetails(long policyIndex)
            throws PortalException, SystemException
    {
        return getService().deletePolicyAndDetails(policyIndex);
    }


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
    public static StockTransferPolicyDetail deleteStockTransferPolicyDetail(StockTransferPolicyDetail stockTransferPolicyDetail)
    {
        return getService().deleteStockTransferPolicyDetail(stockTransferPolicyDetail);
    }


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
    public static StockTransferPolicyDetail deleteStockTransferPolicyDetail(
            com.alepo.se.crm.inventory.service.persistence.StockTransferPolicyDetailPK stockTransferPolicyDetailPK) throws PortalException
    {
        return getService().deleteStockTransferPolicyDetail(stockTransferPolicyDetailPK);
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
     * <code>com.alepo.se.crm.inventory.model.impl.StockTransferPolicyDetailModelImpl</code>.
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


    public static StockTransferPolicyDetail fetchStockTransferPolicyDetail(
            com.alepo.se.crm.inventory.service.persistence.StockTransferPolicyDetailPK stockTransferPolicyDetailPK)
    {
        return getService().fetchStockTransferPolicyDetail(stockTransferPolicyDetailPK);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Retrieves a map of inventory type IDs to StockTransferPolicyDetail objects based on
     * a given policy index. This method is used to obtain cost details for different
     * inventory types under a specific policy.
     *
     * @param policyIndex The index of the policy for which to retrieve cost details.
     * @return A Map with keys being inventory type IDs and values being
     *         StockTransferPolicyDetail objects. @AIGeneratedComment.
     */
    public static Map<Long, StockTransferPolicyDetail> getInventoryTypeWiseCostByPolicyIndex(long policyIndex)
    {
        return getService().getInventoryTypeWiseCostByPolicyIndex(policyIndex);
    }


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
    public static Map<Long, StockTransferPolicyDetail> getInventoryTypeWiseCostByPolicyName(String policyName, String[] inventoryrepositoryIndex)
    {
        return getService().getInventoryTypeWiseCostByPolicyName(policyName, inventoryrepositoryIndex);
    }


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
    public static Map<Long, StockTransferPolicyDetail> getInventoryTypeWiseCostForAffiliate(long affiliateIndex)
    {
        return getService().getInventoryTypeWiseCostForAffiliate(affiliateIndex);
    }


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
    public static Map<Long, StockTransferPolicyDetail> getInventoryTypeWiseCostForAffiliate(long affiliateIndex, long policyIndex,
            String[] inventoryrepositoryIndex)
    {
        return getService().getInventoryTypeWiseCostForAffiliate(affiliateIndex, policyIndex, inventoryrepositoryIndex);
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
     * Retrieves a list of StockTransferPolicyDetail objects associated with a given
     * policy index. This method is typically used to fetch all cost details related to a
     * particular stock transfer policy.
     *
     * @param policyIndex The index of the policy for which to retrieve the details.
     * @return A List of StockTransferPolicyDetail objects. @AIGeneratedComment.
     */
    public static List<StockTransferPolicyDetail> getPolicyDetailsByPolicyIndex(long policyIndex)
    {
        return getService().getPolicyDetailsByPolicyIndex(policyIndex);
    }


    /**
     * Returns the stock transfer policy detail with the primary key.
     *
     * @param stockTransferPolicyDetailPK the primary key of the stock transfer policy
     *            detail
     * @return the stock transfer policy detail
     * @throws PortalException if a stock transfer policy detail with the primary key
     *             could not be found
     */
    public static StockTransferPolicyDetail getStockTransferPolicyDetail(
            com.alepo.se.crm.inventory.service.persistence.StockTransferPolicyDetailPK stockTransferPolicyDetailPK) throws PortalException
    {
        return getService().getStockTransferPolicyDetail(stockTransferPolicyDetailPK);
    }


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
    public static StockTransferPolicyDetail getStockTransferPolicyDetailByPolicyAndInventory(long policyIndex, long inventoryTypeIndex)
    {
        return getService().getStockTransferPolicyDetailByPolicyAndInventory(policyIndex, inventoryTypeIndex);
    }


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
    public static List<StockTransferPolicyDetail> getStockTransferPolicyDetails(int start, int end)
    {
        return getService().getStockTransferPolicyDetails(start, end);
    }


    /**
     * Returns the number of stock transfer policy details.
     *
     * @return the number of stock transfer policy details
     */
    public static int getStockTransferPolicyDetailsCount()
    {
        return getService().getStockTransferPolicyDetailsCount();
    }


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
    public static StockTransferPolicyDetail updateStockTransferPolicyDetail(StockTransferPolicyDetail stockTransferPolicyDetail)
    {
        return getService().updateStockTransferPolicyDetail(stockTransferPolicyDetail);
    }


    public static StockTransferPolicyDetailLocalService getService()
    {
        return _service;
    }

    private static volatile StockTransferPolicyDetailLocalService _service;
}
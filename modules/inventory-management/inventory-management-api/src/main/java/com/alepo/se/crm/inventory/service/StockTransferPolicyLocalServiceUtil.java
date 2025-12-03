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

import com.alepo.se.crm.inventory.model.StockTransferPolicy;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for StockTransferPolicy. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.impl.StockTransferPolicyLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferPolicyLocalService
 * @generated
 */
public class StockTransferPolicyLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.inventory.service.impl.StockTransferPolicyLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the stock transfer policy to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param stockTransferPolicy the stock transfer policy
     * @return the stock transfer policy that was added
     */
    public static StockTransferPolicy addStockTransferPolicy(StockTransferPolicy stockTransferPolicy)
    {
        return getService().addStockTransferPolicy(stockTransferPolicy);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new stock transfer policy with the primary key. Does not add the stock
     * transfer policy to the database.
     *
     * @param policyIndex the primary key for the new stock transfer policy
     * @return the new stock transfer policy
     */
    public static StockTransferPolicy createStockTransferPolicy(long policyIndex)
    {
        return getService().createStockTransferPolicy(policyIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the stock transfer policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param policyIndex the primary key of the stock transfer policy
     * @return the stock transfer policy that was removed
     * @throws PortalException if a stock transfer policy with the primary key could not
     *             be found
     */
    public static StockTransferPolicy deleteStockTransferPolicy(long policyIndex) throws PortalException
    {
        return getService().deleteStockTransferPolicy(policyIndex);
    }


    /**
     * Deletes the stock transfer policy from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param stockTransferPolicy the stock transfer policy
     * @return the stock transfer policy that was removed
     */
    public static StockTransferPolicy deleteStockTransferPolicy(StockTransferPolicy stockTransferPolicy)
    {
        return getService().deleteStockTransferPolicy(stockTransferPolicy);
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
     * <code>com.alepo.se.crm.inventory.model.impl.StockTransferPolicyModelImpl</code>.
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
     * <code>com.alepo.se.crm.inventory.model.impl.StockTransferPolicyModelImpl</code>.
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


    public static StockTransferPolicy fetchStockTransferPolicy(long policyIndex)
    {
        return getService().fetchStockTransferPolicy(policyIndex);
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
     * Returns a range of all the stock transfer policies.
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
     * <code>com.alepo.se.crm.inventory.model.impl.StockTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of stock transfer policies
     * @param end the upper bound of the range of stock transfer policies (not inclusive)
     * @return the range of stock transfer policies
     */
    public static List<StockTransferPolicy> getStockTransferPolicies(int start, int end)
    {
        return getService().getStockTransferPolicies(start, end);
    }


    /**
     * Returns the number of stock transfer policies.
     *
     * @return the number of stock transfer policies
     */
    public static int getStockTransferPoliciesCount()
    {
        return getService().getStockTransferPoliciesCount();
    }


    /**
     * Returns the stock transfer policy with the primary key.
     *
     * @param policyIndex the primary key of the stock transfer policy
     * @return the stock transfer policy
     * @throws PortalException if a stock transfer policy with the primary key could not
     *             be found
     */
    public static StockTransferPolicy getStockTransferPolicy(long policyIndex) throws PortalException
    {
        return getService().getStockTransferPolicy(policyIndex);
    }


    /**
     * Retrieves a list of stock transfer policies associated with a specific affiliate.
     *
     * @param affiliateIndex The index of the affiliate to get the stock transfer policies
     *            for.
     * @return A list of StockTransferPolicy objects associated with the given affiliate
     *         index. @AIGeneratedComment.
     */
    public static List<StockTransferPolicy> getStockTransferPolicyByAffiliate(Long affiliateIndex)
    {
        return getService().getStockTransferPolicyByAffiliate(affiliateIndex);
    }


    /**
     * Fetches the stock transfer policy by its name.
     *
     * @param policyName The name of the stock transfer policy to retrieve.
     * @return The StockTransferPolicy object with the specified name, or null if it does
     *         not exist. @AIGeneratedComment.
     */
    public static StockTransferPolicy getStockTransferPolicyName(String policyName)
    {
        return getService().getStockTransferPolicyName(policyName);
    }


    /**
     * Retrieves the stock transfer policy associated with the given affiliate index.
     *
     * @param affiliateIndex The index of the affiliate whose stock transfer policy is to
     *            be retrieved.
     * @return The StockTransferPolicy object for the specified affiliate index, or null
     *         if not found. @AIGeneratedComment.
     */
    public static StockTransferPolicy getStockTransferPolicyWithAffiliateIndex(long affiliateIndex)
    {
        return getService().getStockTransferPolicyWithAffiliateIndex(affiliateIndex);
    }


    /**
     * Verifies whether transfers outside the affiliate's hierarchy are allowed.
     *
     * @param affiliateIndex The index of the affiliate to verify the policy for.
     * @return True if transfers outside the hierarchy are permitted, false
     *         otherwise. @AIGeneratedComment.
     */
    public static boolean isAllowedOutsideHierarchcy(long affiliateIndex)
    {
        return getService().isAllowedOutsideHierarchcy(affiliateIndex);
    }


    /**
     * Checks if external to internal transfers are permitted for the specified affiliate
     * index.
     *
     * @param affiliateIndex The index of the affiliate to check the transfer policy for.
     * @return True if external to internal transfers are allowed, false
     *         otherwise. @AIGeneratedComment.
     */
    public static boolean isAllowExternalToInternalTransfers(long affiliateIndex)
    {
        return getService().isAllowExternalToInternalTransfers(affiliateIndex);
    }


    /**
     * Determines if transfers upwards in the hierarchy are allowed for the given
     * affiliate.
     *
     * @param affiliateIndex The index of the affiliate to check the policy for.
     * @return True if transfers upwards in the hierarchy are permitted, false
     *         otherwise. @AIGeneratedComment.
     */
    public static boolean isAllowTransfersUpwardsInHierarchy(long affiliateIndex)
    {
        return getService().isAllowTransfersUpwardsInHierarchy(affiliateIndex);
    }


    /**
     * Updates the stock transfer policy in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect StockTransferPolicyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param stockTransferPolicy the stock transfer policy
     * @return the stock transfer policy that was updated
     */
    public static StockTransferPolicy updateStockTransferPolicy(StockTransferPolicy stockTransferPolicy)
    {
        return getService().updateStockTransferPolicy(stockTransferPolicy);
    }


    public static StockTransferPolicyLocalService getService()
    {
        return _service;
    }

    private static volatile StockTransferPolicyLocalService _service;
}
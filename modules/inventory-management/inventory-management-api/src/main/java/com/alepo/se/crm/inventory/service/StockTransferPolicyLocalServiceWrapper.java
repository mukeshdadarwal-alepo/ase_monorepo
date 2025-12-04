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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link StockTransferPolicyLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferPolicyLocalService
 * @generated
 */
public class StockTransferPolicyLocalServiceWrapper implements ServiceWrapper<StockTransferPolicyLocalService>, StockTransferPolicyLocalService
{

    public StockTransferPolicyLocalServiceWrapper(StockTransferPolicyLocalService stockTransferPolicyLocalService)
    {
        _stockTransferPolicyLocalService = stockTransferPolicyLocalService;
    }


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
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferPolicy addStockTransferPolicy(
            com.alepo.se.crm.inventory.model.StockTransferPolicy stockTransferPolicy)
    {
        return _stockTransferPolicyLocalService.addStockTransferPolicy(stockTransferPolicy);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferPolicyLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new stock transfer policy with the primary key. Does not add the stock
     * transfer policy to the database.
     *
     * @param policyIndex the primary key for the new stock transfer policy
     * @return the new stock transfer policy
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferPolicy createStockTransferPolicy(long policyIndex)
    {
        return _stockTransferPolicyLocalService.createStockTransferPolicy(policyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferPolicyLocalService.deletePersistedModel(persistedModel);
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
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferPolicy deleteStockTransferPolicy(long policyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferPolicyLocalService.deleteStockTransferPolicy(policyIndex);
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
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferPolicy deleteStockTransferPolicy(
            com.alepo.se.crm.inventory.model.StockTransferPolicy stockTransferPolicy)
    {
        return _stockTransferPolicyLocalService.deleteStockTransferPolicy(stockTransferPolicy);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _stockTransferPolicyLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _stockTransferPolicyLocalService.dynamicQuery();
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
        return _stockTransferPolicyLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _stockTransferPolicyLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _stockTransferPolicyLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _stockTransferPolicyLocalService.dynamicQueryCount(dynamicQuery);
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
        return _stockTransferPolicyLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.inventory.model.StockTransferPolicy fetchStockTransferPolicy(long policyIndex)
    {
        return _stockTransferPolicyLocalService.fetchStockTransferPolicy(policyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _stockTransferPolicyLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _stockTransferPolicyLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _stockTransferPolicyLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferPolicyLocalService.getPersistedModel(primaryKeyObj);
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
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.StockTransferPolicy> getStockTransferPolicies(int start, int end)
    {
        return _stockTransferPolicyLocalService.getStockTransferPolicies(start, end);
    }


    /**
     * Returns the number of stock transfer policies.
     *
     * @return the number of stock transfer policies
     */
    @Override
    public int getStockTransferPoliciesCount()
    {
        return _stockTransferPolicyLocalService.getStockTransferPoliciesCount();
    }


    /**
     * Returns the stock transfer policy with the primary key.
     *
     * @param policyIndex the primary key of the stock transfer policy
     * @return the stock transfer policy
     * @throws PortalException if a stock transfer policy with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferPolicy getStockTransferPolicy(long policyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferPolicyLocalService.getStockTransferPolicy(policyIndex);
    }


    /**
     * Retrieves a list of stock transfer policies associated with a specific affiliate.
     *
     * @param affiliateIndex The index of the affiliate to get the stock transfer policies
     *            for.
     * @return A list of StockTransferPolicy objects associated with the given affiliate
     *         index. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.StockTransferPolicy> getStockTransferPolicyByAffiliate(Long affiliateIndex)
    {
        return _stockTransferPolicyLocalService.getStockTransferPolicyByAffiliate(affiliateIndex);
    }


    /**
     * Fetches the stock transfer policy by its name.
     *
     * @param policyName The name of the stock transfer policy to retrieve.
     * @return The StockTransferPolicy object with the specified name, or null if it does
     *         not exist. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferPolicy getStockTransferPolicyName(String policyName)
    {
        return _stockTransferPolicyLocalService.getStockTransferPolicyName(policyName);
    }


    /**
     * Retrieves the stock transfer policy associated with the given affiliate index.
     *
     * @param affiliateIndex The index of the affiliate whose stock transfer policy is to
     *            be retrieved.
     * @return The StockTransferPolicy object for the specified affiliate index, or null
     *         if not found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferPolicy getStockTransferPolicyWithAffiliateIndex(long affiliateIndex)
    {
        return _stockTransferPolicyLocalService.getStockTransferPolicyWithAffiliateIndex(affiliateIndex);
    }


    /**
     * Verifies whether transfers outside the affiliate's hierarchy are allowed.
     *
     * @param affiliateIndex The index of the affiliate to verify the policy for.
     * @return True if transfers outside the hierarchy are permitted, false
     *         otherwise. @AIGeneratedComment.
     */
    @Override
    public boolean isAllowedOutsideHierarchcy(long affiliateIndex)
    {
        return _stockTransferPolicyLocalService.isAllowedOutsideHierarchcy(affiliateIndex);
    }


    /**
     * Checks if external to internal transfers are permitted for the specified affiliate
     * index.
     *
     * @param affiliateIndex The index of the affiliate to check the transfer policy for.
     * @return True if external to internal transfers are allowed, false
     *         otherwise. @AIGeneratedComment.
     */
    @Override
    public boolean isAllowExternalToInternalTransfers(long affiliateIndex)
    {
        return _stockTransferPolicyLocalService.isAllowExternalToInternalTransfers(affiliateIndex);
    }


    /**
     * Determines if transfers upwards in the hierarchy are allowed for the given
     * affiliate.
     *
     * @param affiliateIndex The index of the affiliate to check the policy for.
     * @return True if transfers upwards in the hierarchy are permitted, false
     *         otherwise. @AIGeneratedComment.
     */
    @Override
    public boolean isAllowTransfersUpwardsInHierarchy(long affiliateIndex)
    {
        return _stockTransferPolicyLocalService.isAllowTransfersUpwardsInHierarchy(affiliateIndex);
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
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferPolicy updateStockTransferPolicy(
            com.alepo.se.crm.inventory.model.StockTransferPolicy stockTransferPolicy)
    {
        return _stockTransferPolicyLocalService.updateStockTransferPolicy(stockTransferPolicy);
    }


    @Override
    public StockTransferPolicyLocalService getWrappedService()
    {
        return _stockTransferPolicyLocalService;
    }


    @Override
    public void setWrappedService(StockTransferPolicyLocalService stockTransferPolicyLocalService)
    {
        _stockTransferPolicyLocalService = stockTransferPolicyLocalService;
    }

    private StockTransferPolicyLocalService _stockTransferPolicyLocalService;
}
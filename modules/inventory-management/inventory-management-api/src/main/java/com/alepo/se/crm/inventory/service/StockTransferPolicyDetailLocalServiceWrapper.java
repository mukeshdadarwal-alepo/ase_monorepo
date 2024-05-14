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
 * Provides a wrapper for {@link StockTransferPolicyDetailLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferPolicyDetailLocalService
 * @generated
 */
public class StockTransferPolicyDetailLocalServiceWrapper
        implements
            ServiceWrapper<StockTransferPolicyDetailLocalService>,
            StockTransferPolicyDetailLocalService
{

    public StockTransferPolicyDetailLocalServiceWrapper(StockTransferPolicyDetailLocalService stockTransferPolicyDetailLocalService)
    {
        _stockTransferPolicyDetailLocalService = stockTransferPolicyDetailLocalService;
    }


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
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferPolicyDetail addStockTransferPolicyDetail(
            com.alepo.se.crm.inventory.model.StockTransferPolicyDetail stockTransferPolicyDetail)
    {
        return _stockTransferPolicyDetailLocalService.addStockTransferPolicyDetail(stockTransferPolicyDetail);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferPolicyDetailLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new stock transfer policy detail with the primary key. Does not add the
     * stock transfer policy detail to the database.
     *
     * @param stockTransferPolicyDetailPK the primary key for the new stock transfer
     *            policy detail
     * @return the new stock transfer policy detail
     */
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferPolicyDetail createStockTransferPolicyDetail(
            com.alepo.se.crm.inventory.service.persistence.StockTransferPolicyDetailPK stockTransferPolicyDetailPK)
    {
        return _stockTransferPolicyDetailLocalService.createStockTransferPolicyDetail(stockTransferPolicyDetailPK);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferPolicyDetailLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public com.alepo.se.crm.inventory.model.StockTransferPolicy deletePolicyAndDetails(long policyIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _stockTransferPolicyDetailLocalService.deletePolicyAndDetails(policyIndex);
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
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferPolicyDetail deleteStockTransferPolicyDetail(
            com.alepo.se.crm.inventory.model.StockTransferPolicyDetail stockTransferPolicyDetail)
    {
        return _stockTransferPolicyDetailLocalService.deleteStockTransferPolicyDetail(stockTransferPolicyDetail);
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
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferPolicyDetail deleteStockTransferPolicyDetail(
            com.alepo.se.crm.inventory.service.persistence.StockTransferPolicyDetailPK stockTransferPolicyDetailPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferPolicyDetailLocalService.deleteStockTransferPolicyDetail(stockTransferPolicyDetailPK);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _stockTransferPolicyDetailLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _stockTransferPolicyDetailLocalService.dynamicQuery();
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
        return _stockTransferPolicyDetailLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _stockTransferPolicyDetailLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _stockTransferPolicyDetailLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _stockTransferPolicyDetailLocalService.dynamicQueryCount(dynamicQuery);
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
        return _stockTransferPolicyDetailLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.inventory.model.StockTransferPolicyDetail fetchStockTransferPolicyDetail(
            com.alepo.se.crm.inventory.service.persistence.StockTransferPolicyDetailPK stockTransferPolicyDetailPK)
    {
        return _stockTransferPolicyDetailLocalService.fetchStockTransferPolicyDetail(stockTransferPolicyDetailPK);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _stockTransferPolicyDetailLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _stockTransferPolicyDetailLocalService.getIndexableActionableDynamicQuery();
    }


    @Override
    public java.util.Map<Long, com.alepo.se.crm.inventory.model.StockTransferPolicyDetail> getInventoryTypeWiseCostByPolicyIndex(long policyIndex)
    {
        return _stockTransferPolicyDetailLocalService.getInventoryTypeWiseCostByPolicyIndex(policyIndex);
    }


    @Override
    public java.util.Map<Long, com.alepo.se.crm.inventory.model.StockTransferPolicyDetail> getInventoryTypeWiseCostByPolicyName(String policyName,
            String[] inventoryrepositoryIndex)
    {
        return _stockTransferPolicyDetailLocalService.getInventoryTypeWiseCostByPolicyName(policyName, inventoryrepositoryIndex);
    }


    @Override
    public java.util.Map<Long, com.alepo.se.crm.inventory.model.StockTransferPolicyDetail> getInventoryTypeWiseCostForAffiliate(long affiliateIndex)
    {
        return _stockTransferPolicyDetailLocalService.getInventoryTypeWiseCostForAffiliate(affiliateIndex);
    }


    @Override
    public java.util.Map<Long, com.alepo.se.crm.inventory.model.StockTransferPolicyDetail> getInventoryTypeWiseCostForAffiliate(long affiliateIndex,
            long policyIndex, String[] inventoryrepositoryIndex)
    {
        return _stockTransferPolicyDetailLocalService.getInventoryTypeWiseCostForAffiliate(affiliateIndex, policyIndex, inventoryrepositoryIndex);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _stockTransferPolicyDetailLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferPolicyDetailLocalService.getPersistedModel(primaryKeyObj);
    }


    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.StockTransferPolicyDetail> getPolicyDetailsByPolicyIndex(long policyIndex)
    {
        return _stockTransferPolicyDetailLocalService.getPolicyDetailsByPolicyIndex(policyIndex);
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
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferPolicyDetail getStockTransferPolicyDetail(
            com.alepo.se.crm.inventory.service.persistence.StockTransferPolicyDetailPK stockTransferPolicyDetailPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _stockTransferPolicyDetailLocalService.getStockTransferPolicyDetail(stockTransferPolicyDetailPK);
    }


    @Override
    public com.alepo.se.crm.inventory.model.StockTransferPolicyDetail getStockTransferPolicyDetailByPolicyAndInventory(long policyIndex,
            long inventoryTypeIndex)
    {
        return _stockTransferPolicyDetailLocalService.getStockTransferPolicyDetailByPolicyAndInventory(policyIndex, inventoryTypeIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.StockTransferPolicyDetail> getStockTransferPolicyDetails(int start, int end)
    {
        return _stockTransferPolicyDetailLocalService.getStockTransferPolicyDetails(start, end);
    }


    /**
     * Returns the number of stock transfer policy details.
     *
     * @return the number of stock transfer policy details
     */
    @Override
    public int getStockTransferPolicyDetailsCount()
    {
        return _stockTransferPolicyDetailLocalService.getStockTransferPolicyDetailsCount();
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
    @Override
    public com.alepo.se.crm.inventory.model.StockTransferPolicyDetail updateStockTransferPolicyDetail(
            com.alepo.se.crm.inventory.model.StockTransferPolicyDetail stockTransferPolicyDetail)
    {
        return _stockTransferPolicyDetailLocalService.updateStockTransferPolicyDetail(stockTransferPolicyDetail);
    }


    @Override
    public StockTransferPolicyDetailLocalService getWrappedService()
    {
        return _stockTransferPolicyDetailLocalService;
    }


    @Override
    public void setWrappedService(StockTransferPolicyDetailLocalService stockTransferPolicyDetailLocalService)
    {
        _stockTransferPolicyDetailLocalService = stockTransferPolicyDetailLocalService;
    }

    private StockTransferPolicyDetailLocalService _stockTransferPolicyDetailLocalService;
}
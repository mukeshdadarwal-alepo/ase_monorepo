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
package com.alepo.se.crm.inventory.service.impl;

import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.StockTransferPolicy;
import com.alepo.se.crm.inventory.model.StockTransferPolicyDetail;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.inventory.service.StockTransferPolicyDetailLocalServiceUtil;
import com.alepo.se.crm.inventory.service.StockTransferPolicyLocalServiceUtil;
import com.alepo.se.crm.inventory.service.base.StockTransferPolicyDetailLocalServiceBaseImpl;
import com.alepo.se.crm.inventory.service.persistence.StockTransferPolicyDetailPK;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the stock transfer policy detail local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.inventory.service.StockTransferPolicyDetailLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferPolicyDetailLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.StockTransferPolicyDetail", service = AopService.class)
public class StockTransferPolicyDetailLocalServiceImpl extends StockTransferPolicyDetailLocalServiceBaseImpl
{

    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    public Map<Long, StockTransferPolicyDetail> getInventoryTypeWiseCostForAffiliate(long affiliateIndex)
    {
        Map<Long, StockTransferPolicyDetail> inventoryTypeWiseCostMap = new HashMap<>();
        List<StockTransferPolicy> policy = StockTransferPolicyLocalServiceUtil.getStockTransferPolicyByAffiliate(affiliateIndex);
        StockTransferPolicy stockTransferPolicy = policy != null && !policy.isEmpty() ? policy.get(0) : null;
        if (stockTransferPolicy != null)
        {
            long policyIndex = stockTransferPolicy.getPolicyIndex();
            try
            {
                stockTransferPolicyDetailPersistence.findByPolicy(policyIndex)
                        .forEach(policyDetail -> inventoryTypeWiseCostMap.put(policyDetail.getInventoryTypeIndex(), policyDetail));
            }
            catch (SystemException e)
            {
                logger_.warn("Pricing policy not defined.");
            }
        }
        return inventoryTypeWiseCostMap;
    }


    public Map<Long, StockTransferPolicyDetail> getInventoryTypeWiseCostByPolicyIndex(long policyIndex)
    {
        Map<Long, StockTransferPolicyDetail> inventoryTypeWiseCostMap = new HashMap<>();
        try
        {
            stockTransferPolicyDetailPersistence.findByPolicy(policyIndex)
                    .forEach(policyDetail -> inventoryTypeWiseCostMap.put(policyDetail.getInventoryTypeIndex(), policyDetail));
        }
        catch (SystemException e)
        {
            logger_.warn("Pricing policy not defined.");
        }
        return inventoryTypeWiseCostMap;
    }


    public List<StockTransferPolicyDetail> getPolicyDetailsByPolicyIndex(long policyIndex)
    {
        try
        {
            return stockTransferPolicyDetailPersistence.findByPolicy(policyIndex);
        }
        catch (SystemException e)
        {
            logger_.info(e.getMessage());
        }
        return null;
    }


    public StockTransferPolicy deletePolicyAndDetails(long policyIndex) throws SystemException, PortalException
    {
        List<StockTransferPolicyDetail> policyDetailsList = getPolicyDetailsByPolicyIndex(policyIndex);
        if (policyDetailsList != null)
        {
            for (Iterator<StockTransferPolicyDetail> iterator = policyDetailsList.iterator(); iterator.hasNext();)
            {
                StockTransferPolicyDetail stockTransferPolicyDetail = (StockTransferPolicyDetail) iterator.next();
                StockTransferPolicyDetailLocalServiceUtil.deleteStockTransferPolicyDetail(stockTransferPolicyDetail);
            }
        }
        return StockTransferPolicyLocalServiceUtil.deleteStockTransferPolicy(policyIndex);
    }


    public StockTransferPolicyDetail getStockTransferPolicyDetailByPolicyAndInventory(long policyIndex, long inventoryTypeIndex)
    {
        StockTransferPolicyDetail stockTransferPolicyDetail = null;
        try
        {
            stockTransferPolicyDetail = stockTransferPolicyDetailPersistence.fetchByPolicyAndInventory(policyIndex, inventoryTypeIndex);
        }
        catch (SystemException e)
        {
            logger_.warn("StockTransferPolicyDetail not found with policyIndex:" + policyIndex + " & inventoryTypeIndex:" + inventoryTypeIndex);
        }
        return stockTransferPolicyDetail;
    }


    public Map<Long, StockTransferPolicyDetail> getInventoryTypeWiseCostForAffiliate(long affiliateIndex, long policyIndex,
            String inventoryrepositoryIndex[])
    {
        Map<Long, StockTransferPolicyDetail> newStockTransferDetailMap = new HashMap<>();
        Map<Long, StockTransferPolicyDetail> stockTransferDetailMap = getInventoryTypeWiseCostForAffiliate(affiliateIndex);
        if (stockTransferDetailMap.isEmpty())
        {
            stockTransferDetailMap = getInventoryTypeWiseCostByPolicyIndex(policyIndex);
        }
        if (!stockTransferDetailMap.isEmpty())
        {
            StockTransferPolicyDetail details = stockTransferDetailMap.values().iterator().next();
            policyIndex = details.getPolicyIndex();
        }
        for (String repositoryIndex : inventoryrepositoryIndex)
        {
            InventoryRepository iRepository = null;
            try
            {
                iRepository = InventoryRepositoryLocalServiceUtil.getInventoryRepository(Long.parseLong(repositoryIndex));
            }
            catch (Exception e)
            {
                logger_.info(e.getMessage());
            }
            if (iRepository != null)
            {
                if (stockTransferDetailMap.containsKey((long) iRepository.getInventoryTypeIndex()))
                {
                    newStockTransferDetailMap.put((long) iRepository.getInventoryTypeIndex(),
                            stockTransferDetailMap.get((long) iRepository.getInventoryTypeIndex()));
                }
                else
                {
                    // if stockTransferPolicy is not available then it will add in the
                    // policy details and will return.
                    StockTransferPolicyDetailPK primaryKey;
                    try
                    {
                        primaryKey = new StockTransferPolicyDetailPK(CounterLocalServiceUtil.increment(StockTransferPolicyDetail.class.getName()),
                                iRepository.getInventoryTypeIndex());
                        StockTransferPolicyDetail stockTransferPolicyDetail = StockTransferPolicyDetailLocalServiceUtil
                                .createStockTransferPolicyDetail(primaryKey);
                        stockTransferPolicyDetail.setPolicyIndex(policyIndex);
                        stockTransferPolicyDetail
                                .setCost(InventoryTypeLocalServiceUtil.getInventoryType((long) iRepository.getInventoryTypeIndex()).getCost());
                        stockTransferPolicyDetail.setDiscount(0);
                        stockTransferPolicyDetail.setDiscountType(0);
                        stockTransferPolicyDetail.setTaxTypeIndex(0);
                        StockTransferPolicyDetailLocalServiceUtil.addStockTransferPolicyDetail(stockTransferPolicyDetail);
                        newStockTransferDetailMap.put((long) iRepository.getInventoryTypeIndex(), stockTransferPolicyDetail);
                    }
                    catch (Exception e)
                    {
                        logger_.info(e.getMessage());
                    }
                }
            }
        }
        logger_.info("stockTransfer item details" + newStockTransferDetailMap);
        return newStockTransferDetailMap;
    }


    public Map<Long, StockTransferPolicyDetail> getInventoryTypeWiseCostByPolicyName(String policyName, String inventoryrepositoryIndex[])
    {
        Map<Long, StockTransferPolicyDetail> newStockTransferDetailMap = new HashMap<>();
        StockTransferPolicy policy = StockTransferPolicyLocalServiceUtil.getStockTransferPolicyName(policyName);
        if (policy != null)
        {
            return getInventoryTypeWiseCostForAffiliate(policy.getAffiliateIndex(), policy.getPolicyIndex(), inventoryrepositoryIndex);
        }
        return newStockTransferDetailMap;
    }
}
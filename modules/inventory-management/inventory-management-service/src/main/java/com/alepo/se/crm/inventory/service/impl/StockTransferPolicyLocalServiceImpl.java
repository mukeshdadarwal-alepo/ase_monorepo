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

import com.alepo.se.crm.inventory.model.StockTransferPolicy;
import com.alepo.se.crm.inventory.service.StockTransferPolicyLocalServiceUtil;
import com.alepo.se.crm.inventory.service.base.StockTransferPolicyLocalServiceBaseImpl;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the stock transfer policy local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.inventory.service.StockTransferPolicyLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferPolicyLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.StockTransferPolicy", service = AopService.class)
public class StockTransferPolicyLocalServiceImpl extends StockTransferPolicyLocalServiceBaseImpl
{

    protected final Log logger = LogFactoryUtil.getLog(this.getClass());


    public List<StockTransferPolicy> getStockTransferPolicyByAffiliate(Long affiliateIndex)
    {
        try
        {
            return stockTransferPolicyPersistence.findByAffiliate(affiliateIndex);
        }
        catch (SystemException e)
        {
            return null;
        }
    }


    @Override
    public StockTransferPolicy getStockTransferPolicy(long policyIndex)
    {
        StockTransferPolicy policy = null;
        try
        {
            policy = super.getStockTransferPolicy(policyIndex);
        }
        catch (PortalException | SystemException e)
        {
        }
        return policy;
    }


    /**
     * Returns stocktransferPolicy from .
     * 
     * @param policyName
     * @return
     */
    public StockTransferPolicy getStockTransferPolicyName(String policyName)
    {
        StockTransferPolicy policy = null;
        try
        {
            policy = stockTransferPolicyPersistence.fetchBystockTransferPolicyName(policyName);
        }
        catch (SystemException e)
        {
        }
        return policy;
    }


    @SuppressWarnings("unused")
    public StockTransferPolicy getStockTransferPolicyWithAffiliateIndex(long affiliateIndex)
    {
        Affiliates affiliate = null;
        StockTransferPolicy policy = null;
        try
        {
            affiliate = AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex);
            if (affiliate != null)
            {
                List<StockTransferPolicy> StockTransferPolicy = getStockTransferPolicyByAffiliate(affiliateIndex);
                if (StockTransferPolicy != null && !StockTransferPolicy.isEmpty())
                {
                    policy = StockTransferPolicy.get(0);
                }
                else
                {
                    policy = StockTransferPolicyLocalServiceUtil.getStockTransferPolicy(affiliate.getPolicyIndex());
                }
            }
        }
        catch (Exception e)
        {
            logger.info(e.getMessage());
        }
        logger.info("policy" + policy);
        return policy;
    }


    public boolean isAllowedOutsideHierarchcy(long affiliateIndex)
    {
        StockTransferPolicy policy = getStockTransferPolicyWithAffiliateIndex(affiliateIndex);
        return policy != null ? policy.isAllowOutsideHierarchy() : false;
    }
    
    public boolean isAllowExternalToInternalTransfers(long affiliateIndex)
    {
        StockTransferPolicy policy = getStockTransferPolicyWithAffiliateIndex(affiliateIndex);
        return policy != null ? policy.isAllowExternalToInternalTransfers() : false;
    }
    
    public boolean isAllowTransfersUpwardsInHierarchy(long affiliateIndex)
    {
        StockTransferPolicy policy = getStockTransferPolicyWithAffiliateIndex(affiliateIndex);
        return policy != null ? policy.isAllowTransfersUpwardsInHierarchy() : false;
    }
}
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
package com.alepo.se.crm.inventory.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link StockTransferPolicy}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferPolicy
 * @generated
 */
public class StockTransferPolicyWrapper extends BaseModelWrapper<StockTransferPolicy>
        implements
            ModelWrapper<StockTransferPolicy>,
            StockTransferPolicy
{

    public StockTransferPolicyWrapper(StockTransferPolicy stockTransferPolicy)
    {
        super(stockTransferPolicy);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("policyIndex", getPolicyIndex());
        attributes.put("affiliateIndex", getAffiliateIndex());
        attributes.put("description", getDescription());
        attributes.put("tags", getTags());
        attributes.put("stockTransferPolicyName", getStockTransferPolicyName());
        attributes.put("allowOutsideHierarchy", isAllowOutsideHierarchy());
        attributes.put("allowExternalToInternalTransfers", isAllowExternalToInternalTransfers());
        attributes.put("allowTransfersUpwardsInHierarchy", isAllowTransfersUpwardsInHierarchy());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long policyIndex = (Long) attributes.get("policyIndex");
        if (policyIndex != null)
        {
            setPolicyIndex(policyIndex);
        }
        Long affiliateIndex = (Long) attributes.get("affiliateIndex");
        if (affiliateIndex != null)
        {
            setAffiliateIndex(affiliateIndex);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        String tags = (String) attributes.get("tags");
        if (tags != null)
        {
            setTags(tags);
        }
        String stockTransferPolicyName = (String) attributes.get("stockTransferPolicyName");
        if (stockTransferPolicyName != null)
        {
            setStockTransferPolicyName(stockTransferPolicyName);
        }
        Boolean allowOutsideHierarchy = (Boolean) attributes.get("allowOutsideHierarchy");
        if (allowOutsideHierarchy != null)
        {
            setAllowOutsideHierarchy(allowOutsideHierarchy);
        }
        Boolean allowExternalToInternalTransfers = (Boolean) attributes.get("allowExternalToInternalTransfers");
        if (allowExternalToInternalTransfers != null)
        {
            setAllowExternalToInternalTransfers(allowExternalToInternalTransfers);
        }
        Boolean allowTransfersUpwardsInHierarchy = (Boolean) attributes.get("allowTransfersUpwardsInHierarchy");
        if (allowTransfersUpwardsInHierarchy != null)
        {
            setAllowTransfersUpwardsInHierarchy(allowTransfersUpwardsInHierarchy);
        }
    }


    /**
     * Returns the affiliate index of this stock transfer policy.
     *
     * @return the affiliate index of this stock transfer policy
     */
    @Override
    public long getAffiliateIndex()
    {
        return model.getAffiliateIndex();
    }


    /**
     * Returns the allow external to internal transfers of this stock transfer policy.
     *
     * @return the allow external to internal transfers of this stock transfer policy
     */
    @Override
    public boolean getAllowExternalToInternalTransfers()
    {
        return model.getAllowExternalToInternalTransfers();
    }


    /**
     * Returns the allow outside hierarchy of this stock transfer policy.
     *
     * @return the allow outside hierarchy of this stock transfer policy
     */
    @Override
    public boolean getAllowOutsideHierarchy()
    {
        return model.getAllowOutsideHierarchy();
    }


    /**
     * Returns the allow transfers upwards in hierarchy of this stock transfer policy.
     *
     * @return the allow transfers upwards in hierarchy of this stock transfer policy
     */
    @Override
    public boolean getAllowTransfersUpwardsInHierarchy()
    {
        return model.getAllowTransfersUpwardsInHierarchy();
    }


    /**
     * Returns the company ID of this stock transfer policy.
     *
     * @return the company ID of this stock transfer policy
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the description of this stock transfer policy.
     *
     * @return the description of this stock transfer policy
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the policy index of this stock transfer policy.
     *
     * @return the policy index of this stock transfer policy
     */
    @Override
    public long getPolicyIndex()
    {
        return model.getPolicyIndex();
    }


    /**
     * Returns the primary key of this stock transfer policy.
     *
     * @return the primary key of this stock transfer policy
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the stock transfer policy name of this stock transfer policy.
     *
     * @return the stock transfer policy name of this stock transfer policy
     */
    @Override
    public String getStockTransferPolicyName()
    {
        return model.getStockTransferPolicyName();
    }


    /**
     * Returns the tags of this stock transfer policy.
     *
     * @return the tags of this stock transfer policy
     */
    @Override
    public String getTags()
    {
        return model.getTags();
    }


    /**
     * Returns <code>true</code> if this stock transfer policy is allow external to
     * internal transfers.
     *
     * @return <code>true</code> if this stock transfer policy is allow external to
     *         internal transfers; <code>false</code> otherwise
     */
    @Override
    public boolean isAllowExternalToInternalTransfers()
    {
        return model.isAllowExternalToInternalTransfers();
    }


    /**
     * Returns <code>true</code> if this stock transfer policy is allow outside hierarchy.
     *
     * @return <code>true</code> if this stock transfer policy is allow outside hierarchy;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isAllowOutsideHierarchy()
    {
        return model.isAllowOutsideHierarchy();
    }


    /**
     * Returns <code>true</code> if this stock transfer policy is allow transfers upwards
     * in hierarchy.
     *
     * @return <code>true</code> if this stock transfer policy is allow transfers upwards
     *         in hierarchy; <code>false</code> otherwise
     */
    @Override
    public boolean isAllowTransfersUpwardsInHierarchy()
    {
        return model.isAllowTransfersUpwardsInHierarchy();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the affiliate index of this stock transfer policy.
     *
     * @param affiliateIndex the affiliate index of this stock transfer policy
     */
    @Override
    public void setAffiliateIndex(long affiliateIndex)
    {
        model.setAffiliateIndex(affiliateIndex);
    }


    /**
     * Sets whether this stock transfer policy is allow external to internal transfers.
     *
     * @param allowExternalToInternalTransfers the allow external to internal transfers of
     *            this stock transfer policy
     */
    @Override
    public void setAllowExternalToInternalTransfers(boolean allowExternalToInternalTransfers)
    {
        model.setAllowExternalToInternalTransfers(allowExternalToInternalTransfers);
    }


    /**
     * Sets whether this stock transfer policy is allow outside hierarchy.
     *
     * @param allowOutsideHierarchy the allow outside hierarchy of this stock transfer
     *            policy
     */
    @Override
    public void setAllowOutsideHierarchy(boolean allowOutsideHierarchy)
    {
        model.setAllowOutsideHierarchy(allowOutsideHierarchy);
    }


    /**
     * Sets whether this stock transfer policy is allow transfers upwards in hierarchy.
     *
     * @param allowTransfersUpwardsInHierarchy the allow transfers upwards in hierarchy of
     *            this stock transfer policy
     */
    @Override
    public void setAllowTransfersUpwardsInHierarchy(boolean allowTransfersUpwardsInHierarchy)
    {
        model.setAllowTransfersUpwardsInHierarchy(allowTransfersUpwardsInHierarchy);
    }


    /**
     * Sets the company ID of this stock transfer policy.
     *
     * @param companyId the company ID of this stock transfer policy
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the description of this stock transfer policy.
     *
     * @param description the description of this stock transfer policy
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the policy index of this stock transfer policy.
     *
     * @param policyIndex the policy index of this stock transfer policy
     */
    @Override
    public void setPolicyIndex(long policyIndex)
    {
        model.setPolicyIndex(policyIndex);
    }


    /**
     * Sets the primary key of this stock transfer policy.
     *
     * @param primaryKey the primary key of this stock transfer policy
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the stock transfer policy name of this stock transfer policy.
     *
     * @param stockTransferPolicyName the stock transfer policy name of this stock
     *            transfer policy
     */
    @Override
    public void setStockTransferPolicyName(String stockTransferPolicyName)
    {
        model.setStockTransferPolicyName(stockTransferPolicyName);
    }


    /**
     * Sets the tags of this stock transfer policy.
     *
     * @param tags the tags of this stock transfer policy
     */
    @Override
    public void setTags(String tags)
    {
        model.setTags(tags);
    }


    @Override
    protected StockTransferPolicyWrapper wrap(StockTransferPolicy stockTransferPolicy)
    {
        return new StockTransferPolicyWrapper(stockTransferPolicy);
    }
}
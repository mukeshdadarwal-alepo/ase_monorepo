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
package com.alepo.se.crm.inventory.model.impl;

import com.alepo.se.crm.inventory.model.StockTransferPolicy;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing StockTransferPolicy in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class StockTransferPolicyCacheModel implements CacheModel<StockTransferPolicy>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof StockTransferPolicyCacheModel))
        {
            return false;
        }
        StockTransferPolicyCacheModel stockTransferPolicyCacheModel = (StockTransferPolicyCacheModel) object;
        if (policyIndex == stockTransferPolicyCacheModel.policyIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, policyIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(19);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", policyIndex=");
        sb.append(policyIndex);
        sb.append(", affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", description=");
        sb.append(description);
        sb.append(", tags=");
        sb.append(tags);
        sb.append(", stockTransferPolicyName=");
        sb.append(stockTransferPolicyName);
        sb.append(", allowOutsideHierarchy=");
        sb.append(allowOutsideHierarchy);
        sb.append(", allowExternalToInternalTransfers=");
        sb.append(allowExternalToInternalTransfers);
        sb.append(", allowTransfersUpwardsInHierarchy=");
        sb.append(allowTransfersUpwardsInHierarchy);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public StockTransferPolicy toEntityModel()
    {
        StockTransferPolicyImpl stockTransferPolicyImpl = new StockTransferPolicyImpl();
        stockTransferPolicyImpl.setCompanyId(companyId);
        stockTransferPolicyImpl.setPolicyIndex(policyIndex);
        stockTransferPolicyImpl.setAffiliateIndex(affiliateIndex);
        if (description == null)
        {
            stockTransferPolicyImpl.setDescription("");
        }
        else
        {
            stockTransferPolicyImpl.setDescription(description);
        }
        if (tags == null)
        {
            stockTransferPolicyImpl.setTags("");
        }
        else
        {
            stockTransferPolicyImpl.setTags(tags);
        }
        if (stockTransferPolicyName == null)
        {
            stockTransferPolicyImpl.setStockTransferPolicyName("");
        }
        else
        {
            stockTransferPolicyImpl.setStockTransferPolicyName(stockTransferPolicyName);
        }
        stockTransferPolicyImpl.setAllowOutsideHierarchy(allowOutsideHierarchy);
        stockTransferPolicyImpl.setAllowExternalToInternalTransfers(allowExternalToInternalTransfers);
        stockTransferPolicyImpl.setAllowTransfersUpwardsInHierarchy(allowTransfersUpwardsInHierarchy);
        stockTransferPolicyImpl.resetOriginalValues();
        return stockTransferPolicyImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        policyIndex = objectInput.readLong();
        affiliateIndex = objectInput.readLong();
        description = objectInput.readUTF();
        tags = objectInput.readUTF();
        stockTransferPolicyName = objectInput.readUTF();
        allowOutsideHierarchy = objectInput.readBoolean();
        allowExternalToInternalTransfers = objectInput.readBoolean();
        allowTransfersUpwardsInHierarchy = objectInput.readBoolean();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(policyIndex);
        objectOutput.writeLong(affiliateIndex);
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        if (tags == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(tags);
        }
        if (stockTransferPolicyName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(stockTransferPolicyName);
        }
        objectOutput.writeBoolean(allowOutsideHierarchy);
        objectOutput.writeBoolean(allowExternalToInternalTransfers);
        objectOutput.writeBoolean(allowTransfersUpwardsInHierarchy);
    }

    public long companyId;
    public long policyIndex;
    public long affiliateIndex;
    public String description;
    public String tags;
    public String stockTransferPolicyName;
    public boolean allowOutsideHierarchy;
    public boolean allowExternalToInternalTransfers;
    public boolean allowTransfersUpwardsInHierarchy;
}
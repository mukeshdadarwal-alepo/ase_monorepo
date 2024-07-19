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
package com.alepo.se.crm.inventory.service.persistence;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;

import java.io.Serializable;


/**
 * @author Brian Wing Shun Chan
 * @generated
 */
public class StockTransferPolicyDetailPK implements Comparable<StockTransferPolicyDetailPK>, Serializable
{

    public long policyDetailIndex;
    public long inventoryTypeIndex;


    public StockTransferPolicyDetailPK()
    {
    }


    public StockTransferPolicyDetailPK(long policyDetailIndex, long inventoryTypeIndex)
    {
        this.policyDetailIndex = policyDetailIndex;
        this.inventoryTypeIndex = inventoryTypeIndex;
    }


    public long getPolicyDetailIndex()
    {
        return policyDetailIndex;
    }


    public void setPolicyDetailIndex(long policyDetailIndex)
    {
        this.policyDetailIndex = policyDetailIndex;
    }


    public long getInventoryTypeIndex()
    {
        return inventoryTypeIndex;
    }


    public void setInventoryTypeIndex(long inventoryTypeIndex)
    {
        this.inventoryTypeIndex = inventoryTypeIndex;
    }


    @Override
    public int compareTo(StockTransferPolicyDetailPK pk)
    {
        if (pk == null)
        {
            return -1;
        }
        int value = 0;
        if (policyDetailIndex < pk.policyDetailIndex)
        {
            value = -1;
        }
        else if (policyDetailIndex > pk.policyDetailIndex)
        {
            value = 1;
        }
        else
        {
            value = 0;
        }
        if (value != 0)
        {
            return value;
        }
        if (inventoryTypeIndex < pk.inventoryTypeIndex)
        {
            value = -1;
        }
        else if (inventoryTypeIndex > pk.inventoryTypeIndex)
        {
            value = 1;
        }
        else
        {
            value = 0;
        }
        if (value != 0)
        {
            return value;
        }
        return 0;
    }


    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof StockTransferPolicyDetailPK))
        {
            return false;
        }
        StockTransferPolicyDetailPK pk = (StockTransferPolicyDetailPK) object;
        if ((policyDetailIndex == pk.policyDetailIndex) && (inventoryTypeIndex == pk.inventoryTypeIndex))
        {
            return true;
        }
        else
        {
            return false;
        }
    }


    @Override
    public int hashCode()
    {
        int hashCode = 0;
        hashCode = HashUtil.hash(hashCode, policyDetailIndex);
        hashCode = HashUtil.hash(hashCode, inventoryTypeIndex);
        return hashCode;
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(6);
        sb.append("{");
        sb.append("policyDetailIndex=");
        sb.append(policyDetailIndex);
        sb.append(", inventoryTypeIndex=");
        sb.append(inventoryTypeIndex);
        sb.append("}");
        return sb.toString();
    }
}
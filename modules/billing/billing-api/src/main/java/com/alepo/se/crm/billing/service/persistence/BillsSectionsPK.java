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
package com.alepo.se.crm.billing.service.persistence;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;

import java.io.Serializable;


/**
 * @author Brian Wing Shun Chan
 * @generated
 */
public class BillsSectionsPK implements Comparable<BillsSectionsPK>, Serializable
{

    public long billSectionIndex;
    public int billIndex;


    public BillsSectionsPK()
    {
    }


    public BillsSectionsPK(long billSectionIndex, int billIndex)
    {
        this.billSectionIndex = billSectionIndex;
        this.billIndex = billIndex;
    }


    public long getBillSectionIndex()
    {
        return billSectionIndex;
    }


    public void setBillSectionIndex(long billSectionIndex)
    {
        this.billSectionIndex = billSectionIndex;
    }


    public int getBillIndex()
    {
        return billIndex;
    }


    public void setBillIndex(int billIndex)
    {
        this.billIndex = billIndex;
    }


    @Override
    public int compareTo(BillsSectionsPK pk)
    {
        if (pk == null)
        {
            return -1;
        }
        int value = 0;
        if (billSectionIndex < pk.billSectionIndex)
        {
            value = -1;
        }
        else if (billSectionIndex > pk.billSectionIndex)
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
        if (billIndex < pk.billIndex)
        {
            value = -1;
        }
        else if (billIndex > pk.billIndex)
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
        if (!(object instanceof BillsSectionsPK))
        {
            return false;
        }
        BillsSectionsPK pk = (BillsSectionsPK) object;
        if ((billSectionIndex == pk.billSectionIndex) && (billIndex == pk.billIndex))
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
        hashCode = HashUtil.hash(hashCode, billSectionIndex);
        hashCode = HashUtil.hash(hashCode, billIndex);
        return hashCode;
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(6);
        sb.append("{");
        sb.append("billSectionIndex=");
        sb.append(billSectionIndex);
        sb.append(", billIndex=");
        sb.append(billIndex);
        sb.append("}");
        return sb.toString();
    }
}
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
package com.alepo.se.crm.provisioning.service.persistence;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;

import java.io.Serializable;


/**
 * @author Brian Wing Shun Chan
 * @generated
 */
public class CorrelationIdsPK implements Comparable<CorrelationIdsPK>, Serializable
{

    public long serviceTransactionIndex;
    public String externalSystemName;


    public CorrelationIdsPK()
    {
    }


    public CorrelationIdsPK(long serviceTransactionIndex, String externalSystemName)
    {
        this.serviceTransactionIndex = serviceTransactionIndex;
        this.externalSystemName = externalSystemName;
    }


    public long getServiceTransactionIndex()
    {
        return serviceTransactionIndex;
    }


    public void setServiceTransactionIndex(long serviceTransactionIndex)
    {
        this.serviceTransactionIndex = serviceTransactionIndex;
    }


    public String getExternalSystemName()
    {
        return externalSystemName;
    }


    public void setExternalSystemName(String externalSystemName)
    {
        this.externalSystemName = externalSystemName;
    }


    @Override
    public int compareTo(CorrelationIdsPK pk)
    {
        if (pk == null)
        {
            return -1;
        }
        int value = 0;
        if (serviceTransactionIndex < pk.serviceTransactionIndex)
        {
            value = -1;
        }
        else if (serviceTransactionIndex > pk.serviceTransactionIndex)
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
        value = externalSystemName.compareTo(pk.externalSystemName);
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
        if (!(object instanceof CorrelationIdsPK))
        {
            return false;
        }
        CorrelationIdsPK pk = (CorrelationIdsPK) object;
        if ((serviceTransactionIndex == pk.serviceTransactionIndex) && externalSystemName.equals(pk.externalSystemName))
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
        hashCode = HashUtil.hash(hashCode, serviceTransactionIndex);
        hashCode = HashUtil.hash(hashCode, externalSystemName);
        return hashCode;
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(6);
        sb.append("{");
        sb.append("serviceTransactionIndex=");
        sb.append(serviceTransactionIndex);
        sb.append(", externalSystemName=");
        sb.append(externalSystemName);
        sb.append("}");
        return sb.toString();
    }
}
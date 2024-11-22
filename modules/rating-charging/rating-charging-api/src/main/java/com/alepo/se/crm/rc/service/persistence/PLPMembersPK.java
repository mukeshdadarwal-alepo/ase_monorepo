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
package com.alepo.se.crm.rc.service.persistence;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;

import java.io.Serializable;


/**
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PLPMembersPK implements Comparable<PLPMembersPK>, Serializable
{

    public long subscriptionIndex;
    public long serviceTransactionIndex;


    public PLPMembersPK()
    {
    }


    public PLPMembersPK(long subscriptionIndex, long serviceTransactionIndex)
    {
        this.subscriptionIndex = subscriptionIndex;
        this.serviceTransactionIndex = serviceTransactionIndex;
    }


    public long getSubscriptionIndex()
    {
        return subscriptionIndex;
    }


    public void setSubscriptionIndex(long subscriptionIndex)
    {
        this.subscriptionIndex = subscriptionIndex;
    }


    public long getServiceTransactionIndex()
    {
        return serviceTransactionIndex;
    }


    public void setServiceTransactionIndex(long serviceTransactionIndex)
    {
        this.serviceTransactionIndex = serviceTransactionIndex;
    }


    @Override
    public int compareTo(PLPMembersPK pk)
    {
        if (pk == null)
        {
            return -1;
        }
        int value = 0;
        if (subscriptionIndex < pk.subscriptionIndex)
        {
            value = -1;
        }
        else if (subscriptionIndex > pk.subscriptionIndex)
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
        return 0;
    }


    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PLPMembersPK))
        {
            return false;
        }
        PLPMembersPK pk = (PLPMembersPK) object;
        if ((subscriptionIndex == pk.subscriptionIndex) && (serviceTransactionIndex == pk.serviceTransactionIndex))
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
        hashCode = HashUtil.hash(hashCode, subscriptionIndex);
        hashCode = HashUtil.hash(hashCode, serviceTransactionIndex);
        return hashCode;
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(6);
        sb.append("{");
        sb.append("subscriptionIndex=");
        sb.append(subscriptionIndex);
        sb.append(", serviceTransactionIndex=");
        sb.append(serviceTransactionIndex);
        sb.append("}");
        return sb.toString();
    }
}
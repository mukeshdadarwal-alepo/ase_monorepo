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
public class CUGMembersPK implements Comparable<CUGMembersPK>, Serializable
{

    public String cugId;
    public String msisdnNumber;


    public CUGMembersPK()
    {
    }


    public CUGMembersPK(String cugId, String msisdnNumber)
    {
        this.cugId = cugId;
        this.msisdnNumber = msisdnNumber;
    }


    public String getCugId()
    {
        return cugId;
    }


    public void setCugId(String cugId)
    {
        this.cugId = cugId;
    }


    public String getMsisdnNumber()
    {
        return msisdnNumber;
    }


    public void setMsisdnNumber(String msisdnNumber)
    {
        this.msisdnNumber = msisdnNumber;
    }


    @Override
    public int compareTo(CUGMembersPK pk)
    {
        if (pk == null)
        {
            return -1;
        }
        int value = 0;
        value = cugId.compareTo(pk.cugId);
        if (value != 0)
        {
            return value;
        }
        value = msisdnNumber.compareTo(pk.msisdnNumber);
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
        if (!(object instanceof CUGMembersPK))
        {
            return false;
        }
        CUGMembersPK pk = (CUGMembersPK) object;
        if (cugId.equals(pk.cugId) && msisdnNumber.equals(pk.msisdnNumber))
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
        hashCode = HashUtil.hash(hashCode, cugId);
        hashCode = HashUtil.hash(hashCode, msisdnNumber);
        return hashCode;
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(6);
        sb.append("{");
        sb.append("cugId=");
        sb.append(cugId);
        sb.append(", msisdnNumber=");
        sb.append(msisdnNumber);
        sb.append("}");
        return sb.toString();
    }
}
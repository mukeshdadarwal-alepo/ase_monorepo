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
package com.alepo.se.administrator.service.persistence;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.io.Serializable;


/**
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SystemConfigurationsPK implements Comparable<SystemConfigurationsPK>, Serializable
{

    public long companyId;
    public long subSystemIndex;
    public String configGroup;
    public String configKey;


    public SystemConfigurationsPK()
    {
        this.companyId = CompanyThreadLocal.getCompanyId();
    }


    public SystemConfigurationsPK(long companyId, long subSystemIndex, String configGroup, String configKey)
    {
        this(subSystemIndex, configGroup, configKey);
    }


    public SystemConfigurationsPK(long subSystemIndex, String configGroup, String configKey)
    {
        this.companyId = CompanyThreadLocal.getCompanyId();
        this.subSystemIndex = subSystemIndex;
        this.configGroup = configGroup;
        this.configKey = configKey;
    }


    public long getCompanyId()
    {
        return companyId;
    }


    public void setCompanyId(long companyId)
    {
        this.companyId = companyId;
    }


    public long getSubSystemIndex()
    {
        return subSystemIndex;
    }


    public void setSubSystemIndex(long subSystemIndex)
    {
        this.subSystemIndex = subSystemIndex;
    }


    public String getConfigGroup()
    {
        return configGroup;
    }


    public void setConfigGroup(String configGroup)
    {
        this.configGroup = configGroup;
    }


    public String getConfigKey()
    {
        return configKey;
    }


    public void setConfigKey(String configKey)
    {
        this.configKey = configKey;
    }


    @Override
    public int compareTo(SystemConfigurationsPK pk)
    {
        if (pk == null)
        {
            return -1;
        }
        int value = 0;
        if (companyId < pk.companyId)
        {
            value = -1;
        }
        else if (companyId > pk.companyId)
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
        if (subSystemIndex < pk.subSystemIndex)
        {
            value = -1;
        }
        else if (subSystemIndex > pk.subSystemIndex)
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
        value = configGroup.compareTo(pk.configGroup);
        if (value != 0)
        {
            return value;
        }
        value = configKey.compareTo(pk.configKey);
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
        if (!(object instanceof SystemConfigurationsPK))
        {
            return false;
        }
        SystemConfigurationsPK pk = (SystemConfigurationsPK) object;
        if ((companyId == pk.companyId) && (subSystemIndex == pk.subSystemIndex) && configGroup.equals(pk.configGroup)
                && configKey.equals(pk.configKey))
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
        hashCode = HashUtil.hash(hashCode, companyId);
        hashCode = HashUtil.hash(hashCode, subSystemIndex);
        hashCode = HashUtil.hash(hashCode, configGroup);
        hashCode = HashUtil.hash(hashCode, configKey);
        return hashCode;
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(10);
        sb.append("{");
        sb.append("companyId=");
        sb.append(companyId);
        sb.append(", subSystemIndex=");
        sb.append(subSystemIndex);
        sb.append(", configGroup=");
        sb.append(configGroup);
        sb.append(", configKey=");
        sb.append(configKey);
        sb.append("}");
        return sb.toString();
    }
}
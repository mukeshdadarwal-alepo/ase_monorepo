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
package com.alepo.se.extension.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link RoleMapping}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RoleMapping
 * @generated
 */
public class RoleMappingWrapper extends BaseModelWrapper<RoleMapping> implements ModelWrapper<RoleMapping>, RoleMapping
{

    public RoleMappingWrapper(RoleMapping roleMapping)
    {
        super(roleMapping);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("mappingIndex", getMappingIndex());
        attributes.put("parentRole", getParentRole());
        attributes.put("childRole", getChildRole());
        attributes.put("otpEnabled", isOtpEnabled());
        attributes.put("otpMethod", getOtpMethod());
        attributes.put("ipBindingType", getIpBindingType());
        attributes.put("ipBindingFrom", getIpBindingFrom());
        attributes.put("ipBindingTo", getIpBindingTo());
        attributes.put("staticIps", getStaticIps());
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
        Long mappingIndex = (Long) attributes.get("mappingIndex");
        if (mappingIndex != null)
        {
            setMappingIndex(mappingIndex);
        }
        String parentRole = (String) attributes.get("parentRole");
        if (parentRole != null)
        {
            setParentRole(parentRole);
        }
        String childRole = (String) attributes.get("childRole");
        if (childRole != null)
        {
            setChildRole(childRole);
        }
        Boolean otpEnabled = (Boolean) attributes.get("otpEnabled");
        if (otpEnabled != null)
        {
            setOtpEnabled(otpEnabled);
        }
        String otpMethod = (String) attributes.get("otpMethod");
        if (otpMethod != null)
        {
            setOtpMethod(otpMethod);
        }
        String ipBindingType = (String) attributes.get("ipBindingType");
        if (ipBindingType != null)
        {
            setIpBindingType(ipBindingType);
        }
        Long ipBindingFrom = (Long) attributes.get("ipBindingFrom");
        if (ipBindingFrom != null)
        {
            setIpBindingFrom(ipBindingFrom);
        }
        Long ipBindingTo = (Long) attributes.get("ipBindingTo");
        if (ipBindingTo != null)
        {
            setIpBindingTo(ipBindingTo);
        }
        String staticIps = (String) attributes.get("staticIps");
        if (staticIps != null)
        {
            setStaticIps(staticIps);
        }
    }


    /**
     * Returns the child role of this role mapping.
     *
     * @return the child role of this role mapping
     */
    @Override
    public String getChildRole()
    {
        return model.getChildRole();
    }


    /**
     * Returns the company ID of this role mapping.
     *
     * @return the company ID of this role mapping
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the ip binding from of this role mapping.
     *
     * @return the ip binding from of this role mapping
     */
    @Override
    public long getIpBindingFrom()
    {
        return model.getIpBindingFrom();
    }


    /**
     * Returns the ip binding to of this role mapping.
     *
     * @return the ip binding to of this role mapping
     */
    @Override
    public long getIpBindingTo()
    {
        return model.getIpBindingTo();
    }


    /**
     * Returns the ip binding type of this role mapping.
     *
     * @return the ip binding type of this role mapping
     */
    @Override
    public String getIpBindingType()
    {
        return model.getIpBindingType();
    }


    /**
     * Returns the mapping index of this role mapping.
     *
     * @return the mapping index of this role mapping
     */
    @Override
    public long getMappingIndex()
    {
        return model.getMappingIndex();
    }


    /**
     * Returns the otp enabled of this role mapping.
     *
     * @return the otp enabled of this role mapping
     */
    @Override
    public boolean getOtpEnabled()
    {
        return model.getOtpEnabled();
    }


    /**
     * Returns the otp method of this role mapping.
     *
     * @return the otp method of this role mapping
     */
    @Override
    public String getOtpMethod()
    {
        return model.getOtpMethod();
    }


    /**
     * Returns the parent role of this role mapping.
     *
     * @return the parent role of this role mapping
     */
    @Override
    public String getParentRole()
    {
        return model.getParentRole();
    }


    /**
     * Returns the primary key of this role mapping.
     *
     * @return the primary key of this role mapping
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the static ips of this role mapping.
     *
     * @return the static ips of this role mapping
     */
    @Override
    public String getStaticIps()
    {
        return model.getStaticIps();
    }


    /**
     * Returns <code>true</code> if this role mapping is otp enabled.
     *
     * @return <code>true</code> if this role mapping is otp enabled; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isOtpEnabled()
    {
        return model.isOtpEnabled();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the child role of this role mapping.
     *
     * @param childRole the child role of this role mapping
     */
    @Override
    public void setChildRole(String childRole)
    {
        model.setChildRole(childRole);
    }


    /**
     * Sets the company ID of this role mapping.
     *
     * @param companyId the company ID of this role mapping
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the ip binding from of this role mapping.
     *
     * @param ipBindingFrom the ip binding from of this role mapping
     */
    @Override
    public void setIpBindingFrom(long ipBindingFrom)
    {
        model.setIpBindingFrom(ipBindingFrom);
    }


    /**
     * Sets the ip binding to of this role mapping.
     *
     * @param ipBindingTo the ip binding to of this role mapping
     */
    @Override
    public void setIpBindingTo(long ipBindingTo)
    {
        model.setIpBindingTo(ipBindingTo);
    }


    /**
     * Sets the ip binding type of this role mapping.
     *
     * @param ipBindingType the ip binding type of this role mapping
     */
    @Override
    public void setIpBindingType(String ipBindingType)
    {
        model.setIpBindingType(ipBindingType);
    }


    /**
     * Sets the mapping index of this role mapping.
     *
     * @param mappingIndex the mapping index of this role mapping
     */
    @Override
    public void setMappingIndex(long mappingIndex)
    {
        model.setMappingIndex(mappingIndex);
    }


    /**
     * Sets whether this role mapping is otp enabled.
     *
     * @param otpEnabled the otp enabled of this role mapping
     */
    @Override
    public void setOtpEnabled(boolean otpEnabled)
    {
        model.setOtpEnabled(otpEnabled);
    }


    /**
     * Sets the otp method of this role mapping.
     *
     * @param otpMethod the otp method of this role mapping
     */
    @Override
    public void setOtpMethod(String otpMethod)
    {
        model.setOtpMethod(otpMethod);
    }


    /**
     * Sets the parent role of this role mapping.
     *
     * @param parentRole the parent role of this role mapping
     */
    @Override
    public void setParentRole(String parentRole)
    {
        model.setParentRole(parentRole);
    }


    /**
     * Sets the primary key of this role mapping.
     *
     * @param primaryKey the primary key of this role mapping
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the static ips of this role mapping.
     *
     * @param staticIps the static ips of this role mapping
     */
    @Override
    public void setStaticIps(String staticIps)
    {
        model.setStaticIps(staticIps);
    }


    @Override
    protected RoleMappingWrapper wrap(RoleMapping roleMapping)
    {
        return new RoleMappingWrapper(roleMapping);
    }
}
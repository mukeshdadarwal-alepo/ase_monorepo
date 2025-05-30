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
 * This class is a wrapper for {@link PortletFieldsPermission}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PortletFieldsPermission
 * @generated
 */
public class PortletFieldsPermissionWrapper extends BaseModelWrapper<PortletFieldsPermission>
        implements
            ModelWrapper<PortletFieldsPermission>,
            PortletFieldsPermission
{

    public PortletFieldsPermissionWrapper(PortletFieldsPermission portletFieldsPermission)
    {
        super(portletFieldsPermission);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("id", getId());
        attributes.put("portletFieldId", getPortletFieldId());
        attributes.put("roleName", getRoleName());
        attributes.put("permission", getPermission());
        attributes.put("portletName", getPortletName());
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
        Long id = (Long) attributes.get("id");
        if (id != null)
        {
            setId(id);
        }
        Long portletFieldId = (Long) attributes.get("portletFieldId");
        if (portletFieldId != null)
        {
            setPortletFieldId(portletFieldId);
        }
        String roleName = (String) attributes.get("roleName");
        if (roleName != null)
        {
            setRoleName(roleName);
        }
        String permission = (String) attributes.get("permission");
        if (permission != null)
        {
            setPermission(permission);
        }
        String portletName = (String) attributes.get("portletName");
        if (portletName != null)
        {
            setPortletName(portletName);
        }
    }


    /**
     * Returns the company ID of this portlet fields permission.
     *
     * @return the company ID of this portlet fields permission
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the ID of this portlet fields permission.
     *
     * @return the ID of this portlet fields permission
     */
    @Override
    public long getId()
    {
        return model.getId();
    }


    /**
     * Returns the permission of this portlet fields permission.
     *
     * @return the permission of this portlet fields permission
     */
    @Override
    public String getPermission()
    {
        return model.getPermission();
    }


    /**
     * Returns the portlet field ID of this portlet fields permission.
     *
     * @return the portlet field ID of this portlet fields permission
     */
    @Override
    public long getPortletFieldId()
    {
        return model.getPortletFieldId();
    }


    /**
     * Returns the portlet name of this portlet fields permission.
     *
     * @return the portlet name of this portlet fields permission
     */
    @Override
    public String getPortletName()
    {
        return model.getPortletName();
    }


    /**
     * Returns the primary key of this portlet fields permission.
     *
     * @return the primary key of this portlet fields permission
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the role name of this portlet fields permission.
     *
     * @return the role name of this portlet fields permission
     */
    @Override
    public String getRoleName()
    {
        return model.getRoleName();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this portlet fields permission.
     *
     * @param companyId the company ID of this portlet fields permission
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the ID of this portlet fields permission.
     *
     * @param id the ID of this portlet fields permission
     */
    @Override
    public void setId(long id)
    {
        model.setId(id);
    }


    /**
     * Sets the permission of this portlet fields permission.
     *
     * @param permission the permission of this portlet fields permission
     */
    @Override
    public void setPermission(String permission)
    {
        model.setPermission(permission);
    }


    /**
     * Sets the portlet field ID of this portlet fields permission.
     *
     * @param portletFieldId the portlet field ID of this portlet fields permission
     */
    @Override
    public void setPortletFieldId(long portletFieldId)
    {
        model.setPortletFieldId(portletFieldId);
    }


    /**
     * Sets the portlet name of this portlet fields permission.
     *
     * @param portletName the portlet name of this portlet fields permission
     */
    @Override
    public void setPortletName(String portletName)
    {
        model.setPortletName(portletName);
    }


    /**
     * Sets the primary key of this portlet fields permission.
     *
     * @param primaryKey the primary key of this portlet fields permission
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the role name of this portlet fields permission.
     *
     * @param roleName the role name of this portlet fields permission
     */
    @Override
    public void setRoleName(String roleName)
    {
        model.setRoleName(roleName);
    }


    @Override
    protected PortletFieldsPermissionWrapper wrap(PortletFieldsPermission portletFieldsPermission)
    {
        return new PortletFieldsPermissionWrapper(portletFieldsPermission);
    }
}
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
 * This class is a wrapper for {@link PortletFieldsTable}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PortletFieldsTable
 * @generated
 */
public class PortletFieldsTableWrapper extends BaseModelWrapper<PortletFieldsTable> implements ModelWrapper<PortletFieldsTable>, PortletFieldsTable
{

    public PortletFieldsTableWrapper(PortletFieldsTable portletFieldsTable)
    {
        super(portletFieldsTable);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("id", getId());
        attributes.put("portletName", getPortletName());
        attributes.put("controllName", getControllName());
        attributes.put("controllType", getControllType());
        attributes.put("controllKey", getControllKey());
        attributes.put("mandatory", isMandatory());
        attributes.put("systemMandatory", isSystemMandatory());
        attributes.put("hidden", isHidden());
        attributes.put("deployedOn", getDeployedOn());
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
        String portletName = (String) attributes.get("portletName");
        if (portletName != null)
        {
            setPortletName(portletName);
        }
        String controllName = (String) attributes.get("controllName");
        if (controllName != null)
        {
            setControllName(controllName);
        }
        String controllType = (String) attributes.get("controllType");
        if (controllType != null)
        {
            setControllType(controllType);
        }
        String controllKey = (String) attributes.get("controllKey");
        if (controllKey != null)
        {
            setControllKey(controllKey);
        }
        Boolean mandatory = (Boolean) attributes.get("mandatory");
        if (mandatory != null)
        {
            setMandatory(mandatory);
        }
        Boolean systemMandatory = (Boolean) attributes.get("systemMandatory");
        if (systemMandatory != null)
        {
            setSystemMandatory(systemMandatory);
        }
        Boolean hidden = (Boolean)attributes.get("hidden");
        if (hidden != null)
        {
            setHidden(hidden);
        }
        String deployedOn = (String)attributes.get("deployedOn");

        if (deployedOn != null)
        {
            setDeployedOn(deployedOn);
        }
    }


    /**
     * Returns the company ID of this portlet fields table.
     *
     * @return the company ID of this portlet fields table
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the controll key of this portlet fields table.
     *
     * @return the controll key of this portlet fields table
     */
    @Override
    public String getControllKey()
    {
        return model.getControllKey();
    }


    /**
     * Returns the controll name of this portlet fields table.
     *
     * @return the controll name of this portlet fields table
     */
    @Override
    public String getControllName()
    {
        return model.getControllName();
    }


    /**
     * Returns the controll type of this portlet fields table.
     *
     * @return the controll type of this portlet fields table
     */
    @Override
    public String getControllType()
    {
        return model.getControllType();
    }


    /**
     * Returns the deployed on of this portlet fields table.
     *
     * @return the deployed on of this portlet fields table
     */
    @Override
    public String getDeployedOn()
    {
        return model.getDeployedOn();
    }


    /**
     * Returns the hidden of this portlet fields table.
     *
     * @return the hidden of this portlet fields table
     */
    @Override
    public boolean getHidden()
    {
        return model.getHidden();
    }


    /**
     * Returns the ID of this portlet fields table.
     *
     * @return the ID of this portlet fields table
     */
    @Override
    public long getId()
    {
        return model.getId();
    }


    /**
     * Returns the mandatory of this portlet fields table.
     *
     * @return the mandatory of this portlet fields table
     */
    @Override
    public boolean getMandatory()
    {
        return model.getMandatory();
    }


    /**
     * Returns the portlet name of this portlet fields table.
     *
     * @return the portlet name of this portlet fields table
     */
    @Override
    public String getPortletName()
    {
        return model.getPortletName();
    }


    /**
     * Returns the primary key of this portlet fields table.
     *
     * @return the primary key of this portlet fields table
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the system mandatory of this portlet fields table.
     *
     * @return the system mandatory of this portlet fields table
     */
    @Override
    public boolean getSystemMandatory()
    {
        return model.getSystemMandatory();
    }


    /**
     * Returns <code>true</code> if this portlet fields table is hidden.
     *
     * @return <code>true</code> if this portlet fields table is hidden; <code>false</code> otherwise
     */
    @Override
    public boolean isHidden()
    {
        return model.isHidden();
    }


    /**
     * Returns <code>true</code> if this portlet fields table is mandatory.
     *
     * @return <code>true</code> if this portlet fields table is mandatory;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isMandatory()
    {
        return model.isMandatory();
    }


    /**
     * Returns <code>true</code> if this portlet fields table is system mandatory.
     *
     * @return <code>true</code> if this portlet fields table is system mandatory;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isSystemMandatory()
    {
        return model.isSystemMandatory();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this portlet fields table.
     *
     * @param companyId the company ID of this portlet fields table
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the controll key of this portlet fields table.
     *
     * @param controllKey the controll key of this portlet fields table
     */
    @Override
    public void setControllKey(String controllKey)
    {
        model.setControllKey(controllKey);
    }


    /**
     * Sets the controll name of this portlet fields table.
     *
     * @param controllName the controll name of this portlet fields table
     */
    @Override
    public void setControllName(String controllName)
    {
        model.setControllName(controllName);
    }


    /**
     * Sets the controll type of this portlet fields table.
     *
     * @param controllType the controll type of this portlet fields table
     */
    @Override
    public void setControllType(String controllType)
    {
        model.setControllType(controllType);
    }


    /**
     * Sets the deployed on of this portlet fields table.
     *
     * @param deployedOn the deployed on of this portlet fields table
     */
    @Override
    public void setDeployedOn(String deployedOn)
    {
        model.setDeployedOn(deployedOn);
    }


    /**
     * Sets whether this portlet fields table is hidden.
     *
     * @param hidden the hidden of this portlet fields table
     */
    @Override
    public void setHidden(boolean hidden)
    {
        model.setHidden(hidden);
    }


    /**
     * Sets the ID of this portlet fields table.
     *
     * @param id the ID of this portlet fields table
     */
    @Override
    public void setId(long id)
    {
        model.setId(id);
    }


    /**
     * Sets whether this portlet fields table is mandatory.
     *
     * @param mandatory the mandatory of this portlet fields table
     */
    @Override
    public void setMandatory(boolean mandatory)
    {
        model.setMandatory(mandatory);
    }


    /**
     * Sets the portlet name of this portlet fields table.
     *
     * @param portletName the portlet name of this portlet fields table
     */
    @Override
    public void setPortletName(String portletName)
    {
        model.setPortletName(portletName);
    }


    /**
     * Sets the primary key of this portlet fields table.
     *
     * @param primaryKey the primary key of this portlet fields table
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets whether this portlet fields table is system mandatory.
     *
     * @param systemMandatory the system mandatory of this portlet fields table
     */
    @Override
    public void setSystemMandatory(boolean systemMandatory)
    {
        model.setSystemMandatory(systemMandatory);
    }


    @Override
    protected PortletFieldsTableWrapper wrap(PortletFieldsTable portletFieldsTable)
    {
        return new PortletFieldsTableWrapper(portletFieldsTable);
    }
}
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
package com.alepo.se.crm.subscriber.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link CustomerViewTab}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CustomerViewTab
 * @generated
 */
public class CustomerViewTabWrapper extends BaseModelWrapper<CustomerViewTab> implements CustomerViewTab, ModelWrapper<CustomerViewTab>
{

    public CustomerViewTabWrapper(CustomerViewTab customerViewTab)
    {
        super(customerViewTab);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("tabIndex", getTabIndex());
        attributes.put("tabName", getTabName());
        attributes.put("portletId", getPortletId());
        attributes.put("cmd", getCmd());
        attributes.put("active", isActive());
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
        Long tabIndex = (Long) attributes.get("tabIndex");
        if (tabIndex != null)
        {
            setTabIndex(tabIndex);
        }
        String tabName = (String) attributes.get("tabName");
        if (tabName != null)
        {
            setTabName(tabName);
        }
        String portletId = (String) attributes.get("portletId");
        if (portletId != null)
        {
            setPortletId(portletId);
        }
        String cmd = (String) attributes.get("cmd");
        if (cmd != null)
        {
            setCmd(cmd);
        }
        Boolean active = (Boolean) attributes.get("active");
        if (active != null)
        {
            setActive(active);
        }
    }


    /**
     * Returns the active of this customer view tab.
     *
     * @return the active of this customer view tab
     */
    @Override
    public boolean getActive()
    {
        return model.getActive();
    }


    /**
     * Returns the cmd of this customer view tab.
     *
     * @return the cmd of this customer view tab
     */
    @Override
    public String getCmd()
    {
        return model.getCmd();
    }


    /**
     * Returns the company ID of this customer view tab.
     *
     * @return the company ID of this customer view tab
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the portlet ID of this customer view tab.
     *
     * @return the portlet ID of this customer view tab
     */
    @Override
    public String getPortletId()
    {
        return model.getPortletId();
    }


    /**
     * Returns the primary key of this customer view tab.
     *
     * @return the primary key of this customer view tab
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the tab index of this customer view tab.
     *
     * @return the tab index of this customer view tab
     */
    @Override
    public long getTabIndex()
    {
        return model.getTabIndex();
    }


    /**
     * Returns the tab name of this customer view tab.
     *
     * @return the tab name of this customer view tab
     */
    @Override
    public String getTabName()
    {
        return model.getTabName();
    }


    /**
     * Returns <code>true</code> if this customer view tab is active.
     *
     * @return <code>true</code> if this customer view tab is active; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isActive()
    {
        return model.isActive();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets whether this customer view tab is active.
     *
     * @param active the active of this customer view tab
     */
    @Override
    public void setActive(boolean active)
    {
        model.setActive(active);
    }


    /**
     * Sets the cmd of this customer view tab.
     *
     * @param cmd the cmd of this customer view tab
     */
    @Override
    public void setCmd(String cmd)
    {
        model.setCmd(cmd);
    }


    /**
     * Sets the company ID of this customer view tab.
     *
     * @param companyId the company ID of this customer view tab
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the portlet ID of this customer view tab.
     *
     * @param portletId the portlet ID of this customer view tab
     */
    @Override
    public void setPortletId(String portletId)
    {
        model.setPortletId(portletId);
    }


    /**
     * Sets the primary key of this customer view tab.
     *
     * @param primaryKey the primary key of this customer view tab
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the tab index of this customer view tab.
     *
     * @param tabIndex the tab index of this customer view tab
     */
    @Override
    public void setTabIndex(long tabIndex)
    {
        model.setTabIndex(tabIndex);
    }


    /**
     * Sets the tab name of this customer view tab.
     *
     * @param tabName the tab name of this customer view tab
     */
    @Override
    public void setTabName(String tabName)
    {
        model.setTabName(tabName);
    }


    @Override
    protected CustomerViewTabWrapper wrap(CustomerViewTab customerViewTab)
    {
        return new CustomerViewTabWrapper(customerViewTab);
    }
}
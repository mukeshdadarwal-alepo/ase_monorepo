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
package com.alepo.se.administrator.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link DataTableViewPreferences}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see DataTableViewPreferences
 * @generated
 */
public class DataTableViewPreferencesWrapper extends BaseModelWrapper<DataTableViewPreferences>
        implements
            DataTableViewPreferences,
            ModelWrapper<DataTableViewPreferences>
{

    public DataTableViewPreferencesWrapper(DataTableViewPreferences dataTableViewPreferences)
    {
        super(dataTableViewPreferences);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("plId", getPlId());
        attributes.put("userId", getUserId());
        attributes.put("tableId", getTableId());
        attributes.put("hiddenColumns", getHiddenColumns());
        attributes.put("searchColumns", getSearchColumns());
        attributes.put("columnOrder", getColumnOrder());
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
        Long plId = (Long) attributes.get("plId");
        if (plId != null)
        {
            setPlId(plId);
        }
        Long userId = (Long) attributes.get("userId");
        if (userId != null)
        {
            setUserId(userId);
        }
        String tableId = (String) attributes.get("tableId");
        if (tableId != null)
        {
            setTableId(tableId);
        }
        String hiddenColumns = (String) attributes.get("hiddenColumns");
        if (hiddenColumns != null)
        {
            setHiddenColumns(hiddenColumns);
        }
        String searchColumns = (String) attributes.get("searchColumns");
        if (searchColumns != null)
        {
            setSearchColumns(searchColumns);
        }
        String columnOrder = (String) attributes.get("columnOrder");
        if (columnOrder != null)
        {
            setColumnOrder(columnOrder);
        }
    }


    /**
     * Returns the column order of this data table view preferences.
     *
     * @return the column order of this data table view preferences
     */
    @Override
    public String getColumnOrder()
    {
        return model.getColumnOrder();
    }


    /**
     * Returns the company ID of this data table view preferences.
     *
     * @return the company ID of this data table view preferences
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the hidden columns of this data table view preferences.
     *
     * @return the hidden columns of this data table view preferences
     */
    @Override
    public String getHiddenColumns()
    {
        return model.getHiddenColumns();
    }


    /**
     * Returns the pl ID of this data table view preferences.
     *
     * @return the pl ID of this data table view preferences
     */
    @Override
    public long getPlId()
    {
        return model.getPlId();
    }


    /**
     * Returns the primary key of this data table view preferences.
     *
     * @return the primary key of this data table view preferences
     */
    @Override
    public com.alepo.se.administrator.service.persistence.DataTableViewPreferencesPK getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the search columns of this data table view preferences.
     *
     * @return the search columns of this data table view preferences
     */
    @Override
    public String getSearchColumns()
    {
        return model.getSearchColumns();
    }


    /**
     * Returns the table ID of this data table view preferences.
     *
     * @return the table ID of this data table view preferences
     */
    @Override
    public String getTableId()
    {
        return model.getTableId();
    }


    /**
     * Returns the user ID of this data table view preferences.
     *
     * @return the user ID of this data table view preferences
     */
    @Override
    public long getUserId()
    {
        return model.getUserId();
    }


    /**
     * Returns the user uuid of this data table view preferences.
     *
     * @return the user uuid of this data table view preferences
     */
    @Override
    public String getUserUuid()
    {
        return model.getUserUuid();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the column order of this data table view preferences.
     *
     * @param columnOrder the column order of this data table view preferences
     */
    @Override
    public void setColumnOrder(String columnOrder)
    {
        model.setColumnOrder(columnOrder);
    }


    /**
     * Sets the company ID of this data table view preferences.
     *
     * @param companyId the company ID of this data table view preferences
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the hidden columns of this data table view preferences.
     *
     * @param hiddenColumns the hidden columns of this data table view preferences
     */
    @Override
    public void setHiddenColumns(String hiddenColumns)
    {
        model.setHiddenColumns(hiddenColumns);
    }


    /**
     * Sets the pl ID of this data table view preferences.
     *
     * @param plId the pl ID of this data table view preferences
     */
    @Override
    public void setPlId(long plId)
    {
        model.setPlId(plId);
    }


    /**
     * Sets the primary key of this data table view preferences.
     *
     * @param primaryKey the primary key of this data table view preferences
     */
    @Override
    public void setPrimaryKey(com.alepo.se.administrator.service.persistence.DataTableViewPreferencesPK primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the search columns of this data table view preferences.
     *
     * @param searchColumns the search columns of this data table view preferences
     */
    @Override
    public void setSearchColumns(String searchColumns)
    {
        model.setSearchColumns(searchColumns);
    }


    /**
     * Sets the table ID of this data table view preferences.
     *
     * @param tableId the table ID of this data table view preferences
     */
    @Override
    public void setTableId(String tableId)
    {
        model.setTableId(tableId);
    }


    /**
     * Sets the user ID of this data table view preferences.
     *
     * @param userId the user ID of this data table view preferences
     */
    @Override
    public void setUserId(long userId)
    {
        model.setUserId(userId);
    }


    /**
     * Sets the user uuid of this data table view preferences.
     *
     * @param userUuid the user uuid of this data table view preferences
     */
    @Override
    public void setUserUuid(String userUuid)
    {
        model.setUserUuid(userUuid);
    }


    @Override
    protected DataTableViewPreferencesWrapper wrap(DataTableViewPreferences dataTableViewPreferences)
    {
        return new DataTableViewPreferencesWrapper(dataTableViewPreferences);
    }
}
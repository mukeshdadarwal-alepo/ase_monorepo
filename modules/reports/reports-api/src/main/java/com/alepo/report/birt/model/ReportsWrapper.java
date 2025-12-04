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
package com.alepo.report.birt.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link Reports}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see Reports
 * @generated
 */
public class ReportsWrapper extends BaseModelWrapper<Reports> implements ModelWrapper<Reports>, Reports
{

    public ReportsWrapper(Reports reports)
    {
        super(reports);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("reportIndex", getReportIndex());
        attributes.put("reportLanguageKey", getReportLanguageKey());
        attributes.put("rptFileName", getRptFileName());
        attributes.put("tabLanguageKey", getTabLanguageKey());
        attributes.put("enabled", isEnabled());
        attributes.put("iconPath", getIconPath());
        attributes.put("lastUpdatedOn", getLastUpdatedOn());
        attributes.put("lastUpdatedBy", getLastUpdatedBy());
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
        Long reportIndex = (Long) attributes.get("reportIndex");
        if (reportIndex != null)
        {
            setReportIndex(reportIndex);
        }
        String reportLanguageKey = (String) attributes.get("reportLanguageKey");
        if (reportLanguageKey != null)
        {
            setReportLanguageKey(reportLanguageKey);
        }
        String rptFileName = (String) attributes.get("rptFileName");
        if (rptFileName != null)
        {
            setRptFileName(rptFileName);
        }
        String tabLanguageKey = (String) attributes.get("tabLanguageKey");
        if (tabLanguageKey != null)
        {
            setTabLanguageKey(tabLanguageKey);
        }
        Boolean enabled = (Boolean) attributes.get("enabled");
        if (enabled != null)
        {
            setEnabled(enabled);
        }
        String iconPath = (String) attributes.get("iconPath");
        if (iconPath != null)
        {
            setIconPath(iconPath);
        }
        Date lastUpdatedOn = (Date) attributes.get("lastUpdatedOn");
        if (lastUpdatedOn != null)
        {
            setLastUpdatedOn(lastUpdatedOn);
        }
        String lastUpdatedBy = (String) attributes.get("lastUpdatedBy");
        if (lastUpdatedBy != null)
        {
            setLastUpdatedBy(lastUpdatedBy);
        }
    }


    /**
     * Returns the company ID of this reports.
     *
     * @return the company ID of this reports
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the enabled of this reports.
     *
     * @return the enabled of this reports
     */
    @Override
    public boolean getEnabled()
    {
        return model.getEnabled();
    }


    /**
     * Returns the icon path of this reports.
     *
     * @return the icon path of this reports
     */
    @Override
    public String getIconPath()
    {
        return model.getIconPath();
    }


    /**
     * Returns the last updated by of this reports.
     *
     * @return the last updated by of this reports
     */
    @Override
    public String getLastUpdatedBy()
    {
        return model.getLastUpdatedBy();
    }


    /**
     * Returns the last updated on of this reports.
     *
     * @return the last updated on of this reports
     */
    @Override
    public Date getLastUpdatedOn()
    {
        return model.getLastUpdatedOn();
    }


    /**
     * Returns the primary key of this reports.
     *
     * @return the primary key of this reports
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the report index of this reports.
     *
     * @return the report index of this reports
     */
    @Override
    public long getReportIndex()
    {
        return model.getReportIndex();
    }


    /**
     * Returns the report language key of this reports.
     *
     * @return the report language key of this reports
     */
    @Override
    public String getReportLanguageKey()
    {
        return model.getReportLanguageKey();
    }


    /**
     * Returns the rpt file name of this reports.
     *
     * @return the rpt file name of this reports
     */
    @Override
    public String getRptFileName()
    {
        return model.getRptFileName();
    }


    /**
     * Returns the tab language key of this reports.
     *
     * @return the tab language key of this reports
     */
    @Override
    public String getTabLanguageKey()
    {
        return model.getTabLanguageKey();
    }


    /**
     * Returns <code>true</code> if this reports is enabled.
     *
     * @return <code>true</code> if this reports is enabled; <code>false</code> otherwise
     */
    @Override
    public boolean isEnabled()
    {
        return model.isEnabled();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this reports.
     *
     * @param companyId the company ID of this reports
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets whether this reports is enabled.
     *
     * @param enabled the enabled of this reports
     */
    @Override
    public void setEnabled(boolean enabled)
    {
        model.setEnabled(enabled);
    }


    /**
     * Sets the icon path of this reports.
     *
     * @param iconPath the icon path of this reports
     */
    @Override
    public void setIconPath(String iconPath)
    {
        model.setIconPath(iconPath);
    }


    /**
     * Sets the last updated by of this reports.
     *
     * @param lastUpdatedBy the last updated by of this reports
     */
    @Override
    public void setLastUpdatedBy(String lastUpdatedBy)
    {
        model.setLastUpdatedBy(lastUpdatedBy);
    }


    /**
     * Sets the last updated on of this reports.
     *
     * @param lastUpdatedOn the last updated on of this reports
     */
    @Override
    public void setLastUpdatedOn(Date lastUpdatedOn)
    {
        model.setLastUpdatedOn(lastUpdatedOn);
    }


    /**
     * Sets the primary key of this reports.
     *
     * @param primaryKey the primary key of this reports
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the report index of this reports.
     *
     * @param reportIndex the report index of this reports
     */
    @Override
    public void setReportIndex(long reportIndex)
    {
        model.setReportIndex(reportIndex);
    }


    /**
     * Sets the report language key of this reports.
     *
     * @param reportLanguageKey the report language key of this reports
     */
    @Override
    public void setReportLanguageKey(String reportLanguageKey)
    {
        model.setReportLanguageKey(reportLanguageKey);
    }


    /**
     * Sets the rpt file name of this reports.
     *
     * @param rptFileName the rpt file name of this reports
     */
    @Override
    public void setRptFileName(String rptFileName)
    {
        model.setRptFileName(rptFileName);
    }


    /**
     * Sets the tab language key of this reports.
     *
     * @param tabLanguageKey the tab language key of this reports
     */
    @Override
    public void setTabLanguageKey(String tabLanguageKey)
    {
        model.setTabLanguageKey(tabLanguageKey);
    }


    @Override
    protected ReportsWrapper wrap(Reports reports)
    {
        return new ReportsWrapper(reports);
    }
}
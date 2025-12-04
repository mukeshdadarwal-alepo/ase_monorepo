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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.report.birt.service.http.ReportsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ReportsSoap implements Serializable
{

    public static ReportsSoap toSoapModel(Reports model)
    {
        ReportsSoap soapModel = new ReportsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setReportIndex(model.getReportIndex());
        soapModel.setReportLanguageKey(model.getReportLanguageKey());
        soapModel.setRptFileName(model.getRptFileName());
        soapModel.setTabLanguageKey(model.getTabLanguageKey());
        soapModel.setEnabled(model.isEnabled());
        soapModel.setIconPath(model.getIconPath());
        soapModel.setLastUpdatedOn(model.getLastUpdatedOn());
        soapModel.setLastUpdatedBy(model.getLastUpdatedBy());
        return soapModel;
    }


    public static ReportsSoap[] toSoapModels(Reports[] models)
    {
        ReportsSoap[] soapModels = new ReportsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ReportsSoap[][] toSoapModels(Reports[][] models)
    {
        ReportsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ReportsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ReportsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ReportsSoap[] toSoapModels(List<Reports> models)
    {
        List<ReportsSoap> soapModels = new ArrayList<ReportsSoap>(models.size());
        for (Reports model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ReportsSoap[soapModels.size()]);
    }


    public ReportsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _reportIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setReportIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getReportIndex()
    {
        return _reportIndex;
    }


    public void setReportIndex(long reportIndex)
    {
        _reportIndex = reportIndex;
    }


    public String getReportLanguageKey()
    {
        return _reportLanguageKey;
    }


    public void setReportLanguageKey(String reportLanguageKey)
    {
        _reportLanguageKey = reportLanguageKey;
    }


    public String getRptFileName()
    {
        return _rptFileName;
    }


    public void setRptFileName(String rptFileName)
    {
        _rptFileName = rptFileName;
    }


    public String getTabLanguageKey()
    {
        return _tabLanguageKey;
    }


    public void setTabLanguageKey(String tabLanguageKey)
    {
        _tabLanguageKey = tabLanguageKey;
    }


    public boolean getEnabled()
    {
        return _enabled;
    }


    public boolean isEnabled()
    {
        return _enabled;
    }


    public void setEnabled(boolean enabled)
    {
        _enabled = enabled;
    }


    public String getIconPath()
    {
        return _iconPath;
    }


    public void setIconPath(String iconPath)
    {
        _iconPath = iconPath;
    }


    public Date getLastUpdatedOn()
    {
        return _lastUpdatedOn;
    }


    public void setLastUpdatedOn(Date lastUpdatedOn)
    {
        _lastUpdatedOn = lastUpdatedOn;
    }


    public String getLastUpdatedBy()
    {
        return _lastUpdatedBy;
    }


    public void setLastUpdatedBy(String lastUpdatedBy)
    {
        _lastUpdatedBy = lastUpdatedBy;
    }

    private long _companyId;
    private long _reportIndex;
    private String _reportLanguageKey;
    private String _rptFileName;
    private String _tabLanguageKey;
    private boolean _enabled;
    private String _iconPath;
    private Date _lastUpdatedOn;
    private String _lastUpdatedBy;
}
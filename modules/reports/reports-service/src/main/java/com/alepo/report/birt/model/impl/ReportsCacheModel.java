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
package com.alepo.report.birt.model.impl;

import com.alepo.report.birt.model.Reports;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing Reports in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ReportsCacheModel implements CacheModel<Reports>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ReportsCacheModel))
        {
            return false;
        }
        ReportsCacheModel reportsCacheModel = (ReportsCacheModel) object;
        if (reportIndex == reportsCacheModel.reportIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, reportIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(19);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", reportIndex=");
        sb.append(reportIndex);
        sb.append(", reportLanguageKey=");
        sb.append(reportLanguageKey);
        sb.append(", rptFileName=");
        sb.append(rptFileName);
        sb.append(", tabLanguageKey=");
        sb.append(tabLanguageKey);
        sb.append(", enabled=");
        sb.append(enabled);
        sb.append(", iconPath=");
        sb.append(iconPath);
        sb.append(", lastUpdatedOn=");
        sb.append(lastUpdatedOn);
        sb.append(", lastUpdatedBy=");
        sb.append(lastUpdatedBy);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public Reports toEntityModel()
    {
        ReportsImpl reportsImpl = new ReportsImpl();
        reportsImpl.setCompanyId(companyId);
        reportsImpl.setReportIndex(reportIndex);
        if (reportLanguageKey == null)
        {
            reportsImpl.setReportLanguageKey("");
        }
        else
        {
            reportsImpl.setReportLanguageKey(reportLanguageKey);
        }
        if (rptFileName == null)
        {
            reportsImpl.setRptFileName("");
        }
        else
        {
            reportsImpl.setRptFileName(rptFileName);
        }
        if (tabLanguageKey == null)
        {
            reportsImpl.setTabLanguageKey("");
        }
        else
        {
            reportsImpl.setTabLanguageKey(tabLanguageKey);
        }
        reportsImpl.setEnabled(enabled);
        if (iconPath == null)
        {
            reportsImpl.setIconPath("");
        }
        else
        {
            reportsImpl.setIconPath(iconPath);
        }
        if (lastUpdatedOn == Long.MIN_VALUE)
        {
            reportsImpl.setLastUpdatedOn(null);
        }
        else
        {
            reportsImpl.setLastUpdatedOn(new Date(lastUpdatedOn));
        }
        if (lastUpdatedBy == null)
        {
            reportsImpl.setLastUpdatedBy("");
        }
        else
        {
            reportsImpl.setLastUpdatedBy(lastUpdatedBy);
        }
        reportsImpl.resetOriginalValues();
        return reportsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        reportIndex = objectInput.readLong();
        reportLanguageKey = objectInput.readUTF();
        rptFileName = objectInput.readUTF();
        tabLanguageKey = objectInput.readUTF();
        enabled = objectInput.readBoolean();
        iconPath = objectInput.readUTF();
        lastUpdatedOn = objectInput.readLong();
        lastUpdatedBy = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(reportIndex);
        if (reportLanguageKey == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(reportLanguageKey);
        }
        if (rptFileName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(rptFileName);
        }
        if (tabLanguageKey == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(tabLanguageKey);
        }
        objectOutput.writeBoolean(enabled);
        if (iconPath == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(iconPath);
        }
        objectOutput.writeLong(lastUpdatedOn);
        if (lastUpdatedBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(lastUpdatedBy);
        }
    }

    public long companyId;
    public long reportIndex;
    public String reportLanguageKey;
    public String rptFileName;
    public String tabLanguageKey;
    public boolean enabled;
    public String iconPath;
    public long lastUpdatedOn;
    public String lastUpdatedBy;
}
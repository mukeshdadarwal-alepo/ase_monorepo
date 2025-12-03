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
package com.alepo.se.batchjob.model.impl;

import com.alepo.se.batchjob.model.ExportTemplate;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing ExportTemplate in entity cache.
 *
 * @author Jitendra Jaware
 * @generated
 */
public class ExportTemplateCacheModel implements CacheModel<ExportTemplate>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ExportTemplateCacheModel))
        {
            return false;
        }
        ExportTemplateCacheModel exportTemplateCacheModel = (ExportTemplateCacheModel) object;
        if (templateIndex == exportTemplateCacheModel.templateIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, templateIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(27);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", templateIndex=");
        sb.append(templateIndex);
        sb.append(", templateName=");
        sb.append(templateName);
        sb.append(", templateDescription=");
        sb.append(templateDescription);
        sb.append(", createdBy=");
        sb.append(createdBy);
        sb.append(", lastUpdatedBy=");
        sb.append(lastUpdatedBy);
        sb.append(", lastUpdatedOn=");
        sb.append(lastUpdatedOn);
        sb.append(", tplTables=");
        sb.append(tplTables);
        sb.append(", selectedFields=");
        sb.append(selectedFields);
        sb.append(", whereClause=");
        sb.append(whereClause);
        sb.append(", outputFormat=");
        sb.append(outputFormat);
        sb.append(", queryType=");
        sb.append(queryType);
        sb.append(", queryId=");
        sb.append(queryId);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ExportTemplate toEntityModel()
    {
        ExportTemplateImpl exportTemplateImpl = new ExportTemplateImpl();
        exportTemplateImpl.setCompanyId(companyId);
        exportTemplateImpl.setTemplateIndex(templateIndex);
        if (templateName == null)
        {
            exportTemplateImpl.setTemplateName("");
        }
        else
        {
            exportTemplateImpl.setTemplateName(templateName);
        }
        if (templateDescription == null)
        {
            exportTemplateImpl.setTemplateDescription("");
        }
        else
        {
            exportTemplateImpl.setTemplateDescription(templateDescription);
        }
        if (createdBy == null)
        {
            exportTemplateImpl.setCreatedBy("");
        }
        else
        {
            exportTemplateImpl.setCreatedBy(createdBy);
        }
        if (lastUpdatedBy == null)
        {
            exportTemplateImpl.setLastUpdatedBy("");
        }
        else
        {
            exportTemplateImpl.setLastUpdatedBy(lastUpdatedBy);
        }
        if (lastUpdatedOn == Long.MIN_VALUE)
        {
            exportTemplateImpl.setLastUpdatedOn(null);
        }
        else
        {
            exportTemplateImpl.setLastUpdatedOn(new Date(lastUpdatedOn));
        }
        if (tplTables == null)
        {
            exportTemplateImpl.setTplTables("");
        }
        else
        {
            exportTemplateImpl.setTplTables(tplTables);
        }
        if (selectedFields == null)
        {
            exportTemplateImpl.setSelectedFields("");
        }
        else
        {
            exportTemplateImpl.setSelectedFields(selectedFields);
        }
        if (whereClause == null)
        {
            exportTemplateImpl.setWhereClause("");
        }
        else
        {
            exportTemplateImpl.setWhereClause(whereClause);
        }
        exportTemplateImpl.setOutputFormat(outputFormat);
        exportTemplateImpl.setQueryType(queryType);
        if (queryId == null)
        {
            exportTemplateImpl.setQueryId("");
        }
        else
        {
            exportTemplateImpl.setQueryId(queryId);
        }
        exportTemplateImpl.resetOriginalValues();
        return exportTemplateImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        templateIndex = objectInput.readLong();
        templateName = objectInput.readUTF();
        templateDescription = objectInput.readUTF();
        createdBy = objectInput.readUTF();
        lastUpdatedBy = objectInput.readUTF();
        lastUpdatedOn = objectInput.readLong();
        tplTables = objectInput.readUTF();
        selectedFields = objectInput.readUTF();
        whereClause = objectInput.readUTF();
        outputFormat = objectInput.readInt();
        queryType = objectInput.readInt();
        queryId = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(templateIndex);
        if (templateName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(templateName);
        }
        if (templateDescription == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(templateDescription);
        }
        if (createdBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(createdBy);
        }
        if (lastUpdatedBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(lastUpdatedBy);
        }
        objectOutput.writeLong(lastUpdatedOn);
        if (tplTables == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(tplTables);
        }
        if (selectedFields == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(selectedFields);
        }
        if (whereClause == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(whereClause);
        }
        objectOutput.writeInt(outputFormat);
        objectOutput.writeInt(queryType);
        if (queryId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(queryId);
        }
    }

    public long companyId;
    public long templateIndex;
    public String templateName;
    public String templateDescription;
    public String createdBy;
    public String lastUpdatedBy;
    public long lastUpdatedOn;
    public String tplTables;
    public String selectedFields;
    public String whereClause;
    public int outputFormat;
    public int queryType;
    public String queryId;
}
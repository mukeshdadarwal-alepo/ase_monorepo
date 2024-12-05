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
package com.alepo.se.batchjob.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.batchjob.service.http.ExportTemplateServiceSoap}.
 *
 * @author Jitendra Jaware
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ExportTemplateSoap implements Serializable
{

    public static ExportTemplateSoap toSoapModel(ExportTemplate model)
    {
        ExportTemplateSoap soapModel = new ExportTemplateSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setTemplateIndex(model.getTemplateIndex());
        soapModel.setTemplateName(model.getTemplateName());
        soapModel.setTemplateDescription(model.getTemplateDescription());
        soapModel.setCreatedBy(model.getCreatedBy());
        soapModel.setLastUpdatedBy(model.getLastUpdatedBy());
        soapModel.setLastUpdatedOn(model.getLastUpdatedOn());
        soapModel.setTplTables(model.getTplTables());
        soapModel.setSelectedFields(model.getSelectedFields());
        soapModel.setWhereClause(model.getWhereClause());
        soapModel.setOutputFormat(model.getOutputFormat());
        soapModel.setQueryType(model.getQueryType());
        soapModel.setQueryId(model.getQueryId());
        return soapModel;
    }


    public static ExportTemplateSoap[] toSoapModels(ExportTemplate[] models)
    {
        ExportTemplateSoap[] soapModels = new ExportTemplateSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ExportTemplateSoap[][] toSoapModels(ExportTemplate[][] models)
    {
        ExportTemplateSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ExportTemplateSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ExportTemplateSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ExportTemplateSoap[] toSoapModels(List<ExportTemplate> models)
    {
        List<ExportTemplateSoap> soapModels = new ArrayList<ExportTemplateSoap>(models.size());
        for (ExportTemplate model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ExportTemplateSoap[soapModels.size()]);
    }


    public ExportTemplateSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _templateIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setTemplateIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getTemplateIndex()
    {
        return _templateIndex;
    }


    public void setTemplateIndex(long templateIndex)
    {
        _templateIndex = templateIndex;
    }


    public String getTemplateName()
    {
        return _templateName;
    }


    public void setTemplateName(String templateName)
    {
        _templateName = templateName;
    }


    public String getTemplateDescription()
    {
        return _templateDescription;
    }


    public void setTemplateDescription(String templateDescription)
    {
        _templateDescription = templateDescription;
    }


    public String getCreatedBy()
    {
        return _createdBy;
    }


    public void setCreatedBy(String createdBy)
    {
        _createdBy = createdBy;
    }


    public String getLastUpdatedBy()
    {
        return _lastUpdatedBy;
    }


    public void setLastUpdatedBy(String lastUpdatedBy)
    {
        _lastUpdatedBy = lastUpdatedBy;
    }


    public Date getLastUpdatedOn()
    {
        return _lastUpdatedOn;
    }


    public void setLastUpdatedOn(Date lastUpdatedOn)
    {
        _lastUpdatedOn = lastUpdatedOn;
    }


    public String getTplTables()
    {
        return _tplTables;
    }


    public void setTplTables(String tplTables)
    {
        _tplTables = tplTables;
    }


    public String getSelectedFields()
    {
        return _selectedFields;
    }


    public void setSelectedFields(String selectedFields)
    {
        _selectedFields = selectedFields;
    }


    public String getWhereClause()
    {
        return _whereClause;
    }


    public void setWhereClause(String whereClause)
    {
        _whereClause = whereClause;
    }


    public int getOutputFormat()
    {
        return _outputFormat;
    }


    public void setOutputFormat(int outputFormat)
    {
        _outputFormat = outputFormat;
    }


    public int getQueryType()
    {
        return _queryType;
    }


    public void setQueryType(int queryType)
    {
        _queryType = queryType;
    }


    public String getQueryId()
    {
        return _queryId;
    }


    public void setQueryId(String queryId)
    {
        _queryId = queryId;
    }

    private long _companyId;
    private long _templateIndex;
    private String _templateName;
    private String _templateDescription;
    private String _createdBy;
    private String _lastUpdatedBy;
    private Date _lastUpdatedOn;
    private String _tplTables;
    private String _selectedFields;
    private String _whereClause;
    private int _outputFormat;
    private int _queryType;
    private String _queryId;
}
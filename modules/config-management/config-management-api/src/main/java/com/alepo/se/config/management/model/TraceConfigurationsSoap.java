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
package com.alepo.se.config.management.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.config.management.service.http.TraceConfigurationsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class TraceConfigurationsSoap implements Serializable
{

    public static TraceConfigurationsSoap toSoapModel(TraceConfigurations model)
    {
        TraceConfigurationsSoap soapModel = new TraceConfigurationsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setRecId(model.getRecId());
        soapModel.setAttributeName(model.getAttributeName());
        soapModel.setAttributeValue(model.getAttributeValue());
        soapModel.setFileName(model.getFileName());
        soapModel.setIsGlobal(model.getIsGlobal());
        soapModel.setNodeType(model.getNodeType());
        soapModel.setHostAddress(model.getHostAddress());
        soapModel.setTraceFlag(model.isTraceFlag());
        return soapModel;
    }


    public static TraceConfigurationsSoap[] toSoapModels(TraceConfigurations[] models)
    {
        TraceConfigurationsSoap[] soapModels = new TraceConfigurationsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static TraceConfigurationsSoap[][] toSoapModels(TraceConfigurations[][] models)
    {
        TraceConfigurationsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new TraceConfigurationsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new TraceConfigurationsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static TraceConfigurationsSoap[] toSoapModels(List<TraceConfigurations> models)
    {
        List<TraceConfigurationsSoap> soapModels = new ArrayList<TraceConfigurationsSoap>(models.size());
        for (TraceConfigurations model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new TraceConfigurationsSoap[soapModels.size()]);
    }


    public TraceConfigurationsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _recId;
    }


    public void setPrimaryKey(long pk)
    {
        setRecId(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getRecId()
    {
        return _recId;
    }


    public void setRecId(long recId)
    {
        _recId = recId;
    }


    public String getAttributeName()
    {
        return _attributeName;
    }


    public void setAttributeName(String attributeName)
    {
        _attributeName = attributeName;
    }


    public String getAttributeValue()
    {
        return _attributeValue;
    }


    public void setAttributeValue(String attributeValue)
    {
        _attributeValue = attributeValue;
    }


    public String getFileName()
    {
        return _fileName;
    }


    public void setFileName(String fileName)
    {
        _fileName = fileName;
    }


    public int getIsGlobal()
    {
        return _isGlobal;
    }


    public void setIsGlobal(int isGlobal)
    {
        _isGlobal = isGlobal;
    }


    public long getNodeType()
    {
        return _nodeType;
    }


    public void setNodeType(long nodeType)
    {
        _nodeType = nodeType;
    }


    public String getHostAddress()
    {
        return _hostAddress;
    }


    public void setHostAddress(String hostAddress)
    {
        _hostAddress = hostAddress;
    }


    public boolean getTraceFlag()
    {
        return _TraceFlag;
    }


    public boolean isTraceFlag()
    {
        return _TraceFlag;
    }


    public void setTraceFlag(boolean TraceFlag)
    {
        _TraceFlag = TraceFlag;
    }

    private long _companyId;
    private long _recId;
    private String _attributeName;
    private String _attributeValue;
    private String _fileName;
    private int _isGlobal;
    private long _nodeType;
    private String _hostAddress;
    private boolean _TraceFlag;
}
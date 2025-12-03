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
 * {@link com.alepo.se.config.management.service.http.ConfNodeServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ConfNodeSoap implements Serializable
{

    public static ConfNodeSoap toSoapModel(ConfNode model)
    {
        ConfNodeSoap soapModel = new ConfNodeSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setRecId(model.getRecId());
        soapModel.setNodeType(model.getNodeType());
        soapModel.setHost(model.getHost());
        soapModel.setHostAddress(model.getHostAddress());
        soapModel.setJmxUri(model.getJmxUri());
        soapModel.setJmxUser(model.getJmxUser());
        soapModel.setJmxPassword(model.getJmxPassword());
        soapModel.setIsMaster(model.getIsMaster());
        soapModel.setPort(model.getPort());
        return soapModel;
    }


    public static ConfNodeSoap[] toSoapModels(ConfNode[] models)
    {
        ConfNodeSoap[] soapModels = new ConfNodeSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ConfNodeSoap[][] toSoapModels(ConfNode[][] models)
    {
        ConfNodeSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ConfNodeSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ConfNodeSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ConfNodeSoap[] toSoapModels(List<ConfNode> models)
    {
        List<ConfNodeSoap> soapModels = new ArrayList<ConfNodeSoap>(models.size());
        for (ConfNode model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ConfNodeSoap[soapModels.size()]);
    }


    public ConfNodeSoap()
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


    public long getNodeType()
    {
        return _nodeType;
    }


    public void setNodeType(long nodeType)
    {
        _nodeType = nodeType;
    }


    public String getHost()
    {
        return _host;
    }


    public void setHost(String host)
    {
        _host = host;
    }


    public String getHostAddress()
    {
        return _hostAddress;
    }


    public void setHostAddress(String hostAddress)
    {
        _hostAddress = hostAddress;
    }


    public String getJmxUri()
    {
        return _jmxUri;
    }


    public void setJmxUri(String jmxUri)
    {
        _jmxUri = jmxUri;
    }


    public String getJmxUser()
    {
        return _jmxUser;
    }


    public void setJmxUser(String jmxUser)
    {
        _jmxUser = jmxUser;
    }


    public String getJmxPassword()
    {
        return _jmxPassword;
    }


    public void setJmxPassword(String jmxPassword)
    {
        _jmxPassword = jmxPassword;
    }


    public int getIsMaster()
    {
        return _isMaster;
    }


    public void setIsMaster(int isMaster)
    {
        _isMaster = isMaster;
    }


    public int getPort()
    {
        return _port;
    }


    public void setPort(int port)
    {
        _port = port;
    }

    private long _companyId;
    private long _recId;
    private long _nodeType;
    private String _host;
    private String _hostAddress;
    private String _jmxUri;
    private String _jmxUser;
    private String _jmxPassword;
    private int _isMaster;
    private int _port;
}
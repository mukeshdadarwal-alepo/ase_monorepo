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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.administrator.service.http.ServerNodeServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ServerNodeSoap implements Serializable
{

    public static ServerNodeSoap toSoapModel(ServerNode model)
    {
        ServerNodeSoap soapModel = new ServerNodeSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setServerIp(model.getServerIp());
        soapModel.setServerName(model.getServerName());
        soapModel.setPort(model.getPort());
        soapModel.setSecret(model.getSecret());
        return soapModel;
    }


    public static ServerNodeSoap[] toSoapModels(ServerNode[] models)
    {
        ServerNodeSoap[] soapModels = new ServerNodeSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ServerNodeSoap[][] toSoapModels(ServerNode[][] models)
    {
        ServerNodeSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ServerNodeSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ServerNodeSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ServerNodeSoap[] toSoapModels(List<ServerNode> models)
    {
        List<ServerNodeSoap> soapModels = new ArrayList<ServerNodeSoap>(models.size());
        for (ServerNode model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ServerNodeSoap[soapModels.size()]);
    }


    public ServerNodeSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _serverIp;
    }


    public void setPrimaryKey(long pk)
    {
        setServerIp(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getServerIp()
    {
        return _serverIp;
    }


    public void setServerIp(long serverIp)
    {
        _serverIp = serverIp;
    }


    public String getServerName()
    {
        return _serverName;
    }


    public void setServerName(String serverName)
    {
        _serverName = serverName;
    }


    public int getPort()
    {
        return _port;
    }


    public void setPort(int port)
    {
        _port = port;
    }


    public String getSecret()
    {
        return _secret;
    }


    public void setSecret(String secret)
    {
        _secret = secret;
    }

    private long _companyId;
    private long _serverIp;
    private String _serverName;
    private int _port;
    private String _secret;
}
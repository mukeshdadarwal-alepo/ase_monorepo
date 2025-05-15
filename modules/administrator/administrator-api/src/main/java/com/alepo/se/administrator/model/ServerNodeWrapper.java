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
 * This class is a wrapper for {@link ServerNode}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServerNode
 * @generated
 */
public class ServerNodeWrapper extends BaseModelWrapper<ServerNode> implements ModelWrapper<ServerNode>, ServerNode
{

    public ServerNodeWrapper(ServerNode serverNode)
    {
        super(serverNode);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("serverIp", getServerIp());
        attributes.put("serverName", getServerName());
        attributes.put("port", getPort());
        attributes.put("secret", getSecret());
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
        Long serverIp = (Long) attributes.get("serverIp");
        if (serverIp != null)
        {
            setServerIp(serverIp);
        }
        String serverName = (String) attributes.get("serverName");
        if (serverName != null)
        {
            setServerName(serverName);
        }
        Integer port = (Integer) attributes.get("port");
        if (port != null)
        {
            setPort(port);
        }
        String secret = (String) attributes.get("secret");
        if (secret != null)
        {
            setSecret(secret);
        }
    }


    /**
     * Returns the company ID of this server node.
     *
     * @return the company ID of this server node
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the port of this server node.
     *
     * @return the port of this server node
     */
    @Override
    public int getPort()
    {
        return model.getPort();
    }


    /**
     * Returns the primary key of this server node.
     *
     * @return the primary key of this server node
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the secret of this server node.
     *
     * @return the secret of this server node
     */
    @Override
    public String getSecret()
    {
        return model.getSecret();
    }


    /**
     * Returns the server ip of this server node.
     *
     * @return the server ip of this server node
     */
    @Override
    public long getServerIp()
    {
        return model.getServerIp();
    }


    /**
     * Returns the server name of this server node.
     *
     * @return the server name of this server node
     */
    @Override
    public String getServerName()
    {
        return model.getServerName();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this server node.
     *
     * @param companyId the company ID of this server node
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the port of this server node.
     *
     * @param port the port of this server node
     */
    @Override
    public void setPort(int port)
    {
        model.setPort(port);
    }


    /**
     * Sets the primary key of this server node.
     *
     * @param primaryKey the primary key of this server node
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the secret of this server node.
     *
     * @param secret the secret of this server node
     */
    @Override
    public void setSecret(String secret)
    {
        model.setSecret(secret);
    }


    /**
     * Sets the server ip of this server node.
     *
     * @param serverIp the server ip of this server node
     */
    @Override
    public void setServerIp(long serverIp)
    {
        model.setServerIp(serverIp);
    }


    /**
     * Sets the server name of this server node.
     *
     * @param serverName the server name of this server node
     */
    @Override
    public void setServerName(String serverName)
    {
        model.setServerName(serverName);
    }


    @Override
    protected ServerNodeWrapper wrap(ServerNode serverNode)
    {
        return new ServerNodeWrapper(serverNode);
    }
}
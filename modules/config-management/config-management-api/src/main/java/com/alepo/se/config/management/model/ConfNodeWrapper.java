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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link ConfNode}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ConfNode
 * @generated
 */
public class ConfNodeWrapper extends BaseModelWrapper<ConfNode> implements ConfNode, ModelWrapper<ConfNode>
{

    public ConfNodeWrapper(ConfNode confNode)
    {
        super(confNode);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("recId", getRecId());
        attributes.put("nodeType", getNodeType());
        attributes.put("host", getHost());
        attributes.put("hostAddress", getHostAddress());
        attributes.put("jmxUri", getJmxUri());
        attributes.put("jmxUser", getJmxUser());
        attributes.put("jmxPassword", getJmxPassword());
        attributes.put("isMaster", getIsMaster());
        attributes.put("port", getPort());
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
        Long recId = (Long) attributes.get("recId");
        if (recId != null)
        {
            setRecId(recId);
        }
        Long nodeType = (Long) attributes.get("nodeType");
        if (nodeType != null)
        {
            setNodeType(nodeType);
        }
        String host = (String) attributes.get("host");
        if (host != null)
        {
            setHost(host);
        }
        String hostAddress = (String) attributes.get("hostAddress");
        if (hostAddress != null)
        {
            setHostAddress(hostAddress);
        }
        String jmxUri = (String) attributes.get("jmxUri");
        if (jmxUri != null)
        {
            setJmxUri(jmxUri);
        }
        String jmxUser = (String) attributes.get("jmxUser");
        if (jmxUser != null)
        {
            setJmxUser(jmxUser);
        }
        String jmxPassword = (String) attributes.get("jmxPassword");
        if (jmxPassword != null)
        {
            setJmxPassword(jmxPassword);
        }
        Integer isMaster = (Integer) attributes.get("isMaster");
        if (isMaster != null)
        {
            setIsMaster(isMaster);
        }
        Integer port = (Integer) attributes.get("port");
        if (port != null)
        {
            setPort(port);
        }
    }


    /**
     * Returns the company ID of this conf node.
     *
     * @return the company ID of this conf node
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the host of this conf node.
     *
     * @return the host of this conf node
     */
    @Override
    public String getHost()
    {
        return model.getHost();
    }


    /**
     * Returns the host address of this conf node.
     *
     * @return the host address of this conf node
     */
    @Override
    public String getHostAddress()
    {
        return model.getHostAddress();
    }


    /**
     * Returns the is master of this conf node.
     *
     * @return the is master of this conf node
     */
    @Override
    public int getIsMaster()
    {
        return model.getIsMaster();
    }


    /**
     * Returns the jmx password of this conf node.
     *
     * @return the jmx password of this conf node
     */
    @Override
    public String getJmxPassword()
    {
        return model.getJmxPassword();
    }


    /**
     * Returns the jmx uri of this conf node.
     *
     * @return the jmx uri of this conf node
     */
    @Override
    public String getJmxUri()
    {
        return model.getJmxUri();
    }


    /**
     * Returns the jmx user of this conf node.
     *
     * @return the jmx user of this conf node
     */
    @Override
    public String getJmxUser()
    {
        return model.getJmxUser();
    }


    /**
     * Returns the node type of this conf node.
     *
     * @return the node type of this conf node
     */
    @Override
    public long getNodeType()
    {
        return model.getNodeType();
    }


    /**
     * Returns the port of this conf node.
     *
     * @return the port of this conf node
     */
    @Override
    public int getPort()
    {
        return model.getPort();
    }


    /**
     * Returns the primary key of this conf node.
     *
     * @return the primary key of this conf node
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the rec ID of this conf node.
     *
     * @return the rec ID of this conf node
     */
    @Override
    public long getRecId()
    {
        return model.getRecId();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this conf node.
     *
     * @param companyId the company ID of this conf node
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the host of this conf node.
     *
     * @param host the host of this conf node
     */
    @Override
    public void setHost(String host)
    {
        model.setHost(host);
    }


    /**
     * Sets the host address of this conf node.
     *
     * @param hostAddress the host address of this conf node
     */
    @Override
    public void setHostAddress(String hostAddress)
    {
        model.setHostAddress(hostAddress);
    }


    /**
     * Sets the is master of this conf node.
     *
     * @param isMaster the is master of this conf node
     */
    @Override
    public void setIsMaster(int isMaster)
    {
        model.setIsMaster(isMaster);
    }


    /**
     * Sets the jmx password of this conf node.
     *
     * @param jmxPassword the jmx password of this conf node
     */
    @Override
    public void setJmxPassword(String jmxPassword)
    {
        model.setJmxPassword(jmxPassword);
    }


    /**
     * Sets the jmx uri of this conf node.
     *
     * @param jmxUri the jmx uri of this conf node
     */
    @Override
    public void setJmxUri(String jmxUri)
    {
        model.setJmxUri(jmxUri);
    }


    /**
     * Sets the jmx user of this conf node.
     *
     * @param jmxUser the jmx user of this conf node
     */
    @Override
    public void setJmxUser(String jmxUser)
    {
        model.setJmxUser(jmxUser);
    }


    /**
     * Sets the node type of this conf node.
     *
     * @param nodeType the node type of this conf node
     */
    @Override
    public void setNodeType(long nodeType)
    {
        model.setNodeType(nodeType);
    }


    /**
     * Sets the port of this conf node.
     *
     * @param port the port of this conf node
     */
    @Override
    public void setPort(int port)
    {
        model.setPort(port);
    }


    /**
     * Sets the primary key of this conf node.
     *
     * @param primaryKey the primary key of this conf node
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the rec ID of this conf node.
     *
     * @param recId the rec ID of this conf node
     */
    @Override
    public void setRecId(long recId)
    {
        model.setRecId(recId);
    }


    @Override
    protected ConfNodeWrapper wrap(ConfNode confNode)
    {
        return new ConfNodeWrapper(confNode);
    }
}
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
 * This class is a wrapper for {@link TraceConfigurations}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TraceConfigurations
 * @generated
 */
public class TraceConfigurationsWrapper extends BaseModelWrapper<TraceConfigurations>
        implements
            ModelWrapper<TraceConfigurations>,
            TraceConfigurations
{

    public TraceConfigurationsWrapper(TraceConfigurations traceConfigurations)
    {
        super(traceConfigurations);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("recId", getRecId());
        attributes.put("attributeName", getAttributeName());
        attributes.put("attributeValue", getAttributeValue());
        attributes.put("fileName", getFileName());
        attributes.put("isGlobal", getIsGlobal());
        attributes.put("nodeType", getNodeType());
        attributes.put("hostAddress", getHostAddress());
        attributes.put("TraceFlag", isTraceFlag());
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
        String attributeName = (String) attributes.get("attributeName");
        if (attributeName != null)
        {
            setAttributeName(attributeName);
        }
        String attributeValue = (String) attributes.get("attributeValue");
        if (attributeValue != null)
        {
            setAttributeValue(attributeValue);
        }
        String fileName = (String) attributes.get("fileName");
        if (fileName != null)
        {
            setFileName(fileName);
        }
        Integer isGlobal = (Integer) attributes.get("isGlobal");
        if (isGlobal != null)
        {
            setIsGlobal(isGlobal);
        }
        Long nodeType = (Long) attributes.get("nodeType");
        if (nodeType != null)
        {
            setNodeType(nodeType);
        }
        String hostAddress = (String) attributes.get("hostAddress");
        if (hostAddress != null)
        {
            setHostAddress(hostAddress);
        }
        Boolean TraceFlag = (Boolean) attributes.get("TraceFlag");
        if (TraceFlag != null)
        {
            setTraceFlag(TraceFlag);
        }
    }


    /**
     * Returns the attribute name of this trace configurations.
     *
     * @return the attribute name of this trace configurations
     */
    @Override
    public String getAttributeName()
    {
        return model.getAttributeName();
    }


    /**
     * Returns the attribute value of this trace configurations.
     *
     * @return the attribute value of this trace configurations
     */
    @Override
    public String getAttributeValue()
    {
        return model.getAttributeValue();
    }


    /**
     * Returns the company ID of this trace configurations.
     *
     * @return the company ID of this trace configurations
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the file name of this trace configurations.
     *
     * @return the file name of this trace configurations
     */
    @Override
    public String getFileName()
    {
        return model.getFileName();
    }


    /**
     * Returns the host address of this trace configurations.
     *
     * @return the host address of this trace configurations
     */
    @Override
    public String getHostAddress()
    {
        return model.getHostAddress();
    }


    /**
     * Returns the is global of this trace configurations.
     *
     * @return the is global of this trace configurations
     */
    @Override
    public int getIsGlobal()
    {
        return model.getIsGlobal();
    }


    /**
     * Returns the node type of this trace configurations.
     *
     * @return the node type of this trace configurations
     */
    @Override
    public long getNodeType()
    {
        return model.getNodeType();
    }


    /**
     * Returns the primary key of this trace configurations.
     *
     * @return the primary key of this trace configurations
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the rec ID of this trace configurations.
     *
     * @return the rec ID of this trace configurations
     */
    @Override
    public long getRecId()
    {
        return model.getRecId();
    }


    /**
     * Returns the trace flag of this trace configurations.
     *
     * @return the trace flag of this trace configurations
     */
    @Override
    public boolean getTraceFlag()
    {
        return model.getTraceFlag();
    }


    /**
     * Returns <code>true</code> if this trace configurations is trace flag.
     *
     * @return <code>true</code> if this trace configurations is trace flag;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isTraceFlag()
    {
        return model.isTraceFlag();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the attribute name of this trace configurations.
     *
     * @param attributeName the attribute name of this trace configurations
     */
    @Override
    public void setAttributeName(String attributeName)
    {
        model.setAttributeName(attributeName);
    }


    /**
     * Sets the attribute value of this trace configurations.
     *
     * @param attributeValue the attribute value of this trace configurations
     */
    @Override
    public void setAttributeValue(String attributeValue)
    {
        model.setAttributeValue(attributeValue);
    }


    /**
     * Sets the company ID of this trace configurations.
     *
     * @param companyId the company ID of this trace configurations
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the file name of this trace configurations.
     *
     * @param fileName the file name of this trace configurations
     */
    @Override
    public void setFileName(String fileName)
    {
        model.setFileName(fileName);
    }


    /**
     * Sets the host address of this trace configurations.
     *
     * @param hostAddress the host address of this trace configurations
     */
    @Override
    public void setHostAddress(String hostAddress)
    {
        model.setHostAddress(hostAddress);
    }


    /**
     * Sets the is global of this trace configurations.
     *
     * @param isGlobal the is global of this trace configurations
     */
    @Override
    public void setIsGlobal(int isGlobal)
    {
        model.setIsGlobal(isGlobal);
    }


    /**
     * Sets the node type of this trace configurations.
     *
     * @param nodeType the node type of this trace configurations
     */
    @Override
    public void setNodeType(long nodeType)
    {
        model.setNodeType(nodeType);
    }


    /**
     * Sets the primary key of this trace configurations.
     *
     * @param primaryKey the primary key of this trace configurations
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the rec ID of this trace configurations.
     *
     * @param recId the rec ID of this trace configurations
     */
    @Override
    public void setRecId(long recId)
    {
        model.setRecId(recId);
    }


    /**
     * Sets whether this trace configurations is trace flag.
     *
     * @param TraceFlag the trace flag of this trace configurations
     */
    @Override
    public void setTraceFlag(boolean TraceFlag)
    {
        model.setTraceFlag(TraceFlag);
    }


    @Override
    protected TraceConfigurationsWrapper wrap(TraceConfigurations traceConfigurations)
    {
        return new TraceConfigurationsWrapper(traceConfigurations);
    }
}
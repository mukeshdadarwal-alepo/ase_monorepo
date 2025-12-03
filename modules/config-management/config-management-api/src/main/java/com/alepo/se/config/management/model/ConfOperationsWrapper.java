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
 * This class is a wrapper for {@link ConfOperations}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ConfOperations
 * @generated
 */
public class ConfOperationsWrapper extends BaseModelWrapper<ConfOperations> implements ConfOperations, ModelWrapper<ConfOperations>
{

    public ConfOperationsWrapper(ConfOperations confOperations)
    {
        super(confOperations);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("recId", getRecId());
        attributes.put("operationName", getOperationName());
        attributes.put("operationType", getOperationType());
        attributes.put("operationDescription", getOperationDescription());
        attributes.put("filePath", getFilePath());
        attributes.put("nodeType", getNodeType());
        attributes.put("isGlobal", getIsGlobal());
        attributes.put("isAsync", getIsAsync());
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
        String operationName = (String) attributes.get("operationName");
        if (operationName != null)
        {
            setOperationName(operationName);
        }
        String operationType = (String) attributes.get("operationType");
        if (operationType != null)
        {
            setOperationType(operationType);
        }
        String operationDescription = (String) attributes.get("operationDescription");
        if (operationDescription != null)
        {
            setOperationDescription(operationDescription);
        }
        String filePath = (String) attributes.get("filePath");
        if (filePath != null)
        {
            setFilePath(filePath);
        }
        Long nodeType = (Long) attributes.get("nodeType");
        if (nodeType != null)
        {
            setNodeType(nodeType);
        }
        Integer isGlobal = (Integer) attributes.get("isGlobal");
        if (isGlobal != null)
        {
            setIsGlobal(isGlobal);
        }
        Integer isAsync = (Integer) attributes.get("isAsync");
        if (isAsync != null)
        {
            setIsAsync(isAsync);
        }
    }


    /**
     * Returns the company ID of this conf operations.
     *
     * @return the company ID of this conf operations
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the file path of this conf operations.
     *
     * @return the file path of this conf operations
     */
    @Override
    public String getFilePath()
    {
        return model.getFilePath();
    }


    /**
     * Returns the is async of this conf operations.
     *
     * @return the is async of this conf operations
     */
    @Override
    public int getIsAsync()
    {
        return model.getIsAsync();
    }


    /**
     * Returns the is global of this conf operations.
     *
     * @return the is global of this conf operations
     */
    @Override
    public int getIsGlobal()
    {
        return model.getIsGlobal();
    }


    /**
     * Returns the node type of this conf operations.
     *
     * @return the node type of this conf operations
     */
    @Override
    public long getNodeType()
    {
        return model.getNodeType();
    }


    /**
     * Returns the operation description of this conf operations.
     *
     * @return the operation description of this conf operations
     */
    @Override
    public String getOperationDescription()
    {
        return model.getOperationDescription();
    }


    /**
     * Returns the operation name of this conf operations.
     *
     * @return the operation name of this conf operations
     */
    @Override
    public String getOperationName()
    {
        return model.getOperationName();
    }


    /**
     * Returns the operation type of this conf operations.
     *
     * @return the operation type of this conf operations
     */
    @Override
    public String getOperationType()
    {
        return model.getOperationType();
    }


    /**
     * Returns the primary key of this conf operations.
     *
     * @return the primary key of this conf operations
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the rec ID of this conf operations.
     *
     * @return the rec ID of this conf operations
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
     * Sets the company ID of this conf operations.
     *
     * @param companyId the company ID of this conf operations
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the file path of this conf operations.
     *
     * @param filePath the file path of this conf operations
     */
    @Override
    public void setFilePath(String filePath)
    {
        model.setFilePath(filePath);
    }


    /**
     * Sets the is async of this conf operations.
     *
     * @param isAsync the is async of this conf operations
     */
    @Override
    public void setIsAsync(int isAsync)
    {
        model.setIsAsync(isAsync);
    }


    /**
     * Sets the is global of this conf operations.
     *
     * @param isGlobal the is global of this conf operations
     */
    @Override
    public void setIsGlobal(int isGlobal)
    {
        model.setIsGlobal(isGlobal);
    }


    /**
     * Sets the node type of this conf operations.
     *
     * @param nodeType the node type of this conf operations
     */
    @Override
    public void setNodeType(long nodeType)
    {
        model.setNodeType(nodeType);
    }


    /**
     * Sets the operation description of this conf operations.
     *
     * @param operationDescription the operation description of this conf operations
     */
    @Override
    public void setOperationDescription(String operationDescription)
    {
        model.setOperationDescription(operationDescription);
    }


    /**
     * Sets the operation name of this conf operations.
     *
     * @param operationName the operation name of this conf operations
     */
    @Override
    public void setOperationName(String operationName)
    {
        model.setOperationName(operationName);
    }


    /**
     * Sets the operation type of this conf operations.
     *
     * @param operationType the operation type of this conf operations
     */
    @Override
    public void setOperationType(String operationType)
    {
        model.setOperationType(operationType);
    }


    /**
     * Sets the primary key of this conf operations.
     *
     * @param primaryKey the primary key of this conf operations
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the rec ID of this conf operations.
     *
     * @param recId the rec ID of this conf operations
     */
    @Override
    public void setRecId(long recId)
    {
        model.setRecId(recId);
    }


    @Override
    protected ConfOperationsWrapper wrap(ConfOperations confOperations)
    {
        return new ConfOperationsWrapper(confOperations);
    }
}
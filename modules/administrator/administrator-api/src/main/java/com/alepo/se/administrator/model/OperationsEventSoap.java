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
 * This class is used by SOAP remote services.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class OperationsEventSoap implements Serializable
{

    public static OperationsEventSoap toSoapModel(OperationsEvent model)
    {
        OperationsEventSoap soapModel = new OperationsEventSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setOperationsEventIndex(model.getOperationsEventIndex());
        soapModel.setCommandName(model.getCommandName());
        soapModel.setDisplayEventName(model.getDisplayEventName());
        soapModel.setFieldsUpdated(model.getFieldsUpdated());
        soapModel.setEntityClass(model.getEntityClass());
        soapModel.setIsCommentable(model.isIsCommentable());
        soapModel.setRelative(model.isRelative());
        soapModel.setRolesLimit(model.getRolesLimit());
        soapModel.setRollBackSupported(model.isRollBackSupported());
        soapModel.setFieldPermissionKey(model.getFieldPermissionKey());
        soapModel.setOperationHistorySupported(model.isOperationHistorySupported());
        return soapModel;
    }


    public static OperationsEventSoap[] toSoapModels(OperationsEvent[] models)
    {
        OperationsEventSoap[] soapModels = new OperationsEventSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static OperationsEventSoap[][] toSoapModels(OperationsEvent[][] models)
    {
        OperationsEventSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new OperationsEventSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new OperationsEventSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static OperationsEventSoap[] toSoapModels(List<OperationsEvent> models)
    {
        List<OperationsEventSoap> soapModels = new ArrayList<OperationsEventSoap>(models.size());
        for (OperationsEvent model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new OperationsEventSoap[soapModels.size()]);
    }


    public OperationsEventSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _operationsEventIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setOperationsEventIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getOperationsEventIndex()
    {
        return _operationsEventIndex;
    }


    public void setOperationsEventIndex(long operationsEventIndex)
    {
        _operationsEventIndex = operationsEventIndex;
    }


    public String getCommandName()
    {
        return _commandName;
    }


    public void setCommandName(String commandName)
    {
        _commandName = commandName;
    }


    public String getDisplayEventName()
    {
        return _displayEventName;
    }


    public void setDisplayEventName(String displayEventName)
    {
        _displayEventName = displayEventName;
    }


    public String getFieldsUpdated()
    {
        return _fieldsUpdated;
    }


    public void setFieldsUpdated(String fieldsUpdated)
    {
        _fieldsUpdated = fieldsUpdated;
    }


    public String getEntityClass()
    {
        return _entityClass;
    }


    public void setEntityClass(String entityClass)
    {
        _entityClass = entityClass;
    }


    public boolean getIsCommentable()
    {
        return _isCommentable;
    }


    public boolean isIsCommentable()
    {
        return _isCommentable;
    }


    public void setIsCommentable(boolean isCommentable)
    {
        _isCommentable = isCommentable;
    }


    public boolean getRelative()
    {
        return _relative;
    }


    public boolean isRelative()
    {
        return _relative;
    }


    public void setRelative(boolean relative)
    {
        _relative = relative;
    }


    public String getRolesLimit()
    {
        return _rolesLimit;
    }


    public void setRolesLimit(String rolesLimit)
    {
        _rolesLimit = rolesLimit;
    }


    public boolean getRollBackSupported()
    {
        return _rollBackSupported;
    }


    public boolean isRollBackSupported()
    {
        return _rollBackSupported;
    }


    public void setRollBackSupported(boolean rollBackSupported)
    {
        _rollBackSupported = rollBackSupported;
    }


    public String getFieldPermissionKey()
    {
        return _fieldPermissionKey;
    }


    public void setFieldPermissionKey(String fieldPermissionKey)
    {
        _fieldPermissionKey = fieldPermissionKey;
    }


    public boolean getOperationHistorySupported()
    {
        return _operationHistorySupported;
    }


    public boolean isOperationHistorySupported()
    {
        return _operationHistorySupported;
    }


    public void setOperationHistorySupported(boolean operationHistorySupported)
    {
        _operationHistorySupported = operationHistorySupported;
    }

    private long _companyId;
    private long _operationsEventIndex;
    private String _commandName;
    private String _displayEventName;
    private String _fieldsUpdated;
    private String _entityClass;
    private boolean _isCommentable;
    private boolean _relative;
    private String _rolesLimit;
    private boolean _rollBackSupported;
    private String _fieldPermissionKey;
    private boolean _operationHistorySupported;
}
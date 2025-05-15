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
 * This class is a wrapper for {@link OperationsEvent}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see OperationsEvent
 * @generated
 */
public class OperationsEventWrapper extends BaseModelWrapper<OperationsEvent> implements ModelWrapper<OperationsEvent>, OperationsEvent
{

    public OperationsEventWrapper(OperationsEvent operationsEvent)
    {
        super(operationsEvent);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("operationsEventIndex", getOperationsEventIndex());
        attributes.put("commandName", getCommandName());
        attributes.put("displayEventName", getDisplayEventName());
        attributes.put("fieldsUpdated", getFieldsUpdated());
        attributes.put("entityClass", getEntityClass());
        attributes.put("isCommentable", isIsCommentable());
        attributes.put("relative", isRelative());
        attributes.put("rolesLimit", getRolesLimit());
        attributes.put("rollBackSupported", isRollBackSupported());
        attributes.put("fieldPermissionKey", getFieldPermissionKey());
        attributes.put("operationHistorySupported", isOperationHistorySupported());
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
        Long operationsEventIndex = (Long) attributes.get("operationsEventIndex");
        if (operationsEventIndex != null)
        {
            setOperationsEventIndex(operationsEventIndex);
        }
        String commandName = (String) attributes.get("commandName");
        if (commandName != null)
        {
            setCommandName(commandName);
        }
        String displayEventName = (String) attributes.get("displayEventName");
        if (displayEventName != null)
        {
            setDisplayEventName(displayEventName);
        }
        String fieldsUpdated = (String) attributes.get("fieldsUpdated");
        if (fieldsUpdated != null)
        {
            setFieldsUpdated(fieldsUpdated);
        }
        String entityClass = (String) attributes.get("entityClass");
        if (entityClass != null)
        {
            setEntityClass(entityClass);
        }
        Boolean isCommentable = (Boolean) attributes.get("isCommentable");
        if (isCommentable != null)
        {
            setIsCommentable(isCommentable);
        }
        Boolean relative = (Boolean) attributes.get("relative");
        if (relative != null)
        {
            setRelative(relative);
        }
        String rolesLimit = (String) attributes.get("rolesLimit");
        if (rolesLimit != null)
        {
            setRolesLimit(rolesLimit);
        }
        Boolean rollBackSupported = (Boolean) attributes.get("rollBackSupported");
        if (rollBackSupported != null)
        {
            setRollBackSupported(rollBackSupported);
        }
        String fieldPermissionKey = (String) attributes.get("fieldPermissionKey");
        if (fieldPermissionKey != null)
        {
            setFieldPermissionKey(fieldPermissionKey);
        }
        Boolean operationHistorySupported = (Boolean) attributes.get("operationHistorySupported");
        if (operationHistorySupported != null)
        {
            setOperationHistorySupported(operationHistorySupported);
        }
    }


    /**
     * Returns the command name of this operations event.
     *
     * @return the command name of this operations event
     */
    @Override
    public String getCommandName()
    {
        return model.getCommandName();
    }


    /**
     * Returns the company ID of this operations event.
     *
     * @return the company ID of this operations event
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the display event name of this operations event.
     *
     * @return the display event name of this operations event
     */
    @Override
    public String getDisplayEventName()
    {
        return model.getDisplayEventName();
    }


    /**
     * Returns the entity class of this operations event.
     *
     * @return the entity class of this operations event
     */
    @Override
    public String getEntityClass()
    {
        return model.getEntityClass();
    }


    /**
     * Returns the field permission key of this operations event.
     *
     * @return the field permission key of this operations event
     */
    @Override
    public String getFieldPermissionKey()
    {
        return model.getFieldPermissionKey();
    }


    /**
     * Returns the fields updated of this operations event.
     *
     * @return the fields updated of this operations event
     */
    @Override
    public String getFieldsUpdated()
    {
        return model.getFieldsUpdated();
    }


    /**
     * Returns the is commentable of this operations event.
     *
     * @return the is commentable of this operations event
     */
    @Override
    public boolean getIsCommentable()
    {
        return model.getIsCommentable();
    }


    /**
     * Returns the operation history supported of this operations event.
     *
     * @return the operation history supported of this operations event
     */
    @Override
    public boolean getOperationHistorySupported()
    {
        return model.getOperationHistorySupported();
    }


    /**
     * Returns the operations event index of this operations event.
     *
     * @return the operations event index of this operations event
     */
    @Override
    public long getOperationsEventIndex()
    {
        return model.getOperationsEventIndex();
    }


    /**
     * Returns the primary key of this operations event.
     *
     * @return the primary key of this operations event
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the relative of this operations event.
     *
     * @return the relative of this operations event
     */
    @Override
    public boolean getRelative()
    {
        return model.getRelative();
    }


    /**
     * Returns the roles limit of this operations event.
     *
     * @return the roles limit of this operations event
     */
    @Override
    public String getRolesLimit()
    {
        return model.getRolesLimit();
    }


    /**
     * Returns the roll back supported of this operations event.
     *
     * @return the roll back supported of this operations event
     */
    @Override
    public boolean getRollBackSupported()
    {
        return model.getRollBackSupported();
    }


    /**
     * Returns <code>true</code> if this operations event is is commentable.
     *
     * @return <code>true</code> if this operations event is is commentable;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isIsCommentable()
    {
        return model.isIsCommentable();
    }


    /**
     * Returns <code>true</code> if this operations event is operation history supported.
     *
     * @return <code>true</code> if this operations event is operation history supported;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isOperationHistorySupported()
    {
        return model.isOperationHistorySupported();
    }


    /**
     * Returns <code>true</code> if this operations event is relative.
     *
     * @return <code>true</code> if this operations event is relative; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isRelative()
    {
        return model.isRelative();
    }


    /**
     * Returns <code>true</code> if this operations event is roll back supported.
     *
     * @return <code>true</code> if this operations event is roll back supported;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isRollBackSupported()
    {
        return model.isRollBackSupported();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the command name of this operations event.
     *
     * @param commandName the command name of this operations event
     */
    @Override
    public void setCommandName(String commandName)
    {
        model.setCommandName(commandName);
    }


    /**
     * Sets the company ID of this operations event.
     *
     * @param companyId the company ID of this operations event
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the display event name of this operations event.
     *
     * @param displayEventName the display event name of this operations event
     */
    @Override
    public void setDisplayEventName(String displayEventName)
    {
        model.setDisplayEventName(displayEventName);
    }


    /**
     * Sets the entity class of this operations event.
     *
     * @param entityClass the entity class of this operations event
     */
    @Override
    public void setEntityClass(String entityClass)
    {
        model.setEntityClass(entityClass);
    }


    /**
     * Sets the field permission key of this operations event.
     *
     * @param fieldPermissionKey the field permission key of this operations event
     */
    @Override
    public void setFieldPermissionKey(String fieldPermissionKey)
    {
        model.setFieldPermissionKey(fieldPermissionKey);
    }


    /**
     * Sets the fields updated of this operations event.
     *
     * @param fieldsUpdated the fields updated of this operations event
     */
    @Override
    public void setFieldsUpdated(String fieldsUpdated)
    {
        model.setFieldsUpdated(fieldsUpdated);
    }


    /**
     * Sets whether this operations event is is commentable.
     *
     * @param isCommentable the is commentable of this operations event
     */
    @Override
    public void setIsCommentable(boolean isCommentable)
    {
        model.setIsCommentable(isCommentable);
    }


    /**
     * Sets whether this operations event is operation history supported.
     *
     * @param operationHistorySupported the operation history supported of this operations
     *            event
     */
    @Override
    public void setOperationHistorySupported(boolean operationHistorySupported)
    {
        model.setOperationHistorySupported(operationHistorySupported);
    }


    /**
     * Sets the operations event index of this operations event.
     *
     * @param operationsEventIndex the operations event index of this operations event
     */
    @Override
    public void setOperationsEventIndex(long operationsEventIndex)
    {
        model.setOperationsEventIndex(operationsEventIndex);
    }


    /**
     * Sets the primary key of this operations event.
     *
     * @param primaryKey the primary key of this operations event
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets whether this operations event is relative.
     *
     * @param relative the relative of this operations event
     */
    @Override
    public void setRelative(boolean relative)
    {
        model.setRelative(relative);
    }


    /**
     * Sets the roles limit of this operations event.
     *
     * @param rolesLimit the roles limit of this operations event
     */
    @Override
    public void setRolesLimit(String rolesLimit)
    {
        model.setRolesLimit(rolesLimit);
    }


    /**
     * Sets whether this operations event is roll back supported.
     *
     * @param rollBackSupported the roll back supported of this operations event
     */
    @Override
    public void setRollBackSupported(boolean rollBackSupported)
    {
        model.setRollBackSupported(rollBackSupported);
    }


    @Override
    protected OperationsEventWrapper wrap(OperationsEvent operationsEvent)
    {
        return new OperationsEventWrapper(operationsEvent);
    }
}
/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.helper;

import com.liferay.portal.kernel.model.User;


/**
 * The class CRUDOperationVO sets and returns the unique check values..
 */
public class CRUDOperationVO
{

    /** The unique check columns. */
    private String uniqueCheckColumns;
    /** The primary check columns. */
    private String primaryCheckColumns;
    /** The entity. */
    private Class<?> entity;
    /** The operation code. */
    private String operationCode;
    /** The user. */
    private User user;
    /** The operation command. */
    private String operationCommand;
    /** The entity impl object. */
    private Object entityImplObject;
    /** The composite unique Columns. */
    private String compositeUniqueCheckColumns;


    /**
     * Returns the unique check column.
     * 
     * @return the unique check columns
     */
    public String getUniqueCheckColumns()
    {
        return uniqueCheckColumns;
    }


    /**
     * Sets the unique check column.
     * 
     * @param uniqueCheckColumns the new unique check columns
     */
    public void setUniqueCheckColumns(String uniqueCheckColumns)
    {
        this.uniqueCheckColumns = uniqueCheckColumns;
    }


    /**
     * Returns the primary check column.
     * 
     * @return the primary check columns
     */
    public String getPrimaryCheckColumns()
    {
        return primaryCheckColumns;
    }


    /**
     * Sets the primary check column.
     * 
     * @param primaryCheckColumns the new primary check columns
     */
    public void setPrimaryCheckColumns(String primaryCheckColumns)
    {
        this.primaryCheckColumns = primaryCheckColumns;
    }


    /**
     * Returns the entity.
     * 
     * @return the entity
     */
    public Class<?> getEntity()
    {
        return entity;
    }


    /**
     * Sets the entity.
     * 
     * @param entity the new entity
     */
    public void setEntity(Class<?> entity)
    {
        this.entity = entity;
    }


    /**
     * Returns the operation code.
     * 
     * @return the operation code
     */
    public String getOperationCode()
    {
        return operationCode;
    }


    /**
     * Sets the operation code.
     * 
     * @param operationCode the new operation code
     */
    public void setOperationCode(String operationCode)
    {
        this.operationCode = operationCode;
    }


    /**
     * Returns the user.
     * 
     * @return the user
     */
    public User getUser()
    {
        return user;
    }


    /**
     * Sets the user.
     * 
     * @param user the new user
     */
    public void setUser(User user)
    {
        this.user = user;
    }


    /**
     * Returns the operation command.
     * 
     * @return the operation command
     */
    public String getOperationCommand()
    {
        return operationCommand;
    }


    /**
     * Sets the operation command.
     * 
     * @param operationCommand the new operation command
     */
    public void setOperationCommand(String operationCommand)
    {
        this.operationCommand = operationCommand;
    }


    /**
     * Returns the entity impl object.
     * 
     * @return the entity impl object
     */
    public Object getEntityImplObject()
    {
        return entityImplObject;
    }


    /**
     * Sets the entity impl object.
     * 
     * @param entityImplObject the new entity impl object
     */
    public void setEntityImplObject(Object entityImplObject)
    {
        this.entityImplObject = entityImplObject;
    }


    public String getCompositeUniqueCheckColumns()
    {
        return compositeUniqueCheckColumns;
    }


    public void setCompositeUniqueCheckColumns(String compositeUniqueCheckColumns)
    {
        this.compositeUniqueCheckColumns = compositeUniqueCheckColumns;
    }
}

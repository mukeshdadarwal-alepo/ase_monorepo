package com.alepo.se.workflow.helper;

import com.liferay.portal.kernel.model.User;


/**
 * The CRUDOperationVO class is a value object that encapsulates the details necessary for
 * performing CRUD operations on a specific entity.
 *
 * This class holds the information about the entity class type, primary and unique check
 * columns, which are essential for executing create, read, update, and delete operations
 * while ensuring data integrity.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class CRUDOperationVO
{

    private String uniqueCheckColumns;
    private String primaryCheckColumns;
    private Class<?> entity;
    private String operationCode;
    private User user;
    private String operationCommand;
    private Object entityImplObject;
    private String compositeUniqueCheckColumns;


    /**
     * Retrieves the unique check columns set for the CRUD operation. These columns are
     * used to ensure that the data maintains uniqueness according to the specified
     * constraints.
     *
     * @return A string representing the unique constraint columns, comma-separated if
     *         multiple.
     *
     * @AIGeneratedComment.
     */
    public String getUniqueCheckColumns()
    {
        return uniqueCheckColumns;
    }


    /**
     * Sets the unique check columns for the CRUD operation. These columns are used to
     * enforce uniqueness constraints when executing the operation.
     *
     * @param uniqueCheckColumns A comma-separated string representing the unique
     *            constraint columns.
     *
     * @AIGeneratedComment.
     */
    public void setUniqueCheckColumns(String uniqueCheckColumns)
    {
        this.uniqueCheckColumns = uniqueCheckColumns;
    }


    /**
     * Retrieves the primary check columns set for the CRUD operation. These columns are
     * used to identify the primary key constraints on the entity.
     *
     * @return A string representing the primary key columns, comma-separated if multiple.
     *
     * @AIGeneratedComment.
     */
    public String getPrimaryCheckColumns()
    {
        return primaryCheckColumns;
    }


    /**
     * Sets the primary check columns for the CRUD operation. These columns are used to
     * perform primary key constraint checks when executing the operation.
     *
     * @param primaryCheckColumns A comma-separated string representing the primary key
     *            columns.
     *
     * @AIGeneratedComment.
     */
    public void setPrimaryCheckColumns(String primaryCheckColumns)
    {
        this.primaryCheckColumns = primaryCheckColumns;
    }


    public Class<?> getEntity()
    {
        return entity;
    }


    /**
     * Sets the entity class type for the CRUD operation. This class type is used to
     * identify the entity on which CRUD operations are to be performed.
     *
     * @param entity The class type of the entity.
     *
     * @AIGeneratedComment.
     */
    public void setEntity(Class<?> entity)
    {
        this.entity = entity;
    }


    /**
     * Retrieves the operation code for the current transaction. The returned code is used
     * to identify the type of operation being performed and can be used for logging,
     * auditing, or workflow control.
     * 
     * @return The operation code for the current transaction.
     *
     * @AIGeneratedComment.
     */
    public String getOperationCode()
    {
        return operationCode;
    }


    /**
     * Sets the operation code for the current transaction. This code is used to identify
     * the type of operation being performed, which can be used for logging, auditing, or
     * workflow control.
     * 
     * @param operationCode The code that identifies the type of operation.
     *
     * @AIGeneratedComment.
     */
    public void setOperationCode(String operationCode)
    {
        this.operationCode = operationCode;
    }


    /**
     * Retrieves the user context for the current operation. The returned user context is
     * used for auditing and authorization purposes, to confirm the identity of the user
     * performing the operation.
     * 
     * @return The user context for the current operation.
     *
     * @AIGeneratedComment.
     */
    public User getUser()
    {
        return user;
    }


    /**
     * Sets the user context for the current operation. This user context is used for
     * auditing and authorization purposes, to ensure that the current operation is
     * performed by an authorized user.
     * 
     * @param user The user to set as the context for the current operation.
     *
     * @AIGeneratedComment.
     */
    public void setUser(User user)
    {
        this.user = user;
    }


    /**
     * Retrieves the operation command for the current process. The returned command
     * dictates the specific operation that should be executed, and is often used in the
     * context of CRUD operations.
     * 
     * @return The operation command.
     *
     * @AIGeneratedComment.
     */
    public String getOperationCommand()
    {
        return operationCommand;
    }


    /**
     * Sets the operation command for the current process. This command dictates the
     * specific operation that should be executed, often used in context of CRUD
     * operations.
     * 
     * @param operationCommand The command that specifies the operation to be performed.
     *
     * @AIGeneratedComment.
     */
    public void setOperationCommand(String operationCommand)
    {
        this.operationCommand = operationCommand;
    }


    /**
     * Retrieves the implementation object of the current entity. The returned object
     * contains the actual implementation details of an entity, which may include various
     * configuration settings or state information.
     * 
     * @return The entity implementation object.
     *
     * @AIGeneratedComment.
     */
    public Object getEntityImplObject()
    {
        return entityImplObject;
    }


    /**
     * Sets the implementation object for the current entity. This object represents the
     * actual implementation details of an entity, which might include various
     * configuration settings or state information.
     * 
     * @param entityImplObject The entity implementation object to set.
     *
     * @AIGeneratedComment.
     */
    public void setEntityImplObject(Object entityImplObject)
    {
        this.entityImplObject = entityImplObject;
    }


    /**
     * Retrieves the composite unique check columns for a database entity. The returned
     * string contains the columns that are used to ensure the uniqueness of records in a
     * composite manner.
     * 
     * @return A string representing the composite unique check columns.
     *
     * @AIGeneratedComment.
     */
    public String getCompositeUniqueCheckColumns()
    {
        return compositeUniqueCheckColumns;
    }


    /**
     * Sets the composite unique check columns for a database entity. This string
     * represents the columns that are used to ensure the uniqueness of records in a
     * composite manner.
     * 
     * @param compositeUniqueCheckColumns A string representing the columns to be checked
     *            for composite uniqueness.
     *
     * @AIGeneratedComment.
     */
    public void setCompositeUniqueCheckColumns(String compositeUniqueCheckColumns)
    {
        this.compositeUniqueCheckColumns = compositeUniqueCheckColumns;
    }
}

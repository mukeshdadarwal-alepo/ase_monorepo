package com.alepo.se.administrator.portlet.helper.audit;

import java.io.Serializable;


/**
 * Represents a Value Object for an audit trail entry in the system.
 *
 * This class encapsulates the data related to an audit event, such as the time the event
 * occurred and a unique identifier for the audit log entry. It is designed to be
 * serializable so that it can be easily transmitted or stored. The class provides getters
 * and setters for accessing and modifying the audit trail data.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class AuditTrailVO implements Serializable
{

    private static final long serialVersionUID = 1L;
    private String auditLogIndex;
    private String auditTime;
    private String userId;
    private String action;
    private String tableName;
    private String recordId;
    private String ipAddress;


    /**
     * Retrieves the audit log index for the audit trail entry.
     *
     * This method returns the unique identifier assigned to the audit trail entry, which
     * is used for indexing and retrieval purposes. The returned value should match the
     * value set by setAuditLogIndex.
     *
     * @return The unique identifier for the audit trail entry, or null if not set.
     *
     * @AIGeneratedComment.
     */
    public String getAuditLogIndex()
    {
        return auditLogIndex;
    }


    /**
     * Sets the audit log index for the audit trail entry.
     *
     * This method assigns a unique identifier to the audit trail entry, which can be used
     * for indexing and retrieval purposes. The auditLogIndex should be a unique value
     * that can be used to reference the specific audit event.
     *
     * @param auditLogIndex The unique identifier for the audit trail entry.
     *
     * @AIGeneratedComment.
     */
    public void setAuditLogIndex(String auditLogIndex)
    {
        this.auditLogIndex = auditLogIndex;
    }


    /**
     * Retrieves the audit time for the audit trail entry.
     *
     * This method returns the time that the audit event occurred. The time is typically
     * represented in ISO 8601 format.
     *
     * @return The timestamp of the audit event, or null if not set.
     *
     * @AIGeneratedComment.
     */
    public String getAuditTime()
    {
        return auditTime;
    }


    /**
     * Sets the audit time for the audit trail entry.
     *
     * This method updates the time when the audit event occurred. The auditTime parameter
     * should be in a format that can be understood by the system, typically ISO 8601
     * format.
     *
     * @param auditTime The timestamp of the audit event in ISO 8601 format.
     *
     * @AIGeneratedComment.
     */
    public void setAuditTime(String auditTime)
    {
        this.auditTime = auditTime;
    }


    /**
     * Retrieves the user identifier of the individual who performed an action.
     *
     * This method returns the unique user ID associated with the action recorded in the
     * system. It is used for identification and tracking of user activities in audit
     * logs.
     *
     * @return The unique identifier of the user.
     *
     * @AIGeneratedComment.
     */
    public String getUserId()
    {
        return userId;
    }


    /**
     * Sets the user identifier for the individual who performed an action.
     *
     * This method assigns the unique user ID to the record, indicating which user carried
     * out a particular action. It is an important aspect of user tracking and audit
     * trails within a system.
     *
     * @param userId The unique identifier of the user.
     *
     * @AIGeneratedComment.
     */
    public void setUserId(String userId)
    {
        this.userId = userId;
    }


    /**
     * Retrieves the action performed by the user.
     *
     * This method returns the description of the user's action on a record. It is
     * essential for audit logs to track the activities and operations performed by users
     * within a system.
     *
     * @return A string representing the user's action.
     *
     * @AIGeneratedComment.
     */
    public String getAction()
    {
        return action;
    }


    /**
     * Records the action performed by the user.
     *
     * This method is used to set the description of the action that was taken by the user
     * on a record. It is a critical component of audit trails, helping to ensure
     * accountability and traceability of actions within a system.
     *
     * @param action A string representing the action taken by the user.
     *
     * @AIGeneratedComment.
     */
    public void setAction(String action)
    {
        this.action = action;
    }


    /**
     * Retrieves the name of the database table associated with the record.
     *
     * This method returns the name of the table related to the record. It is used to
     * identify which database table was involved in a transaction or action for auditing
     * purposes.
     *
     * @return The name of the database table.
     *
     * @AIGeneratedComment.
     */
    public String getTableName()
    {
        return tableName;
    }


    /**
     * Sets the name of the database table associated with the record.
     *
     * This method updates the record with the name of the table in which the action took
     * place. This is particularly useful for audit logs where it is necessary to know
     * which table was affected by an operation.
     *
     * @param tableName The name of the database table.
     *
     * @AIGeneratedComment.
     */
    public void setTableName(String tableName)
    {
        this.tableName = tableName;
    }


    /**
     * Obtains the unique identifier of the record.
     *
     * This method returns the unique ID associated with a record. It is typically used to
     * retrieve or reference specific records in a database or system.
     *
     * @return The unique identifier for the record.
     *
     * @AIGeneratedComment.
     */
    public String getRecordId()
    {
        return recordId;
    }


    /**
     * Assigns a unique identifier to the record.
     *
     * This method sets the unique ID for the record that is being created or modified.
     * The record ID is crucial for tracking individual records in a database or system.
     *
     * @param recordId The unique identifier for the record.
     *
     * @AIGeneratedComment.
     */
    public void setRecordId(String recordId)
    {
        this.recordId = recordId;
    }


    /**
     * Retrieves the IP address associated with the user who performed an action.
     *
     * This method returns the IP address that was recorded when the user performed a
     * certain action. It is often used in the context of audit logs and security
     * monitoring.
     *
     * @return The IP address of the user.
     *
     * @AIGeneratedComment.
     */
    public String getIpAddress()
    {
        return ipAddress;
    }


    /**
     * Sets the IP address of the user who performed an action.
     *
     * This method updates the record with the IP address from which the user accessed the
     * system when performing an action. Typically used for audit trails and security
     * logging.
     *
     * @param ipAddress The IP address of the user.
     *
     * @AIGeneratedComment.
     */
    public void setIpAddress(String ipAddress)
    {
        this.ipAddress = ipAddress;
    }
}

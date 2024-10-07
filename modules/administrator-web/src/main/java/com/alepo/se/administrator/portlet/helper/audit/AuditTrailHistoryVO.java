package com.alepo.se.administrator.portlet.helper.audit;

import java.io.Serializable;


/**
 * Represents a value object for audit trail history.
 *
 * This class is a serializable object that encapsulates the data representing a single
 * entry in the audit trail history. It is typically used to transfer audit data between
 * layers, such as from the data access layer to the presentation layer, and vice versa.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class AuditTrailHistoryVO implements Serializable
{

    private static final long serialVersionUID = 1L;
    private String auditLogIndex;
    private String action;
    private String userId;
    private String auditLogTime;
    private String ipAddress;


    /**
     * Retrieves the index name for the audit log entries from the system's configuration.
     * This index is used to organize and retrieve audit logs in an efficient manner.
     *
     * @return The audit log index name as configured in the system settings.
     *
     * @AIGeneratedComment.
     */
    public String getAuditLogIndex()
    {
        return auditLogIndex;
    }


    /**
     * Sets the index of the audit log entry. This index is typically a unique identifier
     * for the record in the audit trail.
     *
     * @param auditLogIndex The index to set for the audit trail record.
     *
     * @AIGeneratedComment.
     */
    public void setAuditLogIndex(String auditLogIndex)
    {
        this.auditLogIndex = auditLogIndex;
    }


    /**
     * Retrieves the action description from the audit trail entry.
     *
     * @return The description of the audited action.
     *
     * @AIGeneratedComment.
     */
    public String getAction()
    {
        return action;
    }


    /**
     * Sets the action description of the audited event.
     *
     * @param action The description of the action to set in the audit trail record.
     *
     * @AIGeneratedComment.
     */
    public void setAction(String action)
    {
        this.action = action;
    }


    /**
     * Retrieves the user ID from the audit trail entry.
     *
     * @return The user ID of the user who performed the audited action.
     *
     * @AIGeneratedComment.
     */
    public String getUserId()
    {
        return userId;
    }


    /**
     * Sets the user ID of the user who performed the audited action.
     *
     * @param userId The user ID to set in the audit trail record.
     *
     * @AIGeneratedComment.
     */
    public void setUserId(String userId)
    {
        this.userId = userId;
    }


    /**
     * Retrieves the timestamp from the audit trail entry.
     *
     * @return The timestamp of when the audited action was performed.
     *
     * @AIGeneratedComment.
     */
    public String getAuditLogTime()
    {
        return auditLogTime;
    }


    /**
     * Sets the timestamp for when the audited action was performed.
     *
     * @param auditLogTime The timestamp to set in the audit trail record.
     *
     * @AIGeneratedComment.
     */
    public void setAuditLogTime(String auditLogTime)
    {
        this.auditLogTime = auditLogTime;
    }


    /**
     * Retrieves the IP address associated with the audit trail entry.
     *
     * @return The IP address of the user who performed the audited action.
     *
     * @AIGeneratedComment.
     */
    public String getIpAddress()
    {
        return ipAddress;
    }


    /**
     * Sets the IP address of the user who performed the audited action.
     *
     * @param ipAddress The IP address to set in the audit trail record.
     *
     * @AIGeneratedComment.
     */
    public void setIpAddress(String ipAddress)
    {
        this.ipAddress = ipAddress;
    }


    /**
     * Creates a new instance of AuditTrailHistoryVO. This method is typically used to
     * create a blank object that will be populated later.
     *
     * @return A new instance of AuditTrailHistoryVO.
     *
     * @AIGeneratedComment.
     */
    public static AuditTrailHistoryVO createObject()
    {
        return new AuditTrailHistoryVO();
    }
}

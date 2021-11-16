/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.handler.listener.impl.audit;

import java.io.Serializable;


// TODO: Auto-generated Javadoc
/**
 * The class AuditTrailVO lists the audit trail changes, capturing the entire audit trail information on each update.
 */
public class AuditTrailVO implements Serializable
{

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;
    
    /** The audit log index. */
    private String auditLogIndex;
    
    /** The audit time. */
    private String auditTime;
    
    /** The user id. */
    private String userId;
    
    /** The action. */
    private String action;
    
    /** The table name. */
    private String tableName;
    
    /** The record id. */
    private String recordId;
    
    /** The ip address. */
    private String ipAddress;


    /**
     * Returns the audit log index.
     *
     * @return the audit log index
     */
    public String getAuditLogIndex()
    {
        return auditLogIndex;
    }


    /**
     * Sets the audit log index.
     *
     * @param auditLogIndex the new audit log index
     */
    public void setAuditLogIndex(String auditLogIndex)
    {
        this.auditLogIndex = auditLogIndex;
    }


    /**
     * Returns the audit time.
     *
     * @return the audit time
     */
    public String getAuditTime()
    {
        return auditTime;
    }


    /**
     * Sets the audit time.
     *
     * @param auditTime the new audit time
     */
    public void setAuditTime(String auditTime)
    {
        this.auditTime = auditTime;
    }


    /**
     * Returns the user id.
     *
     * @return the user id
     */
    public String getUserId()
    {
        return userId;
    }


    /**
     * Sets the user id.
     *
     * @param userId the new user id
     */
    public void setUserId(String userId)
    {
        this.userId = userId;
    }


    /**
     * Returns the action.
     *
     * @return the action
     */
    public String getAction()
    {
        return action;
    }


    /**
     * Sets the action.
     *
     * @param action the new action
     */
    public void setAction(String action)
    {
        this.action = action;
    }


    /**
     * Returns the table name.
     *
     * @return the table name
     */
    public String getTableName()
    {
        return tableName;
    }


    /**
     * Sets the table name.
     *
     * @param tableName the new table name
     */
    public void setTableName(String tableName)
    {
        this.tableName = tableName;
    }


    /**
     * Returns the record id.
     *
     * @return the record id
     */
    public String getRecordId()
    {
        return recordId;
    }


    /**
     * Sets the record id.
     *
     * @param recordId the new record id
     */
    public void setRecordId(String recordId)
    {
        this.recordId = recordId;
    }


    /**
     * Returns the ip address.
     *
     * @return the ip address
     */
    public String getIpAddress()
    {
        return ipAddress;
    }


    /**
     * Sets the ip address.
     *
     * @param ipAddress the new ip address
     */
    public void setIpAddress(String ipAddress)
    {
        this.ipAddress = ipAddress;
    }
}

/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.handler.listener.impl.audit;

import java.io.Serializable;


// TODO: Auto-generated Javadoc
/**
 * The class AuditTrailHistoryVO lists the audit trail history information on every submission.
 */
public class AuditTrailHistoryVO implements Serializable
{

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;
    /** The audit log index. */
    private String auditLogIndex;
    /** The action. */
    private String action;
    /** The user id. */
    private String userId;
    /** The audit log time. */
    private String auditLogTime;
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
     * Returns the audit log time.
     * 
     * @return the audit log time
     */
    public String getAuditLogTime()
    {
        return auditLogTime;
    }


    /**
     * Sets the audit log time.
     * 
     * @param auditLogTime the new audit log time
     */
    public void setAuditLogTime(String auditLogTime)
    {
        this.auditLogTime = auditLogTime;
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


    /**
     * Creates the object.
     *
     * @return the audit trail history vo
     */
    public static AuditTrailHistoryVO createObject()
    {
        // TODO Auto-generated method stub
        return new AuditTrailHistoryVO();
    }
}

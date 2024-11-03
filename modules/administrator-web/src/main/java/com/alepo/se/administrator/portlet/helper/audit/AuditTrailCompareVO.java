package com.alepo.se.administrator.portlet.helper.audit;

import java.io.Serializable;


/**
 * The AuditTrailCompareVO class is a value object that represents the audit trail of an
 * operation. It encapsulates the details of an audit trail record such as the operation
 * name, the user who performed it, and the time the action was taken. This class
 * implements Serializable to allow audit trail records to be easily transmitted or
 * stored.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class AuditTrailCompareVO implements Serializable
{

    private static final long serialVersionUID = 1L;
    private String operationName;
    private String performedBy;
    private String actionTime;


    /**
     * Retrieves the name of the operation that was performed from the audit trail. This
     * can be used to identify the type of action that was taken.
     *
     * @return The name of the operation performed.
     *
     * @AIGeneratedComment.
     */
    public String getOperationName()
    {
        return operationName;
    }


    /**
     * Sets the name of the operation that was performed in the audit trail. This is used
     * to describe the action that took place.
     *
     * @param operationName The name of the operation performed.
     *
     * @AIGeneratedComment.
     */
    public void setOperationName(String operationName)
    {
        this.operationName = operationName;
    }


    /**
     * Retrieves the identifier of the user who performed the action in the audit trail.
     * This can be used for accountability and tracking purposes.
     *
     * @return The identifier of the user who performed the action.
     *
     * @AIGeneratedComment.
     */
    public String getPerformedBy()
    {
        return performedBy;
    }


    /**
     * Sets the identifier of the user who performed the action in the audit trail. This
     * is used to track which user made changes or performed an operation.
     *
     * @param performedBy The identifier of the user who performed the action.
     *
     * @AIGeneratedComment.
     */
    public void setPerformedBy(String performedBy)
    {
        this.performedBy = performedBy;
    }


    /**
     * Retrieves the action time from the audit trail record. The action time is the
     * timestamp when the action was performed.
     *
     * @return The action time of the audit trail record as a String.
     *
     * @AIGeneratedComment.
     */
    public String getActionTime()
    {
        return actionTime;
    }


    /**
     * Sets the action time for the audit trail record. The action time is the timestamp
     * when the action occurred.
     *
     * @param actionTime The timestamp of the action in String format.
     *
     * @AIGeneratedComment.
     */
    public void setActionTime(String actionTime)
    {
        this.actionTime = actionTime;
    }
}

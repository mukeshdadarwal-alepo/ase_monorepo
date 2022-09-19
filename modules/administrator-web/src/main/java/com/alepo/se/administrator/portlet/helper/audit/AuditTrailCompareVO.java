/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.portlet.helper.audit;

import java.io.Serializable;


/**
 * The class AuditTrailCompareVO compares the audit trial to view the operation name and
 * action time details of every submission.
 */
public class AuditTrailCompareVO implements Serializable
{

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;
    /** The operation name. */
    private String operationName;
    /** The performed by. */
    private String performedBy;
    /** The action time. */
    private String actionTime;


    /**
     * Returns the operation name.
     *
     * @return the operation name
     */
    public String getOperationName()
    {
        return operationName;
    }


    /**
     * Sets the operation name.
     *
     * @param operationName the new operation name
     */
    public void setOperationName(String operationName)
    {
        this.operationName = operationName;
    }


    /**
     * Returns the performed by.
     *
     * @return the performed by
     */
    public String getPerformedBy()
    {
        return performedBy;
    }


    /**
     * Sets the performed by.
     *
     * @param performedBy the new performed by
     */
    public void setPerformedBy(String performedBy)
    {
        this.performedBy = performedBy;
    }


    /**
     * Returns the action time.
     *
     * @return the action time
     */
    public String getActionTime()
    {
        return actionTime;
    }


    /**
     * Sets the action time.
     *
     * @param actionTime the new action time
     */
    public void setActionTime(String actionTime)
    {
        this.actionTime = actionTime;
    }
}

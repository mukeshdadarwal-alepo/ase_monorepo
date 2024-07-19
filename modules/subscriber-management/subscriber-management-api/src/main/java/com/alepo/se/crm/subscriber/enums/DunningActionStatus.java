package com.alepo.se.crm.subscriber.enums;

/**
 * The DunningActionStatus enum defines the possible statuses for actions taken during the
 * dunning process. This enumeration provides a set of constant values that represent the
 * different states that a dunning action can be in, such as 'PENDING', 'COMPLETED', or
 * 'FAILED'. These statuses are used to track and manage the lifecycle of dunning actions
 * within a financial system.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public enum DunningActionStatus {
    RESUMEDUNNING(0), REMOVEDUNNING(1), REVOKEDUNNING(2), SUSPENDDUNNING(3), REVOKESUSNPENDDUNNING(4);

    DunningActionStatus(int state)
    {
        this.state = state;
    }


    public Integer getIntValue()
    {
        return this.state;
    }

    int state;
}

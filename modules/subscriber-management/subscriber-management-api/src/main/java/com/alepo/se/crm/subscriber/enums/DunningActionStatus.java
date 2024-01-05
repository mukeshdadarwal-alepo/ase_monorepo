package com.alepo.se.crm.subscriber.enums;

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

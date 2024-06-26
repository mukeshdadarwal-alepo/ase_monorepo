package com.alepo.se.crm.subscriber.enums;

/**
 * The SubscriberState enum defines the possible states of a subscriber within a
 * telecommunications system. It includes states such as ACTIVE, INACTIVE, SUSPENDED, and
 * TERMINATED to represent the lifecycle of a subscriber's account. This enumeration is
 * used throughout the system to manage subscriber records, service provisioning, and to
 * apply business logic based on the subscriber's state.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public enum SubscriberState {
    UNAPPROVED(0), NOT_STARTED(0), SUSPENDED(0), BLOCKED(6), EXPIRED(0), FINALIZED(5), INACTIVE(0), ACTIVE(0), EXTENDED1(0), EXTENDED2(0), EXTENDED3(
            0), EXTENDED4(0), EXTENDED5(0), PAYMENTPENDING(7), FREEZE(8), DUNNING(9);

    public Integer getIntValue()
    {
        return _val;
    }


    SubscriberState()
    {
    }


    SubscriberState(int _val)
    {
        this._val = _val;
    }

    private Integer _val;
}

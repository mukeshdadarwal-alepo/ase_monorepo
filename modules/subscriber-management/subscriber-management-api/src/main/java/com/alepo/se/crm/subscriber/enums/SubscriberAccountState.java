package com.alepo.se.crm.subscriber.enums;

/**
 * The SubscriberAccountState enum defines the possible states of a subscriber's account,
 * such as active, suspended, or terminated. This enumeration is used throughout the
 * system to manage subscriber account lifecycles and enforce business rules based on the
 * account state.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public enum SubscriberAccountState {
    UNAPPROVED(10), NOT_STARTED(11), SUSPENDED(0), BLOCKED(6), EXPIRED(0), FINALIZED(5), INACTIVE(0), ACTIVE(0), PAYMENTPENDING(7), FREEZE(
            8), DUNNING(9);

    public Integer getIntValue()
    {
        return _val;
    }


    SubscriberAccountState()
    {
    }


    SubscriberAccountState(int _val)
    {
        this._val = _val;
    }

    private Integer _val;
}

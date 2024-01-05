package com.alepo.se.crm.subscriber.enums;

public enum SubscriberAccountState {
    /** The unapproved. */
    UNAPPROVED(10),
    /** The not started. */
    NOT_STARTED(11),
    /** The suspended. */
    SUSPENDED(0),
    /** The blocked. */
    BLOCKED(6),
    /** The expired. */
    EXPIRED(0),
    /** The finalized. */
    FINALIZED(5),
    /** The inactive. */
    INACTIVE(0),
    /** The active. */
    ACTIVE(0),
    /** The payment pending */
    PAYMENTPENDING(7),
    /** The Freeze. */
    FREEZE(8),
    /** Customer is in dunning */
    DUNNING(9);

    /**
     * Gets the int value.
     *
     * @return the int value
     */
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

    /** The _val. */
    private Integer _val;
}

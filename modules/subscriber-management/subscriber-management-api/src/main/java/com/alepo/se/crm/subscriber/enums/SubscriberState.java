/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.enums;

/**
 * The Enum SubscriberState.
 */
public enum SubscriberState {
    /** The unapproved. */
    UNAPPROVED(0),
    /** The not started. */
    NOT_STARTED(0),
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
    /** The EXTENDE d1. */
    EXTENDED1(0),
    /** The EXTENDE d2. */
    EXTENDED2(0),
    /** The EXTENDE d3. */
    EXTENDED3(0),
    /** The EXTENDE d4. */
    EXTENDED4(0),
    /** The EXTENDE d5. */
    EXTENDED5(0),
    /** Payment Pending. */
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


    SubscriberState()
    {
    }


    SubscriberState(int _val)
    {
        this._val = _val;
    }

    /** The _val. */
    private Integer _val;
}

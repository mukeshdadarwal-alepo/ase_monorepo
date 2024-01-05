package com.alepo.se.crm.subscriber.enums;

/**
 * @author hussain.rana
 *
 */
public enum RenewalOptions {
    
    AUTO_RENEW_EVERY_CYCLE(1),
    
    RENEW_FOR_RECURRING_CYCLE_MORE_THAN_ONE(2),
    
    EXPIRES_AFTER_N_CYCLE(3),
    
    FIX_VALIDITY(4),
    
    PERPETUAL(5);

    /**
     * Gets the int value.
     *
     * @return the int value
     */
    public int getIntValue()
    {
        return _val;
    }


    RenewalOptions()
    {
    }


    RenewalOptions(int _val)
    {
        this._val = _val;
    }

    /** The _val. */
    private int _val;
}

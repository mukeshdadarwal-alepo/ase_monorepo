package com.alepo.se.crm.subscriber.enums;

/**
 * The RenewalOptions enum defines the set of possible options for renewing a subscription
 * or service. It outlines the renewal policies that can be applied, such as automatic
 * renewal, manual renewal, or renewal with specific conditions. This enumeration is used
 * to facilitate the handling of different renewal strategies within the application's
 * subscription management logic.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public enum RenewalOptions {
    AUTO_RENEW_EVERY_CYCLE(1), RENEW_FOR_RECURRING_CYCLE_MORE_THAN_ONE(2), EXPIRES_AFTER_N_CYCLE(3), FIX_VALIDITY(4), PERPETUAL(5);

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

    private int _val;
}

package com.alepo.se.crm.reseller.constants;

import java.util.HashMap;
import java.util.Map;


/**
 * Defines the possible states for affiliates within a system. This enumeration represents
 * various stages in the lifecycle of an affiliate, such as active, inactive, pending
 * approval, or suspended.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public enum AffiliateState {
    Active(0), Inactive(1), Unapproved(2), Rejected(3);

    private static Map<Integer, AffiliateState> map = new HashMap<>();


    private AffiliateState(int stateVal)
    {
        _val = stateVal;
    }

    static
    {
        for (AffiliateState affiliateState : AffiliateState.values())
        {
            map.put(affiliateState._val, affiliateState);
        }
    }


    public static AffiliateState valueOf(Integer affiliateState)
    {
        return (AffiliateState) map.get(affiliateState);
    }


    public Integer getIntValue()
    {
        return _val;
    }


    public static Map<Integer, AffiliateState> getAffiliateStateMap()
    {
        return map;
    }

    private Integer _val;
}

/*
 * Alepo Copyright
 */
package com.alepo.se.crm.reseller.constants;

import java.util.HashMap;
import java.util.Map;


// TODO: Auto-generated Javadoc
/**
 * The Enum AffiliateState.
 */
public enum AffiliateState {
    
    /** The active. */
    Active(0),
    /** The Inactive. */
    Inactive(1),
    /** The Unapproved. */
    Unapproved(2),
	/** The Rejected. */
    Rejected(3);

    private static Map<Integer, AffiliateState> map = new HashMap<>();


    /**
     * Instantiates a new Affiliate state.
     *
     * @param stateVal the state val
     */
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


    /**
     * Gets the int value.
     *
     * @return the int value
     */
    public Integer getIntValue()
    {
        return _val;
    }
    
    /**
     * Gets the int value.
     *
     * @return the int value
     */
    public  static Map<Integer, AffiliateState> getAffiliateStateMap()
    {
        return map;
    }

    /** The _val. */
    private Integer _val;
}

/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.enums;

import java.util.HashMap;
import java.util.Map;


// TODO: Auto-generated Javadoc
/**
 * The Enum ServiceState.
 */
public enum ServiceState {
    /** The Pending. */
    PENDING(-1),
    /** The active. */
    ACTIVE(0),
    /** The cancel. */
    CANCELLED(2),
    /** The expire. */
    EXPIRED(5),
    /** The suspended. */
    SUSPENDED(6),
    /** The blocked. */
    BLOCKED(7),
    /** The freeze. */
    FREEZE(8),
    /** partial Suspend */
    PARTIAL_SUSPEND(3);

    private static Map<Integer, ServiceState> map = new HashMap<>();


    /**
     * Instantiates a new service state.
     *
     * @param stateVal the state val
     */
    private ServiceState(int stateVal)
    {
        _val = stateVal;
    }

    static
    {
        for (ServiceState serviceState : ServiceState.values())
        {
            map.put(serviceState._val, serviceState);
        }
    }


    public static ServiceState valueOf(Integer serviceState)
    {
        return (ServiceState) map.get(serviceState);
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

    /** The _val. */
    private Integer _val;
}

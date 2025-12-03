package com.alepo.se.crm.subscriber.enums;

import java.util.HashMap;
import java.util.Map;


/**
 * The ServiceState enum defines the possible states (e.g., ACTIVE, INACTIVE, SUSPENDED)
 * that a service can be in throughout its lifecycle. It is used to represent and manage
 * the current operational state of a service within an application or system.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public enum ServiceState {
    PENDING(-1), ACTIVE(0), CANCELLED(2), EXPIRED(5), SUSPENDED(6), BLOCKED(7), FREEZE(8), PARTIAL_SUSPEND(3);

    private static Map<Integer, ServiceState> map = new HashMap<>();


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


    public Integer getIntValue()
    {
        return _val;
    }

    private Integer _val;
}

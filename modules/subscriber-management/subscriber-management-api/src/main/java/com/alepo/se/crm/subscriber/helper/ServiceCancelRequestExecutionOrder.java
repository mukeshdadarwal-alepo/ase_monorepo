package com.alepo.se.crm.subscriber.helper;

import com.alepo.se.crm.subscriber.pojo.ServiceRequest;

import java.io.Serializable;
import java.util.Comparator;


/**
 * The ServiceCancelRequestExecutionOrder class provides a comparison mechanism for
 * sorting service cancellation requests. It implements the Comparator interface to define
 * the order in which service requests should be cancelled. The class is also Serializable
 * to allow its instances to be serialized for storage or transmission.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@SuppressWarnings("serial")
public class ServiceCancelRequestExecutionOrder implements Comparator<ServiceRequest>, Serializable
{

    /**
     * Compares two ServiceRequest objects to determine their ordering with respect to the
     * cancellation execution order. The comparison is based on a set of predefined rules
     * which typically consider attributes such as priority, timestamp, etc.
     *
     * @param o1 the first ServiceRequest object to be compared.
     * @param o2 the second ServiceRequest object to be compared.
     * @return a negative integer, zero, or a positive integer as the first argument is
     *         less than, equal to, or greater than the second.
     *
     * @AIGeneratedComment.
     */
    @Override
    public int compare(ServiceRequest o1, ServiceRequest o2)
    {
        return (ExecutionOrderUtil.compare(o1, o2) * -1);
    }
}
package com.alepo.se.crm.subscriber.helper;

import com.alepo.se.crm.subscriber.pojo.ServiceRequest;

import java.io.Serializable;
import java.util.Comparator;


/**
 * Provides a comparison mechanism for ServiceRequest objects to establish an execution
 * order. This class implements the Comparator interface, allowing it to be used to sort
 * collections of ServiceRequest objects, such as queues or lists, according to the order
 * defined in the compare method. It may also implement Serializable to allow instances of
 * this class to be serialized for storage or transmission.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@SuppressWarnings("serial")
public class ServiceRequestExecutionOrder implements Comparator<ServiceRequest>, Serializable
{

    /**
     * Compares two ServiceRequest objects to determine their ordering with respect to
     * each other. This method is used for sorting a collection of ServiceRequest objects,
     * possibly according to their priority, time of submission, or some other criteria
     * defined within the method body.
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
        return ExecutionOrderUtil.compare(o1, o2);
    }
}
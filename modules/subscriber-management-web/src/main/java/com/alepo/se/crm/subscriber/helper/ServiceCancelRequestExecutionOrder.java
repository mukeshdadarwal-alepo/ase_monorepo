/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.helper;

import java.io.Serializable;
import java.util.Comparator;

import com.alepo.se.crm.subscriber.delegate.vo.ServiceRequest;


// TODO: Auto-generated Javadoc
/**
 * The class ServiceCancelRequestExecutionOrder implements a request to execute an order
 * to cancel a service.
 */
@SuppressWarnings("serial")
public class ServiceCancelRequestExecutionOrder implements Comparator<ServiceRequest>, Serializable
{

    /*
     * (non-Javadoc)
     * 
     * @see java.util.Comparator#compare(java.lang.Object, java.lang.Object)
     */
    @Override
    public int compare(ServiceRequest o1, ServiceRequest o2)
    {
        return (ExecutionOrderUtil.compare(o1, o2) * -1) ;
    }
}
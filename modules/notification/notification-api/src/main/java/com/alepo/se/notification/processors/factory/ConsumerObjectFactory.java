/*
 * Alepo Copyright
 */
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: ConsumerObjectFactory.java
package com.alepo.se.notification.processors.factory;

import com.alepo.se.notification.processors.impl.EventProducerImpl;
import com.alepo.se.notification.processors.intf.EventProducerIntf;


// TODO: Auto-generated Javadoc
/**
 * The class ConsumerObjectFactory acts as a factory for creating consumer object and returns event producer.
 */
public final class ConsumerObjectFactory
{

    /**
     * Instantiates a new consumer object factory.
     */
    private ConsumerObjectFactory()
    {
    }


    /**
     * Returns the event producer.
     * 
     * @return the event producer
     */
    public static EventProducerIntf getEventProducer()
    {
        return EventProducerImpl.getInstance();
    }
}
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: ConsumerObjectFactory.java
package com.alepo.se.notification.processors.factory;

import com.alepo.se.notification.processors.impl.EventProducerImpl;
import com.alepo.se.notification.processors.intf.EventProducerIntf;


/**
 * Encapsulates the creation logic for consumer objects within the application.
 *
 * This final class provides factory methods to create instances of consumer objects used
 * throughout the application. It follows the factory design pattern to abstract the
 * instantiation process and provides a centralized point of object creation.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public final class ConsumerObjectFactory
{

    /**
     * Private constructor to prevent instantiation of this utility class.
     *
     * This constructor is private to enforce the singleton pattern, as this class
     * provides factory methods for object creation and should not be instantiated.
     *
     * @AIGeneratedComment.
     */
    private ConsumerObjectFactory()
    {
    }


    /**
     * Provides a singleton instance of the EventProducerIntf.
     *
     * This method ensures that only one instance of the EventProducer is used throughout
     * the application, which is a common pattern for managing resources such as event
     * production mechanisms.
     *
     * @return The single instance of EventProducerIntf.
     *
     * @AIGeneratedComment.
     */
    public static EventProducerIntf getEventProducer()
    {
        return EventProducerImpl.getInstance();
    }
}
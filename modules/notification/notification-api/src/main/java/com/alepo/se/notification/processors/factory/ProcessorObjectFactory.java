// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: ProcessorObjectFactory.java
package com.alepo.se.notification.processors.factory;

import com.alepo.se.notification.processors.impl.DBProcessorImpl;
import com.alepo.se.notification.processors.impl.Dispatcher;
import com.alepo.se.notification.processors.intf.DBProcessor;


// Referenced classes of package com.alepo.notification.processors.factory:
// SMSConnectionFactory
/**
 * The ProcessorObjectFactory class provides static factory methods for obtaining
 * instances of various processor-related objects. As a final class, it cannot be
 * extended. It is designed to centralize the creation of processor objects such as SMS
 * connections, database processors, and dispatchers.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class ProcessorObjectFactory
{

    /**
     * Private constructor to prevent instantiation of this utility class. This class is a
     * factory class and should not be instantiated; it provides static methods to access
     * shared resources.
     *
     * @AIGeneratedComment.
     */
    private ProcessorObjectFactory()
    {
    }


    /**
     * Retrieves the singleton instance of the Dispatcher used for managing and
     * dispatching events or tasks. This method follows the singleton design pattern to
     * ensure that all event handling is centralized through a single Dispatcher instance
     * in the application.
     *
     * @return The singleton instance of the Dispatcher.
     *
     * @AIGeneratedComment.
     */
    public static Dispatcher getDispatcher()
    {
        return Dispatcher.getInstance();
    }


    /**
     * Provides a singleton instance of the DBProcessor for database interactions. This
     * method ensures that there is a single, shared instance of the DBProcessor used
     * throughout the application, which can help manage resources efficiently when
     * interacting with the database.
     *
     * @return The shared instance of the DBProcessor.
     *
     * @AIGeneratedComment.
     */
    public static DBProcessor getDBProcessor()
    {
        return DBProcessorImpl.getInstance();
    }


    /**
     * Provides an instance of the SMSConnectionFactory that can be used to send SMS
     * messages. This static method ensures that the application uses a single instance of
     * the factory, following the singleton pattern.
     *
     * @return An instance of SMSConnectionFactory.
     *
     * @AIGeneratedComment.
     */
    public static SMSConnectionFactory getSMSConnection()
    {
        return SMSConnectionFactory.getInstance();
    }
}
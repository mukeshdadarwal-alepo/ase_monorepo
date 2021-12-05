/*
 * Alepo Copyright
 */
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) 
// Source File Name:   ProcessorObjectFactory.java

package com.alepo.se.notification.processors.factory;

import com.alepo.se.notification.processors.impl.DBProcessorImpl;
import com.alepo.se.notification.processors.impl.Dispatcher;
import com.alepo.se.notification.processors.intf.DBProcessor;

// TODO: Auto-generated Javadoc
// Referenced classes of package com.alepo.notification.processors.factory:
//            SMSConnectionFactory

/**
 * The class ProcessorObjectFactory acts as a factory for creating processor object objects.
 */
public final class ProcessorObjectFactory
{

    /**
     * Instantiates a new processor object factory.
     */
    private ProcessorObjectFactory()
    {
    }

    /**
     * Returns the dispatcher.
     *
     * @return the dispatcher
     */
    public static Dispatcher getDispatcher()
    {
        return Dispatcher.getInstance();
    }

    /**
     * Returns the DB processor.
     *
     * @return the DB processor
     */
    public static DBProcessor getDBProcessor()
    {
        return DBProcessorImpl.getInstance();
    }

    /**
     * Returns the SMS connection.
     *
     * @return the SMS connection
     */
    public static  SMSConnectionFactory getSMSConnection()
    {
        return SMSConnectionFactory.getInstance();
    }
}
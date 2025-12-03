package com.alepo.se.utils;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * The AseInfoLogger class provides a static logging utility.
 *
 * This class is designed to offer a centralized logging mechanism for the application. It
 * encapsulates the logging framework details and exposes a standard interface for logging
 * messages. The class is final to prevent subclassing and is equipped with a private
 * constructor to prevent instantiation.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Deprecated
public final class AseInfoLogger
{

    /**
     * Private constructor to prevent instantiation of this utility class. This enforces
     * the utility class pattern, ensuring that AseInfoLogger is used in a static context.
     *
     * @AIGeneratedComment.
     */
    private AseInfoLogger()
    {
    }


    /**
     * Retrieves a logger instance for logging information. This method provides a
     * centralized Log object that can be used across the application. It abstracts the
     * actual logging framework being used and provides a simple API for logging messages.
     *
     * @return An instance of Log that can be used for logging purposes.
     *
     * @AIGeneratedComment.
     */
    public static Log getLogger()
    {
        return LogFactoryUtil.getLog(AseInfoLogger.class);
    }
}

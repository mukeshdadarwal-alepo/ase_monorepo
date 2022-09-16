/*
 * Alepo Copyright
 */
package com.alepo.se.utils;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * The class AseInfoLogger provides information about user login.
 */
@Deprecated
public final class AseInfoLogger
{

    /**
     * Instantiates a new ase info logger.
     */
    private AseInfoLogger()
    {
    }


    /**
     * Returns the logger.
     *
     * @return the logger
     */
    public static Log getLogger()
    {
        return LogFactoryUtil.getLog(AseInfoLogger.class);
    }
}

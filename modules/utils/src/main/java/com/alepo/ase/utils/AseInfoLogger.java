/*
 * Alepo Copyright
 */
package com.alepo.ase.utils;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


// TODO: Auto-generated Javadoc
/**
 * The class AseInfoLogger provides information about user login.
 */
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

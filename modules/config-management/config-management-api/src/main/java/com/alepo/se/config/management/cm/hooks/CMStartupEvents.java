/*
 * Alepo Copyright
 */
package com.alepo.se.config.management.cm.hooks;

import com.alepo.se.config.management.helpers.CMConfUpdateHelper;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.SimpleAction;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


// TODO: Auto-generated Javadoc
/**
 * The class CMStartupEvents is used to start CM in an event of system reboot.
 */
public class CMStartupEvents extends SimpleAction
{

    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.kernel.events.SimpleAction#run(java.lang.String[])
     */
    public void run(String ids[]) throws ActionException
    {
        try
        {
            if (!isRun)
            {
                LOGGER.info("CM Startup called");
                CMConfUpdateHelper.getInstance().start();
                isRun = true;
            }
        }
        catch (Throwable e)
        {
            LOGGER.info("CM Startup failed");
            LOGGER.error(e.getMessage(), e);
            throw new ActionException(e);
        }
    }

    /** The logger. */
    protected static final Log LOGGER = LogFactoryUtil.getLog(CMStartupEvents.class);
    /** The is run. */
    private boolean isRun = false;
}
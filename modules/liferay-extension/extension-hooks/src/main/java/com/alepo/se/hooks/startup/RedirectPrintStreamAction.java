package com.alepo.se.hooks.startup;

import com.alepo.se.utils.logger.LogOutputStream;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.logging.Level;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


/**
 * The RedirectPrintStreamAction class implements the LifecycleAction interface to
 * redirect print stream output as part of a lifecycle event processing.
 *
 * This class is designed to capture the standard output or error stream during the
 * execution of a lifecycle event and redirect it to a designated location, such as a log
 * file. It is often used in scenarios where console output needs to be monitored or
 * recorded.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {"key=application.startup.events", "service.ranking:Integer=1000"}, service = LifecycleAction.class)
public class RedirectPrintStreamAction implements LifecycleAction
{

    /**
     * Activates the current action, setting it to a ready state to process events. This
     * method typically involves initializing resources or performing preliminary checks
     * before the action can handle lifecycle events.
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate()
    {
        if (_log.isInfoEnabled())
        {
            _log.info("activate");
        }
    }


    /**
     * Processes a lifecycle event by performing a series of actions based on the event
     * type. This method is a central part of the lifecycle management system, where it
     * interprets the event and triggers the appropriate response in the system.
     *
     * @param lifecycleEvent The event object containing details about the lifecycle
     *            event.
     * @throws ActionException If an error occurs during the processing of the lifecycle
     *             event.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        _log.info("processLifecycleEvent");
        try
        {
            System.setOut(new PrintStream(new LogOutputStream(LogFactoryUtil.getLog("OUT.LOG"), Level.ALL), true, "UTF-8"));
        }
        catch (UnsupportedEncodingException e)
        {
            _log.error("Error while executing the STARTUP Event");
        }
    }

    private static final Log _log = LogFactoryUtil.getLog(RedirectPrintStreamAction.class);
}
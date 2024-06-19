package com.alepo.se.hooks.login;

import com.alepo.se.workflow.license.LicenseUtil;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


/**
 * The LicenseInfoTrackerOnLoginEvent class implements the LifecycleAction interface to
 * track license information upon user login events.
 *
 * This class is designed to intercept login events and perform license validation and
 * tracking operations. It ensures that license usage is monitored and updated according
 * to the user's activities within the application.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {"key=login.events.post", "service.ranking:Integer=100"}, service = LifecycleAction.class)
public class LicenseInfoTrackerOnLoginEvent implements LifecycleAction
{

    /**
     * Activates the LicenseInfoTracker. This method initializes any resources or
     * processes necessary for the tracker to function properly when called. It's
     * typically invoked during the startup sequence of the application.
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate()
    {
    }


    /**
     * Processes lifecycle events related to license tracking. This method is called when
     * an event in the system lifecycle occurs that may affect license information. It
     * ensures that all necessary actions are taken to keep license data up-to-date.
     *
     * @param lifecycleEvent The event in the system lifecycle that needs to be processed.
     * @throws ActionException If there is an error processing the lifecycle event.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        run(lifecycleEvent.getRequest(), lifecycleEvent.getResponse());
    }


    /**
     * Executes the LicenseInfoTracker's logic upon a user login event. This method is
     * triggered when a user logs in, and it is responsible for tracking and updating
     * license information in the user's session.
     *
     * @param request The HTTP request object containing user and session data.
     * @param response The HTTP response object where the tracking result can be written.
     *
     * @AIGeneratedComment.
     */
    public void run(HttpServletRequest request, HttpServletResponse response)
    {
        try
        {
            _log.info("In LoginEventTracker");
            HttpSession session = request.getSession();
            String messageToSend = LicenseUtil.getMessageToSend();
            session.setAttribute("license_expiration_message_session", messageToSend);
        }
        catch (Exception ex)
        {
            _log.error("Failed to get user on login event " + ex.getMessage());
        }
    }

    private static final Log _log = LogFactoryUtil.getLog(LicenseInfoTrackerOnLoginEvent.class);
}

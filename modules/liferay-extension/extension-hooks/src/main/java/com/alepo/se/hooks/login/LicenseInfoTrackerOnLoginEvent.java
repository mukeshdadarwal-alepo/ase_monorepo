/*
 * Alepo Copyright
 */
package com.alepo.se.hooks.login;

import com.alepo.se.workflow.license.LicenseUtil;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.session.AuthenticatedSessionManagerUtil;
import com.liferay.portal.kernel.servlet.SessionErrors;
import com.liferay.portal.kernel.servlet.SessionMessages;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.WebKeys;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


/**
 * The class LoginEventTracker is used to track the login events of system users.
 */
@Component(immediate = true, property = {"key=login.events.post", "service.ranking:Integer=100"}, service = LifecycleAction.class)
public class LicenseInfoTrackerOnLoginEvent implements LifecycleAction
{

    @Activate
    public void activate()
    {
    }


    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        run(lifecycleEvent.getRequest(), lifecycleEvent.getResponse());
    }


    public void run(HttpServletRequest request, HttpServletResponse response)
    {
        try
        {
            _log.info("In LoginEventTracker");
            ThemeDisplay themeDisplay = (ThemeDisplay) request.getAttribute(WebKeys.THEME_DISPLAY);
            HttpSession session = request.getSession();
            String messageToSend = LicenseUtil.getMessageToSend();
            session.setAttribute("license_expiration_message_session", messageToSend);
            // On License grace period expiry user will not be able to login
            boolean shouldLogout = LicenseUtil.getGraceExpiryDate().before((new Date()));
            if (shouldLogout)
            {
                SessionErrors.add(session, "licenseExpiry", messageToSend);
                SessionMessages.add(session, "userPending", messageToSend);
                AuthenticatedSessionManagerUtil.signOutSimultaneousLogins(themeDisplay.getUserId());
                response.sendRedirect(themeDisplay.getURLSignOut());
            }
        }
        catch (Exception ex)
        {
            _log.error("Failed to get user on login event " + ex.getMessage());
        }
    }

    /** */
    private static final Log _log = LogFactoryUtil.getLog(LicenseInfoTrackerOnLoginEvent.class);
}

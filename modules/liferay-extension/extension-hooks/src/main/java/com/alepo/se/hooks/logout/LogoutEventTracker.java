package com.alepo.se.hooks.logout;

import com.alepo.se.administrator.utils.CustomSession;
import com.alepo.se.administrator.utils.SessionManager;
import com.alepo.se.extension.model.LoginTracker;
import com.alepo.se.extension.service.LoginTrackerLocalServiceUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.util.PortalUtil;

import java.util.Date;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


/**
 * The LogoutEventTracker class implements the LifecycleAction interface to provide a
 * mechanism for tracking and managing logout events within an application. It defines the
 * necessary methods to process logout-related lifecycle events and perform cleanup or
 * auditing actions.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {"key=logout.events.pre", "service.ranking:Integer=98"}, service = LifecycleAction.class)
public class LogoutEventTracker implements LifecycleAction
{

    /**
     * Activates the LogoutEventTracker. This method initializes any necessary resources
     * or state needed for the tracker to function properly. It is called when the tracker
     * is first instantiated or when it needs to be reset or re-enabled.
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
     * Processes lifecycle events related to user sessions. This method is typically
     * invoked to handle various stages of the session lifecycle, such as creation,
     * destruction, or timeout.
     * 
     * @param lifecycleEvent The LifecycleEvent object representing the event that
     *            occurred in the session lifecycle.
     * @throws ActionException If there is an error in processing the lifecycle event.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        if (_log.isInfoEnabled())
        {
            _log.info("LogoutEventTracker Action");
        }
        run(lifecycleEvent.getRequest(), lifecycleEvent.getResponse());
    }


    /**
     * Executes the logout action for a user session. This method is triggered when a
     * logout event occurs. It handles the cleanup of session-related resources and may
     * update the audit logs with the logout activity.
     * 
     * @param request The HttpServletRequest object that contains the request the client
     *            has made of the servlet.
     * @param response The HttpServletResponse object that contains the response the
     *            servlet sends to the client.
     * @throws ActionException If an error occurs during the logout process.
     *
     * @AIGeneratedComment.
     */
    public void run(HttpServletRequest request, HttpServletResponse response) throws ActionException
    {
        try
        {
            _log.info("In LogoutEventTracker");
            User user = PortalUtil.getUser(request);
            if (user != null)
            {
                LoginTracker loginTracker = LoginTrackerLocalServiceUtil
                        .createLoginTracker(CounterLocalServiceUtil.increment(LoginTracker.class.getName()));
                loginTracker.setHost(request.getRemoteAddr());
                loginTracker.setUserId(user.getScreenName());
                loginTracker.setEventDate(new Date());
                loginTracker.setStatus(Integer.parseInt("2"));
                final Enumeration headerNames = request.getHeaderNames();
                Map<String, String> headerMap = new LinkedHashMap<String, String>();
                while (headerNames.hasMoreElements())
                {
                    String headerName = (String) headerNames.nextElement();
                    headerMap.put(headerName, request.getHeader(headerName));
                }
                loginTracker.setComments(headerMap.toString());
                _log.debug("User Info to log in LoginEventTracker:" + loginTracker);
                LoginTrackerLocalServiceUtil.addLoginTracker(loginTracker);
                SessionManager.getInstance().clear();
            }
            else
            {
                _log.warn("User retrieved is null");
            }
        }
        catch (Exception ex)
        {
            _log.fatal(ex);
        }
    }

    private static final Log _log = LogFactoryUtil.getLog(LogoutEventTracker.class);
}

/*
 * Alepo Copyright
 */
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
 * The class LogoutEventTracker is used to track the logout events of system users.
 */
@Component(immediate = true, property = {"key=logout.events.pre", "service.ranking:Integer=98"}, service = LifecycleAction.class)
public class LogoutEventTracker implements LifecycleAction
{

    @Activate
    public void activate()
    {
        if (_log.isInfoEnabled())
        {
            _log.info("activate");
        }
    }


    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        if (_log.isInfoEnabled())
        {
            _log.info("LogoutEventTracker Action");
        }
        run(lifecycleEvent.getRequest(), lifecycleEvent.getResponse());
    }


    public void run(HttpServletRequest request, HttpServletResponse response) throws ActionException
    {
        try
        {
            _log.info("In LogoutEventTracker");
            User user = PortalUtil.getUser(request);
            if (user != null)
            {
                LoginTracker loginTracker = LoginTrackerLocalServiceUtil.createLoginTracker(
                        CounterLocalServiceUtil.increment(LoginTracker.class.getName()));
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
                SessionManager.getInstance().getSession().clear();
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
        /*
         * try { String className = "net.sourceforge.cobertura.coveragedata.ProjectData";
         * String methodName = "saveGlobalProjectData"; Class saveClass =
         * Class.forName(className); java.lang.reflect.Method saveMethod =
         * saveClass.getDeclaredMethod(methodName, new Class[0]); saveMethod.invoke(null,
         * new Object[0]); } catch (Throwable t) {
         * _log.debug("Failed to generated instrumented report because of " + t);
         * _log.trace(t); }
         */
    }


    private static final Log _log = LogFactoryUtil.getLog(LogoutEventTracker.class);
}

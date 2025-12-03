package com.alepo.se.hooks.login;

import com.alepo.se.administrator.utils.CustomSession;
import com.alepo.se.administrator.utils.SessionManager;
import com.alepo.se.extension.constants.RoleBasedAccessConstants;
import com.alepo.se.extension.model.LoginTracker;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.LoginTrackerLocalServiceUtil;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.taglib.util.RoleBasedAccessUtility;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.struts.LastPath;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.IOException;
import java.util.Arrays;
import java.util.Date;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


/**
 * The LoginEventTracker class, implements the LifecycleAction interface to track and
 * respond to user login lifecycle events within an application.
 *
 * This class provides methods to handle the initialization, activation, and processing of
 * lifecycle events, ensuring that login events are tracked and managed effectively. It is
 * typically used in web applications to manage user sessions and authentication states.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {"key=login.events.post", "service.ranking:Integer=1000"}, service = LifecycleAction.class)
public class LoginEventTracker implements LifecycleAction
{

    /**
     * The method activate, initializes and prepares the LoginEventTracker for operation.
     * This method is typically called when the application is starting up and ensures
     * that the tracker is ready to process events.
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
     * The method processLifecycleEvent, handles the various lifecycle events triggered
     * during a user's session. This method is responsible for executing specific actions
     * based on the type of lifecycle event received, such as user login, logout, or
     * session timeout.
     *
     * @param lifecycleEvent The LifecycleEvent object that encapsulates information about
     *            the event that occurred.
     * @throws ActionException If an error occurs during the processing of the lifecycle
     *             event.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        if (_log.isInfoEnabled())
        {
            _log.info("Login Post Action");
        }
        run(lifecycleEvent.getRequest(), lifecycleEvent.getResponse());
    }


    /**
     * The method run, processes the HTTP request and generates an appropriate HTTP
     * response. This method acts as the main entry point for handling login events. It
     * extracts user credentials from the request, performs authentication, and constructs
     * a response based on the outcome of the authentication process.
     *
     * @param request The HttpServletRequest object that contains the request the client
     *            has made of the servlet.
     * @param response The HttpServletResponse object that contains the response the
     *            servlet sends to the client.
     *
     * @AIGeneratedComment.
     */
    public void run(HttpServletRequest request, HttpServletResponse response)
    {
        try
        {
            _log.info("In LoginEventTracker");
            User user = PortalUtil.getUser(request);
            SystemUserExtended sysUserExtended = null;
            HttpSession session = request.getSession();
            _log.trace("Key: " + request.getSession().getAttribute("redirect_uri"));
            Set<Entry<String, String[]>> entrySet = request.getParameterMap().entrySet();
            for (Entry<String, String[]> entry : entrySet)
                _log.trace("Key: " + entry.getKey() + " Value:" + Arrays.asList(entry.getValue()));
            if (user != null)
            {
                LoginTracker loginTracker = LoginTrackerLocalServiceUtil
                        .createLoginTracker(CounterLocalServiceUtil.increment(LoginTracker.class.getName()));
                loginTracker.setHost(request.getRemoteAddr());
                loginTracker.setUserId(user.getScreenName());
                loginTracker.setEventDate(new Date());
                loginTracker.setStatus(1);
                final Enumeration headerNames = request.getHeaderNames();
                Map<String, String> headerMap = new LinkedHashMap<String, String>();
                while (headerNames.hasMoreElements())
                {
                    String headerName = (String) headerNames.nextElement();
                    if (!headerName.equalsIgnoreCase("PASSWORD"))
                    {
                        headerMap.put(headerName, request.getHeader(headerName));
                    }
                }
                loginTracker.setComments(headerMap.toString());
                _log.trace("User Info to log in LoginEventTracker:" + loginTracker);
                LoginTrackerLocalServiceUtil.addLoginTracker(loginTracker);
            }
            else
            {
                _log.warn("User retrieved is null");
            }
            if (user != null)
            {
                CustomSession sessionInstance = SessionManager.getInstance().createSession(user.getScreenName());
                session.setAttribute(RoleBasedAccessConstants.LOGGEDINUSERID, String.valueOf(user.getUserId()));
                sessionInstance.setAttribute(RoleBasedAccessConstants.LOGGEDINUSERID, String.valueOf(user.getUserId()));
                if (RoleBasedAccessUtility.getInstance().hasRole("Administrator", user.getUserId()))
                {
                    session.setAttribute(RoleBasedAccessConstants.LOGGEDINUSER, "admin");
                    session.setAttribute(RoleBasedAccessConstants.LOGGEDINUSERINDEX, 0);
                    sessionInstance.setAttribute(RoleBasedAccessConstants.LOGGEDINUSER, "admin");
                    sessionInstance.setAttribute(RoleBasedAccessConstants.LOGGEDINUSERINDEX, 0);
                }
                else
                {
                    try
                    {
                        sysUserExtended = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(user.getUserId());
                    }
                    catch (Exception e)
                    {
                        _log.warn("System Extended User retrieved is null");
                    }
                    if (sysUserExtended != null)
                    {
                        if (sysUserExtended.getAffiliateIndex() != 0L)
                        {
                            session.setAttribute(RoleBasedAccessConstants.AFFILIATEUSERID, sysUserExtended.getUserId());
                            session.setAttribute(RoleBasedAccessConstants.AFFILIATEINDEX, sysUserExtended.getAffiliateIndex());
                            sessionInstance.setAttribute(RoleBasedAccessConstants.AFFILIATEUSERID, sysUserExtended.getUserId());
                            sessionInstance.setAttribute(RoleBasedAccessConstants.AFFILIATEINDEX, sysUserExtended.getAffiliateIndex());
                        }
                        session.setAttribute(RoleBasedAccessConstants.LOGGEDINUSER, user.getScreenName());
                        session.setAttribute(RoleBasedAccessConstants.LOGGEDINUSERINDEX, user.getUserId());
                        sessionInstance.setAttribute(RoleBasedAccessConstants.LOGGEDINUSER, user.getScreenName());
                        sessionInstance.setAttribute(RoleBasedAccessConstants.LOGGEDINUSERINDEX, user.getUserId());
                    }
                }
            }
            if (request.getParameter("_com_liferay_login_web_portlet_LoginPortlet_redirect") != null)
            {
                String parameter = request.getParameter("_com_liferay_login_web_portlet_LoginPortlet_redirect");
                LastPath lastPathObj = new LastPath(StringPool.BLANK, parameter);
                response.sendRedirect(lastPathObj.getPath());
            }
        }
        catch (RuntimeException ex)
        {
            _log.error("Failed to capture login event " + ex.getMessage());
        }
        catch (IOException ex)
        {
            _log.error("Failed to redirect after login event " + ex.getMessage());
        }
        catch (PortalException ex)
        {
            _log.error("Failed to get user on login event " + ex.getMessage());
        }
    }

    private static final Log _log = LogFactoryUtil.getLog(LoginEventTracker.class);
}

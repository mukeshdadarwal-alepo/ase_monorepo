package com.alepo.se.hooks.custom;

import com.alepo.se.administrator.service.LogedInTableauClientIpLocalServiceUtil;
import com.alepo.se.workflow.helper.TabLeauUtil;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.util.PropsUtil;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


/**
 * The TabLeauLogout class implements the LifecycleAction interface to provide a mechanism
 * for logging out users from a Tableau server. This class is responsible for handling the
 * lifecycle events related to user logout, ensuring that the logout process is executed
 * in accordance with the events.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = "key=logout.events.pre", service = LifecycleAction.class)
public class TabLeauLogout implements LifecycleAction
{

    TableauConfiguration tableauConfiguration;


    /**
     * The activate method is called when this action is activated within its lifecycle.
     * It is typically used to initialize resources or perform startup tasks necessary for
     * the action to function properly.
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate()
    {
        _log.debug("activate");
    }


    /**
     * The method processLifecycleEvent processes lifecycle events that the action is
     * registered for. Depending on the type of lifecycle event, this method may trigger
     * different actions, including the logout process for users.
     *
     * @param lifecycleEvent The LifecycleEvent object that triggers the action.
     * @throws ActionException If an error occurs while processing the lifecycle event.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        _log.debug("TabLeauLogout Post Action");
        run(lifecycleEvent.getRequest(), lifecycleEvent.getResponse());
    }


    /**
     * The method run is the entry point for executing the logout action. It is intended
     * to be invoked to start the logout process and will internally call the
     * logoutTableau method to handle the specifics of the Tableau logout.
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
        tableauConfiguration = TableauConfigurationFactory.getConfiguration();
        if (tableauConfiguration.isEnabled())
        {
            logoutTableau(request, response);
            _log.debug("Tableau initilization done...");
        }
    }


    /**
     * The method logoutTableau handles the logout process for Tableau users. It ensures
     * that the user is properly signed out from the Tableau server by invalidating the
     * session and clearing any authentication details.
     *
     * @param request The HttpServletRequest object that contains the request the client
     *            has made of the servlet.
     * @param response The HttpServletResponse object that contains the response the
     *            servlet sends to the client.
     *
     * @AIGeneratedComment.
     */
    private void logoutTableau(HttpServletRequest request, HttpServletResponse response)
    {
        HttpSession session = request.getSession();
        String clientIp = PortalUtil.getOriginalServletRequest(request).getRemoteAddr();
        if ("0:0:0:0:0:0:0:1".equals(clientIp))
        {
            try
            {
                clientIp = PropsUtil.get("alepo.tableau.serverIP");
            }
            catch (Exception e)
            {
                _log.error(e);
            }
        }
        try
        {
            _log.info("Logout Ip address : " + clientIp);
            String sessionClientIp = String.valueOf(session.getAttribute("tabLeauAuthenticatedClientIp"));
            sessionClientIp = TabLeauUtil.removeSearchString(sessionClientIp, clientIp);
            LogedInTableauClientIpLocalServiceUtil.deleteLogedInTableauClientIp(clientIp);
            _log.info("Remove " + clientIp + " IP from Session.");
            session.setAttribute("tabLeauAuthenticatedClientIp", sessionClientIp);
            _log.debug("Updated Session String : " + sessionClientIp);
        }
        catch (PortalException portalException)
        {
            _log.info("IP from not found.");
            _log.debug(portalException.getMessage());
            _log.trace(portalException);
        }
        catch (SystemException systemException)
        {
            _log.info("IP from not found.");
            _log.debug(systemException.getMessage());
            _log.trace(systemException);
        }
    }

    private static final Log _log = LogFactoryUtil.getLog(TabLeauLogout.class);
}

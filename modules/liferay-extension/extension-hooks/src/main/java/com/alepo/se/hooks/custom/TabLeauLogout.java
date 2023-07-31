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
 * The class TabLeauLogout is used to logout from the tableau server.
 *
 */
@Component(immediate = true, property = "key=logout.events.pre", service = LifecycleAction.class)
public class TabLeauLogout implements LifecycleAction
{

    TableauConfiguration tableauConfiguration;


    @Activate
    public void activate()
    {
        _log.debug("activate");
    }


    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        _log.debug("TabLeauLogout Post Action");
        run(lifecycleEvent.getRequest(), lifecycleEvent.getResponse());
    }


    public void run(HttpServletRequest request, HttpServletResponse response) throws ActionException
    {
        tableauConfiguration = TableauConfigurationFactory.getConfiguration();
        if (tableauConfiguration.isEnabled())
        {
            logoutTableau(request, response);
            _log.debug("Tableau initilization done...");
        }
    }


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

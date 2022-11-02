package com.alepo.se.hooks.login;

import com.alepo.se.workflow.license.LicenseUtil;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.security.auth.session.AuthenticatedSessionManagerUtil;
import com.liferay.portal.kernel.servlet.SessionErrors;
import com.liferay.portal.kernel.servlet.SessionMessages;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.WebKeys;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.osgi.service.component.annotations.Component;


@Component(immediate = true, property = {"key=login.events.pre"}, service = LifecycleAction.class)
public class LoginPreAction implements LifecycleAction
{

    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        HttpServletRequest request = lifecycleEvent.getRequest();
        HttpServletResponse response = lifecycleEvent.getResponse();
        long userId = 0;
        try
        {
            ThemeDisplay themeDisplay = (ThemeDisplay) request.getAttribute(WebKeys.THEME_DISPLAY);
            userId = PortalUtil.getUser(request).getUserId();
            HttpSession session = request.getSession();
            boolean shouldLogout = LicenseUtil.getGraceExpiryDate().before((new Date()));
            if (shouldLogout)
            {
                String messageToSend = LicenseUtil.getMessageToSend();
                SessionErrors.add(session, "licenseExpiry", messageToSend);
                SessionMessages.add(session, "userPending", messageToSend);
                AuthenticatedSessionManagerUtil.signOutSimultaneousLogins(userId);
                response.sendRedirect(themeDisplay.getURLSignOut());
            }
        }
        catch (PortalException e)
        {
            e.printStackTrace();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        System.out.println("login.event.pre, userId : " + userId);
    }
}

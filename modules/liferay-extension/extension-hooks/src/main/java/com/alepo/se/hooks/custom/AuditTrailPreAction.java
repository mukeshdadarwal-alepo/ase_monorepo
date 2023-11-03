package com.alepo.se.hooks.custom;

import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.WebKeys;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


// TODO : Correction to be done , if every request is audited then this pre-action will
// pollute database with lot of data
@Component(immediate = true, property = "key=servlet.service.events.pre", service = LifecycleAction.class)
public class AuditTrailPreAction implements LifecycleAction
{

    @Activate
    public void activate()
    {
        _log.debug("activate");
    }


    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        ThemeDisplay themeDisplay = (ThemeDisplay) lifecycleEvent.getRequest().getAttribute(WebKeys.THEME_DISPLAY);
        _log.trace("ThemeDisplay IsSignedIn : " + themeDisplay.isSignedIn() + " : current path " + lifecycleEvent.getRequest().getPathInfo());
        try
        {
            User user = PortalUtil.getUser(lifecycleEvent.getRequest());
            ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
            serviceContext.setUserId(user.getUserId());
            UserObjectThreadLocal.setObject(
                    new UserThreadObject(user, serviceContext.getHeaders().getOrDefault("x-forwarded-for", serviceContext.getRemoteAddr())));
            //
            String currentURL = PortalUtil.getCurrentURL(lifecycleEvent.getRequest());
            currentURL = currentURL.startsWith("/ar") ? currentURL.replaceFirst("/ar", "") : currentURL;
            currentURL = currentURL.startsWith("/en") ? currentURL.replaceFirst("/en", "") : currentURL;
            if (themeDisplay.isSignedIn() && (currentURL.startsWith("/web/guest/home") || currentURL.equalsIgnoreCase("/"))
                    && themeDisplay.getSiteGroupName().equalsIgnoreCase(themeDisplay.getCompany().getName()))
            {
                lifecycleEvent.getResponse().sendRedirect("/group/admin");
            }
        }
        catch (Exception e)
        {
            try
            {
                String currentURL = PortalUtil.getCurrentURL(lifecycleEvent.getRequest());
                currentURL = currentURL.startsWith("/ar") ? currentURL.replaceFirst("/ar", "") : currentURL;
                currentURL = currentURL.startsWith("/en") ? currentURL.replaceFirst("/en", "") : currentURL;
                if (!themeDisplay.isSignedIn() && currentURL.startsWith("/group/admin"))
                {
                    lifecycleEvent.getResponse().sendRedirect(PortalUtil.getPortalURL(lifecycleEvent.getRequest()) + "/c/portal/logout");
                    lifecycleEvent.getRequest().setAttribute(WebKeys.LOGOUT, true);
                }
                else if (!themeDisplay.isSignedIn() && currentURL.equalsIgnoreCase("/")
                        && themeDisplay.getSiteGroupName().equalsIgnoreCase(themeDisplay.getCompany().getName()))
                {
                    lifecycleEvent.getResponse().sendRedirect("/web/guest/home");
                }
            }
            catch (Exception e2)
            {
                // TODO: handle exception
            }
        }
    }

    /** */
    private static final Log _log = LogFactoryUtil.getLog(AuditTrailPreAction.class);
}
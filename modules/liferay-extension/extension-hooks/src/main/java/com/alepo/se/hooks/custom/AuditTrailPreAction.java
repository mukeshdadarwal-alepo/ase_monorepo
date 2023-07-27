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

import java.util.Map.Entry;
import java.util.Set;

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
        Set<Entry<String, String[]>> entrySet = lifecycleEvent.getRequest().getParameterMap().entrySet();
        for (Entry<String, String[]> entry : entrySet)
        {
            _log.trace("Key: " + entry.getKey() + " Value:" + entry.getValue());
        }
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
            if (themeDisplay.isSignedIn() && PortalUtil.getCurrentURL(lifecycleEvent.getRequest()).startsWith("/web/guest"))
            {
                lifecycleEvent.getResponse().sendRedirect("/group/admin");
            }
        }
        catch (Exception e)
        {
            // TODO: handle exception
        }
    }

    /** */
    private static final Log _log = LogFactoryUtil.getLog(AuditTrailPreAction.class);
}
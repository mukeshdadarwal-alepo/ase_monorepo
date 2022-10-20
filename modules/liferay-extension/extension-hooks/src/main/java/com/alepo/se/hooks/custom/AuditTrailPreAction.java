package com.alepo.se.hooks.custom;

import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.WebKeys;
import com.liferay.portal.util.PropsValues;

import java.util.Map.Entry;
import java.util.stream.Collectors;
import java.util.List;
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
        _log.debug("AuditTrailPreAction");
        Set<Entry<String, String[]>> entrySet = lifecycleEvent.getRequest().getParameterMap().entrySet();
        for (Entry<String, String[]> entry : entrySet)
        {
            _log.trace("Key: " + entry.getKey() + " Value:" + entry.getValue());
        } ;
        ThemeDisplay themeDisplay = (ThemeDisplay) lifecycleEvent.getRequest().getAttribute(WebKeys.THEME_DISPLAY);
        _log.info("ThemeDisplay IsSignedIn :" + themeDisplay.isSignedIn());
        try
        {
            User user = PortalUtil.getUser(lifecycleEvent.getRequest());
            ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
            serviceContext.setUserId(user.getUserId());
            UserObjectThreadLocal.setObject(
                    new UserThreadObject(user, serviceContext.getHeaders().getOrDefault("x-forwarded-for", serviceContext.getRemoteAddr())));
            // If this is guest site redirect to admin site
            /*if (themeDisplay.getSiteGroup().getGroupKey().equalsIgnoreCase("guest") && themeDisplay.isSignedIn()
                    && !lifecycleEvent.getRequest().getRequestURI().equalsIgnoreCase("/c/portal/logout")
                    && !user.getScreenName().equalsIgnoreCase("master"))
            {
                List<Group> groupList = GroupLocalServiceUtil.getGroups(0, GroupLocalServiceUtil.getGroupsCount()).stream()
                        .filter(grp -> "admin".equalsIgnoreCase(grp.getGroupKey())).collect(Collectors.toList());
                if (groupList.size() > 0)
                    lifecycleEvent.getResponse().sendRedirect(PropsValues.DEFAULT_LANDING_PAGE_PATH);
            }*/
        }
        catch (Exception e)
        {
            // TODO: handle exception
        }
    }

    /** */
    private static final Log _log = LogFactoryUtil.getLog(AuditTrailPreAction.class);
}
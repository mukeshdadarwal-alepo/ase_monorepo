/*
 * Alepo Copyright
 */
package com.alepo.se.hooks.login;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;
import com.liferay.portal.kernel.struts.LastPath;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.util.WebKeys;
import com.liferay.portal.util.PropsValues;

import java.lang.reflect.Method;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


/**
 * The class DefaultLandingPage specifies the default page a newly logged in user gets
 * re-directed to.
 *
 */
@Component(immediate = true, enabled = false, property = "key=login.events.post", service = LifecycleAction.class)
public class DefaultLandingPage implements LifecycleAction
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
            _log.info("Logout Post Action");
        }
        run(lifecycleEvent.getRequest(), lifecycleEvent.getResponse());
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.kernel.events.Action#run(javax.servlet.http.
     * HttpServletRequest, javax.servlet.http.HttpServletResponse)
     */
    public void run(HttpServletRequest request, HttpServletResponse response)
    {
        String path = PropsValues.DEFAULT_LANDING_PAGE_PATH;
        try
        {
            _log.info("Checking Communities to get the Default landing page");
            User user = PortalUtil.getUser(request);
            List<Group> myPlaces = user.getMySiteGroups();
            String enableCommunityLogo = ConfUtil.getInstance().getKeyValue("Misc", "enableCommunityLogo", StringPool.BLANK);
            for (Group myPlace : myPlaces)
            {
                myPlace = myPlace.toEscapedModel();
                if (myPlace.isSite() && !myPlace.getName().equalsIgnoreCase("Guest"))
                {
                    _log.info("default Community for " + user.getFullName() + ":" + myPlace.getName() + " - CommunityDetails:" + myPlace);
                    path = "/group" + myPlace.getFriendlyURL();
                    break;
                }
            }
            if (enableCommunityLogo.equalsIgnoreCase("true"))
            {
                _log.info("Checking Communities to get the community logo");
                HttpSession session = request.getSession();
                session.setAttribute("publicPages", true);
                String query = "SELECT image.imageId,image.height,image.width FROM group_,affiliatehierarchy,systemuserextended,layoutset,image WHERE image.imageId=layoutset.logoId AND layoutset.privateLayout=0 AND layoutset.groupId=group_.groupId AND group_.active_=1 AND group_.name = affiliatehierarchy.AFFILIATENAME AND affiliatehierarchy.AFFILIATEINDEX = systemuserextended.AFFILIATEINDEX AND systemuserextended.USERID ="
                        + session.getAttribute("j_username");
                String queryforRootIndex = "SELECT image.imageId,image.height,image.width FROM systemuserextended,affiliatehierarchy,affiliates,group_,layoutset,image WHERE image.imageId=layoutset.logoId AND layoutset.privateLayout=0 AND layoutset.groupId=group_.groupId AND group_.active_=1 AND group_.name = affiliates.AFFILIATENAME AND affiliates.AFFILIATEINDEX = affiliatehierarchy.ROOTPARENT AND affiliatehierarchy.AFFILIATEINDEX = systemuserextended.AFFILIATEINDEX AND USERID ="
                        + session.getAttribute("j_username");
                List<Object> getDefaultGroupUrl = (List<Object>) CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null, 1);
                if (null != getDefaultGroupUrl && getDefaultGroupUrl.size() > 0)
                {
                    for (Object images : getDefaultGroupUrl)
                    {
                        Object[] columns = (Object[]) images;
                        session.setAttribute("imageId", String.valueOf(columns[0]));
                        session.setAttribute("imageHeight", String.valueOf(columns[1]));
                        session.setAttribute("imageWidth", String.valueOf(columns[2]));
                    }
                }
                else
                {
                    List<Object> getRootGroupURL = (List<Object>) CustomQueryLocalServiceUtil.queryResultSet(queryforRootIndex, null, null, null, 1);
                    if (null != getRootGroupURL && getRootGroupURL.size() > 0)
                    {
                        for (Object images : getRootGroupURL)
                        {
                            Object[] columns = (Object[]) images;
                            session.setAttribute("imageId", String.valueOf(columns[0]));
                            session.setAttribute("imageHeight", String.valueOf(columns[1]));
                            session.setAttribute("imageWidth", String.valueOf(columns[2]));
                        }
                    }
                }
            }
            _log.info(user.getFullName() + " - will be forwarded to " + path);
            int sessionTimeout = PropsValues.SESSION_TIMEOUT;
            long[] roleids1 = user.getRoleIds();
            int roleTimeOut = 0;
            for (long id : roleids1)
            {
                // System.out.println("assigned roles: " + id);
                String roleName = RoleLocalServiceUtil.getRole(id).getName().replace(" ", "");
                String propName = PropsKeys.SESSION_TIMEOUT + "." + roleName;
                // System.out.println("Role Name "+propName );
                int propTimeOut = GetterUtil.getInteger(PropsUtil.get(propName));
                if (propTimeOut > roleTimeOut)
                    roleTimeOut = propTimeOut;
            }
            if (roleTimeOut != 0)
                sessionTimeout = roleTimeOut * 60;
            int sessionTimeoutMinute = sessionTimeout * 60;
            request.getSession().setMaxInactiveInterval(sessionTimeoutMinute);
        }
        catch (Exception ex)
        {
            _log.fatal(ex);
        }
        if (Validator.isNotNull(path))
        {
            LastPath lastPath = new LastPath(StringPool.BLANK, path);
            HttpSession session = request.getSession();
            session.setAttribute(WebKeys.LAST_PATH, lastPath);
        }
        LicenseMessageLoader(request);
    }


    /*
     * sets LicenseExpiryNotificationSender instance in the session which will be used in
     * to get License expiry message to display on the header of all pages
     */
    private void LicenseMessageLoader(HttpServletRequest request)
    {
        try
        {
            HttpSession session = request.getSession();
            Class LicenseExpiryNotificationSender = Class.forName("com.alepo.license.LicenseExpiryNotificationSender");
            Method method = LicenseExpiryNotificationSender.getMethod("getInstance");
            session.setAttribute("LicenseExpiryNotificationSender", method.invoke(null));
        }
        catch (Exception e)
        {
            _log.error(e.getMessage());
        }
    }

    /** The _log. */
    private static Log _log = LogFactory.getLog(DefaultLandingPage.class);
}
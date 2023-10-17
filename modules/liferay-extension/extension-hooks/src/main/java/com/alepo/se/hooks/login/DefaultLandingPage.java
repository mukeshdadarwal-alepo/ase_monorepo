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
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.util.PropsValues;

import java.util.List;
import java.util.Properties;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


/**
 * This class is not required, as the feature of landing.page is provided by liferay. But
 * the old code also enabled the community log and role based timout extenstion so it is
 * changed to accomodate only those changes and without re-naming
 *
 */
@Component(immediate = true, enabled = true, property = "key=login.events.post", service = LifecycleAction.class)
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
            _log.info("DefaultLandingPage Action");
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
        try
        {
            _log.info("Checking Communities to get the Default landing page");
            User user = PortalUtil.getUser(request);
            boolean enableCommunityLogo = GetterUtil.getBoolean(ConfUtil.getInstance().getKeyValue("Misc", "enableCommunityLogo", StringPool.BLANK),
                    false);
            if (enableCommunityLogo)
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
            // PropsUtil.getProperties(PropsKeys.SESSION_TIMEOUT, false);
            Properties properties = PropsUtil.getProperties(PropsKeys.SESSION_TIMEOUT + ".role", false);
            if (properties.size() > 0)
            {
                int sessionTimeout = PropsValues.SESSION_TIMEOUT;
                long[] roleids1 = user.getRoleIds();
                int roleTimeOut = 0;
                for (long id : roleids1)
                {
                    String roleName = RoleLocalServiceUtil.getRole(id).getName().replace(" ", "");
                    String propName = PropsKeys.SESSION_TIMEOUT + "." + roleName;
                    int propTimeOut = GetterUtil.getInteger(PropsUtil.get(propName));
                    if (propTimeOut > roleTimeOut)
                        roleTimeOut = propTimeOut;
                }
                if (roleTimeOut != 0)
                    sessionTimeout = roleTimeOut * 60;
                int sessionTimeoutMinute = sessionTimeout * 60;
                request.getSession().setMaxInactiveInterval(sessionTimeoutMinute);
            }
        }
        catch (Exception ex)
        {
            _log.fatal(ex);
        }
    }

    /** The _log. */
    private static Log _log = LogFactory.getLog(DefaultLandingPage.class);
}
/*
 * Alepo Copyright
 */
package com.alepo.se.extension.hooks.login;

import com.alepo.se.extension.keycloak.KeycloakService;
import com.alepo.se.extension.keycloak.KeycloakUtil;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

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
public class AssignRoleToUnknownKeycloakUser implements LifecycleAction
{

    @Activate
    public void activate()
    {
    }


    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        _log.info("AssignGroupToUnknownKeycloakUser Logout Post Action");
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
            _log.info("Assigning keycloak roles to user ");
            User user = PortalUtil.getUser(request);
            // Assign role from keycloak
            KeycloakUtil.getInstance().fetchRoleFromKeycloakAndAssignToLiferayUser(user);
        }
        catch (Exception ex)
        {
            _log.fatal(ex);
        }
    }

    /** The _log. */
    private static Log _log = LogFactory.getLog(AssignRoleToUnknownKeycloakUser.class);
}
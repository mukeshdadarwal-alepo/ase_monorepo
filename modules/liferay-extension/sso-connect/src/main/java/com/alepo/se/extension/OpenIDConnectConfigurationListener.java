package com.alepo.se.extension;

import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;

import java.util.List;
import java.util.stream.Collectors;

import org.osgi.service.cm.ConfigurationEvent;
import org.osgi.service.cm.ConfigurationListener;
import org.osgi.service.component.annotations.Component;


/**
 * This class is created to resolve a sequence bug , introduced by sso factory
 * implementation. In which OIDC config is created after role provisioning, because of it
 * the roles are not provisioned to keycloak on first restart, so this class listen on the
 * OIDC configuration , and the configuration is updated this class updates all the roles
 * , which provisionins the missing roles to keycloak.
 * 
 * @author Jitendra.Jaware
 *
 */
@Component(immediate = true, service = ConfigurationListener.class)
public class OpenIDConnectConfigurationListener implements ConfigurationListener
{

    private static final Log _log = LogFactoryUtil.getLog(OpenIDConnectConfigurationListener.class);
    private static final String FACTORY_PID = "com.liferay.portal.security.sso.openid.connect.internal.configuration.OpenIdConnectProviderConfiguration";


    @Override
    public void configurationEvent(ConfigurationEvent event)
    {
        _log.info("In configurationEvent" + event);
        String factoryPid = event.getFactoryPid();
        String pid = event.getPid();
        // Check if this is our targeted configuration
        if (FACTORY_PID.equals(factoryPid))
        {
            int type = event.getType();
            if (type == ConfigurationEvent.CM_UPDATED)
            {
                _log.info("OpenID Connect configuration was updated for PID: " + pid);
                // Add your custom logic here to handle the update event
                updateRoles();
            }
            else if (type == ConfigurationEvent.CM_DELETED)
            {
                _log.info("OpenID Connect configuration was deleted for PID: " + pid);
            }
        }
    }


    /**
     * TODO: The following method should be changed to get roles for the specific company.
     */
    private void updateRoles()
    {
        try
        {
            List<Role> roles = RoleLocalServiceUtil.getRoles(0, RoleLocalServiceUtil.getRolesCount());
            _log.info("Updating " + roles.size() + " roles");
            // Filter and update the roles with specified subtypes
            roles.stream().filter(role -> role.getSubtype().equalsIgnoreCase("System Admin") || role.getSubtype().equalsIgnoreCase("Affiliate Admin"))
                    .forEach(role -> {
                        try
                        {
                            // Make your updates to the role here
                            // For example:
                            role.setDescription("Updated " + role.getSubtype() + " role");
                            // Save the updated role
                            RoleLocalServiceUtil.updateRole(role);
                            _log.info("Successfully updated role: " + role.getName());
                        }
                        catch (Exception e)
                        {
                            _log.error("Error updating role " + role.getName() + ": " + e.getMessage(), e);
                        }
                    });
            _log.info("Role update process completed");
        }
        catch (Exception e)
        {
            _log.error("Failed to update roles: " + e.getMessage(), e);
            throw new SystemException("Error updating roles", e);
        }
    }
}
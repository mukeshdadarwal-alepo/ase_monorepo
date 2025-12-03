package com.alepo.se.extension;

import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.util.Dictionary;
import java.util.List;
import java.util.stream.Collectors;

import org.osgi.service.cm.Configuration;
import org.osgi.service.cm.ConfigurationAdmin;
import org.osgi.service.cm.ConfigurationEvent;
import org.osgi.service.cm.ConfigurationListener;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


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
                _log.info("OIDC Configuration updated pid :" + pid + " factoryPid:" + factoryPid);
                // Get the updated configuration
                long companyId = getCompanyId(pid);
                _log.info("OpenID Connect configuration was updated for PID: " + pid + ", companyId: " + companyId);
                // Add your custom logic here to handle the update event
                updateRoles(companyId);
            }
            else if (type == ConfigurationEvent.CM_DELETED)
            {
                _log.info("OpenID Connect configuration was deleted for PID: " + pid);
            }
        }
    }


    private long getCompanyId(String pid)
    {
        long companyId = 0;
        try
        {
            companyId = PortalUtil.getDefaultCompanyId();
            _log.info("Dafault companyId :" + companyId);
            Configuration configuration = _configurationAdmin.getConfiguration(pid, null);
            Dictionary<String, Object> properties = configuration.getProperties();
            Object companyIdObj = properties.get("companyId");
            if (companyIdObj != null)
            {
                companyId = Long.parseLong(companyIdObj.toString());
                _log.info("Found companyId in configuration: " + companyId);
            }
            _log.info("properties:" + properties);
        }
        catch (Exception e)
        {
            _log.warn("Failed to get companyId from configuration using default companyId " + companyId);
        }
        _log.info("Found companyId :" + companyId);
        return companyId;
    }


    /**
     * TODO: The following method should be changed to get roles for the specific company.
     * 
     * @param companyId
     */
    private void updateRoles(long companyId)
    {
        try
        {
            _log.info("In updateRoles for companyId " + companyId);
            List<Role> roles;
            if (companyId == 0)
            {
                roles = RoleLocalServiceUtil.getRoles(0, RoleLocalServiceUtil.getRolesCount());
            }
            else
            {
                roles = RoleLocalServiceUtil.getRoles(companyId);
            }
            // Filter and update the roles with specified subtypes
            roles = roles.stream()
                    .filter(role -> role.getSubtype().equalsIgnoreCase("System Admin") || role.getSubtype().equalsIgnoreCase("Affiliate Admin"))
                    .collect(Collectors.toList());
            _log.info("Updating " + roles.size() + " roles");
            roles.forEach(role -> {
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

    @Reference
    private ConfigurationAdmin _configurationAdmin;
}
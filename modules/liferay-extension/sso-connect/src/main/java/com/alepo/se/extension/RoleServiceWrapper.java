package com.alepo.se.extension;

import com.alepo.se.extension.keycloak.KeycloakUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.service.RoleLocalService;
import com.liferay.portal.kernel.service.RoleLocalServiceWrapper;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceWrapper;

import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;


/**
 * The RoleServiceWrapper class extends RoleLocalServiceWrapper to provide additional
 * business logic or decoration over the standard role services. It serves as a
 * higher-level service interface to interact with role-related operations.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class RoleServiceWrapper extends RoleLocalServiceWrapper
{

    // Thread pool for Keycloak operations
    private ExecutorService keycloakThreadPool;
    public Log _logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Initializes the component, setting up the thread pool for Keycloak operations.
     */
    @Activate
    protected void activate()
    {
        // Create a fixed-size thread pool for Keycloak operations
        keycloakThreadPool = Executors.newFixedThreadPool(5);
        _logger.info("Keycloak thread pool initialized");
    }


    /**
     * Cleans up resources when the component is deactivated.
     */
    @Deactivate
    protected void deactivate()
    {
        // Shutdown the thread pool when the component is deactivated
        if (keycloakThreadPool != null && !keycloakThreadPool.isShutdown())
        {
            keycloakThreadPool.shutdown();
            _logger.info("Keycloak thread pool shutdown");
        }
    }


    /**
     * Sets the RoleLocalService instance to be used by this wrapper. This method is
     * typically used for setting the service through dependency injection.
     * 
     * @param roleLocalService The RoleLocalService instance to set.
     *
     * @AIGeneratedComment.
     */
    @Reference(unbind = "-")
    private void serviceSetter(RoleLocalService roleLocalService)
    {
        setWrappedService(roleLocalService);
    }


    /**
     * Default constructor for the RoleServiceWrapper class. Initializes a new instance of
     * the wrapper for role services.
     *
     * @AIGeneratedComment.
     */
    public RoleServiceWrapper()
    {
        super(null);
    }


    /**
     * Submits a Keycloak operation to the thread pool.
     * 
     * @param task The runnable task to be executed by the thread pool
     */
    private void executeKeycloakOperation(Runnable task)
    {
        long companyId = CompanyThreadLocal.getCompanyId();
        if (keycloakThreadPool != null && !keycloakThreadPool.isShutdown())
        {
            keycloakThreadPool.submit(() -> {
                try
                {
                    CompanyThreadLocal.setCompanyId(companyId);
                    task.run();
                }
                catch (Exception e)
                {
                    _logger.error("Error executing Keycloak operation", e);
                }
            });
        }
        else
        {
            _logger.warn("Keycloak thread pool is not available. Executing operation in the current thread.");
            try
            {
                CompanyThreadLocal.setCompanyId(companyId);
                task.run();
            }
            catch (Exception e)
            {
                _logger.error("Error executing Keycloak operation", e);
            }
        }
    }


    /**
     * Creates a new role with detailed information including name, title, and description
     * maps for different locales, and associates it with a specific class and user. The
     * role type and subtype are also specified. This method can throw a PortalException
     * if role creation fails.
     * 
     * @param userId The ID of the user creating the role.
     * @param className The name of the class with which the role is associated.
     * @param classPK The primary key of the class.
     * @param name The name of the new role.
     * @param titleMap The map of locale-specific titles for the role.
     * @param descriptionMap The map of locale-specific descriptions for the role.
     * @param type The type of the role (e.g., regular, organization, etc.).
     * @param subtype An optional subtype for the role.
     * @param serviceContext Additional data and context for the service call.
     * @return The newly created role object.
     * @throws PortalException If the role cannot be created due to various reasons like
     *             validation errors or system issues.
     *
     * @AIGeneratedComment.
     */
    @Override
    public Role addRole(long userId, String className, long classPK, String name, java.util.Map<java.util.Locale, String> titleMap,
            java.util.Map<java.util.Locale, String> descriptionMap, int type, String subtype, ServiceContext serviceContext) throws PortalException
    {
        Role role;
        try
        {
            role = super.addRole(userId, className, classPK, name, titleMap, descriptionMap, type, subtype, serviceContext);
            final String finalName = name;
            final String finalDescription = getDescription(descriptionMap, serviceContext);
            executeKeycloakOperation(() -> KeycloakUtil.getInstance().addKeycloakRole(finalName, finalDescription));
        }
        catch (PortalException e)
        {
            throw e;
        }
        return role;
    }


    /**
     * Retrieves the description for a role from a map of locale-specific descriptions
     * based on the locale of the service context. If the description for the specific
     * locale is not available, a default locale description is used.
     * 
     * @param descriptionMap The map containing locale-specific descriptions.
     * @param serviceContext The service context to determine the locale for the
     *            description.
     * @return The description in the appropriate locale, or a default locale description
     *         if not found.
     *
     * @AIGeneratedComment.
     */
    private String getDescription(Map<Locale, String> descriptionMap, ServiceContext serviceContext)
    {
        String description = StringPool.BLANK;
        try
        {
            if (serviceContext != null)
            {
                description = descriptionMap.get(serviceContext.getLocale());
            }
            else
            {
                Company company = CompanyLocalServiceUtil.getCompany(CompanyThreadLocal.getCompanyId());
                description = descriptionMap.get(company.getLocale());
            }
        }
        catch (Exception e)
        {
            _logger.error("Error getting description", e);
        }
        return description;
    }


    /**
     * Adds a new role to the system using the role object provided.
     * 
     * @param role The new role object to be added.
     * @return The newly created role object with generated identifiers.
     *
     * @AIGeneratedComment.
     */
    @Override
    public Role addRole(Role role)
    {
        try
        {
            role.setCompanyId(CompanyThreadLocal.getCompanyId());
            role = super.addRole(role);
            final String roleName = role.getName();
            final String roleDescription = role.getDescription();
            executeKeycloakOperation(() -> KeycloakUtil.getInstance().addKeycloakRole(roleName, roleDescription));
        }
        catch (RuntimeException e)
        {
            throw e;
        }
        return role;
    }


    /**
     * Updates a role's name, title, and description based on the provided locale-specific
     * maps, and assigns a subtype. This method also utilizes a ServiceContext for
     * additional context during the update.
     * 
     * @param roleId The ID of the role to update.
     * @param name The new name for the role.
     * @param titleMap The locale-specific titles for the role.
     * @param descriptionMap The locale-specific descriptions for the role.
     * @param subtype The subtype to assign to the role.
     * @param serviceContext The context of the service call to provide additional
     *            information.
     * @return The updated role object.
     *
     * @AIGeneratedComment.
     */
    @Override
    public Role updateRole(long roleId, String name, java.util.Map<java.util.Locale, String> titleMap,
            java.util.Map<java.util.Locale, String> descriptionMap, String subtype, ServiceContext serviceContext)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        Role role;
        try
        {
            role = super.updateRole(roleId, name, titleMap, descriptionMap, subtype, serviceContext);
            final String roleName = role.getName();
            final String roleDescription = role.getDescription();
            executeKeycloakOperation(() -> KeycloakUtil.getInstance().addKeycloakRole(roleName, roleDescription));
        }
        catch (RuntimeException e)
        {
            throw e;
        }
        return role;
    }


    /**
     * Updates the details of an existing role with the new information provided in the
     * role object.
     * 
     * @param role The role with updated information to be saved.
     * @return The updated role object reflecting the changes made.
     *
     * @AIGeneratedComment.
     */
    @Override
    public Role updateRole(Role role)
    {
        try
        {
            role = super.updateRole(role);
            final String roleName = role.getName();
            final String roleDescription = role.getDescription();
            executeKeycloakOperation(() -> KeycloakUtil.getInstance().addKeycloakRole(roleName, roleDescription));
        }
        catch (RuntimeException e)
        {
            throw e;
        }
        return role;
    }


    /**
     * Removes the specified role from the system.
     * 
     * @param role The role to be deleted.
     * @return The deleted role object.
     *
     * @AIGeneratedComment.
     */
    @Override
    public Role deleteRole(Role role)
    {
        try
        {
            role = super.deleteRole(role);
            final Role finalRole = role;
            executeKeycloakOperation(() -> {
                try
                {
                    KeycloakUtil.getInstance().deleteRole(finalRole);
                }
                catch (Exception e)
                {
                    _logger.error("Error deleting Keycloak role", e);
                }
            });
        }
        catch (PortalException e)
        {
            _logger.error("Error deleting role", e);
        }
        return role;
    }
}
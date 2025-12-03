package com.alepo.se.taglib.util;

import com.alepo.se.extension.model.RoleMapping;
import com.alepo.se.extension.service.RoleMappingLocalServiceUtil;
import com.alepo.se.workflow.pojo.Subsystem;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;


/**
 * The RoleBasedAccessUtility class provides utilities for role-based access control.
 *
 * This class includes methods to retrieve role information, such as role lists and
 * mappings, which are essential for managing user permissions and access within the
 * system. It follows the singleton design pattern to ensure consistent role management.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public final class RoleBasedAccessUtility
{

    private static Log logger = LogFactoryUtil.getLog(RoleBasedAccessUtility.class);
    private static RoleBasedAccessUtility roleBasedAccessUtility = null;


    /**
     * Private constructor for RoleBasedAccessUtility. This constructor is private to
     * prevent instantiation of the utility class from outside, enforcing the singleton
     * pattern.
     *
     * @AIGeneratedComment.
     */
    private RoleBasedAccessUtility()
    {
    }


    /**
     * Provides the singleton instance of the RoleBasedAccessUtility class. This method
     * ensures that only one instance of the utility class is used throughout the
     * application, following the singleton design pattern.
     *
     * @return The single instance of RoleBasedAccessUtility.
     *
     * @AIGeneratedComment.
     */
    public static RoleBasedAccessUtility getInstance()
    {
        if (roleBasedAccessUtility == null)
        {
            roleBasedAccessUtility = new RoleBasedAccessUtility();
        }
        return roleBasedAccessUtility;
    }


    /**
     * Enhances an existing role map with additional roles based on the specified portlet.
     * This method may alter the input roleMap by adding roles that are specific to the
     * given portlet.
     *
     * @param roleMap The original map of role IDs to role names.
     * @param portletNameVar The name of the portlet for which roles are to be added.
     * @return An updated map including roles relevant to the specified portlet.
     * @throws Exception if there is an error during the update process.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    public Map<Long, String> getRoleMap(Map<Long, String> roleMap, String portletNameVar) throws Exception
    {
        Map<String, String> liferayRoleNameMap = getLiferayRolesMap();
        try
        {
            String sqlRoleQuery = SqlQueriesUtil.getInstance().getQuery("ROLEBASEACCESS.ROLEQUERY");
            String[] sqlRoleQueryFilter = new String[]{"VIEW", portletNameVar};
            Map<String, Class<?>> classMap = new HashMap<String, Class<?>>();
            classMap.put("Role_", Role.class);
            // TODO : Check why the query is used
            // List<Role> roleList = (List)
            // CustomQueryLocalServiceUtil.queryResultSet(sqlRoleQuery,
            // sqlRoleQueryFilter, classMap, null);
            List<Role> roleList = (List) RoleLocalServiceUtil.getRoles(0, RoleLocalServiceUtil.getRolesCount());
            for (Role role : roleList)
            {
                Long roleId = role.getRoleId();
                String roleName = role.getName();
                if (liferayRoleNameMap.containsKey(roleName))
                {
                    // logger.debug(roleName+" Role is not for permission.");
                }
                else
                    roleMap.put(roleId, roleName);
            }
        }
        catch (Exception e)
        {
            logger.error(e.getMessage());
        }
        return roleMap;
    }


    /**
     * Gathers a map of all role IDs to their names. This is a general-purpose method used
     * to get a quick lookup for roles across the system.
     *
     * @return A Map with role IDs as keys and role names as values.
     *
     * @AIGeneratedComment.
     */
    public Map<Long, String> getRoleMap()
    {
        return getRoleList().stream().collect(Collectors.toMap(Role::getRoleId, Role::getName));
    }


    /**
     * Obtains a map of system admin role IDs to their respective role names. Utilized for
     * converting role IDs to names within the scope of system administrators.
     *
     * @return A Map with role IDs as keys and their corresponding role names as values.
     * @throws Exception if a problem occurs during data retrieval or map creation.
     *
     * @AIGeneratedComment.
     */
    public Map<Long, String> getSystemAdminRoleMap() throws Exception
    {
        return getRoleList().stream().filter(role -> role.getSubtype().equalsIgnoreCase("System Admin"))
                .collect(Collectors.toMap(Role::getRoleId, Role::getName));
    }


    /**
     * Acquires a mapping of affiliate admin role IDs to their names. This method assists
     * in translating role IDs into human-readable names, specifically for affiliate admin
     * roles.
     *
     * @return A Map with role IDs as keys and role names as values.
     * @throws Exception if there is an issue retrieving the data or constructing the map.
     *
     * @AIGeneratedComment.
     */
    public Map<Long, String> getAffiliateAdminRoleMap() throws Exception
    {
        return getRoleList().stream().filter(role -> role.getSubtype().equalsIgnoreCase("Affiliate Admin"))
                .collect(Collectors.toMap(Role::getRoleId, Role::getName));
    }


    /**
     * Fetches a mapping of affiliate admin role names to their corresponding IDs. This
     * method is useful for resolving role names to their database IDs in the context of
     * affiliate administrator roles.
     *
     * @return A Map with role names as keys and their corresponding IDs as values.
     * @throws Exception if there is an error during database access or map construction.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Long> getAffiliateAdminRoleIdNameMap() throws Exception
    {
        return getRoleList().stream().filter(role -> role.getSubtype().equalsIgnoreCase("Affiliate Admin"))
                .collect(Collectors.toMap(Role::getName, Role::getRoleId));
    }


    /**
     * Retrieves a list of all roles available in the system. This method is typically
     * used to display roles in user interfaces or for performing role-based access
     * checks.
     *
     * @return A list of Role objects representing all the roles.
     *
     * @AIGeneratedComment.
     */
    public List<Role> getRoleList()
    {
        List<Role> groupRelatedRoles = new ArrayList<Role>();
        try
        {
            Group group = GroupLocalServiceUtil.getGroup(CompanyThreadLocal.getCompanyId(), "admin");
            groupRelatedRoles = RoleLocalServiceUtil.getGroupRelatedRoles(group.getGroupId()).stream().filter(item -> item.getType() == 1)
                    .collect(Collectors.toList());
        }
        catch (PortalException e)
        {
            logger.error("Error occurred in get role list: " + e.getMessage());
        }
        return groupRelatedRoles;
    }


    @SuppressWarnings({"unchecked", "rawtypes"})
    /**
     * Retrieves a list of role IDs for roles within the Liferay platform. This method is
     * used to obtain a list of all role IDs, which can be used for role checks,
     * assignments, or other operations that require role identification through IDs
     * rather than names.
     *
     * @return A list of role IDs for Liferay roles.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    public List<Long> getLiferayRoles()
    {
        Map<String, String> liferayRoleNameMap = getLiferayRolesMap();
        List<Long> longList = new ArrayList<Long>();
        try
        {
            List<Role> listLiferayRole = (List) RoleLocalServiceUtil.getRoles(0, RoleLocalServiceUtil.getRolesCount());
            for (Role role : listLiferayRole)
            {
                if (liferayRoleNameMap.containsKey(role.getName()))
                {
                    longList.add(role.getRoleId());
                }
            }
        }
        catch (SystemException e)
        {
            logger.error(e);
            logger.debug(e.getMessage());
        }
        return longList;
    }


    /**
     * Retrieves a map of Liferay roles with their names and descriptions. This method is
     * used to provide a list of roles within the Liferay platform for administrative or
     * display purposes. The map's keys are the role names, and the values are
     * descriptions of the roles.
     *
     * @return A map containing role names as keys and their descriptions as values.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    public Map<String, String> getLiferayRolesMap()
    {
        Map<String, String> liferayRoleNameMap = new HashMap<String, String>();
        liferayRoleNameMap.put("Administrator", "Administrator");
        liferayRoleNameMap.put("Guest", "Guest");
        liferayRoleNameMap.put("Owner", "Owner");
        liferayRoleNameMap.put("Power User", "Power User");
        liferayRoleNameMap.put("User", "User");
        liferayRoleNameMap.put("Community Administrator", "Community Administrator");
        liferayRoleNameMap.put("Community Member", "Community Member");
        liferayRoleNameMap.put("Community Owner", "Community Owner");
        liferayRoleNameMap.put("Organization Administrator", "Organization Administrator");
        liferayRoleNameMap.put("Organization Member", "Organization Member");
        liferayRoleNameMap.put("Organization Owner", "Organization Owner");
        liferayRoleNameMap.put("Affiliate Admin", "Affiliate Admin");
        return liferayRoleNameMap;
    }


    /**
     * Retrieves the role name of the end customer associated with the current context or
     * session. This method is used to identify the role of the end user to enforce
     * role-based access control or to tailor the user experience based on the user's
     * role.
     *
     * @return The role name of the end customer.
     * @throws Exception if there is an issue retrieving the role name.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    public String getEndCustomerRole() throws Exception
    {
        String subtype = "End Customer";
        String endCustomerRoleId = "0";
        DynamicQuery queryEndCustomer = RoleLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("subtype").eq(subtype));
        List<Role> listEndCustomerRole = (List) RoleLocalServiceUtil.dynamicQuery(queryEndCustomer);
        if (null != listEndCustomerRole && 0 < listEndCustomerRole.size())
        {
            for (Role role : listEndCustomerRole)
            {
                endCustomerRoleId = String.valueOf(role.getRoleId());
            }
        }
        logger.debug("endCustomerRoleId:" + endCustomerRoleId);
        return endCustomerRoleId;
    }


    /**
     * Retrieves the user ID of the end customer associated with the current context or
     * session. This method is typically used in scenarios where it is necessary to
     * identify the end user to apply business logic or perform operations specific to
     * that user.
     *
     * @return The user ID of the end customer.
     * @throws Exception if there is an issue retrieving the user ID.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    public String getEndCustomerUserId() throws Exception
    {
        return "0";
    }


    /**
     * Retrieves the ID of the role specified by the roleName. This method looks up the
     * role in the system and returns the unique ID associated with that role. It is
     * commonly used to convert role names to their corresponding IDs for database
     * operations or role checks.
     *
     * @param roleName The name of the role whose ID is being retrieved.
     * @return The ID of the role, or throws an exception if the role does not exist.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public long getRoleIdByName(String roleName)
    {
        long roleId = 0;
        try
        {
            Role fetchRole = RoleLocalServiceUtil.fetchRole(CompanyThreadLocal.getCompanyId(), roleName);
            roleId = fetchRole.getRoleId();
        }
        catch (SystemException e)
        {
            logger.error(e);
        }
        return roleId;
    }


    /**
     * Retrieves a map of all system roles available within the application. The map's
     * keys are the role names, and the values are the corresponding unique role IDs. This
     * method is typically used to get a comprehensive view of all roles for management or
     * administrative purposes.
     *
     * @return A map of all system role names to their corresponding role IDs.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Long> getSystemRoles()
    {
        return getRoleList().stream()
                .filter(role -> role.getSubtype().equalsIgnoreCase("System Admin") || role.getSubtype().equalsIgnoreCase("Affiliate Admin"))
                .collect(Collectors.toMap(Role::getName, Role::getRoleId));
    }


    /**
     * Populates the provided map with child roles associated with the given parentRole.
     * This method is used to determine hierarchical role relationships, where a parent
     * role encompasses multiple child roles with more specific permissions. The
     * systemAdminRoleMap is updated to reflect these child roles.
     *
     * @param parentRole The name of the parent role.
     * @param systemAdminRoleMap The map to be updated with child role information.
     * @throws Exception if there is an issue determining the child roles.
     *
     * @AIGeneratedComment.
     */
    public void getChildRoleByParentRole(String parentRole, Map<String, Long> systemAdminRoleMap) throws Exception
    {
        logger.debug("parentRole is ------------------------------------" + parentRole);
        long roleId = getRoleIdByName(parentRole);
        if (roleId != 0)
            systemAdminRoleMap.put(parentRole, roleId);
        DynamicQuery dqRole = RoleMappingLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("parentRole").eq(parentRole));
        List<RoleMapping> applicationRoles = (List) RoleMappingLocalServiceUtil.dynamicQuery(dqRole);
        if (applicationRoles.size() > 0)
        {
            for (RoleMapping roleMapping : applicationRoles)
            {
                logger.debug("child role is ------------------------------------" + roleMapping.getChildRole());
                if (!systemAdminRoleMap.containsKey(roleMapping.getChildRole()))
                {
                    logger.debug("calling child role for ------------------------------------" + roleMapping.getChildRole());
                    getChildRoleByParentRole(roleMapping.getChildRole(), systemAdminRoleMap);
                }
            }
        }
    }


    /**
     * Populates the provided map with parent roles associated with the given childRole.
     * This method is used to determine hierarchical role relationships, where a child
     * role is a subset of permissions within a parent role. The systemAdminRoleMap is
     * updated to include these relationships.
     *
     * @param childRole The name of the child role.
     * @param systemAdminRoleMap The map to be updated with parent role information.
     * @throws Exception if there is an issue determining the parent roles.
     *
     * @AIGeneratedComment.
     */
    public void getParentRoleByChildRole(String childRole, Map<String, Long> systemAdminRoleMap) throws Exception
    {
        DynamicQuery dqRole = RoleMappingLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("childRole").eq(childRole));
        List<RoleMapping> applicationRoles = (List) RoleMappingLocalServiceUtil.dynamicQuery(dqRole);
        if (applicationRoles.size() > 0)
        {
            for (RoleMapping roleMapping : applicationRoles)
            {
                long roleId = getRoleIdByName(roleMapping.getChildRole());
                if (roleId != 0)
                    systemAdminRoleMap.put(roleMapping.getChildRole(), roleId);
            }
        }
    }


    /**
     * Retrieves a map of application roles associated with the specified user ID. The
     * map's keys are role names, and the values are the corresponding role IDs. This
     * method is typically used to quickly look up the role IDs based on role names for a
     * given user.
     *
     * @param liferayUserId The ID of the user whose application roles are being
     *            retrieved.
     * @return A map of role names to role IDs for the specified user.
     * @throws PortalException if there is an issue accessing the user's application
     *             roles.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    public Map<String, Long> getApplicationRoleMap(long liferayUserId) throws PortalException
    {
        if (hasRole("Administrator", liferayUserId))
        {
            return getSystemRoles();
        }
        else
        {
            Map<String, Long> applicationRoleMap = new TreeMap<String, Long>();
            User user = UserLocalServiceUtil.getUser(liferayUserId);
            List<Role> roles = user.getRoles();
            for (Role role : roles)
            {
                try
                {
                    String liferayRoleName = role.getName();
                    Map<String, Long> applicationParentRoleMap = new TreeMap<String, Long>();
                    getParentRoleByChildRole(liferayRoleName, applicationParentRoleMap);
                    getChildRoleByParentRole(liferayRoleName, applicationRoleMap);
                    applicationRoleMap.remove(liferayRoleName);
                }
                catch (Exception e)
                {
                    logger.debug("Role not found with role id" + role.getRoleId());
                }
            }
            return applicationRoleMap;
        }
    }


    /**
     * Checks if the specified user has the role with the given roleName. This method
     * queries the user's roles and compares them against the provided roleName to
     * determine if the user has been granted the specified role.
     *
     * @param roleName The name of the role to check.
     * @param liferayUserId The ID of the user whose roles are being checked.
     * @return true if the user has the role, false otherwise.
     * @throws PortalException if there is an issue accessing the user's role information.
     *
     * @AIGeneratedComment.
     */
    public boolean hasRole(String roleName, long liferayUserId) throws PortalException
    {
        User user = UserLocalServiceUtil.getUser(liferayUserId);
        List<Role> roles = user.getRoles();
        for (Role role : roles)
        {
            if (role.getName().equalsIgnoreCase(roleName))
                return true;
        }
        return false;
    }


    public static boolean hasAllowedApiRole(long companyId, long userId)
    {
        boolean isUserHasAllowedApiRoles = false;
        String[] allowedRoles = Subsystem.ALLOWED_API_ROLES_FOR_API.split(",");
        for (String allowedRole : allowedRoles)
        {
            try
            {
                if (UserLocalServiceUtil.hasRoleUser(companyId, allowedRole, userId, true))
                {
                    isUserHasAllowedApiRoles = true;
                    return isUserHasAllowedApiRoles;
                }
            }
            catch (PortalException e)
            {
                logger.error("unable to validate role " + allowedRole);
            }
        }
        return isUserHasAllowedApiRoles;
    }
}

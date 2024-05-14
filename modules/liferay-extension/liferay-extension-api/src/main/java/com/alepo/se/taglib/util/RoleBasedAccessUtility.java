/*
 * Alepo Copyright
 */
package com.alepo.se.taglib.util;

import com.alepo.se.extension.model.RoleMapping;
import com.alepo.se.extension.service.RoleMappingLocalServiceUtil;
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
 * The class RoleBasedAccessUtility allows role based access and is responsible for
 * restricting system access to authorized users.
 *
 */
public final class RoleBasedAccessUtility
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(RoleBasedAccessUtility.class);
    /** The role based access utility. */
    private static RoleBasedAccessUtility roleBasedAccessUtility = null;


    /**
     * Instantiates a new role based access utility.
     */
    private RoleBasedAccessUtility()
    {
    }


    /**
     * Returns the single instance of role based access utility.
     *
     * @return single instance of RoleBasedAccessUtility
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
     * Returns the role map based on map and portlet name variable.
     *
     * @param roleMap the role map
     * @param portletNameVar the portlet name var
     * @return the role map
     * @throws Exception the exception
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
     * Returns the role map.
     *
     * @return the role map
     * @throws Exception the exception
     */
    public Map<Long, String> getRoleMap()
    {
        return getRoleList().stream().collect(Collectors.toMap(Role::getRoleId, Role::getName));
    }


    /**
     * Returns the system admin role map.
     *
     * @return the system admin role map
     * @throws Exception the exception
     */
    public Map<Long, String> getSystemAdminRoleMap() throws Exception
    {
        return getRoleList().stream().filter(role -> role.getSubtype().equalsIgnoreCase("System Admin"))
                .collect(Collectors.toMap(Role::getRoleId, Role::getName));
    }


    /**
     * Returns the affiliate admin role map.
     *
     * @return the affiliate admin role map
     * @throws Exception the exception
     */
    public Map<Long, String> getAffiliateAdminRoleMap() throws Exception
    {
        return getRoleList().stream().filter(role -> role.getSubtype().equalsIgnoreCase("Affiliate Admin"))
                .collect(Collectors.toMap(Role::getRoleId, Role::getName));
    }


    public Map<String, Long> getAffiliateAdminRoleIdNameMap() throws Exception
    {
        return getRoleList().stream().filter(role -> role.getSubtype().equalsIgnoreCase("Affiliate Admin"))
                .collect(Collectors.toMap(Role::getName, Role::getRoleId));
    }


    /**
     * Returns the role list.
     *
     * @return the role list
     * @throws Exception the exception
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


    /**
     * Returns the liferay roles.
     *
     * @return the liferay roles
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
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
     * Returns the liferay role map.
     *
     * @return the liferay roles map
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
     * Returns the end customer role.
     *
     * @return the end customer role
     * @throws Exception the exception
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
     * Returns the end customer user id.
     *
     * @return the end customer user id
     * @throws Exception the exception
     */
    @Deprecated
    public String getEndCustomerUserId() throws Exception
    {
        return "0";
    }


    /**
     * Returns the role id based on name.
     *
     * @param roleName the role name
     * @return the role id by name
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
     * Returns the system roles.
     *
     * @return the system roles
     * @throws Exception the exception
     */
    public Map<String, Long> getSystemRoles()
    {
        return getRoleList().stream()
                .filter(role -> role.getSubtype().equalsIgnoreCase("System Admin") || role.getSubtype().equalsIgnoreCase("Affiliate Admin"))
                .collect(Collectors.toMap(Role::getName, Role::getRoleId));
    }


    /**
     * Returns the child role based on parent role.
     *
     * @param parentRole the parent role
     * @param systemAdminRoleMap the system admin role map
     * @return the child role by parent role
     * @throws Exception the exception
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
     * Returns the parent role based on child role.
     *
     * @param childRole the child role
     * @param systemAdminRoleMap the system admin role map
     * @return the parent role by child role
     * @throws Exception the exception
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
     * Returns the application role map.
     *
     * @param liferayUserId the liferay user id
     * @return the application role map
     * @throws PortalException
     * @throws Exception the exception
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
     * Checks for role.
     *
     * @param roleName the role name
     * @param liferayUserId the liferay user id
     * @return true, if successful
     * @throws PortalException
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
    /*
     * public boolean hasAffiliateAdminTypeRole(long liferayUserId) throws Exception {
     * User user = UserLocalServiceUtil.getUser(liferayUserId); List<Role> roles =
     * user.getRoles(); for (Role role : roles) { if
     * (role.getName().toUpperCase().contains("ADMIN") &&
     * role.getSubtype().equalsIgnoreCase("Affiliate Admin")) return true; } return false;
     * }
     */
}

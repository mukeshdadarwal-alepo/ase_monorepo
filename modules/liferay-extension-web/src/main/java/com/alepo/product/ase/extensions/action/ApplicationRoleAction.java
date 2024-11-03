package com.alepo.product.ase.extensions.action;

import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.extension.constants.LiferayExtensionErrorKeys;
import com.alepo.se.extension.model.RoleMapping;
import com.alepo.se.extension.service.RoleMappingLocalServiceUtil;
import com.alepo.se.workflow.audit.AuditTrailHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.util.List;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;

import org.apache.commons.lang.ArrayUtils;


/**
 * The ApplicationRoleAction class extends the functionality of a GenericCRUDPortlet. This
 * class is designed to handle the CRUD (Create, Read, Update, Delete) operations for
 * application roles within a portlet. It provides a structured way to manage application
 * roles and their associated permissions, ensuring that role management is consistent and
 * follows the established portlet framework.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class ApplicationRoleAction extends GenericCRUDPortlet
{

    private static Log _logger = LogFactoryUtil.getLog(ApplicationRoleAction.class);


    @SuppressWarnings({"deprecation", "unchecked"})
    /**
     * The method processSpecific, processes a specific action request for a portlet. It
     * takes an ActionRequest object which encapsulates the incoming request, a PortletURL
     * for potentially generating URLs for the response, and a Class<?> parameter
     * representing the entity related to the action. The method may throw an exception if
     * the processing fails.
     *
     * @param req The action request object containing request information.
     * @param url The portlet URL to be used for generating response URLs.
     * @param entity The class of the entity related to this action.
     * @return An instance of ActionResponseClass representing the outcome of the action.
     * @throws Exception If the processing fails due to any reason. @AIGeneratedComment.
     */
    @Override
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        String msgStatus = "";
        String cmd = req.getParameter("CMD");
        _logger.debug("CMD in Action class " + cmd);
        if (cmd != null && cmd.equals("processRole"))
        {
            Role entityImpl = RoleLocalServiceUtil.createRole(0L);
            try
            {
                String name = ParamUtil.getString(req, "name");
                DynamicQuery duplicateRoleQuery = RoleLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("name").eq(name));
                List<Object> role = RoleLocalServiceUtil.dynamicQuery(duplicateRoleQuery);
                if (role.size() > 0)
                {
                    return new ActionResponseClass(9999, "Duplicate Role Name", role);
                }
                _logger.debug("In Application Role, Request parameterMap:" + req.getParameterMap());
                Role parentRoleType = RoleLocalServiceUtil.getRole(PortalUtil.getCompanyId(req), req.getParameter("parentRole"));
                // entityImpl = (RoleImpl) UIHelper.getObject(req, RoleImpl.class);
                // entityImpl = (Role) UIHelper.getObject(req,
                // UIHelper.returnEntityIMPL(Role.class));
                entityImpl.setName(name);
                entityImpl.setTitle(name);
                long pKey = CounterLocalServiceUtil.increment(Role.class.getName());
                entityImpl.setPrimaryKey(pKey);
                entityImpl.setClassPK(pKey);
                Role firstRole = RoleLocalServiceUtil.getRoles(0, 1).get(0);
                entityImpl.setCompanyId(firstRole.getCompanyId());
                entityImpl.setClassNameId(firstRole.getClassNameId());
                entityImpl.setType(parentRoleType.getType());
                entityImpl.setSubtype(parentRoleType.getSubtype());
                RoleLocalServiceUtil.addRole(entityImpl);
                AuditTrailHelper.getInstance().logAddAuditTrail(entityImpl);
                // Add Roll Mapping
                _logger.debug("calling RoleMappingUtil..");
                RoleMapping roleMappping = (RoleMapping) UIHelper.getObject(req, UIHelper.returnEntityIMPL(RoleMapping.class));
                // RoleMapping roleMappping = new RoleMappingImpl();
                // roleMappping.setMappingIndex(CounterLocalServiceUtil.increment(RoleMapping.class.getName()));
                roleMappping.setParentRole(req.getParameter("parentRole"));
                roleMappping.setChildRole(req.getParameter("name"));
                RoleMappingLocalServiceUtil.addRoleMapping(roleMappping);
                return new ActionResponseClass("addRole", LiferayExtensionErrorKeys.KEY_SUCCESS);
            }
            catch (Exception e)
            {
                // RoleLocalServiceUtil.deleteRole(entityImpl.getPrimaryKey());
                _logger.debug("rollback created role.");
                throw e;
            }
        }
        else if (cmd != null && cmd.equals("deleteRole"))
        {
            _logger.debug("In process......................." + req.getParameterMap());
            String[] pKeys = req.getParameterValues("deleteItem[]");
            boolean isdeleted = false;
            _logger.debug("pKeys" + ArrayUtils.toString(pKeys));
            if ((pKeys != null) && (pKeys.length != 0))
            {
                for (int i = 0; i < pKeys.length; i++)
                {
                    Role role = RoleLocalServiceUtil.getRole(Long.parseLong(pKeys[i]));
                    String parentRole = role.getName();
                    _logger.debug("Role Name To Delete:" + parentRole);
                    DynamicQuery dqRole = RoleMappingLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("parentRole").eq(parentRole));
                    List<RoleMapping> applicationRoles = (List) RoleMappingLocalServiceUtil.dynamicQuery(dqRole);
                    if (applicationRoles.size() > 0)
                    {
                        msgStatus = "Failed To delete Role. " + parentRole + " Role has child roles.";
                        throw new Exception(msgStatus);
                    }
                    else
                    {
                        int count = UserLocalServiceUtil.getRoleUsersCount(role.getRoleId());
                        if (count > 0)
                        {
                            msgStatus = "Failed To delete Role. " + parentRole + " Role is used by system users.";
                            throw new Exception(msgStatus);
                        }
                        else
                        {
                            DynamicQuery dqchildRole = RoleMappingLocalServiceUtil.dynamicQuery()
                                    .add(PropertyFactoryUtil.forName("childRole").eq(role.getName()));
                            List<RoleMapping> childRolelist = (List) RoleMappingLocalServiceUtil.dynamicQuery(dqchildRole);
                            if (childRolelist.size() > 0)
                            {
                                long mappingIndex = childRolelist.get(0).getMappingIndex();
                                _logger.debug("Delete RoleMapping MappingIndex:" + mappingIndex);
                                RoleMappingLocalServiceUtil.deleteRoleMapping(mappingIndex);
                            }
                            _logger.debug("Role Delete:" + role.getName());
                            RoleLocalServiceUtil.deleteRole(role);
                            AuditTrailHelper.getInstance().logDeleteAuditTrail(role);
                            msgStatus = "Role Deleted Successfully";
                        }
                    }
                    isdeleted = true;
                }
            }
            return isdeleted
                    ? new ActionResponseClass("deleteRole", LiferayExtensionErrorKeys.KEY_SUCCESS)
                    : new ActionResponseClass("deleteRole", LiferayExtensionErrorKeys.KEY_FAILED);
        }
        else if (cmd != null && cmd.equals("editRole"))
        {
            String name = ParamUtil.getString(req, "name");
            _logger.debug("Updating Role...");
            String recId = req.getParameter("recId");
            long pKey = Long.parseLong(recId);
            Role entityImpl = RoleLocalServiceUtil.createRole(0L);
            // entityImpl = (Role) UIHelper.getObject(req,
            // UIHelper.returnEntityIMPL(Role.class));
            entityImpl.setName(name);
            entityImpl.setTitle(name);
            entityImpl.setPrimaryKey(pKey);
            Role actualImpl = RoleLocalServiceUtil.getRole(pKey);
            String childRolebeforeUpdate = actualImpl.getName();
            UIHelper.copyBean(actualImpl, entityImpl, req);
            RoleLocalServiceUtil.updateRole(actualImpl);
            AuditTrailHelper.getInstance().logUpdateAuditTrail(actualImpl);
            // Update Roll Mapping
            _logger.debug("calling RoleMappingUtil..");
            DynamicQuery dynamicQuery = RoleMappingLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("childRole").eq(childRolebeforeUpdate));
            List<RoleMapping> roleMapping = (List) RoleMappingLocalServiceUtil.dynamicQuery(dynamicQuery);
            RoleMapping role = null;
            if (roleMapping != null && roleMapping.size() > 0)
            {
                role = roleMapping.get(0);
                _logger.debug("Parent Role To Update:" + role.getParentRole());
                role.setParentRole(req.getParameter("parentRole"));
                RoleMapping roleMappping = (RoleMapping) UIHelper.getObject(req, UIHelper.returnEntityIMPL(RoleMapping.class));
                UIHelper.copyBean(role, roleMappping, req);
                RoleMappingLocalServiceUtil.updateRoleMapping(role);
                return new ActionResponseClass("updateRole", LiferayExtensionErrorKeys.KEY_SUCCESS);
            }
            else
            {
                RoleMapping roleMappping = (RoleMapping) UIHelper.getObject(req, UIHelper.returnEntityIMPL(RoleMapping.class));
                roleMappping.setMappingIndex(CounterLocalServiceUtil.increment(RoleMapping.class.getName()));
                roleMappping.setParentRole(req.getParameter("parentRole"));
                roleMappping.setChildRole(childRolebeforeUpdate);
                RoleMappingLocalServiceUtil.addRoleMapping(roleMappping);
                return new ActionResponseClass("updateRole", LiferayExtensionErrorKeys.KEY_SUCCESS);
            }
        }
        return null;
    }
}

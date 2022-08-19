/*
 * Alepo Copyright
 */
package com.alepo.product.ase.extensions.action;

import java.util.List;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;

import org.apache.commons.lang.ArrayUtils;

import com.alepo.se.administrator.model.SystemConfigurations;
import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.service.persistence.SystemConfigurationsPK;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.extension.constants.LiferayExtensionErrorKeys;
import com.alepo.se.workflow.audit.AuditTrailHelper;
import com.alepo.se.extension.model.RoleMapping;
import com.alepo.se.extension.service.RoleMappingLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;


// TODO: Auto-generated Javadoc
/**
 * The class ApplicationRoleAction allows to perform an action on the role from the
 * application role panel.
 */
public class ApplicationRoleAction extends GenericCRUDPortlet
{

    /** The _logger. */
    private static Log _logger = LogFactoryUtil.getLog(ApplicationRoleAction.class);


    /*
     * Processes the specific action request.
     * 
     * @see com.alepo.action.GenericCRUDAction#processSpecific(ActionRequest, PortletURL,
     * Class)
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
                //entityImpl = (Role) UIHelper.getObject(req, UIHelper.returnEntityIMPL(Role.class));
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
            String[] pKeys = ParamUtil.getStringValues(req, StringPoolExt.DELETEITEM);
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
                }
            }
            return new ActionResponseClass("deleteRole", LiferayExtensionErrorKeys.KEY_SUCCESS);
        }
        else if (cmd != null && cmd.equals("editRole"))
        {   
            String name = ParamUtil.getString(req, "name");
            _logger.debug("Updating Role...");
            String recId = req.getParameter("recId");
            long pKey = Long.parseLong(recId);
            Role entityImpl = RoleLocalServiceUtil.createRole(0L);
            // entityImpl = (Role) UIHelper.getObject(req, UIHelper.returnEntityIMPL(Role.class));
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

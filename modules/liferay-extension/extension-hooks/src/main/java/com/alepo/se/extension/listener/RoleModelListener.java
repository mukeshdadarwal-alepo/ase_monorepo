package com.alepo.se.extension.listener;

import com.alepo.se.extension.model.RoleMapping;
import com.alepo.se.extension.service.RoleMappingLocalServiceUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.ModelListenerException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModelListener;
import com.liferay.portal.kernel.model.ModelListener;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.util.PropsUtil;

import java.util.Arrays;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The RoleModelListener class extends the BaseModelListener and is designed to listen for
 * events in the lifecycle of role objects within the system. This class can intercept
 * role creation, update, and deletion events, allowing for custom logic to be executed
 * during these stages. It is typically used to enforce business rules, maintain data
 * integrity, and perform additional processing associated with role management.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, service = ModelListener.class)
public class RoleModelListener extends BaseModelListener<Role>
{

    private static Log _logger = LogFactoryUtil.getLog(RoleModelListener.class);


    /**
     * The method onBeforeCreate is invoked before a new user role is created in the
     * system. This method can perform various pre-processing tasks such as validation of
     * role properties, checking for duplicate role names, or setting default values for
     * certain role attributes. If any validation fails or an error occurs, a
     * ModelListenerException is thrown to prevent the creation of the role.
     *
     * @param role The user role object that is about to be created.
     * @throws ModelListenerException if there is an issue during the pre-creation
     *             validation process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void onBeforeCreate(Role role) throws ModelListenerException
    {
        try
        {
            List<String> rolesList = Arrays.asList(PropsUtil.getArray("system.roles"));
            if (role.getName().equalsIgnoreCase("POS Admin") || role.getName().equalsIgnoreCase("POS Agent")
                    || role.getName().equalsIgnoreCase("Distributor Admin") || role.getName().equalsIgnoreCase("Distributor Agent"))
            {
                role.setSubtype("Affiliate Admin");
            }
            else if (rolesList.contains(role.getName()))
            {
                role.setSubtype("System Admin");
            }
            if (role.getName().equalsIgnoreCase("Billing Manager") || role.getName().equalsIgnoreCase("Ticket Owner")
                    || role.getName().equalsIgnoreCase("Customer Service"))
            {
                addOrUpdateRoleMapping(role.getName(), "ISP Admin", role.getCompanyId());
            }
            else if (role.getName().equalsIgnoreCase("POS Agent"))
            {
                addOrUpdateRoleMapping(role.getName(), "POS Admin", role.getCompanyId());
            }
            _logger.debug("Setting subtype for RoleName :" + role.getName() + " Subtype :" + role.getSubtype());
        }
        catch (Exception e)
        {
            _logger.error("Error while Setting Subtype for Role : " + role.getName() + " RoleId: " + role.getRoleId(), e);
        }
    }


    @SuppressWarnings({"unchecked", "rawtypes"})
    private void addOrUpdateRoleMapping(String childRole, String parentRole, long companyId)
    {
        DynamicQuery dynamicQuery = RoleMappingLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("childRole").eq(childRole))
                .add(PropertyFactoryUtil.forName("companyId").eq(companyId));
        List<RoleMapping> roleMapping = (List) RoleMappingLocalServiceUtil.dynamicQuery(dynamicQuery);
        RoleMapping role = null;
        if (roleMapping != null && roleMapping.size() > 0)
        {
            role = roleMapping.get(0);
            _logger.debug("Parent Role Mapping To Update:" + role.getParentRole());
            role.setParentRole(parentRole);
            RoleMappingLocalServiceUtil.updateRoleMapping(role);
        }
        else
        {
            RoleMapping roleMappping = RoleMappingLocalServiceUtil.createRoleMapping(CounterLocalServiceUtil.increment(RoleMapping.class.getName()));
            roleMappping.setChildRole(childRole);
            roleMappping.setParentRole(parentRole);
            roleMappping.setCompanyId(companyId);
            RoleMappingLocalServiceUtil.addRoleMapping(roleMappping);
            _logger.debug("Role mapping created for childRole :" + childRole + " ParentRole: " + parentRole);
        }
    }
}

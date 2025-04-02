package com.alepo.se.extension.listener;

import com.alepo.se.extension.model.RoleMapping;
import com.alepo.se.extension.service.RoleMappingLocalServiceUtil;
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

    private static Log logger_ = LogFactoryUtil.getLog(RoleModelListener.class);


    /**
     * The method onBeforeCreate is invoked before a new user role is created in the
     * system. This method can perform various pre-processing tasks such as validation of
     * role properties, checking for duplicate role names, or setting default values for
     * certain role attributes. If any validation fails or an error occurs, a
     * ModelListenerException is thrown to prevent the creation of the role.
     *
     * @param userRole The user role object that is about to be created.
     * @throws ModelListenerException if there is an issue during the pre-creation
     *             validation process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void onBeforeCreate(Role userRole) throws ModelListenerException
    {
        try
        {
            List<String> rolesList = Arrays.asList(PropsUtil.getArray("system.roles"));
            if (userRole.getName().equalsIgnoreCase("POS Admin") || userRole.getName().equalsIgnoreCase("POS Agent")
                    || userRole.getName().equalsIgnoreCase("Distributor Admin") || userRole.getName().equalsIgnoreCase("Distributor Agent"))
            {
                userRole.setSubtype("Affiliate Admin");
            }
            else if (rolesList.contains(userRole.getName()))
            {
                userRole.setSubtype("System Admin");
            }
            if (userRole.getName().equalsIgnoreCase("Billing Manager") || userRole.getName().equalsIgnoreCase("Ticket Owner")
                    || userRole.getName().equalsIgnoreCase("Customer Service"))
            {
                RoleMapping roleMapping = RoleMappingLocalServiceUtil.getRoleMapping(userRole.getRoleId());
                roleMapping.setParentRole("Tenant Admin");
            }
            logger_.debug("Setting subtype for RoleName :" + userRole.getName() + " Subtype :" + userRole.getSubtype());
        }
        catch (Exception e)
        {
            logger_.error("Error while Setting Subtype for POS Admin User", e);
        }
    }
}

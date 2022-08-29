package com.alepo.se.extension.listener;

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


@Component(immediate = true, service = ModelListener.class)
public class RoleModelListener extends BaseModelListener<Role>
{

    /** The logger_. */
    private static Log logger_ = LogFactoryUtil.getLog(RoleModelListener.class);


    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.model.BaseModelListener#onBeforeCreate(com.liferay.portal.
     * model.BaseModel)
     */
    @Override
    public void onBeforeCreate(Role userRole) throws ModelListenerException
    {
        logger_.debug("onBeforeCreate");
        try
        {
            List<String> rolesList = Arrays.asList(PropsUtil.getArray("system.roles"));
            if (userRole.getName().equalsIgnoreCase("POS Admin") || userRole.getName().equalsIgnoreCase("POS Agent")
                    || userRole.getName().equalsIgnoreCase("Distributor Admin") || userRole.getName().equalsIgnoreCase("Distributor Agent"))
            {
                userRole.setSubtype("Affiliate Admin");
            }
            else if (rolesList.contains(userRole.getName()) && !"API".equalsIgnoreCase(userRole.getName()))
            {
                userRole.setSubtype("System Admin");
            }
            logger_.debug("Setting subtype for RoleName :" + userRole.getName() + " Subtype :" + userRole.getSubtype());
        }
        catch (Exception e)
        {
            logger_.error("Error while Setting Subtype for POS Admin User", e);
        }
    }
}

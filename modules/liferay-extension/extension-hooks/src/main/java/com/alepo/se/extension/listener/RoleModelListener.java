package com.alepo.se.extension.listener;

import com.liferay.portal.kernel.exception.ModelListenerException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModelListener;
import com.liferay.portal.kernel.model.ModelListener;
import com.liferay.portal.kernel.model.Role;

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
            if (userRole.getName().equalsIgnoreCase("POS Admin") || userRole.getName().equalsIgnoreCase("POS Agent")
                    || userRole.getName().equalsIgnoreCase("Distributor Admin") || userRole.getName().equalsIgnoreCase("Distributor Agent"))
            {
                userRole.setSubtype("Affiliate Admin");
                logger_.debug("Setting subtype of POS Admin User to: Affiliate Admin");
            }
        }
        catch (Exception e)
        {
            logger_.error("Error while Setting Subtype for POS Admin User", e);
        }
    }
}

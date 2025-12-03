package com.alepo.se.extension.listener;

import com.liferay.portal.kernel.exception.ModelListenerException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModelListener;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.ModelListener;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.CompanyLocalService;
import com.liferay.portal.kernel.service.UserLocalService;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, service = ModelListener.class)
public class UserModelListener extends BaseModelListener<User>
{

    private static Log logger_ = LogFactoryUtil.getLog(UserModelListener.class);


    @Override
    public void onAfterCreate(User user) throws ModelListenerException
    {
        super.onAfterCreate(user);
        try
        {
            Company company = _companyLocalService.getCompany(user.getCompanyId());
            if (user.getScreenName().equalsIgnoreCase("master"))
            {
                String companyName = company.getName();
                String capitalizedName = companyName.substring(0, 1).toUpperCase() + companyName.substring(1);
                user.setFirstName(capitalizedName);
                user.setLastName("CSM Admin");
                _userLocalService.updateUser(user);
                logger_.info("User name update for the master user of the tenant!");
            }
        }
        catch (PortalException e)
        {
            logger_.warn("Failed to update the master user name");
        }
    }

    @Reference
    private CompanyLocalService _companyLocalService;
    @Reference
    private UserLocalService _userLocalService;
}

package com.alepo.se.extension.filters;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.security.sso.SSO;
import com.liferay.portal.kernel.service.CompanyLocalService;
import com.liferay.portal.kernel.util.PrefsProps;
import com.liferay.portal.kernel.util.PropsKeys;

import javax.portlet.PortletPreferences;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, service = SSO.class)
public class CustomSessionExpiryFilter implements SSO
{

    @Override
    public String getSessionExpirationRedirectUrl(long companyId)
    {
        try
        {
            Company defaultCompany = companyLocalService.getCompany(companyId);
            return defaultCompany.getPortalURL(defaultCompany.getGroup().getGroupId()) + "/c/portal/logout";
        }
        catch (PortalException e)
        {
        }
        return StringPool.BLANK;
    }


    @Override
    public String getSignInURL(long companyId, String defaultSignInURL)
    {
        return null;
    }


    @Override
    public boolean isLoginRedirectRequired(long companyId)
    {
        return false;
    }


    @Override
    public boolean isRedirectRequired(long companyId)
    {
        return false;
    }


    @Override
    public boolean isSessionRedirectOnExpire(long companyId)
    {
        PortletPreferences preferences = prefsProps.getPreferences(companyId);
        Boolean isRedirectionAllowed = prefsProps.getBoolean(preferences, PropsKeys.SESSION_TIMEOUT_REDIRECT_ON_EXPIRE, false);
        return isRedirectionAllowed;
    }

    @Reference
    private CompanyLocalService companyLocalService;
    @Reference
    private PrefsProps prefsProps;
}

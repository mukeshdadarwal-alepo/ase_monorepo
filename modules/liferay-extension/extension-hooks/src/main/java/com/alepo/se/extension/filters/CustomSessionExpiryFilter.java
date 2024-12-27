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


/**
 * CustomSessionExpiryFilter implements the SSO interface to manage session-related
 * behaviors in a Liferay portal environment. This component handles session expiration
 * redirects and login-related URL management.
 * 
 * The filter is registered as an immediate OSGi component providing the SSO service,
 * allowing it to integrate seamlessly with Liferay's authentication framework.
 */
@Component(immediate = true, service = SSO.class)
public class CustomSessionExpiryFilter implements SSO
{

    /**
     * Generates the URL where users should be redirected when their session expires. This
     * method constructs a logout URL based on the company's portal URL.
     *
     * @param companyId The ID of the Liferay company/instance
     * @return The complete logout URL for session expiration redirect, or an empty string
     *         if the company cannot be found
     */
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


    /**
     * Checks if session redirect on expire is enabled for the specified company. This
     * method retrieves the session timeout redirect preference from the company's portal
     * preferences.
     *
     * @param companyId The ID of the Liferay company/instance
     * @return true if session redirect on expire is enabled, false otherwise
     */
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

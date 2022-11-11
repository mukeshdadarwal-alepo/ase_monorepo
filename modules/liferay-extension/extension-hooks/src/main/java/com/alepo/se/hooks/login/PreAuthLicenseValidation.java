package com.alepo.se.hooks.login;

import com.alepo.se.workflow.license.LicenseUtil;
import com.liferay.portal.kernel.security.auth.AuthException;
import com.liferay.portal.kernel.security.auth.Authenticator;
import com.liferay.portal.kernel.servlet.PortalSessionThreadLocal;
import com.liferay.portal.kernel.servlet.SessionMessages;

import java.util.Date;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.osgi.service.component.annotations.Component;


/**
 * @author Liferay
 */
@Component(immediate = true, property = "key=auth.pipeline.pre", service = Authenticator.class)
public class PreAuthLicenseValidation implements Authenticator
{

    @Override
    public int authenticateByEmailAddress(long companyId, String emailAddress, String password, Map<String, String[]> headerMap,
            Map<String, String[]> parameterMap) throws AuthException
    {
        validateLicense();
        return SUCCESS;
    }


    @Override
    public int authenticateByScreenName(long companyId, String screenName, String password, Map<String, String[]> headerMap,
            Map<String, String[]> parameterMap) throws AuthException
    {
        validateLicense();
        return SUCCESS;
    }


    @Override
    public int authenticateByUserId(long companyId, long userId, String password, Map<String, String[]> headerMap, Map<String, String[]> parameterMap)
            throws AuthException
    {
        validateLicense();
        return SUCCESS;
    }


    private void validateLicense() throws AuthException
    {
        boolean shouldLogout = LicenseUtil.getGraceExpiryDate().before((new Date()));
        if (shouldLogout)
        {
            String messageToSend = LicenseUtil.getMessageToSend();
            HttpSession httpSession = PortalSessionThreadLocal.getHttpSession();
            SessionMessages.add(httpSession, "license-expired", messageToSend);
            throw new AuthException("License expired!");
        }
    }
}
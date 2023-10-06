package com.alepo.se.hooks.login;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.Authenticator;
import com.liferay.portal.kernel.security.auto.login.AutoLogin;
import com.liferay.portal.kernel.security.auto.login.BaseAutoLogin;
import com.liferay.portal.kernel.service.UserLocalService;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.util.PropsUtil;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, service = {AutoLogin.class})
public class BasicAutoLogin extends BaseAutoLogin
{

    @Override
    protected String[] doLogin(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws Exception
    {
        String[] credentials = null;
        long companyId = PortalUtil.getCompanyId(httpServletRequest);
        User autoLoginUser = null;
        // The following default values are from the liferay-5.2.3 login page
        String autoLoginUserKey = GetterUtil.getString(PropsUtil.get("auto.login.user.key"), "_58_login");
        String autoLoginPasswordKey = GetterUtil.getString(PropsUtil.get("auto.login.password.key"), "_58_password");
        String screenName = GetterUtil.getString(httpServletRequest.getParameter(autoLoginUserKey), "");
        String password = GetterUtil.getString(httpServletRequest.getParameter(autoLoginPasswordKey), "");
        if (StringUtils.isNotBlank(screenName) && StringUtils.isNotBlank(screenName))
        {
            _log.info(" httpServletRequest screenName :" + screenName + ", password : ****\"");
            int isLoginSuccess = 0;
            try
            {
                autoLoginUser = this._userLocalService.getUserByScreenName(companyId, screenName);
                Map<String, String[]> headerMap = new HashMap<>();
                Map<String, String[]> parameterMap = new HashMap<>();
                Map<String, Object> resultsMap = new HashMap<>();
                isLoginSuccess = this._userLocalService.authenticateByScreenName(companyId, screenName, password, headerMap, parameterMap,
                        resultsMap);
            }
            catch (Exception exception)
            {
                _log.info(" Failed to auto login ");
            }
            if (autoLoginUser != null && isLoginSuccess == Authenticator.SUCCESS)
            {
                credentials = new String[3];
                credentials[0] = String.valueOf(autoLoginUser.getUserId());
                credentials[1] = autoLoginUser.getPassword();
                credentials[2] = Boolean.toString(true);
            }
            if (_log.isInfoEnabled() && autoLoginUser != null)
                _log.info("Logged in as" + autoLoginUser.getFullName() + "by Auto Login");
        }
        return credentials;
    }

    private static final Log _log = LogFactoryUtil.getLog(BasicAutoLogin.class);
    @Reference
    private UserLocalService _userLocalService;
}

package com.alepo.se.hooks.logout;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.util.WebKeys;
import com.liferay.portal.util.PrefsPropsUtil;

import java.net.URI;
import java.net.URISyntaxException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class DefaultLogoutPageAction extends com.liferay.portal.events.DefaultLogoutPageAction
{

    @Override
    protected void doRun(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws Exception
    {
        String path = PrefsPropsUtil.getString(PortalUtil.getCompanyId(httpServletRequest), PropsKeys.DEFAULT_LOGOUT_PAGE_PATH);
        if (_log.isInfoEnabled())
        {
            _log.info(PropsKeys.DEFAULT_LOGOUT_PAGE_PATH + StringPool.EQUAL + path);
        }
        if (Validator.isNotNull(path) && isCompleteUrl(path))
        {
            httpServletRequest.setAttribute(WebKeys.REDIRECT, path);
        }
        else
        {
            httpServletRequest.setAttribute(WebKeys.REFERER, path);
        }
    }


    public static boolean isCompleteUrl(String value)
    {
        try
        {
            // Parse the URI
            URI uri = new URI(value);
            // Check if the scheme (protocol) part is present
            return uri.getScheme() != null && !uri.getScheme().isEmpty();
        }
        catch (URISyntaxException e)
        {
            // The value is not a valid URI, so it cannot be a complete URL with protocol
            return false;
        }
    }

    private static final Log _log = LogFactoryUtil.getLog(DefaultLogoutPageAction.class);
}

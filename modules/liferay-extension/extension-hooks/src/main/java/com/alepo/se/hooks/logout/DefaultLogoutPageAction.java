package com.alepo.se.hooks.logout;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.util.WebKeys;
import com.liferay.portal.util.PrefsPropsUtil;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.osgi.service.component.annotations.Component;


//@Component(immediate = true, property = {"key=logout.events.pre", "service.ranking:Integer=98"}, service = LifecycleAction.class)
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
        if (Validator.isNotNull(path))
        {
            httpServletRequest.setAttribute(WebKeys.REDIRECT, path);
        }
    }

    private static final Log _log = LogFactoryUtil.getLog(DefaultLogoutPageAction.class);
}

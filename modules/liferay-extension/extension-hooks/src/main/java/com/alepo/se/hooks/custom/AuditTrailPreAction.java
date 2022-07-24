package com.alepo.se.hooks.custom;

import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.PrincipalThreadLocal;
import com.liferay.portal.kernel.service.ServiceContextUtil;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.WebKeys;

import java.util.Map.Entry;
import java.util.Set;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


// TODO : Correction to be done , if every request is audited then this pre-action will
// pollute database with lot of data
@Component(immediate = true, property = "key=servlet.service.events.pre", service = LifecycleAction.class)
public class AuditTrailPreAction implements LifecycleAction
{

    @Activate
    public void activate()
    {
        if (_log.isInfoEnabled())
        {
            _log.info("activate");
        }
    }


    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        if (_log.isInfoEnabled())
        {
            _log.info("AuditTrailPreAction");
        }
        Set<Entry<String, String[]>> entrySet = lifecycleEvent.getRequest().getParameterMap().entrySet();
        for (Entry<String, String[]> entry : entrySet)
        {
            _log.trace("Key: " + entry.getKey() + " Value:" + entry.getValue());
        }
        ThemeDisplay themeDisplay = (ThemeDisplay) lifecycleEvent.getRequest().getAttribute(WebKeys.THEME_DISPLAY);
        _log.info("themeDisplay.isSignedIn" + themeDisplay.isSignedIn());
    }

    /** */
    private static final Log _log = LogFactoryUtil.getLog(AuditTrailPreAction.class);
}
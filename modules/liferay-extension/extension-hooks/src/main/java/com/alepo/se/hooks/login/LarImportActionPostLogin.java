/*
 * Alepo Copyright
 */
package com.alepo.se.hooks.login;

import com.alepo.se.extension.larimport.LarImportHelper;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.PropsUtil;

import java.io.File;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


/**
 * The class LoginEventTracker is used to track the login events of system users.
 */
@Component(immediate = true, property = {"key=login.events.post", "service.ranking:Integer=1000"}, service = LifecycleAction.class)
public class LarImportActionPostLogin implements LifecycleAction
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
        String communityLar = PropsUtil.get("default.group.admin.private.layouts.lar");
        File larFile = new File(communityLar);
        if (larFile.exists())
        {
            LarImportHelper.getInstance().runImportAction(lifecycleEvent.getRequest(), larFile);
        }
    }

    /** */
    private static final Log _log = LogFactoryUtil.getLog(LarImportActionPostLogin.class);
}

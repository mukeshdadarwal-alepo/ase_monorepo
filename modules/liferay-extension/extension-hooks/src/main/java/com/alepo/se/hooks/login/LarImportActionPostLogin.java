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
        LarImportHelper.getInstance().runImportAction(lifecycleEvent.getRequest(), lifecycleEvent.getResponse());
    }

    /** */
    private static final Log _log = LogFactoryUtil.getLog(LarImportActionPostLogin.class);
}

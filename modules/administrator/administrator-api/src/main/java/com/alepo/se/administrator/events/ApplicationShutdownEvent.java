package com.alepo.se.administrator.events;

import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadLocal;
import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadObject;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


/**
 * The class LogoutEventTracker is used to track the logout events of system users.
 */
@Component(immediate = true, property = {"key=global.shutdown.events", "service.ranking:Integer=1000"}, service = LifecycleAction.class)
public class ApplicationShutdownEvent implements LifecycleAction
{

    @Activate
    public void activate()
    {
        _log.info("activate");
    }


    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        _log.info("ApplicationShutdownEvent ");
        try
        {
        }
        catch (Exception ex)
        {
            _log.fatal(ex);
        }
    }

    private static final Log _log = LogFactoryUtil.getLog(ApplicationShutdownEvent.class);
}

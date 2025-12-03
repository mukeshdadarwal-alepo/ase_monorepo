package com.alepo.se.notification.hooks.startup;

import com.alepo.se.administrator.service.SystemConfigurationsLocalService;
import com.alepo.se.notification.service.NotificationLocalService;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.messaging.MessageBus;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * Handles the startup lifecycle events for notifications.
 *
 * This class is responsible for initializing and managing notification related processes
 * during the startup phase of the application. It implements the LifecycleAction
 * interface to ensure proper handling of lifecycle events.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {"key=application.startup.events", "service.ranking:Integer=1000"}, service = LifecycleAction.class)
public class NotificationStartupAction implements LifecycleAction
{

    @Reference
    SystemConfigurationsLocalService systemConfigurationsLocalService;
    @Reference
    NotificationLocalService notificationLocalService;
    // Get the MessageBus service reference
    @Reference
    private MessageBus messageBus;


    /**
     * Activates the component.
     *
     * This method is called when the component is being activated, typically during
     * application startup. It should contain logic to initialize and prepare the
     * component for use.
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate()
    {
        _log.info("NotificationStartupAction.activate() .... called");
        Thread helper = new NotificationStartupHelper();
        helper.start();
        _log.info("NotificationStartupAction.activate() ..... started here");
    }


    /**
     * Processes lifecycle events triggered within the application.
     *
     * This method handles the lifecycle event passed to it, performing actions based on
     * the event type. It throws an ActionException if the event cannot be processed.
     *
     * @param lifecycleEvent The lifecycle event to be processed.
     * @throws ActionException if there is an error processing the lifecycle event.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        _log.info("NotificationStartupAction.processLifecycleEvent()");
    }

    private static final Log _log = LogFactoryUtil.getLog(NotificationStartupAction.class);
}
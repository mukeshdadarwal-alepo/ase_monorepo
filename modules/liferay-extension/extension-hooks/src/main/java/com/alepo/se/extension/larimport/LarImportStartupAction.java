package com.alepo.se.extension.larimport;

import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.module.framework.ModuleServiceLifecycle;
import com.liferay.portal.kernel.service.GroupLocalService;
import com.liferay.portal.kernel.util.PropsUtil;

import java.io.File;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * The LarImportStartupAction class is responsible for handling the startup actions
 * related to LAR (Life Application Resources) import processes.
 *
 * This class implements the LifecycleAction interface, indicating it can handle lifecycle
 * events. It is typically involved in initializing and setting up resources required for
 * LAR imports when the application starts or when triggered by specific lifecycle events.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {"key=global.startup.events", "service.ranking:Integer=1"}, service = LifecycleAction.class)
public class LarImportStartupAction implements LifecycleAction
{

    public static Log _logger = LogFactoryUtil.getLog(LarImportStartupAction.class);
    //
    @Reference(target = ModuleServiceLifecycle.PORTAL_INITIALIZED)
    private ModuleServiceLifecycle _portalInitialized;
    // Liferay lifecycle service
    @Reference(target = ModuleServiceLifecycle.PORTLETS_INITIALIZED)
    private ModuleServiceLifecycle _portletsInitialized;
    // Liferay lifecycle service
    @Reference(target = ModuleServiceLifecycle.SYSTEM_CHECK)
    private ModuleServiceLifecycle _systmeCheckInitialized;
    @Reference
    GroupLocalService groupLocalService;
    //
    @Reference
    LarImportAction larImportAction;


    /**
     * Activates the component or service that this class represents. This method is
     * typically called to transition the component from an inactive or initial state to
     * an active state, ready to process requests or perform its primary functions.
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate()
    {
        boolean allInitialized = _portalInitialized != null && larImportAction != null && groupLocalService != null;
        _logger.info("LarImportStartupAction activated successfully allInitialized: " + allInitialized);
        String guestLar = PropsUtil.get("default.group.Guest.private.layouts.lar");
        File guestLarFile = new File(guestLar);
        if (guestLarFile.exists())
        {
            _logger.info("Lar file found for 'Guest' Site, importing - " + guestLar);
            larImportAction.processGuestFile(guestLarFile);
        }
        else
        {
            _logger.info("Guest lar file not found, skip proceesing file!");
        }
        //
        String adminLar = PropsUtil.get("default.group.admin.private.layouts.lar");
        File adminLarFile = new File(adminLar);
        if (adminLarFile.exists())
        {
            _logger.info("Lar file found 'Admin' Site, importing - " + adminLar);
            larImportAction.processAdminFile(adminLarFile);
        }
        else
        {
            _logger.info("Admin lar file not found, skip proceesing file!");
        }
    }


    /**
     * Processes a lifecycle event and performs the necessary actions based on the event
     * type. This method may interact with various subsystems such as notification,
     * logging, or other business logic services to handle the event appropriately.
     *
     * @param lifecycleEvent The event containing information about the lifecycle change.
     * @throws ActionException If an error occurs while processing the event.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        _logger.info("LarImportStartupAction LifecycleEvent called successfully !");
    }
}

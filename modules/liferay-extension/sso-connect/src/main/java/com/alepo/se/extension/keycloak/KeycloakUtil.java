package com.alepo.se.extension.keycloak;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.osgi.framework.Bundle;
import org.osgi.framework.BundleContext;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The KeycloakUtil class serves as a utility class to interact with Keycloak for
 * authentication and authorization.
 *
 * It provides methods to initialize the service and retrieve the singleton instance of
 * KeycloakService. This class abstracts the complexity of setting up and managing
 * Keycloak interactions from the rest of the application.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class KeycloakUtil
{

    public static Log _logger = LogFactoryUtil.getLog(KeycloakUtil.class);


    /**
     * Provides a singleton instance of the KeycloakService. If the service is not already
     * initialized, it will invoke the initializeService() method to set up the service.
     * This ensures that there is only one instance of the service being used throughout
     * the application, which is a common pattern for managing shared resources like
     * service clients.
     *
     * @return The singleton instance of KeycloakService.
     *
     * @AIGeneratedComment.
     */
    public static KeycloakService getInstance()
    {
        if (_service == null || _service.getKeycloak() == null)
        {
            synchronized (KeycloakUtil.class)
            {
                if (_service == null || _service.getKeycloak() == null)
                {
                    initializeService();
                }
            }
        }
        return _service;
    }


    /**
     * Initializes the KeycloakService by setting up the necessary configurations. This
     * method is intended to be called once to configure the service before any instances
     * are retrieved through getInstance(). It ensures that all the required settings are
     * properly established to interact with Keycloak.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void initializeService()
    {
        try
        {
            Bundle bundle = FrameworkUtil.getBundle(KeycloakUtil.class);
            BundleContext bundleContext = bundle.getBundleContext();
            ServiceTracker<KeycloakService, KeycloakService> serviceTracker = new ServiceTracker(bundleContext, KeycloakService.class, null);
            serviceTracker.open();
            _service = serviceTracker.waitForService(500);
            _service.initializeKeycloak();
        }
        catch (InterruptedException e)
        {
            _logger.error("Failed to instantiate the KeycloakService!");
        }
    }

    private static volatile KeycloakService _service;
}

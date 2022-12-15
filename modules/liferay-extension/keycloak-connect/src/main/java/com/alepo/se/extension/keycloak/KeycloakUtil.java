package com.alepo.se.extension.keycloak;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.osgi.framework.Bundle;
import org.osgi.framework.BundleContext;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


public class KeycloakUtil
{

    /** The _logger. */
    public static Log _logger = LogFactoryUtil.getLog(KeycloakUtil.class);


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
            _logger.info("KeycloakService initialized successfully!");
        }
        catch (InterruptedException e)
        {
            _logger.error("Failed to instantiate the KeycloakService!");
        }
    }

    private static volatile KeycloakService _service;
}

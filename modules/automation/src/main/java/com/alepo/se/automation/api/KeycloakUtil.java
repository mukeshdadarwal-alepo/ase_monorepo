package com.alepo.se.automation.api;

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


    public static KeycloakAutomationService getInstance()
    {
        if (_service == null)
        {
            synchronized (KeycloakUtil.class)
            {
                if (_service == null)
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
            ServiceTracker<KeycloakAutomationService, KeycloakAutomationService> serviceTracker = new ServiceTracker(bundleContext,
                    KeycloakAutomationService.class, null);
            serviceTracker.open();
            _service = serviceTracker.waitForService(500);
            _logger.info("KeycloakAutomationService initialized successfully!");
        }
        catch (InterruptedException e)
        {
            _logger.error("Failed to instantiate the KeycloakAutomationService!");
        }
    }

    private static volatile KeycloakAutomationService _service;
}

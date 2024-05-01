/*
 * Alepo Copyright
 */
package com.alepo.se.crm.provisioning.helper;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.Map;


/**
 * The class RestClientCache provides help for the getting restClient object.
 *
 */
public class RestClientCache
{

    /** Constant for the Provisioning target */
    private static final String targetConstant = "ApplicationGateWay";
    /** Rest Client Map */
    private static final Map<String, AlepoRESTClient> REST_CLIENT_CACHE = new HashMap<>();
    /** Instance of class */
    private static RestClientCache INSTANCE;
    /** The Constant logger. */
    private static final Log logger = LogFactoryUtil.getLog(RestClientCache.class.getName());


    private RestClientCache()
    {
    }


    public static RestClientCache getInstance()
    {
        if (INSTANCE == null)
        {
            INSTANCE = new RestClientCache();
        }
        return INSTANCE;
    }


    public AlepoRESTClient getCachedRestClient(String key) throws AlepoCustomException, NoSuchProvisioningTargetsException, SystemException
    {
        if (REST_CLIENT_CACHE.containsKey(key))
        {
            return REST_CLIENT_CACHE.get(key);
        }
        ProvisioningTargets provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(targetConstant);
        AlepoRESTClient client = ProvisioningHelper.getProvisioningRestClient(provisioningTargets);
        REST_CLIENT_CACHE.put(key, client);
        return client;
    }


    public void clearCache()
    {
        logger.debug("Clearing REST_CLIENT_CACHE cache...");
        REST_CLIENT_CACHE.clear();
    }
}

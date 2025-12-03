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
 * The RestClientCache class is responsible for caching instances of AlepoRESTClient. It
 * implements the singleton pattern to ensure that only one cache exists throughout the
 * application. The class provides methods for retrieving cached clients, creating new
 * clients if necessary, and clearing the cache.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class RestClientCache
{

    private static final String targetConstant = "ApplicationGateWay";
    /**
     * A static map that serves as the cache for storing AlepoRESTClient instances. The
     * map keys are strings that uniquely identify each REST client, and the values are
     * the corresponding AlepoRESTClient instances. This cache helps in reusing REST
     * client instances and reducing the overhead of creating new ones.
     *
     * @AIGeneratedComment.
     */
    private static final Map<String, AlepoRESTClient> REST_CLIENT_CACHE = new HashMap<>();
    private static RestClientCache INSTANCE;
    private static final Log logger = LogFactoryUtil.getLog(RestClientCache.class.getName());


    /**
     * Private constructor for the RestClientCache class. This constructor is private to
     * prevent instantiation of the class from outside, enforcing the singleton pattern.
     *
     * @AIGeneratedComment.
     */
    private RestClientCache()
    {
    }


    /**
     * Provides the singleton instance of the RestClientCache class. This method ensures
     * that only one instance of the RestClientCache is created and provides a global
     * point of access to it.
     *
     * @return The singleton instance of the RestClientCache.
     *
     * @AIGeneratedComment.
     */
    public static RestClientCache getInstance()
    {
        if (INSTANCE == null)
        {
            INSTANCE = new RestClientCache();
        }
        return INSTANCE;
    }


    /**
     * Retrieves a cached AlepoRESTClient instance associated with the provided key. If an
     * instance does not exist in the cache, it creates a new instance, caches it, and
     * returns it. It ensures that REST clients are reused when possible to optimize
     * performance and resource usage.
     *
     * @param key The unique identifier for the REST client to retrieve from the cache.
     * @return The cached AlepoRESTClient instance.
     * @throws AlepoCustomException If there is an issue with the custom client
     *             configuration.
     * @throws NoSuchProvisioningTargetsException If the provisioning target doesn't
     *             exist.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Clears all entries from the REST client cache. This method is used to remove all
     * cached clients to ensure that subsequent requests will create new instances of REST
     * clients, typically used when the cache data is considered outdated or to free up
     * resources.
     *
     * @AIGeneratedComment.
     */
    public void clearCache()
    {
        logger.debug("Clearing REST_CLIENT_CACHE cache...");
        REST_CLIENT_CACHE.clear();
    }
}

package com.alepo.se.administrator.cache;

import com.liferay.portal.kernel.cache.MultiVMPool;
import com.liferay.portal.kernel.cache.PortalCache;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;


/**
 * The ClusteredCacheManager class is responsible for managing a distributed cache. It
 * provides methods to activate or deactivate the cache, and to put, get, and delete cache
 * entries. This class ensures that cache data is consistent across different nodes in a
 * cluster.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(property = {"service.ranking:Integer=100"}, service = ClusteredCacheManager.class)
public class ClusteredCacheManager
{

    private static final Log _log = LogFactoryUtil.getLog(ClusteredCacheManager.class);
    protected static final String CACHE_NAME = String.class.getName();
    private static PortalCache<String, String> _portalCache;
    @Reference
    private MultiVMPool _multiVMPool;


    @SuppressWarnings("unchecked")
    /**
     * Activates the cache, making it ready for storing and retrieving data. This method
     * is typically called after the cache has been instantiated or after it has been
     * deactivated with the deactivate method.
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate()
    {
        _portalCache = (PortalCache<String, String>) _multiVMPool.getPortalCache(CACHE_NAME);
    }


    /**
     * Retrieves the value associated with the specified key from the cache. If the key is
     * not found, this method may return null or throw a CacheNotFoundException.
     *
     * @param key The key for which the value is to be retrieved.
     * @return The value associated with the key, or null if the key is not found.
     *
     * @AIGeneratedComment.
     */
    public String get(String key)
    {
        _log.trace("Get Cache Key: " + key + ", Cache Value: " + _portalCache.get(key));
        return _portalCache.get(key);
    }


    /**
     * Checks if the cache entry for the given key has been refreshed recently. This can
     * be used to determine if the cached data is up to date.
     *
     * @param key The key to check for cache refresh status.
     * @return true if the cache has been refreshed for the given key, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isCacheRefreshed(String key)
    {
        _log.trace("IsCacheRefreshed Cache Key: " + key + ", Cache Value: " + _portalCache.get(key) + " Status " + (_portalCache.get(key) == null));
        return (_portalCache.get(key) == null);
    }


    /**
     * Deactivates the cache, making it unavailable for storing or retrieving data. This
     * method is typically called when the cache is no longer needed or when the system is
     * shutting down.
     *
     * @AIGeneratedComment.
     */
    @Deactivate
    public void deactivate()
    {
        _multiVMPool.removePortalCache(CACHE_NAME);
    }


    /**
     * Stores the value with the associated key in the cache. If the key already exists,
     * the current value is replaced with the new value.
     *
     * @param key The key under which the value is stored.
     * @param value The value to be associated with the specified key.
     *
     * @AIGeneratedComment.
     */
    public void put(String key, String value)
    {
        _log.trace("Put Cache Key " + key + "Value: " + value);
        _portalCache.put(key, value);
    }


    /**
     * Removes the entry associated with the specified key from the cache. If the key does
     * not exist in the cache, the method does nothing.
     *
     * @param key The key of the entry to delete from the cache.
     *
     * @AIGeneratedComment.
     */
    public void delete(String key)
    {
        _log.trace(" Delete Key " + key);
        _portalCache.remove(key);
    }
}

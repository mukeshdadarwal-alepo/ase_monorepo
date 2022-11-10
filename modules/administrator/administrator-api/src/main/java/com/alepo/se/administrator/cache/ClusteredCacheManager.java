package com.alepo.se.administrator.cache;

import com.liferay.portal.kernel.cache.MultiVMPool;
import com.liferay.portal.kernel.cache.PortalCache;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;


@Component(property = {"service.ranking:Integer=100"}, service = ClusteredCacheManager.class)
public class ClusteredCacheManager
{

    private static final Log _log = LogFactoryUtil.getLog(ClusteredCacheManager.class);
    protected static final String CACHE_NAME = String.class.getName();
    private static PortalCache<String, String> _portalCache;
    @Reference
    private MultiVMPool _multiVMPool;


    @SuppressWarnings("unchecked")
    @Activate
    public void activate()
    {
        _portalCache = (PortalCache<String, String>) _multiVMPool.getPortalCache(CACHE_NAME);
    }


    public String get(String key)
    {
        _log.trace("Get Cache Key: " + key + ", Cache Value: " + _portalCache.get(key));
        return _portalCache.get(key);
    }


    public boolean isCacheRefreshed(String key)
    {
        _log.trace("IsCacheRefreshed Cache Key: " + key + ", Cache Value: " + _portalCache.get(key) + " Status " + (_portalCache.get(key) == null));
        return (_portalCache.get(key) == null);
    }


    @Deactivate
    public void deactivate()
    {
        _multiVMPool.removePortalCache(CACHE_NAME);
    }


    public void put(String key, String value)
    {
        _log.trace("Put Cache Key " + key + "Value: " + value);
        _portalCache.put(key, value);
    }


    public void delete(String key)
    {
        _log.trace(" Delete Key " + key);
        _portalCache.remove(key);
    }
}

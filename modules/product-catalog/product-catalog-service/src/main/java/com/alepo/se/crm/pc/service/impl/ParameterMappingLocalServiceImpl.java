package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.model.ParameterMapping;
import com.alepo.se.crm.pc.service.base.ParameterMappingLocalServiceBaseImpl;
import com.alepo.se.crm.pc.service.persistence.ParameterMappingUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.osgi.service.component.annotations.Component;


/**
 * The ParameterMappingLocalServiceImpl class provides a concrete implementation for local
 * service operations dealing with ParameterMappings. This class extends the base service
 * implementation and is intended to be used within the application to manage parameter
 * mappings.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.ParameterMapping", service = AopService.class)
public class ParameterMappingLocalServiceImpl extends ParameterMappingLocalServiceBaseImpl
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.ParameterMappingLocalService</code> via injection
     * or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.ParameterMappingLocalServiceUtil</code>.
     */
    private static final Log logger = LogFactoryUtil.getLog(ServiceParametersLocalServiceImpl.class);
    /**
     * A cache for individual ParameterMapping objects, accessible by a string key. The
     * use of ConcurrentHashMap ensures that operations on this map are thread-safe.
     *
     * @AIGeneratedComment.
     */
    private static Map<String, ParameterMapping> allParameterMapping = new ConcurrentHashMap<String, ParameterMapping>();
    /**
     * A cache that holds lists of ParameterMapping objects keyed by a string identifier.
     * This concurrent hash map allows for thread-safe operations on the cache.
     *
     * @AIGeneratedComment.
     */
    private static Map<String, List<ParameterMapping>> allParameterMappingList = new ConcurrentHashMap<String, List<ParameterMapping>>();
    /**
     * A cache of parameter mappings organized by provisioning target index. The
     * ConcurrentHashMap ensures thread-safe access to the parameter mappings.
     *
     * @AIGeneratedComment.
     */
    private static Map<Long, List<ParameterMapping>> parameterMappingByTarget = new ConcurrentHashMap<Long, List<ParameterMapping>>();


    /**
     * Finds a single ParameterMapping entry that matches both the provisioning target and
     * service parameter indices. This method is intended for use cases where a unique
     * parameter mapping is expected for the given criteria.
     *
     * @param provisioningTargetIndex The index of the provisioning target.
     * @param serviceParameterIndex The index of the service parameter.
     * @return The ParameterMapping object if found, or null if no match is found.
     *
     * @AIGeneratedComment.
     */
    public ParameterMapping findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex)
            throws SystemException
    {
        String parameterKey = provisioningTargetIndex + "_" + serviceParameterIndex;
        if (allParameterMapping.isEmpty() || !allParameterMapping.containsKey(parameterKey))
        {
            synchronized (allParameterMapping)
            {
                List<ParameterMapping> parameterMappingList = ParameterMappingUtil.findByProvisioningTargetAndServiceParameter(
                        provisioningTargetIndex, serviceParameterIndex, CompanyThreadLocal.getCompanyId());
                if (parameterMappingList.size() > 0)
                {
                    allParameterMapping.put(parameterKey, parameterMappingList.get(0));
                }
            }
        }
        if (allParameterMapping.get(parameterKey) == null)
        {
            throw new SystemException("ParameterMapping doesn't exist with this combination, provisioningTargetIndex:" + provisioningTargetIndex
                    + ",  serviceParameterIndex:" + serviceParameterIndex);
        }
        return allParameterMapping.get(parameterKey);
    }


    /**
     * Retrieves a list of ParameterMapping objects based on a combination of provisioning
     * target and service parameter indices. This method is useful for finding the
     * specific set of parameter mappings that apply to both a given provisioning target
     * and service parameter.
     *
     * @param provisioningTargetIndex The provisioning target index to match against.
     * @param serviceParameterIndex The service parameter index to match against.
     * @return A list of matching ParameterMapping objects, or an empty list if no matches
     *         are found.
     *
     * @AIGeneratedComment.
     */
    public List<ParameterMapping> getParameterMappingByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex)
            throws SystemException
    {
        String parameterKey = provisioningTargetIndex + "_" + serviceParameterIndex;
        if (allParameterMappingList.isEmpty() || !allParameterMappingList.containsKey(parameterKey))
        {
            synchronized (allParameterMappingList)
            {
                List<ParameterMapping> parameterMappingList = ParameterMappingUtil.findByProvisioningTargetAndServiceParameter(
                        provisioningTargetIndex, serviceParameterIndex, CompanyThreadLocal.getCompanyId());
                allParameterMappingList.put(parameterKey, parameterMappingList);
            }
        }
        return allParameterMappingList.get(parameterKey);
    }


    /**
     * Finds all ParameterMapping entries that are associated with a given service
     * parameter index. This method is used when it is necessary to locate all parameter
     * mappings that correspond to a particular service parameter.
     *
     * @param serviceParameterIndex The index of the service parameter to search for.
     * @return A list of ParameterMapping objects associated with the service parameter
     *         index.
     * @throws SystemException If there is a problem querying the datastore.
     *
     * @AIGeneratedComment.
     */
    public List<ParameterMapping> findByServiceParameter(long serviceParameterIndex) throws SystemException
    {
        return ParameterMappingUtil.findByServiceParameter(serviceParameterIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a list of ParameterMapping objects associated with a specific
     * provisioning target. This method queries the cache or datastore using the
     * provisioning target index to find all related parameter mappings.
     *
     * @param provisioningTargetIndex The index of the provisioning target to look up.
     * @return A list of ParameterMapping objects linked to the specified provisioning
     *         target.
     * @throws SystemException If there is an issue accessing the datastore.
     *
     * @AIGeneratedComment.
     */
    public List<ParameterMapping> getParameterMappingByProvisioningTarget(long provisioningTargetIndex) throws SystemException
    {
        if (parameterMappingByTarget.isEmpty() || !parameterMappingByTarget.containsKey(provisioningTargetIndex))
        {
            synchronized (parameterMappingByTarget)
            {
                parameterMappingByTarget.put(Long.valueOf(provisioningTargetIndex),
                        ParameterMappingUtil.findByProvisioningTargetIndex(provisioningTargetIndex, CompanyThreadLocal.getCompanyId()));
            }
        }
        return parameterMappingByTarget.get(provisioningTargetIndex);
    }


    /**
     * Clears the cache holding ParameterMapping instances. This method should be called
     * to remove all cached data when updates are made to the parameter mappings.
     *
     * @AIGeneratedComment.
     */
    public void clearCache()
    {
        logger.debug("Clearing ParameterMapping cache...");
        synchronized (allParameterMapping)
        {
            allParameterMapping.clear();
        }
        synchronized (allParameterMappingList)
        {
            allParameterMappingList.clear();
        }
        synchronized (parameterMappingByTarget)
        {
            parameterMappingByTarget.clear();
        }
    }
}

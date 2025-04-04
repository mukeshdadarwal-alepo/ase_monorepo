package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.exception.NoSuchServicesException;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.ServicesLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing Services entities. This class
 * extends ServicesLocalServiceBaseImpl to provide concrete implementations for
 * service-related operations, such as adding, updating, deleting, and retrieving
 * services.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.Services", service = AopService.class)
public class ServicesLocalServiceImpl extends ServicesLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.ServicesLocalService</code> via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.ServicesLocalServiceUtil</code>.
     */

    /**
     * A thread-safe map to store service objects, indexed by service name. This static
     * map is used to cache Services objects for quick lookup without needing to query the
     * persistent store. The use of ConcurrentHashMap ensures thread safety for concurrent
     * access.
     *
     * @AIGeneratedComment.
     */
    private static Map<String, Services> allServiceMap = new ConcurrentHashMap<String, Services>();
    private static final Log logger = LogFactoryUtil.getLog(ServicesLocalServiceImpl.class);


    /**
     * Retrieves a service by its name. This method looks up a service in the persistent
     * store based on its name. It throws SystemException or NoSuchServicesException if
     * there are issues with retrieval or if the service is not found.
     *
     * @param serviceName The name of the service to retrieve.
     * @return The Services object associated with the given name, or null if not found.
     * @throws SystemException if there is a system-level error during the retrieval.
     * @throws NoSuchServicesException if the service with the given name is not found.
     *
     * @AIGeneratedComment.
     */
    public Services getServices(String serviceName) throws SystemException, NoSuchServicesException
    {
        String cacheKey = CompanyThreadLocal.getCompanyId() + StringPool.UNDERLINE + serviceName;
        if (allServiceMap.isEmpty() || !allServiceMap.containsKey(cacheKey))
        {
            synchronized (allServiceMap)
            {
                allServiceMap.put(cacheKey, servicesPersistence.findByServiceName(serviceName, CompanyThreadLocal.getCompanyId()));
            }
        }
        return allServiceMap.get(cacheKey);
    }


    /**
     * Checks if a subscription type is present for a given service index. This method
     * determines whether a specific subscription type is associated with a service
     * identified by the service index. It throws SystemException or
     * NoSuchServicesException if there are retrieval issues or if the service is not
     * found.
     *
     * @param serviceIndex The index of the service to check.
     * @param subscriptionType The subscription type to look for.
     * @return True if the subscription type is associated with the service, false
     *         otherwise.
     * @throws SystemException if there is a system-level error during the check.
     * @throws NoSuchServicesException if the service is not found.
     *
     * @AIGeneratedComment.
     */
    public boolean isSubscriptionTypePresent(long serviceIndex, String subscriptionType) throws SystemException, NoSuchServicesException
    {
        try
        {
            if (servicesPersistence.findBySubscriptionTypeAndServiceIndex(subscriptionType, serviceIndex, CompanyThreadLocal.getCompanyId()) == null)
            {
                return false;
            }
            return true;
        }
        catch (Exception e)
        {
            return false;
        }
    }


    /**
     * Retrieves a list of services by subscription type. This method queries the
     * persistent store for services that match a given subscription type. It throws
     * SystemException or NoSuchServicesException if there are issues with retrieval or if
     * no services are found.
     *
     * @param subscriptionType The subscription type to filter the services by.
     * @return A list of Services objects that match the given subscription type.
     * @throws SystemException if there is a system-level error during the retrieval.
     * @throws NoSuchServicesException if no services are found for the given subscription
     *             type.
     *
     * @AIGeneratedComment.
     */
    public List<Services> getServicesBySubscriptionType(String subscriptionType) throws SystemException, NoSuchServicesException
    {
        List<Services> servicesList = Collections.emptyList();
        try
        {
            servicesList = servicesPersistence.findBySubscriptionType(subscriptionType, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            logger.warn("Subscription identifiers not found for service!");
        }
        return servicesList;
    }


    /**
     * Deletes a service from the system. This method removes a Services object from the
     * persistent store. It may throw exceptions if issues arise during the deletion
     * process, such as PortalException, SystemException, or AlepoRollBackException.
     *
     * @param service The Services object to be deleted.
     * @return The Services object that was deleted.
     * @throws PortalException if there is a portal-level error during the deletion.
     * @throws SystemException if there is a system-level error during the deletion.
     * @throws AlepoRollBackException if a rollback is required during the deletion
     *             process.
     *
     * @AIGeneratedComment.
     */
    public Services deleteServices(Services service) throws PortalException, SystemException, AlepoRollBackException
    {
        DependentCheckUtil.getInstance().validateDependencies("services", service.getServiceName(), service);
        Services deleteServices = super.deleteServices(service);
        TagsAndTokensLocalServiceUtil.deleteTags(Services.class, service.getServiceIndex());
        clearCache();
        return deleteServices;
    }


    /**
     * Adds a new service to the system. This method persists a new Services object to the
     * store. If an error occurs during the addition, a SystemException is thrown.
     *
     * @param services The Services object to be added to the system.
     * @return The Services object that was added, with any additional modifications made
     *         during persistence.
     * @throws SystemException if there is an error adding the service to the persistent
     *             store.
     *
     * @AIGeneratedComment.
     */
    @Override
    public Services addServices(Services services) throws SystemException
    {
        clearCache();
        return super.addServices(services);
    }


    /**
     * Updates an existing service in the system. This method takes a modified Services
     * object and applies the changes to the persistent store. If an error occurs during
     * the update, a SystemException is thrown.
     *
     * @param services The Services object containing the updated information.
     * @return The updated Services object reflecting the changes made.
     * @throws SystemException if there is an error updating the service in the persistent
     *             store.
     *
     * @AIGeneratedComment.
     */
    @Override
    public Services updateServices(Services services) throws SystemException
    {
        clearCache();
        return super.updateServices(services);
    }


    /**
     * Clears the cache of services. This method is used to remove all cached service
     * entries to ensure that subsequent requests for services will retrieve the most
     * up-to-date information from the persistent store.
     *
     * @AIGeneratedComment.
     */
    public void clearCache()
    {
        logger.debug("Clearing Service cache...");
        synchronized (allServiceMap)
        {
            allServiceMap.clear();
        }
    }
}

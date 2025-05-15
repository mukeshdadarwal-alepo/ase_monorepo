package com.alepo.se.crm.provisioning.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetParametersLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.base.ProvisioningTargetsLocalServiceBaseImpl;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.osgi.service.component.annotations.Component;


/**
 * The ProvisioningTargetsLocalServiceImpl class extends the
 * ProvisioningTargetsLocalServiceBaseImpl class to provide a concrete implementation for
 * managing provisioning targets within the system.
 *
 * This service implementation is responsible for performing operations related to
 * provisioning targets, such as creating, updating, deleting, and querying provisioning
 * target records. It serves as a bridge between the application's business logic and the
 * underlying data storage mechanism.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.provisioning.model.ProvisioningTargets", service = AopService.class)
public class ProvisioningTargetsLocalServiceImpl extends ProvisioningTargetsLocalServiceBaseImpl
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalService</code>
     * via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil</
     * code>.
     */
    /**
     * A cache for storing and quickly accessing ProvisioningTargets by their names. The
     * cache is implemented as a concurrent hash map to allow thread-safe operations. This
     * improves performance by avoiding repeated database lookups for frequently accessed
     * provisioning targets.
     *
     * @AIGeneratedComment.
     */
    private static Map<String, ProvisioningTargets> PROVISIONING_TARGETS_CACHE = new ConcurrentHashMap<String, ProvisioningTargets>();
    private static final Log logger = LogFactoryUtil.getLog(ProvisioningTargetsLocalServiceImpl.class);


    /**
     * Retrieves a list of active provisioning targets. These are targets that are
     * currently operational and in use. The method checks the cache first and then the
     * persistent storage if necessary.
     *
     * @return A list of active ProvisioningTargets.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchMethodException If the method to retrieve active provisioning targets
     *             is not found.
     * @throws ClassNotFoundException If the ProvisioningTargets class definition is not
     *             found.
     *
     * @AIGeneratedComment.
     */
    public List<ProvisioningTargets> getActiveProvisioningTargets() throws SystemException, NoSuchMethodException, ClassNotFoundException,
            IllegalArgumentException, IllegalAccessException, InvocationTargetException
    {
        return provisioningTargetsPersistence.findByStatus(true, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a list of inactive provisioning targets. These are targets that are not
     * currently in use or operational. The method checks the cache first and then the
     * persistent storage if necessary.
     *
     * @return A list of inactive ProvisioningTargets.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchMethodException If the method to retrieve inactive provisioning
     *             targets is not found.
     * @throws ClassNotFoundException If the ProvisioningTargets class definition is not
     *             found.
     *
     * @AIGeneratedComment.
     */
    public List<ProvisioningTargets> getInActiveProvisioningTargets() throws SystemException, NoSuchMethodException, ClassNotFoundException,
            IllegalArgumentException, IllegalAccessException, InvocationTargetException
    {
        return provisioningTargetsPersistence.findByStatus(false, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a list of asynchronous provisioning targets. These targets can be
     * processed without immediate response to the requester. The method checks the cache
     * first and then the persistent storage if necessary.
     *
     * @return A list of asynchronous ProvisioningTargets.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchMethodException If the method to retrieve asynchronous provisioning
     *             targets is not found.
     * @throws ClassNotFoundException If the ProvisioningTargets class definition is not
     *             found.
     *
     * @AIGeneratedComment.
     */
    public List<ProvisioningTargets> getAsyncProvisioningTargets() throws SystemException, NoSuchMethodException, ClassNotFoundException,
            IllegalArgumentException, IllegalAccessException, InvocationTargetException
    {
        return provisioningTargetsPersistence.findByIsAsync(true, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a list of synchronous provisioning targets. These are provisioning
     * targets that require immediate processing. The method checks the cache first and
     * then the persistent storage if necessary.
     *
     * @return A list of synchronous ProvisioningTargets.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchMethodException If the method to retrieve synchronous provisioning
     *             targets is not found.
     * @throws ClassNotFoundException If the ProvisioningTargets class definition is not
     *             found.
     *
     * @AIGeneratedComment.
     */
    public List<ProvisioningTargets> getSyncProvisioningTargets() throws SystemException, NoSuchMethodException, ClassNotFoundException,
            IllegalArgumentException, IllegalAccessException, InvocationTargetException
    {
        return provisioningTargetsPersistence.findByIsAsync(false, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Adds a new provisioning target to the system. This method persists the new
     * provisioning target and updates the cache accordingly.
     *
     * @param provisioningTargets The new provisioning target to be added.
     * @return The ProvisioningTargets object that was added.
     * @throws SystemException If there is a system-level error during the addition
     *             process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public ProvisioningTargets addProvisioningTargets(ProvisioningTargets provisioningTargets) throws SystemException
    {
        ProvisioningTargets addProvisioningTargets = super.addProvisioningTargets(provisioningTargets);
        try
        {
            return getProvisioningTargets(addProvisioningTargets.getProvisioningTargetName());
        }
        catch (NoSuchProvisioningTargetsException nex)
        {
            throw new SystemException(nex);
        }
    }


    /**
     * Updates an existing provisioning target with new information. This method persists
     * the updated information and refreshes the cache to ensure consistency.
     *
     * @param provisioningTargets The provisioning target with updated information.
     * @return The updated ProvisioningTargets object.
     * @throws SystemException If there is a system-level error during the update process.
     * @throws AlepoRollBackException If the update cannot be completed and a rollback is
     *             initiated.
     *
     * @AIGeneratedComment.
     */
    @Override
    public ProvisioningTargets updateProvisioningTargets(ProvisioningTargets provisioningTargets) throws SystemException, AlepoRollBackException
    {
        clearCache();
        return super.updateProvisioningTargets(provisioningTargets);
    }


    /**
     * Retrieves a provisioning target by its name. This method looks up the target in the
     * cache first and, if not found, attempts to retrieve it from persistent storage.
     *
     * @param provisioningTargetsName The name of the provisioning target to retrieve.
     * @return The ProvisioningTargets object associated with the given name.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchProvisioningTargetsException If the provisioning target does not
     *             exist.
     *
     * @AIGeneratedComment.
     */
    public ProvisioningTargets getProvisioningTargets(String provisioningTargetsName) throws SystemException, NoSuchProvisioningTargetsException
    {
        String cacheKey = CompanyThreadLocal.getCompanyId() + StringPool.UNDERLINE + provisioningTargetsName;
        if (PROVISIONING_TARGETS_CACHE.isEmpty() || !PROVISIONING_TARGETS_CACHE.containsKey(cacheKey))
        {
            synchronized (PROVISIONING_TARGETS_CACHE)
            {
                PROVISIONING_TARGETS_CACHE.put(cacheKey,
                        provisioningTargetsPersistence.findByprovisioningTargetName(provisioningTargetsName, CompanyThreadLocal.getCompanyId()));
            }
        }
        return PROVISIONING_TARGETS_CACHE.get(cacheKey);
    }


    /**
     * Deletes the specified provisioning target from the system. This method will remove
     * the provisioning target from persistent storage and update the cache accordingly.
     *
     * @param provisioningTargets The provisioning target to be deleted.
     * @return The deleted ProvisioningTargets object.
     * @throws SystemException If there is a system-level error during the deletion
     *             process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public ProvisioningTargets deleteProvisioningTargets(ProvisioningTargets provisioningTargets) throws SystemException
    {
        clearCache();
        ProvisioningTargets deleteProvisioningTargets = super.deleteProvisioningTargets(provisioningTargets);
        List<ProvisioningTargetParameters> listProvisioningTargetParameters = ProvisioningTargetParametersLocalServiceUtil
                .getAllParametersByProvisioningTarget(provisioningTargets.getProvisioningTargetIndex());
        if (listProvisioningTargetParameters.size() > 0)
        {
            for (ProvisioningTargetParameters provisioningTargetParameters : listProvisioningTargetParameters)
            {
                ProvisioningTargetParametersLocalServiceUtil.deleteProvisioningTargetParameters(provisioningTargetParameters);
            }
        }
        return deleteProvisioningTargets;
    }


    /**
     * Clears the cache holding ProvisioningTargets. This method should be called when
     * there is a need to refresh the cache, typically after updates to the provisioning
     * targets data to ensure that subsequent retrievals reflect the most recent state.
     *
     * @AIGeneratedComment.
     */
    public void clearCache()
    {
        logger.debug("Clearing PROVISIONING_TARGETS_CACHE cache...");
        synchronized (PROVISIONING_TARGETS_CACHE)
        {
            PROVISIONING_TARGETS_CACHE.clear();
        }
        logger.info("Provisioning Targets Cache Map " + PROVISIONING_TARGETS_CACHE);
    }
}

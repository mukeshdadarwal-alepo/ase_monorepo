package com.alepo.se.hooks.startup;

import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.security.service.access.policy.model.SAPEntry;
import com.liferay.portal.security.service.access.policy.service.SAPEntryLocalService;
import com.liferay.portal.security.service.access.policy.exception.NoSuchEntryException;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;

import com.liferay.portal.kernel.exception.PortalException;


/**
 * Defines the action to be taken when a service's access policy lifecycle event occurs.
 *
 * This class implements the LifecycleAction interface and provides concrete
 * implementations for handling different types of service lifecycle events such as
 * activation, suspension, and deactivation. It is responsible for enforcing the access
 * policies associated with each service lifecycle state.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(property = {"key=application.startup.events", "service.ranking:Integer=-1000"}, service = LifecycleAction.class)
public class ServiceAccessPolicyAction implements LifecycleAction
{

    private static final int DEPENDENCY_WAIT_TIMEOUT = 5000; // 5 seconds
    private static final int MAX_RETRY_ATTEMPTS = 12; // 1 minute total with 5-second intervals
    private static final int SAP_RETRY_TIMEOUT = 5000; // 5 seconds
    private static final int MAX_SAP_RETRY_ATTEMPTS = 12; // 1 minute total with 5-second intervals
    private ScheduledExecutorService executorService;    

    /**
     * Activates the service by enabling access or provisioning resources. This method is
     * typically called to transition a service from an inactive to an active state. It
     * may involve interactions with other systems to ensure the service is fully
     * operational.
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate()
    {
        if (_log.isInfoEnabled())
        {
            _log.info("activate");
        }
        executorService = Executors.newScheduledThreadPool(1);
        initializeServiceAccessPolicies();        
    }

    /**
     * The method deactivate, handles the shutdown of executor service with a 60-second timeout.
     * If graceful shutdown fails, forces immediate termination of all tasks.
     * 
     * @throws RuntimeException if shutdown process fails
     * @AIGeneratedComment.
     */
    @Deactivate
    public void deactivate()
    {
        if (executorService != null)
        {
            executorService.shutdown();
            try
            {
                if (!executorService.awaitTermination(60, TimeUnit.SECONDS))
                {
                    executorService.shutdownNow();
                }
            }
            catch (InterruptedException e)
            {
                Thread.currentThread().interrupt();
                _log.error("Thread interrupted while shutting down executor service", e);
                executorService.shutdownNow();
            }
        }
    }    

    /**
     * The method initializeServiceAccessPolicies, initializes service access policies asynchronously.
     * It waits for system dependencies, sets the company context, and updates the service access 
     * policies. The process runs in a separate thread to avoid blocking during startup.
     * 
     * @throws RuntimeException if the executor service fails to submit the task
     * @AIGeneratedComment.
     */
    private void initializeServiceAccessPolicies()
    {
        executorService.submit(() -> {
            try
            {
                long companyId = waitForDependencies();
                if (companyId == 0)
                {
                    _log.error("Failed to obtain valid company ID");
                    return;
                }
                CompanyThreadLocal.setCompanyId(companyId);
                updateSystemServiceAccessPolicies(companyId, 0);
            }
            catch (Exception e)
            {
                _log.error("Failed to initialize service access policies", e);
            }
        });
    }

    /**
     * The method updateSystemServiceAccessPolicies, updates the system default SAP entry with new service signatures.
     * It retrieves the current allowed signatures, appends new signatures if they don't already exist,
     * and updates the SAP entry in the system. If the SAP entry doesn't exist yet, it schedules a retry.
     * 
     * @param companyId The ID of the company whose SAP entry needs to be updated
     * @param retryCount The current retry attempt count
     * @AIGeneratedComment.
     */
    private void updateSystemServiceAccessPolicies(long companyId, int retryCount)
    {
        try
        {
            SAPEntry sapEntry = null;
            
            try
            {
                sapEntry = _sapEntryLocalService.getSAPEntry(companyId, "SYSTEM_DEFAULT");
            }
            catch (NoSuchEntryException e)
            {
                if (retryCount < MAX_SAP_RETRY_ATTEMPTS)
                {
                    _log.info("SYSTEM_DEFAULT SAP entry not found, scheduling retry attempt " + (retryCount + 1));
                    scheduleRetry(companyId, retryCount + 1);
                    return;
                }
                else
                {
                    _log.error("Maximum retry attempts reached. Could not find SYSTEM_DEFAULT SAP entry.");
                    return;
                }
            }
            
            String currentSignatures = sapEntry.getAllowedServiceSignatures();
            
            List<String> newServiceSignatures = Arrays.asList(
                "com.liferay.portal.kernel.service.UserService#getCurrentUser",
                "com.alepo.se.notification.service.NotificationService#trigger"
            );

            StringBuilder updatedSignatures = new StringBuilder(currentSignatures);
            for (String signature : newServiceSignatures)
            {
                if (!currentSignatures.contains(signature))
                {
                    updatedSignatures.append("\n").append(signature);
                }
            }
            sapEntry.setAllowedServiceSignatures(updatedSignatures.toString());
            _sapEntryLocalService.updateSAPEntry(sapEntry);
            _log.info("Successfully updated system service access policies");
        }
        catch (PortalException e)
        {
            _log.error("Error updating SAP entry", e);
        }
    }
    
    /**
     * Schedules a retry for updating the system service access policies after a delay.
     * 
     * @param companyId The ID of the company whose SAP entry needs to be updated
     * @param retryCount The current retry attempt count
     */
    private void scheduleRetry(long companyId, int retryCount)
    {
        executorService.schedule(() -> {
            try
            {
                CompanyThreadLocal.setCompanyId(companyId);
                updateSystemServiceAccessPolicies(companyId, retryCount);
            }
            catch (Exception e)
            {
                _log.error("Failed to update service access policies during retry", e);
            }
        }, SAP_RETRY_TIMEOUT, TimeUnit.MILLISECONDS);
    }

    /**
     * The method waitForDependencies, polls for company creation with a retry mechanism.
     * It attempts to retrieve the company ID at fixed intervals, up to a maximum number 
     * of retries defined by MAX_RETRY_ATTEMPTS.
     * 
     * @return The company ID if successfully retrieved, 0 if the maximum retry attempts are exceeded
     * @throws InterruptedException if the thread is interrupted during sleep
     * @AIGeneratedComment.
     */
    private long waitForDependencies()
    {
        int attempts = 0;
        long companyId = 0;
        while (attempts < MAX_RETRY_ATTEMPTS && companyId == 0)
        {
            try
            {
                companyId = getCompanyId();
                if (companyId == 0)
                {
                    _log.info("Waiting for company creation... Attempt: " + (attempts + 1));
                    Thread.sleep(DEPENDENCY_WAIT_TIMEOUT);
                }
            }
            catch (InterruptedException e)
            {
                Thread.currentThread().interrupt();
                _log.error("Thread interrupted while waiting for dependencies", e);
                return 0;
            }
            attempts++;
        }
        if (companyId == 0)
        {
            _log.error("Timeout waiting for company creation after " + MAX_RETRY_ATTEMPTS + " attempts");
        }
        return companyId;
    }

    /**
     * The method getCompanyId, retrieves the company ID using the default web ID from system properties.
     * If the company is not yet available, it returns 0.
     * 
     * @return The company ID if found, 0 if company is not yet available
     * @throws PortalException if there's an error accessing the company information
     * @AIGeneratedComment.
     */
    private long getCompanyId()
    {
        String webId = PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID);
        try
        {
            Company company = CompanyLocalServiceUtil.getCompanyByWebId(webId);
            return company.getCompanyId();
        }
        catch (PortalException e)
        {
            _log.debug("Company not yet available with webId: " + webId);
            return 0;
        }
    }

    /**
     * Processes a lifecycle event by executing the appropriate action based on the event
     * type. This method acts as a dispatcher for various lifecycle events such as
     * activation, suspension, and deactivation of services. The method may modify the
     * state of the service and potentially throw an ActionException if an error occurs
     * during event processing.
     *
     * @param lifecycleEvent The event containing details such as type and associated
     *            data.
     * @throws ActionException If an error occurs while processing the event.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
    }

    @Reference
    private SAPEntryLocalService _sapEntryLocalService;
    private static final Log _log = LogFactoryUtil.getLog(ServiceAccessPolicyAction.class);
}
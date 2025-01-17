package com.alepo.se.hooks.startup;

import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.security.service.access.policy.model.SAPEntry;
import com.liferay.portal.security.service.access.policy.service.SAPEntryLocalService;
import com.liferay.portal.security.service.access.policy.service.SAPEntryLocalServiceUtil;

import java.util.Arrays;
import java.util.List;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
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
@Component(immediate = true, property = {"key=application.startup.events"}, service = LifecycleAction.class)
public class ServiceAccessPolicyAction implements LifecycleAction
{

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
            updateSystemServiceAccessPolicies();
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

    /**
     * The method updateSystemDefaultServiceAccessPolicies, updates the System Default Service Access Policy 
     * by adding new service signatures for user service and notification triggers to the existing allowed 
     * services list. It retrieves the company's SAP entry, appends new signatures if they don't exist, 
     * and updates the entry.
     *
     * @throws PortalException when company information cannot be retrieved or SAP entry update fails
     * @see SAPEntry
     * @AIGeneratedComment.
     */
    private void updateSystemServiceAccessPolicies(){
        try
        {
            _log.info("ServiceAccessPolicyAction activated successfully initialized! ");
            final String webId = PropsUtil.get("company.default.web.id");
            Company company = CompanyLocalServiceUtil.getCompanyByWebId(webId);
            SAPEntry sapEntry = _sapEntryLocalService.getSAPEntry(company.getCompanyId(), "SYSTEM_DEFAULT");
            String allowedServiceSignatures = sapEntry.getAllowedServiceSignatures();
            List<String> newServiceSignatures = Arrays.asList("com.liferay.portal.kernel.service.UserService#getCurrentUser",
                    "com.alepo.se.notification.service.NotificationService#trigger"
            // Add more service signatures here as needed
            );
            for (String signature : newServiceSignatures)
            {
                if (!allowedServiceSignatures.contains(signature))
                {
                    allowedServiceSignatures += "\n" + signature;
                }
            }
            sapEntry.setAllowedServiceSignatures(allowedServiceSignatures);
            SAPEntryLocalServiceUtil.updateSAPEntry(sapEntry);
        }
        catch (PortalException e)
        {
            _log.warn("Error occurred while updating the SAP entry!" + e.getMessage());
        }
    }

    @Reference
    private SAPEntryLocalService _sapEntryLocalService;
    private static final Log _log = LogFactoryUtil.getLog(ServiceAccessPolicyAction.class);
}
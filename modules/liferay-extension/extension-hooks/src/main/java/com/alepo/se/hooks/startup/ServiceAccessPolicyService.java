package com.alepo.se.hooks.startup;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.security.service.access.policy.model.SAPEntry;
import com.liferay.portal.security.service.access.policy.service.SAPEntryLocalService;
import com.liferay.portal.security.service.access.policy.service.SAPEntryLocalServiceUtil;

import java.util.Arrays;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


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
@Component(immediate = true, property = {}, service = ServiceAccessPolicyService.class)
public class ServiceAccessPolicyService
{

    public void updateSAPEntry(long companyId)
    {
        try
        {
            SAPEntry sapEntry = _sapEntryLocalService.getSAPEntry(companyId, "SYSTEM_DEFAULT");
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
            _log.info("ServiceAccessPolicyAction activated successfully initialized! ");
        }
        catch (PortalException e)
        {
            _log.warn("Error occurred while updating the SAP entry!" + e.getMessage());
        }
    }

    @Reference
    private SAPEntryLocalService _sapEntryLocalService;
    private static final Log _log = LogFactoryUtil.getLog(ServiceAccessPolicyService.class);
}
package com.alepo.se.extension.larimport;

import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.module.framework.ModuleServiceLifecycle;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.security.service.access.policy.model.SAPEntry;
import com.liferay.portal.security.service.access.policy.service.SAPEntryLocalServiceUtil;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import com.liferay.portal.kernel.exception.PortalException;


@Component(immediate = true, property = {"key=global.startup.events", "service.ranking:Integer=1"}, service = LifecycleAction.class)
public class SAPEntryStartupHook implements LifecycleAction
{

    public static Log _logger = LogFactoryUtil.getLog(SAPEntryStartupHook.class);
    //
    @Reference(target = ModuleServiceLifecycle.PORTAL_INITIALIZED)
    private ModuleServiceLifecycle _portalInitialized;
    // Liferay lifecycle service
    @Reference(target = ModuleServiceLifecycle.PORTLETS_INITIALIZED)
    private ModuleServiceLifecycle _portletsInitialized;
    // Liferay lifecycle service
    @Reference(target = ModuleServiceLifecycle.SYSTEM_CHECK)
    private ModuleServiceLifecycle _systmeCheckInitialized;


    @Activate
    public void activate()
    {
        try
        {
            _logger.info("SAPEntryStartupHook activated successfully initialized! ");
            SAPEntry sapEntry = SAPEntryLocalServiceUtil.getSAPEntry(PortalUtil.getDefaultCompanyId(), "SYSTEM_DEFAULT");
            String allowedServiceSignatures = sapEntry.getAllowedServiceSignatures();
            String signature = "com.liferay.portal.kernel.service.UserService#getCurrentUser";
            if (!allowedServiceSignatures.contains(signature))
                allowedServiceSignatures += "\n" + signature;
            sapEntry.setAllowedServiceSignatures(allowedServiceSignatures);
            SAPEntryLocalServiceUtil.updateSAPEntry(sapEntry);
        }
        catch (PortalException e)
        {
            _logger.warn("Error occurred while updating the SAP entry!" + e.getMessage());
        }
    }


    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        _logger.info("SAPEntryStartupHook LifecycleEvent called successfully !");
    }
}

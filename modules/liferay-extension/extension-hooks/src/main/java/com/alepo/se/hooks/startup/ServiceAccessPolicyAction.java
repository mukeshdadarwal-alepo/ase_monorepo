/**
 * Copyright 2000-present Liferay, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 * file except in compliance with the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under
 * the License is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied. See the License for the specific language governing
 * permissions and limitations under the License.
 */
package com.alepo.se.hooks.startup;

import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.security.service.access.policy.model.SAPEntry;
import com.liferay.portal.security.service.access.policy.service.SAPEntryLocalService;
import com.liferay.portal.security.service.access.policy.service.SAPEntryLocalServiceUtil;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import com.liferay.portal.kernel.exception.PortalException;


@Component(immediate = true, property = {"key=application.startup.events"}, service = LifecycleAction.class)
public class ServiceAccessPolicyAction implements LifecycleAction
{

    @Activate
    public void activate()
    {
        if (_log.isInfoEnabled())
        {
            _log.info("activate");
        }
    }


    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        try
        {
            _log.info("ServiceAccessPolicyAction activated successfully initialized! ");
            SAPEntry sapEntry = _sapEntryLocalService.getSAPEntry(CompanyThreadLocal.getCompanyId(), "SYSTEM_DEFAULT");
            String allowedServiceSignatures = sapEntry.getAllowedServiceSignatures();
            String signature = "com.liferay.portal.kernel.service.UserService#getCurrentUser";
            if (!allowedServiceSignatures.contains(signature))
                allowedServiceSignatures += "\n" + signature;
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
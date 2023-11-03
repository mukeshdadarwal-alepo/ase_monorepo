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
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.security.service.access.policy.model.SAPEntry;
import com.liferay.portal.security.service.access.policy.service.SAPEntryLocalService;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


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
        _log.debug("Checking and creating service access policy  ");
        String accessPolicyName = "CURRENT_USER_ENTRY";
        long companyId = CompanyThreadLocal.getCompanyId();
        // If policy does not exist create it
        if (!checkIfServiceAccessPolicyExist(companyId, accessPolicyName))
        {
            createServiceAccessPolicy(companyId, accessPolicyName);
        }
    }


    private boolean checkIfServiceAccessPolicyExist(long companyId, String accessPolicyName)
    {
        try
        {
            SAPEntry existingSAPEntry = _sapEntryLocalService.getSAPEntry(companyId, accessPolicyName);
            _log.debug("Checking if the service access policy exist with name " + accessPolicyName + " existingSAPEntry :" + existingSAPEntry);
            // If not equal to null then exists
            return existingSAPEntry != null;
        }
        catch (PortalException e)
        {
            _log.warn("Failed to get Service Access Policy with name " + accessPolicyName + " Error :" + e.getMessage());
            return false;
        }
    }


    public void createServiceAccessPolicy(long companyId, String accessPolicyName)
    {
        boolean defaultSAPEntry = false;
        boolean enabled = true;
        String allowedServiceSignatures = "com.liferay.portal.kernel.service.UserService#getCurrentUser";
        ServiceContext serviceContext = new ServiceContext();
        // Set additional service context attributes if needed
        try
        {
            Map<Locale, String> titleMap = new HashMap<>();
            titleMap.put(LocaleUtil.US, "User Service Access Policy to check if the user is logged in or not");
            User user = UserLocalServiceUtil.getDefaultUser(companyId);
            SAPEntry sapEntry = _sapEntryLocalService.addSAPEntry(user.getUserId(), allowedServiceSignatures, defaultSAPEntry, enabled,
                    accessPolicyName, titleMap, serviceContext);
            _log.info("Service Access Policy created successfully with ID: " + sapEntry.getSapEntryId());
        }
        catch (PortalException e)
        {
            _log.warn("Failed to create Service Access Policy with name " + accessPolicyName + " Error :" + e.getMessage());
        }
    }

    @Reference
    private SAPEntryLocalService _sapEntryLocalService;
    private static final Log _log = LogFactoryUtil.getLog(ServiceAccessPolicyAction.class);
}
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

import com.alepo.se.extension.service.SystemUserExtendedLocalService;
import com.alepo.se.extension.utils.SystemUserImportHelper;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.util.PropsUtil;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(property = {"key=application.startup.events", "service.ranking:Integer=99"}, service = LifecycleAction.class)
public class SystemUserImportAction implements LifecycleAction
{

    private SystemUserExtendedLocalService _systemUserExtendedLocalService;


    @Reference(unbind = "-")
    protected void setSystemUserExtendedLocalService(SystemUserExtendedLocalService systemUserExtendedLocalService)
    {
        _systemUserExtendedLocalService = systemUserExtendedLocalService;
    }


    @Activate
    public void activate()
    {
        _log.info("activate  _systemUserExtendedLocalService" + _systemUserExtendedLocalService);
        try
        {
            Runnable thread1 = () -> {
                SystemUserImportHelper helper = new SystemUserImportHelper();
                try
                {
                    _log.info("Company Id before process start " + getCompanyId() + " _systemUserExtendedLocalService"
                            + _systemUserExtendedLocalService);
                    CompanyThreadLocal.setCompanyId(getCompanyId());
                    String fileLocation = System.getProperty("catalina.base") + "/conf/ase/TPL/systemusers_ext.properties";
                    helper.importSystemUser(fileLocation);
                }
                catch (Exception e)
                {
                    _log.error("Failed to import system users " + e.getMessage());
                }
            };
            new Thread(thread1).start();
        }
        catch (Exception e2)
        {
            _log.error("Failed to initiate the thread !" + e2.getMessage());
        }
    }


    private Long getCompanyId()
    {
        long companyId = 0L;
        try
        {
            Company company = CompanyLocalServiceUtil.getCompanyByWebId(PropsUtil.get("company.default.web.id"));
            companyId = company.getCompanyId();
        }
        catch (PortalException e)
        {
        }
        return companyId;
    }


    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        _log.trace("Placeholder ");
    }

    private static final Log _log = LogFactoryUtil.getLog(SystemUserImportAction.class);
}
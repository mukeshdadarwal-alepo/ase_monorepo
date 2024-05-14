/**
 * Copyright 2000-present Liferay, Inc. Licensed under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with the License. You
 * may obtain a copy of the License at http://www.apache.org/licenses/LICENSE-2.0 Unless
 * required by applicable law or agreed to in writing, software distributed under the
 * License is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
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
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.util.PropsUtil;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(property = {"key=application.startup.events", "service.ranking:Integer=-100"}, service = LifecycleAction.class)
public class SystemUserImportAction implements LifecycleAction
{

    private SystemUserExtendedLocalService _systemUserExtendedLocalService;
    //


    @Reference(unbind = "-")
    protected void setSystemUserExtendedLocalService(SystemUserExtendedLocalService systemUserExtendedLocalService)
    {
        this._systemUserExtendedLocalService = systemUserExtendedLocalService;
    }


    @Activate
    public void activate()
    {
        _log.info("activate  _systemUserExtendedLocalService" + _systemUserExtendedLocalService);
    }


    private long getCompanyId()
    {
        String webId = PropsUtil.get("company.default.web.id");
        try
        {
            Company company = CompanyLocalServiceUtil.getCompanyByWebId(webId);
            return company.getCompanyId();
        }
        catch (PortalException e)
        {
            _log.warn("Company does not yet exist with given webId:" + webId);
            return 0;
        }
    }


    private long getGroupId(long companyId)
    {
        try
        {
            Group group = GroupLocalServiceUtil.getGroup(companyId, "admin");
            return group.getGroupId();
        }
        catch (PortalException e)
        {
            _log.warn("admin does not yet exist :" + companyId);
            return 0L;
        }
    }


    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        _log.trace("processLifecycleEvent of the SystemUserImportAction");
        try
        {
            Runnable thread1 = () -> {
                SystemUserImportHelper helper = new SystemUserImportHelper();
                try
                {
                    CompanyThreadLocal.setCompanyId(waitForDependencies());
                    String fileLocation = System.getProperty("catalina.base") + "/conf/ase/TPL/systemusers_ext.properties";
                    helper.importSystemUser(fileLocation);
                }
                catch (RuntimeException e)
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


    private long waitForDependencies()
    {
        long companyId = 0;
        long groupId = 0;
        try
        {
            while (companyId == 0)
            {
                _log.info("Waiting for the company creation...");
                Thread.sleep(5000); // 3000 milliseconds = 3 seconds
                companyId = getCompanyId();
            }
            _log.info("Company is created, waiting for the group creation...");
            while (groupId == 0)
            {
                _log.info("Waiting for the group creation...");
                Thread.sleep(3000); // 3000 milliseconds = 3 seconds
                groupId = getGroupId(companyId);
            }
            return companyId;
        }
        catch (RuntimeException | InterruptedException e)
        {
            _log.info("Error occurred..." + e.getMessage());
            return 0L;
        }
    }

    private static final Log _log = LogFactoryUtil.getLog(SystemUserImportAction.class);
}
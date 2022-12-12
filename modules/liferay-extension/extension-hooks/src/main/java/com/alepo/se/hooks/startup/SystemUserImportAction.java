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
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(property = {"key=application.startup.events", "service.ranking:Integer=99"}, service = LifecycleAction.class)
public class SystemUserImportAction implements LifecycleAction
{

    @Activate
    public void activate()
    {
        _log.info("activate");
    }


    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        try
        {
            Long companyId = CompanyThreadLocal.getCompanyId();
            Runnable thread1 = () -> {
                SystemUserImportHelper helper = new SystemUserImportHelper();
                try
                {
                    _log.info("Waiting for 10 seconds before system user import " + companyId);
                    Thread.sleep(10000);
                    CompanyThreadLocal.setCompanyId(companyId);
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

    private static final Log _log = LogFactoryUtil.getLog(SystemUserImportAction.class);
}
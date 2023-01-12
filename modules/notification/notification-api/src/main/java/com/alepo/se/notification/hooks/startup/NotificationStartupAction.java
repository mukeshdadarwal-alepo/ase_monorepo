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
package com.alepo.se.notification.hooks.startup;

import com.alepo.se.administrator.model.SystemConfigurations;
import com.alepo.se.administrator.service.SystemConfigurationsLocalService;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.module.framework.ModuleServiceLifecycle;
import com.liferay.portal.kernel.service.GroupLocalService;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * 
 * @author jitendra.jaware Startup action is not used because it was required to intialize
 *         the message bus and other requisite only after everythign is initialized
 *         correctly, otherwise it will lead to deadlock on destination object. Waiting
 *         for 10 minutes is also not justified. handling the initialization in the
 *         startup event was also causing it to create the same deadlock.
 */
@Component(immediate = true, property = {"key=application.startup.events", "service.ranking:Integer=10"}, service = LifecycleAction.class)
public class NotificationStartupAction implements LifecycleAction
{

    //
    @Reference(target = ModuleServiceLifecycle.PORTAL_INITIALIZED)
    private ModuleServiceLifecycle _portalInitialized;
    // Liferay lifecycle service
    @Reference(target = ModuleServiceLifecycle.PORTLETS_INITIALIZED)
    private ModuleServiceLifecycle _portletsInitialized;
    // Liferay lifecycle service
    @Reference(target = ModuleServiceLifecycle.SYSTEM_CHECK)
    private ModuleServiceLifecycle _systmeCheckInitialized;
    @Reference
    SystemConfigurationsLocalService systemConfigurationsLocalService;


    @Activate
    public void activate()
    {
        _log.info("NotificationStartupAction.activate() ");
    }


    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        _log.info("NotificationStartupAction.processLifecycleEvent()");
        Thread helper = new NotificationStartupHelper();
        helper.start();
    }

    private static final Log _log = LogFactoryUtil.getLog(NotificationStartupAction.class);
}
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
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.util.PropsUtil;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


@Component(immediate = true, property = {"key=application.startup.events", "service.ranking:Integer=1000"}, service = LifecycleAction.class)
public class ScreenNameUpdateAction implements LifecycleAction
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
        // updateScreenName();
        // findSiteGroupAndImportLar();
    }


    private void updateScreenName()
    {
        _log.info("processLifecycleEvent");
        try
        {
            User user = UserLocalServiceUtil.getDefaultUser(CompanyThreadLocal.getCompanyId());
            if (!PropsUtil.get("default.user.screen.name").equals(user.getScreenName()))
            {
                user.setScreenName(PropsUtil.get("default.user.screen.name"));
                UserLocalServiceUtil.updateUser(user);
            }
        }
        catch (PortalException e)
        {
            _log.warn(e.getMessage());
        }
        _log.info("ScreenNameUpdater executed");
    }

    private static final Log _log = LogFactoryUtil.getLog(ScreenNameUpdateAction.class);
}
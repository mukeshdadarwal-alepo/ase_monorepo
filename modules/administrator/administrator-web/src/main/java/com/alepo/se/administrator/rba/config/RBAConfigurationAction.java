package com.alepo.se.administrator.rba.config;
/**
 * Copyright 2000-present Liferay, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.PortletConstants;
import com.liferay.portal.kernel.portlet.DefaultConfigurationAction;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.WebKeys;

import java.io.IOException;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import javax.portlet.PortletConfig;
import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

/**
 * @author Liferay
 */

public class RBAConfigurationAction extends DefaultConfigurationAction {

	@Override
	public void processAction(PortletConfig portletConfig, ActionRequest actionRequest, ActionResponse actionResponse)
			throws Exception {

		if (_log.isInfoEnabled()) {
			_log.info("RBAPortlet configuration action");
		}
		ThemeDisplay themeDisplay = (ThemeDisplay) actionRequest.getAttribute(WebKeys.THEME_DISPLAY);
		themeDisplay.getPlid();
		String portletResource = ParamUtil.getString(actionRequest, "portletResource");

		//String portletId = PortletConstants. .getRootPortletId(portletResource);
		String fontColor = ParamUtil.getString(actionRequest, "fontColor");

		if (_log.isInfoEnabled()) {

			_log.info("Message Display Configuration: Font Color: " + fontColor + " portletId  :" + portletResource);
		}

		setPreference(actionRequest, "fontColor", fontColor);

		super.processAction(portletConfig, actionRequest, actionResponse);
	}

	@Override
	public void render(RenderRequest request, RenderResponse response) throws PortletException, IOException {
		// TODO Auto-generated method stub
		super.render(request, response);
		_log.info(" render method");
	}

	private static final Log _log = LogFactoryUtil.getLog(RBAConfigurationAction.class);

}

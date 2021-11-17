package com.alepo.se.hooks.startup;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, service = {})
public class SystemUserImportHelper {

	public void importSystemUser() {
		_log.info("SystemUserImportHelper.importSystemUser()");

	}

	private static final Log _log = LogFactoryUtil.getLog(SystemUserImportHelper.class);
}

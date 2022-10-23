package com.alepo.se.extension.oauth.validator.configuration;

import com.alepo.se.extension.oauth.validator.constants.ExternalOAuthConfigurationConstants;
import com.liferay.portal.kernel.settings.definition.ConfigurationPidMapping;

import org.osgi.service.component.annotations.Component;

@Component
public class ExternalOAuthConfigurationPidMapping implements ConfigurationPidMapping {

	@Override
	public Class<?> getConfigurationBeanClass() {
		return ExternalOAuthConfiguration.class;
	}

	@Override
	public String getConfigurationPid() {
		return ExternalOAuthConfigurationConstants.CONFIGURATION_ID;
	}

}

package com.alepo.se.extension.oauth.validator.configuration;

import com.alepo.se.extension.oauth.validator.constants.ExternalOAuthConfigurationConstants;
import com.liferay.configuration.admin.category.ConfigurationCategory;

import org.osgi.service.component.annotations.Component;

@Component
public class ExternalOAuthConfigurationCategory implements ConfigurationCategory {

    @Override
    public String getCategoryKey() {
        return ExternalOAuthConfigurationConstants.CATEGORY_KEY;
    }

    @Override
    public String getCategorySection() {
        return ExternalOAuthConfigurationConstants.CATEGORY_SECTION;
    }

    @Override
    public String getCategoryIcon() {
        return ExternalOAuthConfigurationConstants.CATEGORY_ICON;
    }

}
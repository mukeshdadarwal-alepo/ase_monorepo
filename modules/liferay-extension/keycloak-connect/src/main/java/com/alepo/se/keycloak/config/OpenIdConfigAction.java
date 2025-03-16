package com.alepo.se.keycloak.config;

import com.alepo.se.automation.api.OpenIdConfigHelper;
import com.alepo.se.extension.keycloak.KeycloakUtil;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * OpenIdConfigAction handles the configuration of OpenID Connect for all companies during
 * application startup based on keycloak SSO settings.
 * 
 * This component listens to the application startup event and configures or deletes
 * OpenID Connect configurations according to the 'alepo.keycloak.sso.enabled' property.
 */
@Component(immediate = true, property = {"key=application.startup.events", "service.ranking:Integer=10"}, service = LifecycleAction.class)
public class OpenIdConfigAction implements LifecycleAction
{

    private static final Log LOGGER = LogFactoryUtil.getLog(OpenIdConfigAction.class);
    private static final String KEYCLOAK_ENABLED_PROPERTY = "alepo.keycloak.sso.enabled";
    private static final String DEFAULT_REALM = "alepo";
    private static final AtomicBoolean EXECUTED = new AtomicBoolean(false);
    @Reference
    private OpenIdConfigHelper openIdConfigHelper;


    @Activate
    protected void activate()
    {
        LOGGER.info("OpenIdConfigAction activated");
    }


    /**
     * Configures OpenID Connect for all companies when Keycloak SSO is enabled.
     * 
     * @param companies List of companies to configure
     */
    private void configureOpenIdConnect(List<Company> companies)
    {
        LOGGER.info("Keycloak SSO is enabled. Configuring OpenID Connect for all companies.");
        for (Company company : companies)
        {
            String realm = determineRealm(company);
            String clientSecret = KeycloakUtil.getInstance().getClientSecret(realm);
            openIdConfigHelper.createOpenIDConnectConfiguration(company, clientSecret);
            LOGGER.info("Successfully configured OpenID Connect for company: " + company.getWebId());
        }
    }


    /**
     * Removes OpenID Connect configuration from all companies when Keycloak SSO is
     * disabled.
     * 
     * @param companies List of companies to remove configuration from
     */
    private void removeOpenIdConnect(List<Company> companies)
    {
        LOGGER.info("Keycloak SSO is disabled. Removing OpenID Connect configurations.");
        for (Company company : companies)
        {
            openIdConfigHelper.deleteOpenIDConnectConfiguration(company);
            LOGGER.info("Successfully removed OpenID Connect configuration for company: " + company.getWebId());
        }
    }


    /**
     * Determines the appropriate realm name for a company. Uses 'alepo' for the default
     * company, otherwise extracts realm from the virtual hostname.
     * 
     * @param company The company to determine realm for
     * @return The realm name to use for this company
     */
    private String determineRealm(Company company)
    {
        if (company.getWebId().equalsIgnoreCase(PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID)))
        {
            return DEFAULT_REALM;
        }
        return company.getWebId().toLowerCase();
    }


    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        if (EXECUTED.compareAndSet(false, true))
        {
            LOGGER.info("Processing OpenID Connect configuration for the first time");
            List<Company> companies = CompanyLocalServiceUtil.getCompanies();
            boolean isKeycloakEnabled = GetterUtil.getBoolean(PropsUtil.get(KEYCLOAK_ENABLED_PROPERTY), false);
            if (isKeycloakEnabled)
            {
                configureOpenIdConnect(companies);
            }
            else
            {
                removeOpenIdConnect(companies);
            }
        }
        else
        {
            LOGGER.info("OpenIdConfigAction already executed, skipping redundant execution");
        }
    }
}
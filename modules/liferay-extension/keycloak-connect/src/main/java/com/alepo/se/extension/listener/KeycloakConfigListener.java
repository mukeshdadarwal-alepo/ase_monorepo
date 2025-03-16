package com.alepo.se.extension.listener;

import com.alepo.se.automation.api.OpenIdConfigHelper;
import com.alepo.se.extension.keycloak.KeycloakUtil;
import com.alepo.se.extension.utils.DependencyUtil;
import com.liferay.portal.kernel.exception.ModelListenerException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModelListener;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.ModelListener;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.util.Validator;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;


/**
 * Listener for Company model events that handles automatic realm creation and OpenID
 * Connect configuration for new companies.
 */
@Component(immediate = true, service = ModelListener.class, property = {"service.ranking:Integer=-100"})
public class KeycloakConfigListener extends BaseModelListener<Company>
{

    private static final Log LOGGER = LogFactoryUtil.getLog(KeycloakConfigListener.class);
    private static final String KEYCLOAK_SSO_ENABLED_PROPERTY = "alepo.keycloak.sso.enabled";
    @Reference
    private OpenIdConfigHelper openIdConfigHelper;


    @Activate
    protected void activate()
    {
        LOGGER.info("KeycloakConfigListener activated with ExecutorService");
    }


    @Deactivate
    protected void deactivate()
    {
        LOGGER.info("KeycloakConfigListener deactivated");
    }


    @Override
    public void onAfterCreate(Company company) throws ModelListenerException
    {
        if (!isKeycloakSsoEnabled() || isDefaultCompany(company))
        {
            return;
        }
        String realmName = company.getWebId().toLowerCase();
        configureRealmAndOpenId(company, realmName);
    }


    /**
     * Checks if Keycloak SSO integration is enabled in system properties.
     * 
     * @return true if integration is enabled, false otherwise
     */
    private boolean isKeycloakSsoEnabled()
    {
        return GetterUtil.getBoolean(PropsUtil.get(KEYCLOAK_SSO_ENABLED_PROPERTY), false);
    }


    /**
     * Checks if the given company is the default company.
     * 
     * @param company the company to check
     * @return true if it's the default company, false otherwise
     */
    private boolean isDefaultCompany(Company company)
    {
        String defaultWebId = PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID);
        return company.getWebId().equalsIgnoreCase(defaultWebId);
    }


    /**
     * Configures the realm and OpenID Connect for a given realm name.
     * 
     * @param company the company for which to configure the realm
     * @param realmName the name of the realm to configure
     */
    private void configureRealmAndOpenId(Company company, String realmName)
    {
        LOGGER.info("Starting realm configuration for: " + realmName);
        boolean isCreated = KeycloakUtil.getInstance().createRealm(realmName);
        if (isCreated)
        {
            LOGGER.info("Realm created successfully: " + realmName);
            Thread thread = new Thread(() -> {
                LOGGER.info("configure OpenId Connection for Realm : " + realmName);
                configureOpenIdConnection(company, realmName);
            });
            thread.start();
        }
        else
        {
            LOGGER.error("Failed to create realm: " + realmName);
        }
    }


    /**
     * Processes OpenID connection asynchronously after waiting for dependencies
     * 
     * @param company the company for which to set up OpenID connection
     * @param realmName the name of the realm to configure
     */
    private void configureOpenIdConnection(Company company, String realmName)
    {
        try
        {
            LOGGER.info("Waiting for dependencies before setting up OpenID connection for realm: " + realmName);
            long companyId = DependencyUtil.waitForDependencies(company);
            if (companyId > 0)
            {
                LOGGER.info("Dependencies ready, proceeding with OpenID connection setup for realm: " + realmName);
                setOpenIdConnection(realmName, companyId);
            }
            else
            {
                LOGGER.error("Failed to verify dependencies for realm: " + realmName);
            }
        }
        catch (Exception e)
        {
            LOGGER.error("Error in async processing of OpenID connection for realm: " + realmName, e);
        }
    }


    /**
     * Creates an OpenID Connect configuration for the given realm.
     *
     * @param realmName The name of the realm for which to create the OpenID Connect
     *            configuration
     * @param companyId The ID of the company for which to configure OpenID
     */
    private void setOpenIdConnection(String realmName, long companyId)
    {
        LOGGER.info("Starting OpenID Connect configuration for realm: " + realmName);
        Long orginalCompanyId = CompanyThreadLocal.getCompanyId();
        try
        {
            String secret = KeycloakUtil.getInstance().getClientSecret(realmName);
            if (Validator.isNull(secret))
            {
                LOGGER.error("Client secret is null or empty for realm: " + realmName);
                return;
            }
            Company company = CompanyLocalServiceUtil.getCompany(companyId);
            CompanyThreadLocal.setCompanyId(companyId);
            openIdConfigHelper.createOpenIDConnectConfiguration(company, secret);
            LOGGER.info("Successfully configured OpenID Connect for realm: " + realmName);
        }
        catch (PortalException e)
        {
            LOGGER.error("Portal exception during OpenID Connect configuration for realm: " + realmName, e);
        }
        catch (Exception e)
        {
            LOGGER.error("Unexpected error during OpenID Connect configuration for realm: " + realmName, e);
        }
        finally
        {
            CompanyThreadLocal.setCompanyId(orginalCompanyId);
        }
    }
}
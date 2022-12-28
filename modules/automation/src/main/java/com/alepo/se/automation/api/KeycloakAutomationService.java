package com.alepo.se.automation.api;

import com.liferay.portal.security.sso.openid.connect.OpenIdConnectServiceException.ProviderException;

import org.osgi.annotation.versioning.ProviderType;


/**
 * @author jitendra.jaware
 */
@ProviderType
public interface KeycloakAutomationService
{

    void createOpenIDConnectConfiguration() throws ProviderException;
}
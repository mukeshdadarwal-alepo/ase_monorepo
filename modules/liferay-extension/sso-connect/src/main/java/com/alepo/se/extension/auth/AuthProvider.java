package com.alepo.se.extension.auth;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;

import javax.servlet.http.HttpSession;

import org.keycloak.representations.AccessToken;


/**
 * AuthProvider - Interface for authentication providers
 * 
 * This interface defines the contract that all authentication providers (Keycloak, Okta,
 * etc.) must fulfill to be used in the system.
 */
public interface AuthProvider
{

    /**
     * Gets the provider name (Keycloak, Okta, etc.)
     * 
     * @return String representing the provider name
     */
    String getProviderName();


    /**
     * Verifies a token and returns token information
     * 
     * @param token The token to verify
     * @return AccessToken containing token information
     * @throws AlepoCustomException If verification fails
     */
    AccessToken verifyToken(String token) throws AlepoCustomException;


    /**
     * Checks if this provider is enabled in configuration
     * 
     * @return boolean indicating if provider is enabled
     */
    boolean isEnabled();


    /**
     * Gets the logout endpoint URL for this provider
     *
     * @param authEndpointUrl The authorization endpoint URL from the OIDC metadata
     * @return String containing the appropriate logout URL for this provider
     */
    String getLogoutEndpoint(String authEndpointUrl, HttpSession httpSession);
}
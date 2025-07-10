package com.alepo.se.automation.api.constants;

/**
 * Constants for SSO automation module.
 */
public final class SSOConstants {
    
    private SSOConstants() {
        // Private constructor to prevent instantiation
    }
    
    // SSO Provider Constants
    public static final String PROVIDER_KEYCLOAK = "keycloak";
    public static final String PROVIDER_OKTA = "okta";
    
    // Configuration Keys
    public static final String SSO_ENABLED_KEY = "alepo.sso.enabled";
    public static final String SSO_PROVIDER_KEY = "alepo.sso.provider";
    public static final String SSO_PROVIDER_NAME_KEY = "alepo.sso.providerName";
    public static final String SSO_ISSUER_URL_KEY = "alepo.sso.issuerURL";
    public static final String SSO_CLIENT_ID_KEY = "alepo.sso.openIdConnectClientId";
    public static final String SSO_CLIENT_SECRET_KEY = "alepo.sso.openIdConnectClientSecret";
    
    // Default Values
    public static final int TOKEN_CONNECTION_TIMEOUT = 1000;
    public static final String DEFAULT_REALM = "alepo";
    
    // Configuration Dictionary Keys
    public static final String CONFIG_KEY_PROVIDER_NAME = "providerName";
    public static final String CONFIG_KEY_SECRET = "openIdConnectClientSecret";
    public static final String CONFIG_KEY_ISSUER_URL = "issuerURL";
    public static final String CONFIG_KEY_CLIENT_ID = "openIdConnectClientId";
    public static final String CONFIG_KEY_AUTH_ENDPOINT = "authorizationEndPoint";
    public static final String CONFIG_KEY_ID_TOKEN_SIGNING_ALGORITHMS = "idTokenSigningAlgValues";
    public static final String CONFIG_KEY_JWKS_URI = "jwksURI";
    public static final String CONFIG_KEY_SUBJECT_TYPES = "subjectTypes";
    public static final String CONFIG_KEY_TOKEN_CONNECTION_TIMEOUT = "tokenConnectionTimeout";
    public static final String CONFIG_KEY_TOKEN_ENDPOINT = "tokenEndPoint";
    public static final String CONFIG_KEY_USER_INFO_ENDPOINT = "userInfoEndPoint";
    
    // SSO Provider Endpoints
    public static final String KEYCLOAK_AUTH_ENDPOINT_SUFFIX = "/protocol/openid-connect/auth";
    public static final String KEYCLOAK_TOKEN_ENDPOINT_SUFFIX = "/protocol/openid-connect/token";
    public static final String KEYCLOAK_USER_INFO_ENDPOINT_SUFFIX = "/protocol/openid-connect/userinfo";
    public static final String KEYCLOAK_JWKS_URI_SUFFIX = "/protocol/openid-connect/certs";
    
    public static final String OKTA_AUTH_ENDPOINT_SUFFIX = "/oauth2/v1/authorize";
    public static final String OKTA_TOKEN_ENDPOINT_SUFFIX = "/oauth2/v1/token";
    public static final String OKTA_USER_INFO_ENDPOINT_SUFFIX = "/oauth2/v1/userinfo";
    public static final String OKTA_JWKS_URI_SUFFIX = "/oauth2/v1/keys";
    
    // Configuration PID
    public static final String OPENID_CONFIG_PID = "com.liferay.portal.security.sso.openid.connect.configuration.OpenIdConnectConfiguration";
    
    // Error Messages
    public static final String ERROR_INVALID_PROVIDER = "Invalid SSO provider: ";
    public static final String ERROR_MISSING_CONFIGURATION = "Missing required configuration: ";
    public static final String ERROR_CONFIGURATION_LOOKUP_FAILED = "Failed to lookup configuration: ";
    public static final String ERROR_CONFIGURATION_UPDATE_FAILED = "Failed to update configuration: ";
}
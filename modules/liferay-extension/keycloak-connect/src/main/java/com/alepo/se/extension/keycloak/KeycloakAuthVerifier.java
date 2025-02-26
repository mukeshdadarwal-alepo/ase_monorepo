package com.alepo.se.extension.keycloak;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.extension.okta.OktaUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.oauth2.provider.model.OAuth2Application;
import com.liferay.oauth2.provider.model.OAuth2Authorization;
import com.liferay.oauth2.provider.model.OAuth2ScopeGrant;
import com.liferay.oauth2.provider.rest.spi.bearer.token.provider.BearerTokenProvider;
import com.liferay.oauth2.provider.scope.liferay.ScopeContext;
import com.liferay.oauth2.provider.scope.liferay.ScopeLocator;
import com.liferay.oauth2.provider.service.OAuth2ApplicationLocalServiceUtil;
import com.liferay.oauth2.provider.service.OAuth2AuthorizationLocalServiceUtil;
import com.liferay.oauth2.provider.service.OAuth2ScopeGrantLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.AccessControlContext;
import com.liferay.portal.kernel.security.auth.verifier.AuthVerifier;
import com.liferay.portal.kernel.security.auth.verifier.AuthVerifierResult;
import com.liferay.portal.kernel.service.UserLocalService;
import com.liferay.portal.kernel.util.Portal;
import com.liferay.portal.kernel.util.PropsUtil;

import java.util.Collection;
import java.util.Date;
import java.util.Map;
import java.util.Properties;

import javax.servlet.http.HttpServletRequest;

import org.json.JSONObject;
import org.keycloak.representations.AccessToken;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * KeycloakAuthVerifier - Custom authentication verifier for Keycloak and Okta integration
 * 
 * This class implements Liferay's AuthVerifier interface to handle authentication using
 * Keycloak or Okta-issued bearer tokens. It validates tokens, creates/updates OAuth2
 * authorizations, and manages scope grants.
 */
@Component(
        immediate = true,
        property = {"auth.verifier.KeycloakAuthVerifier.urls.includes=/*", "auth.verifier.KeycloakAuthVerifier.urls.excludes=/documents/*,/image/*"},
        service = AuthVerifier.class)
public class KeycloakAuthVerifier implements AuthVerifier
{

    private static final Log _log = LogFactoryUtil.getLog(KeycloakAuthVerifier.class);
    private static final String BEARER_PREFIX = "Bearer ";
    private static final int DEFAULT_SCOPE_COUNT = 100;
    public static final String PROP_OKTA_PROVIDER_NAME = "alepo.okta.providerName";
    public static final String PROP_OKTA_SSO_ENABLED = "alepo.okta.sso.enabled";
    public static final String PROP_OKTA_CLIENT_ID = "alepo.okta.openIdConnectClientId";
    @Reference
    private UserLocalService _userLocalService;
    @Reference
    private Portal _portal;
    @Reference
    private ScopeContext _scopeContext;
    @Reference
    private ScopeLocator _scopeLocator;


    @Override
    public String getAuthType()
    {
        return "OAuth2";
    }


    /**
     * Verifies the authentication token and establishes the user context
     * 
     * @param controlRequest The access control context containing the request
     * @param properties Additional properties for verification
     * @return AuthVerifierResult containing the verification result and user context
     */
    @Override
    public AuthVerifierResult verify(AccessControlContext controlRequest, Properties properties)
    {
        AuthVerifierResult authVerifierResult = new AuthVerifierResult();
        try
        {
            String token = extractBearerToken(controlRequest.getRequest());
            if (token == null)
            {
                return authVerifierResult;
            }

            // Check if we should use Okta or Keycloak
            boolean useOkta = Boolean.parseBoolean(PropsUtil.get(PROP_OKTA_SSO_ENABLED));

            AccessToken tokenInfo;
            if (useOkta) {
                tokenInfo = validateOktaToken(token);
            } else {
                tokenInfo = validateKeycloakToken(token);
            }

            if (tokenInfo == null)
            {
                return authVerifierResult;
            }

            User user = findUser(tokenInfo.getPreferredUsername());
            if (user == null || user.getUserId() <= 0)
            {
                return authVerifierResult;
            }

            setupSuccessfulAuthentication(authVerifierResult, user, token, tokenInfo);
        }
        catch (Exception e)
        {
            _log.error("Error during token verification", e);
        }
        return authVerifierResult;
    }


    /**
     * Extracts bearer token from the authorization header
     */
    private String extractBearerToken(HttpServletRequest request)
    {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith(BEARER_PREFIX))
        {
            return null;
        }
        return authHeader.substring(BEARER_PREFIX.length());
    }


    /**
     * Validates the Keycloak token
     * 
     * @throws AlepoCustomException
     */
    private AccessToken validateKeycloakToken(String token) throws AlepoCustomException
    {
        return KeycloakUtil.getInstance().verifyToken(token);
    }

    /**
     * Validates the Okta token using introspect API and converts to Keycloak's AccessToken format
     *
     * @throws AlepoCustomException
     */
    private AccessToken validateOktaToken(String token) throws AlepoCustomException
    {
        try {
            // Validate token with Okta
            JSONObject tokenInfo = OktaUtil.getInstance().verifyToken(token);

            if (!tokenInfo.optBoolean("active", false)) {
                _log.warn("Okta token is inactive or invalid");
                return null;
            }

            // Create a Keycloak AccessToken object to maintain compatibility
            AccessToken accessToken = new AccessToken();

            // Map Okta token fields to Keycloak AccessToken fields
            if (tokenInfo.has("sub") && !tokenInfo.getString("sub").isEmpty()) {
                accessToken.setSubject(tokenInfo.getString("sub"));
            }

            if (tokenInfo.has("username") && !tokenInfo.getString("username").isEmpty()) {
                accessToken.setPreferredUsername(tokenInfo.getString("username"));
            } else if (tokenInfo.has("sub") && !tokenInfo.getString("sub").isEmpty()) {
                // If no username is available, use the subject as fallback
                accessToken.setPreferredUsername(tokenInfo.getString("sub"));
            }

            if (tokenInfo.has("client_id") && !tokenInfo.getString("client_id").isEmpty()) {
                // For issued for (client_id)
                accessToken.issuedFor = tokenInfo.getString("client_id");
            } else {
                // If client_id is not available, use the configured client ID
                accessToken.issuedFor = PropsUtil.get(PROP_OKTA_CLIENT_ID);
            }

            if (tokenInfo.has("exp") && !tokenInfo.isNull("exp")) {
                accessToken.expiration(tokenInfo.getInt("exp"));
            }

            if (tokenInfo.has("iat") && !tokenInfo.isNull("iat")) {
                accessToken.issuedAt(tokenInfo.getInt("iat"));
            }

            return accessToken;
        } catch (Exception e) {
            _log.error("Error validating Okta token", e);
            throw new AlepoCustomException("Error validating Okta token: " + e.getMessage());
        }
    }


    /**
     * Finds a Liferay user based on Keycloak username
     */
    private User findUser(String screenName)
    {
        try
        {
            return _userLocalService.getUserByScreenName(_portal.getDefaultCompanyId(), screenName);
        }
        catch (Exception e)
        {
            _log.error("Failed to retrieve user with screen name: " + screenName, e);
            return null;
        }
    }


    /**
     * Sets up authentication result and creates OAuth2 authorization
     */
    private void setupSuccessfulAuthentication(AuthVerifierResult result, User user, String token, AccessToken tokenInfo) throws Exception
    {
        try
        {
            OAuth2Authorization oAuthToken = OAuth2AuthorizationLocalServiceUtil.getOAuth2AuthorizationByAccessTokenContent(token);
            if (oAuthToken != null && oAuthToken.getAccessTokenExpirationDate().before(new Date()))
            {
                createAndStoreOAuthToken(result, user, token, tokenInfo);
            }
        }
        catch (Exception e)
        {
            createAndStoreOAuthToken(result, user, token, tokenInfo);
        }
    }


    private void createAndStoreOAuthToken(AuthVerifierResult result, User user, String token, AccessToken tokenInfo) throws Exception
    {
        result.setState(AuthVerifierResult.State.SUCCESS);
        result.setUserId(user.getUserId());
        OAuth2Authorization authorization = createOAuth2Authorization(token, user, tokenInfo);
        if (authorization != null)
        {
            setupAuthorizationScopes(result, authorization, token);
        }
    }


    /**
     * Creates or updates OAuth2 authorization record
     */
    private OAuth2Authorization createOAuth2Authorization(String token, User user, AccessToken tokenInfo)
    {
        try
        {
            OAuth2Authorization auth = OAuth2AuthorizationLocalServiceUtil.createOAuth2Authorization(CounterLocalServiceUtil.increment());
            OAuth2Application oAuthApp = OAuth2ApplicationLocalServiceUtil.getOAuth2Application(_portal.getDefaultCompanyId(),
                    tokenInfo.getIssuedFor());
            auth.setCompanyId(_portal.getDefaultCompanyId());
            auth.setUserId(user.getUserId());
            auth.setUserName(user.getFullName());
            auth.setAccessTokenContent(token);
            auth.setAccessTokenCreateDate(new Date());
            auth.setAccessTokenExpirationDate(new Date(tokenInfo.getExp() * 1000));
            auth.setOAuth2ApplicationId(oAuthApp.getOAuth2ApplicationId());
            auth.setOAuth2ApplicationScopeAliasesId(oAuthApp.getOAuth2ApplicationScopeAliasesId());
            return OAuth2AuthorizationLocalServiceUtil.addOAuth2Authorization(auth);
        }
        catch (Exception e)
        {
            _log.error("Failed to create OAuth2 authorization", e);
            return null;
        }
    }


    /**
     * Sets up authorization scopes and context
     */
    private void setupAuthorizationScopes(AuthVerifierResult result, OAuth2Authorization authorization, String token) throws Exception
    {
        Map<String, Object> settings = result.getSettings();
        _scopeContext.setAccessToken(token);
        settings.put(BearerTokenProvider.AccessToken.class.getName(), token);
        Collection<OAuth2ScopeGrant> scopeGrants = OAuth2ScopeGrantLocalServiceUtil
                .getOAuth2ScopeGrants(authorization.getOAuth2ApplicationScopeAliasesId(), 0, DEFAULT_SCOPE_COUNT, null);
        long[] scopeIds = scopeGrants.stream().map(OAuth2ScopeGrant::getOAuth2ScopeGrantId).mapToLong(Long::longValue).toArray();
        OAuth2ScopeGrantLocalServiceUtil.setOAuth2AuthorizationOAuth2ScopeGrants(authorization.getOAuth2AuthorizationId(), scopeIds);
    }
}
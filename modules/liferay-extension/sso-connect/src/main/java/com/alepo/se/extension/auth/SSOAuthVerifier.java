package com.alepo.se.extension.auth;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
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
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.security.auth.verifier.AuthVerifier;
import com.liferay.portal.kernel.security.auth.verifier.AuthVerifierResult;
import com.liferay.portal.kernel.service.UserLocalService;
import com.liferay.portal.kernel.util.Portal;

import java.util.Collection;
import java.util.Date;
import java.util.Map;
import java.util.Properties;

import javax.servlet.http.HttpServletRequest;

import org.keycloak.representations.AccessToken;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * AuthVerifier - Authentication verifier for Keycloak and Okta integration
 * 
 * This class implements Liferay's AuthVerifier interface to handle authentication using
 * Keycloak or Okta-issued bearer tokens. It validates tokens, creates/updates OAuth2
 * authorizations, and manages scope grants.
 * 
 * Uses factory pattern to select the appropriate auth provider based on configuration.
 *
 * @AIGeneratedComment.
 * 
 * @author aditi.sardeshpande
 */
@Component(
        immediate = true,
        property = {"auth.verifier.SSOAuthVerifier.urls.includes=/*", "auth.verifier.SSOAuthVerifier.urls.excludes=/documents/*,/image/*"},
        service = AuthVerifier.class)
public class SSOAuthVerifier implements AuthVerifier
{

    private static final Log _log = LogFactoryUtil.getLog(SSOAuthVerifier.class);
    private static final String BEARER_PREFIX = "Bearer ";
    private static final int DEFAULT_SCOPE_COUNT = 100;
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
            // Get appropriate auth provider based on configuration
            AuthProvider authProvider = AuthProviderFactory.getInstance().getAuthProvider();
            // If SSO is disabled, no auth provider will be available
            if (authProvider == null)
            {
                _log.debug("SSO is disabled. Skipping token verification.");
                return authVerifierResult;
            }
            AccessToken tokenInfo = authProvider.verifyToken(token);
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
     * Finds a Liferay user based on username
     */
    private User findUser(String screenName)
    {
        try
        {
            return _userLocalService.getUserByScreenName(CompanyThreadLocal.getCompanyId(), screenName);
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
            OAuth2Application oAuthApp = OAuth2ApplicationLocalServiceUtil.getOAuth2Application(CompanyThreadLocal.getCompanyId(),
                    tokenInfo.getIssuedFor());
            auth.setCompanyId(CompanyThreadLocal.getCompanyId());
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

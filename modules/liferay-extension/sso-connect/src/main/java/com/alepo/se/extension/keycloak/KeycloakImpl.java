package com.alepo.se.extension.keycloak;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.automation.api.OpenIdConfigHelper;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.security.EncryptDecrypt;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.security.sso.openid.connect.OpenIdConnectProvider;
import com.liferay.portal.security.sso.openid.connect.OpenIdConnectProviderRegistry;
import com.liferay.portal.security.sso.openid.connect.OpenIdConnectServiceException.ProviderException;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse.BodyHandlers;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import javax.ws.rs.core.Response;

import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.jboss.resteasy.client.jaxrs.ResteasyClientBuilder;
import org.keycloak.RSATokenVerifier;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.keycloak.admin.client.resource.RealmResource;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.common.VerificationException;
import org.keycloak.representations.AccessToken;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.RealmRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * The KeycloakImpl class provides an implementation of the KeycloakService interface,
 * facilitating integration with the Keycloak authentication server.
 *
 * This class handles operations such as user management, client configuration, and SSO
 * functionalities by communicating with the Keycloak server. It serves as a bridge
 * between the application and Keycloak.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {}, service = KeycloakService.class)
public class KeycloakImpl implements KeycloakService
{

    private boolean isKeycloakConfigInitialized = false;
    private String masterRealm = "master";
    private String masterClientId = "admin-cli";
    private String clientRealm;
    private String clientId;
    private String clientSecret;
    private String serverURL;
    private String tokenURL;
    private String realmUrl;
    private Keycloak keycloak;
    private PublicKey realmPublicKey;
    private static final Map<String, PublicKey> realmUrlPublicKeyCache = new ConcurrentHashMap<>();
    private static final Map<Long, String> companyIdIssuerUrlCache = new ConcurrentHashMap<>();
    private boolean isSSOEnabled = false;
    public static KeycloakImpl instance;
    @SuppressWarnings("rawtypes")
    @Reference
    public OpenIdConnectProviderRegistry openIdConnectProviderRegistry;
    boolean isKeycloakSSOEnabled = false;
    private final String SOURCE_REALM = "alepo";
    private final String SOURCE_THEME = "alepo-se-theme";
    // Updated property keys for common configuration
    private static final String PROP_SSO_ENABLED = "alepo.sso.enabled";
    private static final String PROP_SSO_PROVIDER = "alepo.sso.provider";
    private static final String PROP_SSO_CLIENT_ID = "alepo.sso.openIdConnectClientId";
    private static final String PROP_SSO_PROVIDER_NAME = "alepo.sso.providerName";
    private static final String PROP_SSO_ADMIN_USER = "alepo.sso.adminstrator.user";
    private static final String PROP_SSO_ADMIN_PASSWORD = "alepo.sso.adminstrator.password";
    private static final String PROVIDER_KEYCLOAK = "keycloak";
    @Reference
    private OpenIdConfigHelper openIdConfigHelper;


    /**
     * Retrieves the OpenId Connect Provider Registry that is being used by the Keycloak
     * service. This method allows access to the registry, which contains information
     * about the OpenID providers configured in the system.
     *
     * @return The OpenIdConnectProviderRegistry instance.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"rawtypes"})
    public OpenIdConnectProviderRegistry getOpenIdConnectProviderRegistry()
    {
        return openIdConnectProviderRegistry;
    }

    public static final Log _log = LogFactoryUtil.getLog(KeycloakImpl.class);


    /**
     * Activates the Keycloak service with the given properties. This method configures
     * the service using the provided properties map, typically during application
     * startup.
     *
     * @param properties A map containing configuration properties for the Keycloak
     *            service.
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate(Map<String, Object> properties)
    {
        _log.info("KeycloakImpl initialized!");
        boolean ssoEnabled = GetterUtil.getBoolean(PropsUtil.get(PROP_SSO_ENABLED), false);
        if (ssoEnabled)
        {
            String provider = PropsUtil.get(PROP_SSO_PROVIDER).toLowerCase();
            isSSOEnabled = PROVIDER_KEYCLOAK.equals(provider);
        }
        else
        {
            // Explicitly set to false if SSO is disabled
            isSSOEnabled = false;
            _log.info("SSO is disabled. Keycloak service will not be active.");
        }
    }


    /**
     * Checks if Single Sign-On (SSO) is enabled for the application. This method returns
     * a boolean indicating whether SSO is active based on the application's configuration
     * settings.
     *
     * @return true if SSO is enabled, false otherwise.
     *
     * @AIGeneratedComment.
     */
    @Override
    public boolean isSSOEnabled()
    {
        return isSSOEnabled;
    }


    /**
     * Sets up the Keycloak client with the necessary configurations obtained from
     * getKeycloakClientConfiguration. This method ensures that the Keycloak client is
     * ready to communicate with the Keycloak server for operations such as user
     * management.
     *
     * @AIGeneratedComment.
     */
    private void initializeKeycloakClient()
    {
        _log.debug("In initializeKeycloakClient  isKeycloakConfigInitialized :" + isKeycloakConfigInitialized + ", serverURL: " + serverURL);
        if (isSSOEnabled && isKeycloakConfigInitialized)
        {
            KeycloakBuilder resteasyClientBuilder = KeycloakBuilder.builder()
                    .resteasyClient(new ResteasyClientBuilder().connectionPoolSize(10).build());
            keycloak = resteasyClientBuilder //
                    .serverUrl(serverURL) //
                    .realm(masterRealm) //
                    // .grantType(OAuth2Constants.PASSWORD) //
                    .clientId(masterClientId) //
                    // .clientSecret(clientSecret) //
                    .username(GetterUtil.get(PropsUtil.get(PROP_SSO_ADMIN_USER), StringPool.BLANK)) //
                    .password(getDecryptedPassword()) //
                    .build();
            _log.info("Keycloak SSO is enabled, client initialized successfully!");
        }
    }


    /**
     * Decrypts and returns the Keycloak administrator's password. This method is used to
     * access the password in its decrypted form for authentication purposes within the
     * Keycloak system.
     *
     * @return The decrypted password as a String.
     *
     * @AIGeneratedComment.
     */
    private String getDecryptedPassword()
    {
        try
        {
            String enykcPassword = GetterUtil.get(PropsUtil.get(PROP_SSO_ADMIN_PASSWORD), StringPool.BLANK);
            return EncryptDecrypt.getInstance().decryptedText(enykcPassword, true);
        }
        catch (Exception e)
        {
            return StringPool.BLANK;
        }
    }


    /**
     * Retrieves the Keycloak client configuration settings from an external source or
     * configuration file. This method is used internally to configure the Keycloak client
     * with the proper settings for communication.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private void getKeycloakClientConfiguration()
    {
        Collection<String> openIdConnectProviderNames = openIdConnectProviderRegistry
                .getOpenIdConnectProviderNames(CompanyThreadLocal.getCompanyId());
        OpenIdConnectProvider findOpenIdConnectProvider;
        try
        {
            // Check if SSO is enabled with Keycloak provider
            boolean ssoEnabled = GetterUtil.getBoolean(PropsUtil.get(PROP_SSO_ENABLED), false);
            String provider = PropsUtil.get(PROP_SSO_PROVIDER).toLowerCase();
            // Get OpenId Providers
            if (ssoEnabled && PROVIDER_KEYCLOAK.equals(provider) && openIdConnectProviderNames != null && !openIdConnectProviderNames.isEmpty())
            {
                isSSOEnabled = true;
                findOpenIdConnectProvider = openIdConnectProviderRegistry.findOpenIdConnectProvider(CompanyThreadLocal.getCompanyId(),
                        openIdConnectProviderNames.iterator().next());
                JSONObject providerMetadataJSON = JSONFactoryUtil.createJSONObject(findOpenIdConnectProvider.getOIDCProviderMetadata().toString());
                String issuerURL = providerMetadataJSON.get("issuer").toString();
                _log.debug(" issuerURL " + issuerURL);
                companyIdIssuerUrlCache.put(CompanyThreadLocal.getCompanyId(), issuerURL);
                clientId = findOpenIdConnectProvider.getClientId();
                clientRealm = issuerURL.substring(issuerURL.lastIndexOf('/') + 1);
                serverURL = issuerURL.substring(0, issuerURL.lastIndexOf("auth") + 4);
                clientSecret = findOpenIdConnectProvider.getClientSecret();
                tokenURL = serverURL + "/realms/" + clientRealm + "/protocol/openid-connect/token";
                realmUrl = serverURL + "/realms/" + clientRealm;
                realmPublicKey = retrieveActivePublicKeyFromPublicRealmEndpoint(realmUrl);
                realmUrlPublicKeyCache.put(realmUrl, realmPublicKey);
                _log.debug("Keycloak clientId :" + clientId + ", clientRealm" + clientRealm + " serverURL :" + serverURL + " realmUrl: " + realmUrl);
                _log.trace("Keycloak publicKey fetched : " + realmPublicKey);
                _log.info("Keycloak client configuration read successfully!");
                isKeycloakConfigInitialized = true;
            }
        }
        catch (ProviderException | JSONException e)
        {
            _log.error("Keycloak configuration could not be read !");
            _log.trace(e);
        }
    }


    /**
     * Initializes the Keycloak instance by setting up the necessary configurations. This
     * method is typically called at application startup to ensure Keycloak is ready to
     * handle authentication and authorization requests.
     *
     * @AIGeneratedComment.
     */
    public void initializeKeycloak()
    {
        getKeycloakClientConfiguration();
        initializeKeycloakClient();
    }


    /**
     * Deletes the specified user from the system using the Keycloak API. This method will
     * remove the user's account and all associated information from the user management
     * system.
     *
     * @param userObj The user object containing the details of the user to be deleted.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void deleteUser(User userObj)
    {
        if (isSSOEnabled && isKeycloakConfigInitialized)
        {
            try
            {
                List<UserRepresentation> userResource = getKeycloak().realm(getRealmName()).users().search(userObj.getScreenName(), "", "",
                        userObj.getEmailAddress(), 0, 1);
                if (!userResource.isEmpty())
                {
                    UserRepresentation user = userResource.get(0);
                    getKeycloak().realm(getRealmName()).users().get(user.getId()).remove();
                }
                _log.debug("Keycloak call executed successfully - User deleted");
            }
            catch (Exception ex)
            {
                _log.error("Error while deleting keycloak user status :" + ex.getMessage());
                _log.trace(ex);
            }
        }
    }


    /**
     * Changes the password of a specified user. If SSO is enabled, the password is also
     * updated in Keycloak.
     *
     * @param userObj The user object representing the user whose password is to be
     *            changed.
     * @param newPassword The new password to be set for the user.
     * @param passwordReset A boolean flag indicating whether the password is temporary
     *            and needs to be reset on next login.
     * @throws PortalException If there is an error changing the password, either locally
     *             or in Keycloak. @AIGeneratedComment.
     */
    @Override
    public void changePassword(User userObj, String newPassword, boolean passwordReset) throws PortalException
    {
        if (isSSOEnabled && isKeycloakConfigInitialized)
        {
            String keycloakUserId = getKeycloakUserId(userObj);
            if (!keycloakUserId.isEmpty())
            {
                try (CloseableHttpClient client = HttpClients.createDefault())
                {
                    URI uri = new URI(getServerURL() + "/admin/realms/" + getRealmName() + "/users/" + keycloakUserId + "/reset-password");
                    JSONObject jsonObj = JSONFactoryUtil.createJSONObject();
                    jsonObj.put("type", "password");
                    jsonObj.put("value", newPassword);
                    jsonObj.put("temporary", passwordReset);
                    StringEntity stringEntity = new StringEntity(jsonObj.toString());
                    HttpPut httpPut = new HttpPut(uri);
                    httpPut.setHeader("Content-Type", "application/json");
                    httpPut.setHeader("Authorization", "Bearer " + keycloak.tokenManager().getAccessTokenString());
                    httpPut.setEntity(stringEntity);
                    HttpResponse response = client.execute(httpPut);
                    if (response.getStatusLine().getStatusCode() == 204)
                    {
                        _log.info("User Password changed successfully in Keycloak");
                    }
                    else
                    {
                        String responseString = EntityUtils.toString(response.getEntity());
                        JSONObject jsonObject = JSONFactoryUtil.createJSONObject(responseString);
                        String errorDescription = jsonObject.getString("error_description");
                        _log.error("Failed to change user password in Keycloak: " + errorDescription);
                        throw new PortalException(errorDescription);
                    }
                }
                catch (URISyntaxException | IOException | JSONException ex)
                {
                    throw new PortalException("Failed to change user password in Keycloak: " + ex.getMessage());
                }
            }
        }
    }


    /**
     * Retrieves the Keycloak user ID associated with the given user object. This method
     * is used internally to map the application's user representation to the Keycloak
     * user ID.
     *
     * @param userObj The user object whose Keycloak user ID is to be retrieved.
     * @return The Keycloak user ID as a String, or null if the user cannot be found in
     *         Keycloak.
     *
     * @AIGeneratedComment.
     */
    private String getKeycloakUserId(User userObj)
    {
        String keycloakUserId = StringPool.BLANK;
        List<UserRepresentation> userResource = getKeycloak().realm(getRealmName()).users().search(userObj.getScreenName(), 0, 1);
        if (!userResource.isEmpty())
        {
            keycloakUserId = userResource.get(0).getId();
        }
        return keycloakUserId;
    }


    /**
     * Updates the details of an existing Keycloak user with additional extended
     * information. This method ensures that the user's profile is up-to-date with all
     * necessary attributes and roles.
     *
     * @param userObj The user object with the basic information.
     * @param extendedUser An object containing additional details to be updated in the
     *            Keycloak user profile.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void updateKeycloakUser(User userObj, SystemUserExtended extendedUser)
    {
        if (isSSOEnabled && isKeycloakConfigInitialized)
        {
            try
            {
                List<UserRepresentation> userResource = getKeycloak().realm(getRealmName()).users().search(userObj.getScreenName(), 0, 1);
                if (!userResource.isEmpty())
                {
                    UserRepresentation user = userResource.get(0);
                    user.setUsername(userObj.getScreenName());
                    user.setFirstName(userObj.getFirstName());
                    user.setLastName(userObj.getLastName());
                    user.setEmail(userObj.getEmailAddress());
                    UserResource keycloakUserResource = getKeycloak().realm(getRealmName()).users().get(user.getId());
                    keycloakUserResource.update(user);
                    //
                    updateKeycloakUserRole(userObj, keycloakUserResource);
                    if (userObj.getPasswordUnencrypted() != null)
                    {
                        changePassword(userObj, userObj.getPasswordUnencrypted(), false);
                    }
                }
                else
                {
                    _log.warn("The user does not exist on the keycloak , adding it!");
                    addKeycloakUser(userObj, userObj.getPassword(), extendedUser);
                }
            }
            catch (Exception ex)
            {
                _log.error("Error while updating keycloak user :" + ex.getMessage());
                _log.trace(ex);
            }
        }
    }


    /**
     * Changes the active status of a user within the application. This method can enable
     * or disable a user's account, effectively controlling their ability to access the
     * application.
     *
     * @param userObj The user object to update.
     * @param status The new active status to set for the user (true for active, false for
     *            inactive).
     *
     * @AIGeneratedComment.
     */
    @Override
    public void updateUserStatus(User userObj, boolean status)
    {
        if (isSSOEnabled && isKeycloakConfigInitialized)
        {
            try
            {
                List<UserRepresentation> userResource = getKeycloak().realm(getRealmName()).users().search(userObj.getScreenName(), 0, 1);
                if (!userResource.isEmpty())
                {
                    UserRepresentation user = userResource.get(0);
                    user.setEnabled(status);
                    UserResource keycloakUserResource = getKeycloak().realm(getRealmName()).users().get(user.getId());
                    keycloakUserResource.update(user);
                }
                _log.debug("Keycloak call executed successfully - User status(isActive) changed,  isActive :" + status);
            }
            catch (Exception ex)
            {
                _log.error("Error while updating keycloak user status :" + ex.getMessage());
                _log.trace(ex);
            }
        }
    }


    /**
     * Updates the Keycloak roles for a user in context of a different client (or realm)
     * within Keycloak. This method allows for role management across different clients,
     * which is useful in multi-tenant applications.
     *
     * @param userObj The user object whose roles are to be updated.
     * @param ClientName The name of the client for which the roles should be updated.
     * @param roleNames A comma-separated string of role names to be assigned to the user.
     *
     * @AIGeneratedComment.
     */
    public void updateKeycloakUserRoleForOtherClient(User userObj, String ClientName, String roleNames)
    {
        if (isSSOEnabled && isKeycloakConfigInitialized)
        {
            try
            {
                List<UserRepresentation> userResource = getKeycloak().realm(getRealmName()).users().search(userObj.getScreenName(), "", "",
                        userObj.getEmailAddress(), 0, 1);
                if (!userResource.isEmpty())
                {
                    UserRepresentation user = userResource.get(0);
                    UserResource keycloakUserResource = getKeycloak().realm(getRealmName()).users().get(user.getId());
                    RealmResource realmResource = getKeycloak().realm(clientRealm);
                    List<RoleRepresentation> rolesList = realmResource.roles().list();
                    List<RoleRepresentation> currentRoles = keycloakUserResource.roles().realmLevel().listAll();
                    String[] roles = roleNames.split(",");
                    List<RoleRepresentation> rolesAssigned = new ArrayList<RoleRepresentation>();
                    for (RoleRepresentation rep : rolesList)
                    {
                        for (String role : roles)
                        {
                            if (rep.getName().equalsIgnoreCase(role))
                            {
                                rolesAssigned.add(rep);
                            }
                        }
                    }
                    keycloakUserResource.roles().realmLevel().remove(currentRoles);
                    keycloakUserResource.roles().realmLevel().add(rolesAssigned);
                }
            }
            catch (Exception ex)
            {
                _log.error("Error while updating keycloak user, for other client :" + ex.getMessage());
                _log.trace(ex);
            }
        }
    }


    /**
     * Assigns all available client roles from all Keycloak clients to a specific user.
     *
     * @param userObj The Liferay User object
     * @param realm The Keycloak realm name
     * @param keycloakUserId The Keycloak user ID
     */
    private void updateKeycloakUserWithAllClientRoles(User userObj, String realm, String keycloakUserId)
    {
        try
        {
            UserResource userResource = getKeycloak().realm(realm).users().get(keycloakUserId);
            List<org.keycloak.representations.idm.ClientRepresentation> allClients = getKeycloak().realm(realm).clients().findAll();
            int totalRolesAssigned = 0;
            for (org.keycloak.representations.idm.ClientRepresentation client : allClients)
            {
                String clientId = client.getClientId();
                String internalClientId = client.getId();
                List<RoleRepresentation> allClientRoles = getKeycloak().realm(realm).clients().get(internalClientId).roles().list();
                if (allClientRoles.isEmpty())
                {
                    _log.debug("No roles found for client: " + clientId + ", skipping");
                    continue;
                }
                userResource.roles().clientLevel(internalClientId).add(allClientRoles);
                totalRolesAssigned += allClientRoles.size();
                _log.info("Assigned " + allClientRoles.size() + " roles from client " + clientId + " to user " + userObj.getScreenName());
            }
            _log.info("Total of " + totalRolesAssigned + " client roles assigned to user " + userObj.getScreenName() + " across all clients");
        }
        catch (Exception ex)
        {
            _log.error("Error assigning client roles to user " + userObj.getScreenName() + ": " + ex.getMessage());
            _log.trace(ex);
        }
    }


    /**
     * Creates a new user in Keycloak with the given details and assigns the user to the
     * specified roles. This method is essential for keeping the user information in sync
     * between the application's user management system and Keycloak.
     *
     * @param userObj The user object containing the user's information.
     * @param password1 The initial password for the new Keycloak user.
     * @param extendedUser Additional user details that may be required for the creation
     *            process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void addKeycloakUser(User userObj, String password1, SystemUserExtended extendedUser)
    {
        _log.debug("Keycloak call initiated addKeycloakUser, isSSOEnabled: " + isSSOEnabled + " isKeycloakConfigInitialized:"
                + isKeycloakConfigInitialized);
        if (isSSOEnabled && isKeycloakConfigInitialized)
        {
            try
            {
                String realm = getRealmName();
                String adminUserName = PropsUtil.get(PropsKeys.DEFAULT_ADMIN_SCREEN_NAME);
                _log.info("Adding Keycloak user: " + userObj.getScreenName() + " for realm " + realm);
                CredentialRepresentation credential = new CredentialRepresentation();
                credential.setType(CredentialRepresentation.PASSWORD);
                if (userObj.getScreenName().equalsIgnoreCase(adminUserName))
                {
                    credential.setValue(PropsUtil.get(PropsKeys.DEFAULT_ADMIN_PASSWORD));
                    credential.setTemporary(true);
                }
                else
                {
                    credential.setValue(password1);
                    credential.setTemporary(false);
                }
                UserRepresentation user = new UserRepresentation();
                user.setUsername(userObj.getScreenName());
                user.setFirstName(userObj.getFirstName());
                user.setLastName(userObj.getLastName());
                user.setEmail(userObj.getEmailAddress());
                Map<String, List<String>> attributes = new HashMap<>();
                attributes.put("affiliateId", Collections.singletonList(getAffiliateName(extendedUser.getAffiliateIndex())));
                attributes.put("liferayUserId", Arrays.asList(String.valueOf(userObj.getUserId())));
                attributes.put("companyId", Collections.singletonList(String.valueOf(userObj.getCompanyId())));
                try
                {
                    Company company = CompanyLocalServiceUtil.getCompany(userObj.getCompanyId());
                    String virtualHost = company.getVirtualHostname();
                    attributes.put("domainName", Collections.singletonList(virtualHost != null ? virtualHost : ""));
                }
                catch (PortalException e)
                {
                    _log.error("Error getting company virtualhost: " + e.getMessage());
                    attributes.put("domainName", Collections.singletonList(""));
                }
                user.setAttributes(attributes);
                user.setEnabled(true);
                String locationHeader;
                try (Response result = getKeycloak().realm(realm).users().create(user))
                {
                    if (result.getStatus() != 201)
                    {
                        _log.error("Couldn't create user. " + result.getStatusInfo());
                        return;
                    }
                    locationHeader = result.getHeaderString("Location");
                }
                String userId = locationHeader.replaceAll(".*/(.*)$", "$1");
                _log.debug("User added in Keycloak with userId: " + userId);
                UserResource userResource = getKeycloak().realm(realm).users().get(userId);
                userResource.resetPassword(credential);
                RealmResource realmResource = getKeycloak().realm(realm);
                List<RoleRepresentation> rolesAssigned = new ArrayList<RoleRepresentation>();
                List<RoleRepresentation> realmLevelRolesList = realmResource.roles().list();
                List<Role> roles = userObj.getRoles();
                for (RoleRepresentation rep : realmLevelRolesList)
                {
                    for (Role role : roles)
                    {
                        if (rep.getName().equalsIgnoreCase(role.getName()))
                        {
                            rolesAssigned.add(rep);
                        }
                    }
                }
                userResource.roles().realmLevel().add(rolesAssigned);
                _log.debug("Keycloak call executed successfully - User Added - ScreenName: " + userObj.getScreenName());
                if (userObj.getScreenName().equalsIgnoreCase(adminUserName))
                {
                    updateKeycloakUserWithAllClientRoles(userObj, realm, userId);
                }
            }
            catch (Exception ex)
            {
                _log.error("Error while adding keycloak user :" + ex.getMessage());
                _log.trace(ex);
            }
        }
    }


    /**
     * Updates the Keycloak roles for the specified user. This public method acts as a
     * facade to delegate the role update process to the private method that performs the
     * actual synchronization.
     *
     * @param userObj The User object whose roles need to be updated in Keycloak.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void updateKeycloakUserRole(User userObj)
    {
        if (isSSOEnabled && isKeycloakConfigInitialized)
        {
            try
            {
                List<UserRepresentation> userResource = getKeycloak().realm(getRealmName()).users().search(userObj.getScreenName(), 0, 1);
                if (!userResource.isEmpty())
                {
                    UserRepresentation user = userResource.get(0);
                    UserResource keycloakUserResource = getKeycloak().realm(getRealmName()).users().get(user.getId());
                    updateKeycloakUserRole(userObj, keycloakUserResource);
                }
            }
            catch (Exception ex)
            {
                _log.error("Error while updating keycloak user :" + ex.getMessage());
                _log.trace(ex);
            }
        }
    }


    /**
     * Updates the Keycloak roles for a given user based on the roles assigned within the
     * User object. This method synchronizes the user's role information between the
     * application's user management system and Keycloak.
     *
     * @param userObj The user object containing the roles to be synchronized.
     * @param keycloakUserResource The Keycloak user resource to be updated.
     *
     * @AIGeneratedComment.
     */
    private void updateKeycloakUserRole(User userObj, UserResource keycloakUserResource)
    {
        if (isSSOEnabled && isKeycloakConfigInitialized)
        {
            try
            {
                RealmResource realmResource = getKeycloak().realm(clientRealm);
                List<RoleRepresentation> rolesList = realmResource.roles().list();
                List<RoleRepresentation> currentSystemRoles = getOnlyLiferaySystemRole(keycloakUserResource);
                List<Role> roles = userObj.getRoles();
                List<RoleRepresentation> rolesAssigned = new ArrayList<RoleRepresentation>();
                for (RoleRepresentation rep : rolesList)
                {
                    for (Role role : roles)
                    {
                        if (rep.getName().equalsIgnoreCase(role.getName()))
                        {
                            rolesAssigned.add(rep);
                        }
                    }
                }
                keycloakUserResource.roles().realmLevel().remove(currentSystemRoles);
                keycloakUserResource.roles().realmLevel().add(rolesAssigned);
                _log.debug("Keycloak call executed successfully - User Added - ScreenName: " + userObj.getScreenName() + " rolesAssigned:"
                        + rolesAssigned);
            }
            catch (Exception ex)
            {
                _log.error("Error while updating keycloak role :" + ex.getMessage());
                _log.trace(ex);
            }
        }
    }


    /**
     * Retrieves a list of RoleRepresentation objects that represent only the system roles
     * associated with a Liferay user in Keycloak. This method is used internally to
     * manage user roles and ensure that only system roles are considered.
     *
     * @param keycloakUserResource The Keycloak user resource associated with the Liferay
     *            user.
     * @return A list of RoleRepresentation objects for system roles.
     *
     * @AIGeneratedComment.
     */
    private List<RoleRepresentation> getOnlyLiferaySystemRole(UserResource keycloakUserResource)
    {
        List<String> systemRoles = Arrays.asList(PropsUtil.getArray("system.roles"));
        return keycloakUserResource.roles().realmLevel().listAll().stream().filter(roleRep -> systemRoles.contains(roleRep.getName()))
                .collect(Collectors.toList());
    }


    /**
     * Adds a new role to the Keycloak authentication system with the specified name and
     * description. This method is typically used to create roles that can be assigned to
     * users for access control purposes.
     *
     * @param roleName The name of the role to be added.
     * @param description A brief description of the role's purpose or permissions.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void addKeycloakRole(String roleName, String description)
    {
        if (!isSSOEnabled)
        {
            return;
        }
        try
        {
            String realm = getRealmName();
            RealmResource realmResource = getKeycloak().realm(realm);
            try
            {
                realmResource.roles().get(roleName).toRepresentation();
                _log.info("Role already exists: " + roleName);
            }
            catch (javax.ws.rs.NotFoundException nfe)
            {
                _log.info("Adding new Keycloak role: " + roleName + " for realm " + realm);
                RoleRepresentation roleRepresentation = new RoleRepresentation();
                roleRepresentation.setClientRole(true);
                roleRepresentation.setName(roleName);
                roleRepresentation.setDescription(description);
                realmResource.roles().create(roleRepresentation);
                _log.debug("Keycloak call executed successfully - Role Added");
            }
        }
        catch (Exception ex)
        {
            _log.error("Error while checking/adding keycloak role: " + roleName + ", Error: " + ex.getMessage());
            _log.trace(ex);
        }
    }


    private String getRealmName()
    {
        try
        {
            Company company = CompanyLocalServiceUtil.getCompany(CompanyThreadLocal.getCompanyId());
            if (company == null)
            {
                _log.error("Unable to retrieve company");
                return StringPool.BLANK;
            }
            return company.getWebId().equalsIgnoreCase(PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID))
                    ? SOURCE_REALM
                    : company.getWebId().toLowerCase();
        }
        catch (Exception e)
        {
            _log.error("Error getting realm name: " + e.getMessage());
            return StringPool.BLANK;
        }
    }


    /**
     * Retrieves the name of the affiliate identified by the given index. This method is
     * used to map affiliate indices to their respective names within the system.
     *
     * @param affiliateIndex The index of the affiliate.
     * @return The name of the affiliate corresponding to the given index, or null if the
     *         index is invalid.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String getAffiliateName(long affiliateIndex)
    {
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery("SSO.AFFILIATES.SELECT_NAME_BY_INDEX");
            query = query.replace("${AFFILIATE_INDEX}", String.valueOf(affiliateIndex));
            List<Object> affiliateindexList_ = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null, 1);
            if (affiliateindexList_ != null && !affiliateindexList_.isEmpty())
            {
                return String.valueOf(affiliateindexList_.get(0));
            }
        }
        catch (Exception ex)
        {
            _log.error("Error while getting affiliate details :" + ex.getMessage());
            _log.trace(ex);
        }
        return StringPool.BLANK;
    }


    /**
     * Extracts the username from the given token string. This method decodes the bearer
     * token to retrieve the username of the token's owner. It is used when the username
     * is needed for further processing, like in audit logs or user-specific operations.
     *
     * @param tokenString The bearer token string from which to extract the username.
     * @return The username extracted from the token.
     * @throws VerificationException if the token cannot be verified or the username
     *             cannot be extracted.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String getUserName(String tokenString) throws VerificationException
    {
        try
        {
            AccessToken tokenParsed = verifyToken(tokenString);
            return tokenParsed.getPreferredUsername();
        }
        catch (AlepoCustomException e)
        {
            throw new VerificationException(e);
        }
    }


    /**
     * Retrieves the client realm used for keycloak authentication. This method returns
     * the realm name within keycloak where the client is registered. The realm is a key
     * concept in keycloak and is used to group together a set of users, roles, clients,
     * and other information.
     *
     * @return The client realm string of the keycloak client.
     *
     * @AIGeneratedComment.
     */
    public String getClientRealm()
    {
        return clientRealm;
    }


    /**
     * Retrieves the server URL where this service is hosted.
     *
     * @return The server URL as a string.
     *
     * @AIGeneratedComment.
     */
    public String getServerURL()
    {
        return serverURL;
    }


    /**
     * Retrieves the client ID used for keycloak authentication. This method returns the
     * identifier of the keycloak client which is used to authenticate and authorize
     * users. It is a part of the keycloak configuration.
     *
     * @return The client ID string of the keycloak client.
     *
     * @AIGeneratedComment.
     */
    public String getClientId()
    {
        return clientId;
    }


    /**
     * Deletes the specified role from the keycloak server. This method removes the given
     * role from the realm's roles. It is used to manage role-based access control by
     * removing roles that are no longer required.
     *
     * @param role The role to delete.
     * @throws AlepoCustomException if there is an error during the deletion process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void deleteRole(Role role)
    {
        if (isSSOEnabled && isKeycloakConfigInitialized)
        {
            getKeycloak().realm(getRealmName()).roles().deleteRole(role.getName());
        }
    }


    /**
     * Retrieves the current Keycloak instance being used for authentication and
     * authorization. This method returns the Keycloak instance that has been set using
     * setKeycloak method or configured by other means. It is used to interact with the
     * Keycloak server for various operations.
     *
     * @return The current Keycloak instance.
     *
     * @AIGeneratedComment.
     */
    @Override
    public Keycloak getKeycloak()
    {
        return keycloak;
    }


    /**
     * Sets the Keycloak instance to be used for authentication and authorization
     * operations. This method allows for the injection of a Keycloak instance, which can
     * be configured externally with necessary credentials and settings.
     *
     * @param keycloak The Keycloak instance to set.
     *
     * @AIGeneratedComment.
     */
    public void setKeycloak(Keycloak keycloak)
    {
        this.keycloak = keycloak;
    }


    /**
     * Performs direct grant authentication using the provided username and password. This
     * method communicates with the keycloak server to obtain an access token for the user
     * with the given credentials. It is typically used for server-to-server
     * authentication where users provide their credentials directly.
     *
     * @param username The username of the user attempting to authenticate.
     * @param password The password of the user.
     * @return An access token string if the authentication is successful.
     * @throws AlepoCustomException if the authentication fails or if there is an error
     *             during the process.
     *
     * @AIGeneratedComment.
     */
    public String directGrantAuth(String username, String password) throws AlepoCustomException
    {
        String accessToken = null;
        JSONObject responseObj = getAuthTokenObject(username, password);
        accessToken = responseObj.getString("access_token");
        return accessToken;
    }


    /**
     * Authenticates a user using password grant type OAuth2 flow and returns the
     * authentication response. This method performs a direct authentication request to
     * the authorization server using the provided credentials and returns the complete
     * authentication response including access token and other details.
     *
     * @param username The user's username/email for authentication
     * @param password The user's password for authentication
     * @return JSONObject containing the authentication response with fields such as: -
     *         access_token: The token used for authenticating subsequent requests -
     *         token_type: Type of token (usually "Bearer") - expires_in: Token expiration
     *         time in seconds - refresh_token: Token used to obtain new access tokens (if
     *         provided)
     * @throws AlepoCustomException if the authentication fails or if there is an error
     *             during the process.
     */
    public JSONObject getAuthTokenObject(String username, String password) throws AlepoCustomException
    {
        JSONObject responseObj = null;
        try
        {
            String realm = getRealmName();
            String requestTokenURL = tokenURL;
            String requestClientSecret = clientSecret;
            if (!realm.isEmpty() && !clientRealm.equalsIgnoreCase(realm))
            {
                requestTokenURL = serverURL + "/realms/" + realm.toLowerCase() + "/protocol/openid-connect/token";
                requestClientSecret = getClientSecret(realm);
                _log.info("Authenticating " + username + " against realm " + realm);
            }
            String post_body = "grant_type=password&client_id=" + clientId + "&client_secret=" + requestClientSecret + "&username=" + username
                    + "&password=" + password;
            java.net.http.HttpClient client = java.net.http.HttpClient.newBuilder().version(java.net.http.HttpClient.Version.HTTP_1_1).build();
            HttpRequest request1 = HttpRequest.newBuilder(new URI(requestTokenURL)).version(java.net.http.HttpClient.Version.HTTP_1_1)
                    .header("Content-Type", "application/x-www-form-urlencoded").POST(HttpRequest.BodyPublishers.ofString(post_body)).build();
            java.net.http.HttpResponse<String> response = client.send(request1, BodyHandlers.ofString());
            if (response.statusCode() != 200)
            {
                responseObj = JSONFactoryUtil.createJSONObject(response.body());
                if ("Account disabled".equalsIgnoreCase(responseObj.getString("error_description")))
                {
                    throw new AlepoCustomException(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE_INACTIVE_USER);
                }
                throw new AlepoCustomException(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
            }
            else
            {
                try
                {
                    responseObj = JSONFactoryUtil.createJSONObject(response.body());
                }
                catch (JSONException e)
                {
                    throw new AlepoCustomException(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
                }
            }
        }
        catch (AlepoCustomException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            _log.debug("Failed to authenticate: " + e.getMessage());
            throw new AlepoCustomException(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
        }
        return responseObj;
    }


    /**
     * Authenticates the provided bearer token string. This method checks the validity of
     * the bearer token against the keycloak server. If the token is valid, it returns the
     * token's subject (usually the user ID). If the token is not valid, it throws an
     * AlepoCustomException.
     *
     * @param tokenString The bearer token string to authenticate.
     * @return The subject (user ID) of the authenticated bearer token.
     * @throws AlepoCustomException if the token is invalid or if there is an error during
     *             authentication.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String authenticateBearerToken(String tokenString) throws AlepoCustomException
    {
        try
        {
            AccessToken tokenParsed = verifyToken(tokenString);
            return tokenParsed.getPreferredUsername();
        }
        catch (Exception e)
        {
            _log.error("Failed to authenticate: " + e.getMessage());
            throw new AlepoCustomException(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
        }
    }


    /**
     * Retrieves the active public key from a public realm endpoint. This method makes an
     * HTTP GET request to the provided URL expecting a JSON response containing the
     * public key. It then extracts the public key from the response and converts it to a
     * PublicKey object.
     *
     * @param url The URL of the public realm endpoint from which to retrieve the public
     *            key.
     * @return The PublicKey object retrieved from the public realm endpoint.
     * @throws IOException if there is a problem with network communication.
     * @throws NoSuchAlgorithmException if the algorithm specified for key generation is
     *             not available.
     * @throws InvalidKeySpecException if the key specification is invalid.
     *
     * @AIGeneratedComment.
     */
    private PublicKey retrieveActivePublicKeyFromPublicRealmEndpoint(String url)
    {
        try
        {
            ObjectMapper om = new ObjectMapper();
            @SuppressWarnings("unchecked")
            Map<String, Object> realmInfo = om.readValue(new URL(url).openStream(), Map.class);
            return toPublicKey((String) realmInfo.get("public_key"));
        }
        catch (Exception e)
        {
            _log.error("Error occurred: " + e.getMessage());
        }
        return null;
    }


    /**
     * Converts a string representation of a public key into a PublicKey object. The
     * method expects a Base64 encoded string that represents the public key. It decodes
     * the string and generates the PublicKey using key factory and X509 encoded key
     * specification.
     *
     * @param publicKeyString The Base64 encoded string representation of the public key.
     * @return The PublicKey object created from the provided string.
     * @throws IllegalArgumentException if the publicKeyString is invalid or cannot be
     *             converted.
     *
     * @AIGeneratedComment.
     */
    public PublicKey toPublicKey(String publicKeyString)
    {
        try
        {
            byte[] publicBytes = Base64.getDecoder().decode(publicKeyString);
            X509EncodedKeySpec keySpec = new X509EncodedKeySpec(publicBytes);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            return keyFactory.generatePublic(keySpec);
        }
        catch (InvalidKeySpecException e)
        {
            return null;
        }
        catch (NoSuchAlgorithmException e)
        {
            return null;
        }
    }


    public JSONObject exportSourceRealm(String realmName) throws AlepoCustomException
    {
        _log.info("Starting partial export for realm: " + realmName);
        JSONObject responseObj = null;
        try
        {
            String url = serverURL + "/admin/realms/" + realmName + "/partial-export" + "?exportClients=true&exportGroupsAndRoles=true";
            java.net.http.HttpClient client = java.net.http.HttpClient.newBuilder().version(java.net.http.HttpClient.Version.HTTP_1_1).build();
            String accessToken = keycloak.tokenManager().getAccessTokenString();
            HttpRequest request = HttpRequest.newBuilder(new URI(url)).header("Accept", "application/json").header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + accessToken).POST(HttpRequest.BodyPublishers.noBody()).build();
            java.net.http.HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
            if (response.statusCode() == 200)
            {
                responseObj = JSONFactoryUtil.createJSONObject(response.body());
            }
            else
            {
                String errorBody = response.body();
                _log.error("Export failed. Status: " + response.statusCode() + ", Response: " + errorBody);
                responseObj = JSONFactoryUtil.createJSONObject(errorBody);
                throw new AlepoCustomException(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
            }
        }
        catch (Exception e)
        {
            _log.error("Failed to export realm config: " + e.getMessage(), e);
            throw new AlepoCustomException(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
        }
        return responseObj;
    }


    /**
     * Imports realm configuration using partial import API
     */
    private void importDefaultDataToRealm(String realmName) throws AlepoCustomException
    {
        _log.info("Starting partial import for realm: " + realmName);
        try
        {
            String url = serverURL + "/admin/realms/" + realmName + "/partialImport";
            JSONObject importConfig = exportSourceRealm(SOURCE_REALM);
            if (importConfig == null)
            {
                _log.error("Failed to export configuration from source realm: " + SOURCE_REALM);
                return;
            }
            importConfig.put("ifResourceExists", "OVERWRITE");
            importConfig.put("importClients", true);
            importConfig.put("importIdentityProviders", true);
            importConfig.put("importGroupsAndRoles", true);
            java.net.http.HttpClient client = java.net.http.HttpClient.newBuilder().version(java.net.http.HttpClient.Version.HTTP_1_1).build();
            String accessToken = keycloak.tokenManager().getAccessTokenString();
            HttpRequest request = HttpRequest.newBuilder(new URI(url)).header("Accept", "application/json").header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + accessToken).POST(HttpRequest.BodyPublishers.ofString(importConfig.toString())).build();
            java.net.http.HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
            if (response.statusCode() == 200 || response.statusCode() == 204)
            {
                _log.info("Import completed successfully");
            }
            else
            {
                _log.error("Import failed with status code: " + response.statusCode());
            }
        }
        catch (Exception e)
        {
            _log.error("Error during import: " + e.getMessage(), e);
            throw new AlepoCustomException(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
        }
    }


    /**
     * Updates the Identity Provider configuration after realm import. This method
     * modifies the "crm-keycloak-oidc" provider with realm-specific settings. It replaces
     * "alepo" with the new realm name in URLs and updates client secret if a new one is
     * generated.
     *
     * @param realmName The name of the realm containing the Identity Provider
     * @return boolean True if update was successful, false otherwise
     */
    private boolean updateKeycloakIdentityProvider(String realmName)
    {
        try
        {
            String identityProvider = GetterUtil.getString(PropsUtil.get(PROP_SSO_PROVIDER_NAME), StringPool.BLANK);;
            _log.info("Updating Identity Provider: " + identityProvider + " in realm: " + realmName);
            org.keycloak.representations.idm.IdentityProviderRepresentation idp = getKeycloak().realm(realmName).identityProviders()
                    .get(identityProvider).toRepresentation();
            Map<String, String> config = idp.getConfig();
            String existingAuthorizationUrl = config.get("authorizationUrl");
            String existingTokenUrl = config.get("tokenUrl");
            String existingLogoutUrl = config.get("logoutUrl");
            String newAuthorizationUrl = existingAuthorizationUrl.replace(SOURCE_REALM, realmName);
            String newTokenUrl = existingTokenUrl.replace(SOURCE_REALM, realmName);
            String newLogoutUrl = existingLogoutUrl != null ? existingLogoutUrl.replace(SOURCE_REALM, realmName) : null;
            config.put("authorizationUrl", newAuthorizationUrl);
            config.put("tokenUrl", newTokenUrl);
            if (newLogoutUrl != null)
            {
                config.put("logoutUrl", newLogoutUrl);
            }
            String newSecret = generateClientSecret(realmName);
            if (newSecret != null)
            {
                config.put("clientSecret", newSecret);
                _log.info("Successfully updated Identity Provider client secret: " + identityProvider);
            }
            idp.setConfig(config);
            getKeycloak().realm(realmName).identityProviders().get(identityProvider).update(idp);
            return true;
        }
        catch (Exception e)
        {
            _log.error("Error updating Identity Provider: " + e.getMessage());
            _log.trace(e);
            return false;
        }
    }


    /**
     * Generates a new client secret for the CRM client if it's confidential. This method
     * does not modify the client's access type, but only generates a new secret if the
     * client is already set to confidential.
     *
     * @param realmName The name of the realm containing the client
     * @return String The new client secret, or null if the client is not confidential or
     *         an error occurs
     */
    private String generateClientSecret(String realmName)
    {
        try
        {
            String clientId = GetterUtil.getString(PropsUtil.get(PROP_SSO_CLIENT_ID), StringPool.BLANK);
            _log.info("Checking client configuration for: " + clientId + " in realm: " + realmName);
            List<org.keycloak.representations.idm.ClientRepresentation> clients = getKeycloak().realm(realmName).clients().findByClientId(clientId);
            if (clients.isEmpty())
            {
                _log.error("Client not found: " + clientId);
                return null;
            }
            String internalClientId = clients.get(0).getId();
            org.keycloak.representations.idm.ClientRepresentation clientRep = getKeycloak().realm(realmName).clients().get(internalClientId)
                    .toRepresentation();
            boolean isConfidential = !clientRep.isPublicClient() && !clientRep.isBearerOnly();
            if (isConfidential)
            {
                _log.info("Client " + clientId + " is confidential, generating secret");
                org.keycloak.representations.idm.CredentialRepresentation credentialRep = getKeycloak().realm(realmName).clients()
                        .get(internalClientId).generateNewSecret();
                String newSecret = credentialRep.getValue();
                _log.info("New client secret generated successfully for client: " + clientId);
                return newSecret;
            }
            else
            {
                _log.info("Client " + clientId + " is not confidential, skipping secret generation");
                return null;
            }
        }
        catch (Exception e)
        {
            _log.error("Error generating client secret: " + e.getMessage());
            _log.trace(e);
            return null;
        }
    }


    /**
     * Updates the createRealm method to focus on updating the Identity Provider after
     * realm creation and import.
     *
     * @param newRealmName The name of the new realm
     * @return boolean True if realm creation and configuration succeeded, false otherwise
     */
    @Override
    public boolean createRealm(String realmName)
    {
        _log.info("Starting realm creation with import from " + SOURCE_REALM + " to " + realmName);
        if (realmExists(realmName))
        {
            _log.info("Realm '" + realmName + "' already exists, skipping creation");
            return true;
        }
        try
        {
            // Check if realm already exists
            boolean realmExists = getKeycloak().realms().findAll().stream()
                    .anyMatch(existingRealm -> existingRealm.getRealm().equalsIgnoreCase(realmName));
            if (realmExists)
            {
                _log.info("Realm already exists: " + realmName);
                return true;
            }
            _log.info("Creating new realm: " + realmName);
            RealmRepresentation realm = new RealmRepresentation();
            realm.setRealm(realmName);
            realm.setEnabled(true);
            realm.setDisplayName(realmName);
            realm.setRegistrationAllowed(false);
            realm.setRegistrationEmailAsUsername(false);
            realm.setRememberMe(true);
            realm.setVerifyEmail(false);
            getKeycloak().realms().create(realm);
            _log.info("Successfully created realm: " + realmName);
            importDefaultDataToRealm(realmName);
            _log.info("Successfully completed realm creation and configuration import");
            boolean idpUpdateResult = updateKeycloakIdentityProvider(realmName);
            _log.info("Setting theme for realm: " + realmName + " to: " + SOURCE_THEME);
            RealmResource realmResource = getKeycloak().realm(realmName);
            RealmRepresentation realmRepresentation = realmResource.toRepresentation();
            realmRepresentation.setLoginTheme(SOURCE_THEME);
            realmResource.update(realmRepresentation);
            _log.info("Successfully set theme for realm: " + realmName);
            if (!idpUpdateResult)
            {
                _log.warn("Failed to update Identity Provider configuration, but continuing");
            }
            return true;
        }
        catch (Exception e)
        {
            _log.error("Error during realm creation with import: " + e.getMessage());
            _log.trace(e);
            return false;
        }
    }


    /**
     * Checks if a realm with the given name already exists.
     * 
     * @param realmName The name of the realm to check
     * @return true if the realm exists, false otherwise
     */
    private boolean realmExists(String realmName)
    {
        try
        {
            List<RealmRepresentation> realms = getKeycloak().realms().findAll();
            return realms.stream().anyMatch(realm -> realm.getRealm().equals(realmName));
        }
        catch (Exception e)
        {
            _log.error("Error checking if realm exists: " + e.getMessage());
            _log.trace(e);
            return false;
        }
    }


    /**
     * Retrieves the client secret for a specified client using direct HTTP calls.
     *
     * @param realmName The name of the realm containing the client
     * @param clientId The client ID of the client
     * @return String The current client secret, or null if not found or an error occurs
     */
    @Override
    public String getClientSecret(String realmName)
    {
        try
        {
            String clientId = GetterUtil.getString(PropsUtil.get(PROP_SSO_CLIENT_ID), StringPool.BLANK);
            _log.info("Retrieving client secret for: " + clientId + " in realm: " + realmName);
            String accessToken = keycloak.tokenManager().getAccessTokenString();
            String clientUUID = findClientUUID(realmName, clientId, accessToken);
            if (clientUUID == null)
            {
                return null;
            }
            return fetchClientSecret(realmName, clientId, clientUUID, accessToken);
        }
        catch (Exception e)
        {
            _log.error("Error retrieving client secret: " + e.getMessage());
            _log.trace(e);
            return null;
        }
    }


    /**
     * Finds a client's internal ID using the clientId.
     *
     * @param realmName The realm name
     * @param clientId The client ID to find
     * @param accessToken The access token for authentication
     * @return The internal client ID or null if not found
     */
    private String findClientUUID(String realmName, String clientId, String accessToken)
    {
        try
        {
            java.net.http.HttpClient httpClient = java.net.http.HttpClient.newBuilder().version(java.net.http.HttpClient.Version.HTTP_1_1).build();
            HttpRequest request = HttpRequest.newBuilder(new URI(serverURL + "/admin/realms/" + realmName + "/clients"))
                    .header("Accept", "application/json").header("Authorization", "Bearer " + accessToken).GET().build();
            java.net.http.HttpResponse<String> response = httpClient.send(request, BodyHandlers.ofString());
            if (response.statusCode() != 200)
            {
                _log.error("Failed to get clients. Status: " + response.statusCode() + ", Response: " + response.body());
                return null;
            }
            JSONArray clientsArray = JSONFactoryUtil.createJSONArray(response.body());
            for (int i = 0; i < clientsArray.length(); i++)
            {
                JSONObject clientObj = clientsArray.getJSONObject(i);
                if (clientId.equals(clientObj.getString("clientId")))
                {
                    boolean isPublicClient = clientObj.getBoolean("publicClient");
                    boolean isBearerOnly = clientObj.has("bearerOnly") && clientObj.getBoolean("bearerOnly");
                    if (isPublicClient || isBearerOnly)
                    {
                        _log.info("Client " + clientId + " is not confidential, no secret available");
                        return null;
                    }
                    return clientObj.getString("id");
                }
            }
            _log.error("Client not found: " + clientId);
            return null;
        }
        catch (Exception e)
        {
            _log.error("Error getting client ID: " + e.getMessage());
            _log.trace(e);
            return null;
        }
    }


    /**
     * Fetches the client secret using the client's internal ID.
     *
     * @param realmName The realm name
     * @param clientId The client ID (for logging purposes)
     * @param internalClientId The client's internal ID
     * @param accessToken The access token for authentication
     * @return The client secret or null if retrieval fails
     */
    private String fetchClientSecret(String realmName, String clientId, String internalClientId, String accessToken)
    {
        try
        {
            java.net.http.HttpClient httpClient = java.net.http.HttpClient.newBuilder().version(java.net.http.HttpClient.Version.HTTP_1_1).build();
            HttpRequest request = HttpRequest
                    .newBuilder(new URI(serverURL + "/admin/realms/" + realmName + "/clients/" + internalClientId + "/client-secret"))
                    .header("Accept", "application/json").header("Authorization", "Bearer " + accessToken).GET().build();
            java.net.http.HttpResponse<String> response = httpClient.send(request, BodyHandlers.ofString());
            if (response.statusCode() == 200)
            {
                JSONObject secretObj = JSONFactoryUtil.createJSONObject(response.body());
                String secret = secretObj.getString("value");
                _log.info("Successfully retrieved client secret for: " + clientId);
                return secret;
            }
            else
            {
                _log.error("Failed to get client secret. Status: " + response.statusCode() + ", Response: " + response.body());
                return null;
            }
        }
        catch (Exception e)
        {
            _log.error("Error getting client secret: " + e.getMessage());
            _log.trace(e);
            return null;
        }
    }


    /**
     * Verifies the authenticity and validity of a Keycloak access token
     *
     * @param tokenString The raw JWT token string to verify
     * @return AccessToken The verified and parsed Keycloak access token object containing
     *         user claims
     * @throws AlepoCustomException if token verification fails due to: - Invalid token
     *             signature - Expired token - Malformed token - Invalid issuer - Other
     *             verification errors
     */
    @Override
    public AccessToken verifyToken(String tokenString) throws AlepoCustomException
    {
        try
        {
            long companyId = CompanyThreadLocal.getCompanyId();
            String configuredIssuerUrl = companyIdIssuerUrlCache.computeIfAbsent(companyId, this::getIssuerUrlForCompany);
            Objects.requireNonNull(configuredIssuerUrl, "OpenId provider not configured for the company or failed to retrieve issuer URL.");
            PublicKey publicKey = realmUrlPublicKeyCache.computeIfAbsent(configuredIssuerUrl, this::retrieveActivePublicKeyFromPublicRealmEndpoint);
            Objects.requireNonNull(publicKey, "Could not retrieve public key for realm url: " + configuredIssuerUrl);
            String[] chunks = tokenString.split("\\.");
            if (chunks.length < 2)
            {
                throw new AlepoCustomException(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE, "Invalid JWT token");
            }
            java.util.Base64.Decoder decoder = java.util.Base64.getUrlDecoder();
            String payload = new String(decoder.decode(chunks[1]));
            JSONObject payloadJson = JSONFactoryUtil.createJSONObject(payload);
            String actualIssuerUrl = payloadJson.getString("iss");
            return RSATokenVerifier.verifyToken(tokenString, publicKey, actualIssuerUrl, false, false);
        }
        catch (Exception e)
        {
            _log.error("Failed to authenticate token: " + e.getMessage());
            throw new AlepoCustomException(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE, "Token verification failed.");
        }
    }


    private String getIssuerUrlForCompany(long companyId)
    {
        try
        {
            Collection<String> openIdConnectProviderNames = openIdConnectProviderRegistry.getOpenIdConnectProviderNames(companyId);
            if (openIdConnectProviderNames == null || openIdConnectProviderNames.isEmpty())
            {
                _log.error("No OpenId Connect Provider found for companyId: " + companyId);
                return null;
            }
            String providerName = openIdConnectProviderNames.iterator().next();
            OpenIdConnectProvider findOpenIdConnectProvider = openIdConnectProviderRegistry.findOpenIdConnectProvider(companyId, providerName);
            JSONObject providerMetadataJSON = JSONFactoryUtil.createJSONObject(findOpenIdConnectProvider.getOIDCProviderMetadata().toString());
            String issuerURL = providerMetadataJSON.getString("issuer");
            _log.info("Discovered issuer URL '" + issuerURL + "' for companyId: " + companyId);
            return issuerURL;
        }
        catch (Exception e)
        {
            _log.error("Failed to retrieve issuer URL for companyId: " + companyId, e);
            return null;
        }
    }


    public static void clearCache()
    {
        companyIdIssuerUrlCache.clear();
        realmUrlPublicKeyCache.clear();
    }
}

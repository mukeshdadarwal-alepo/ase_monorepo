package com.alepo.se.extension.keycloak;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.security.EncryptDecrypt;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.security.sso.openid.connect.OpenIdConnectProvider;
import com.liferay.portal.security.sso.openid.connect.OpenIdConnectProviderRegistry;
import com.liferay.portal.security.sso.openid.connect.OpenIdConnectServiceException.ProviderException;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.URLClassLoader;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import javax.ws.rs.core.Response;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.message.BasicNameValuePair;
import org.jboss.resteasy.client.jaxrs.ResteasyClientBuilder;
import org.keycloak.OAuth2Constants;
import org.keycloak.RSATokenVerifier;
import org.keycloak.adapters.HttpClientBuilder;
import org.keycloak.adapters.KeycloakDeployment;
import org.keycloak.adapters.KeycloakDeploymentBuilder;
import org.keycloak.adapters.authentication.ClientCredentialsProviderUtils;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.keycloak.admin.client.resource.RealmResource;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.common.VerificationException;
import org.keycloak.common.util.KeycloakUriBuilder;
import org.keycloak.constants.ServiceUrlConstants;
import org.keycloak.representations.AccessToken;
import org.keycloak.representations.AccessTokenResponse;
import org.keycloak.representations.adapters.config.AdapterConfig;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.OAuth2ErrorRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.keycloak.util.JsonSerialization;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {}, service = KeycloakService.class)
public class KeycloakImpl implements KeycloakService
{

    private String masterRealm = "master";
    private String masterClientId = "admin-cli";
    private String clientRealm;
    private String clientId;
    private String serverURL;
    private Keycloak keycloak;
    private boolean isSSOEnabled = false;
    public static KeycloakImpl instance;
    @SuppressWarnings("rawtypes")
    @Reference
    public OpenIdConnectProviderRegistry openIdConnectProviderRegistry;
    boolean isKeycloakSSOEnabled = false;
    //
    private KeycloakDeployment deployment;


    @SuppressWarnings({"rawtypes"})
    public OpenIdConnectProviderRegistry getOpenIdConnectProviderRegistry()
    {
        return openIdConnectProviderRegistry;
    }

    public static final Log _log = LogFactoryUtil.getLog(KeycloakImpl.class);


    @Activate
    public void activate(Map<String, Object> properties)
    {
        _log.info("KeycloakImpl initialized!");
        isKeycloakSSOEnabled = GetterUtil.getBoolean(PropsUtil.get("alepo.keycloak.sso.enabled"), false);
    }


    @Override
    public boolean isSSOEnabled()
    {
        return isSSOEnabled;
    }


    private void initializeKeycloakClient()
    {
        _log.info("Keycloak configuration status, isSSOEnabled: " + isSSOEnabled);
        if (isSSOEnabled)
        {
            KeycloakBuilder resteasyClientBuilder = KeycloakBuilder.builder()
                    .resteasyClient(new ResteasyClientBuilder().connectionPoolSize(10).build());
            keycloak = resteasyClientBuilder //
                    .serverUrl(serverURL) //
                    .realm(masterRealm) //
                    // .grantType(OAuth2Constants.PASSWORD) //
                    .clientId(masterClientId) //
                    // .clientSecret(clientSecret) //
                    .username(GetterUtil.get(PropsUtil.get("alepo.keycloak.adminstrator.user"), StringPool.BLANK)) //
                    .password(getDecryptedPassword()) //
                    .build();
            deployment = resolveDeployment();
            _log.info("Keycloak client initialized successfully!");
        }
    }


    private String getDecryptedPassword()
    {
        try
        {
            String enykcPassword = GetterUtil.get(PropsUtil.get("alepo.keycloak.adminstrator.password"), StringPool.BLANK);
            return EncryptDecrypt.getInstance().decryptedText(enykcPassword, true);
        }
        catch (Exception e)
        {
            return StringPool.BLANK;
        }
    }


    @SuppressWarnings({"unchecked", "rawtypes"})
    private void getKeycloakClientConfiguration()
    {
        Collection<String> openIdConnectProviderNames = openIdConnectProviderRegistry
                .getOpenIdConnectProviderNames(CompanyThreadLocal.getCompanyId());
        OpenIdConnectProvider findOpenIdConnectProvider;
        try
        {
            // Get OpenId Providers
            if (isKeycloakSSOEnabled && openIdConnectProviderNames != null && !openIdConnectProviderNames.isEmpty())
            {
                isSSOEnabled = true;
                findOpenIdConnectProvider = openIdConnectProviderRegistry.findOpenIdConnectProvider(CompanyThreadLocal.getCompanyId(),
                        openIdConnectProviderNames.iterator().next());
                JSONObject providerMetadataJSON = JSONFactoryUtil.createJSONObject(findOpenIdConnectProvider.getOIDCProviderMetadata().toString());
                String issuerURL = providerMetadataJSON.get("issuer").toString();
                _log.info(" issuerURL " + issuerURL);
                clientId = findOpenIdConnectProvider.getClientId();
                clientRealm = issuerURL.substring(issuerURL.lastIndexOf('/') + 1);
                serverURL = issuerURL.substring(0, issuerURL.lastIndexOf("auth") + 4);
                _log.info("Keycloak client configuration read successfully!");
                _log.debug("Keycloak clientId :" + clientId + ", clientRealm" + clientRealm + " serverURL :" + serverURL);
            }
        }
        catch (ProviderException e)
        {
            _log.error("Keycloak configuration could not be read !");
            _log.trace(e);
        }
        catch (JSONException e)
        {
            _log.error("Keycloak configuration could not be read !");
            _log.trace(e);
        }
    }


    public void initializeKeycloak()
    {
        getKeycloakClientConfiguration();
        initializeKeycloakClient();
    }


    @Override
    public void deleteUser(User userObj)
    {
        if (isSSOEnabled)
        {
            try
            {
                List<UserRepresentation> userResource = getKeycloak().realm(getClientRealm()).users().search(userObj.getScreenName(), "", "",
                        userObj.getEmailAddress(), 0, 1);
                if (!userResource.isEmpty())
                {
                    UserRepresentation user = userResource.get(0);
                    getKeycloak().realm(getClientRealm()).users().get(user.getId()).remove();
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


    @Override
    public void changePassword(User userObj, String password, boolean passwordReset)
    {
        if (isSSOEnabled)
        {
            try
            {
                CredentialRepresentation credential = new CredentialRepresentation();
                credential.setType(CredentialRepresentation.PASSWORD);
                credential.setValue(password);
                credential.setTemporary(passwordReset);
                List<UserRepresentation> userResource = getKeycloak().realm(getClientRealm()).users().search(userObj.getScreenName(), "", "",
                        userObj.getEmailAddress(), 0, 1);
                if (!userResource.isEmpty())
                {
                    UserRepresentation user = userResource.get(0);
                    getKeycloak().realm(getClientRealm()).users().get(user.getId()).resetPassword(credential);
                }
                _log.debug("Keycloak call executed successfully - User Password Updated");
            }
            catch (Exception ex)
            {
                _log.error(ex);
                _log.error("Error while changing keycloak user password :" + ex.getMessage());
                _log.trace(ex);
            }
        }
    }


    @Override
    public void updateKeycloakUser(User userObj, SystemUserExtended extendedUser)
    {
        if (isSSOEnabled)
        {
            try
            {
                List<UserRepresentation> userResource = getKeycloak().realm(getClientRealm()).users().search(userObj.getScreenName(), 0, 1);
                if (!userResource.isEmpty())
                {
                    UserRepresentation user = userResource.get(0);
                    user.setUsername(userObj.getScreenName());
                    user.setFirstName(userObj.getFirstName());
                    user.setLastName(userObj.getLastName());
                    user.setEmail(userObj.getEmailAddress());
                    UserResource keycloakUserResource = getKeycloak().realm(getClientRealm()).users().get(user.getId());
                    keycloakUserResource.update(user);
                    //
                    updateKeycloakUserRole(userObj, keycloakUserResource);
                    changePassword(userObj, userObj.getPassword(), false);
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


    @Override
    public void updateUserStatus(User userObj, boolean status)
    {
        if (isSSOEnabled)
        {
            try
            {
                List<UserRepresentation> userResource = getKeycloak().realm(getClientRealm()).users().search(userObj.getScreenName(), 0, 1);
                if (!userResource.isEmpty())
                {
                    UserRepresentation user = userResource.get(0);
                    user.setEnabled(status);
                    UserResource keycloakUserResource = getKeycloak().realm(getClientRealm()).users().get(user.getId());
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


    public void updateKeycloakUserRoleForOtherClient(User userObj, String ClientName, String roleNames)
    {
        if (isSSOEnabled)
        {
            try
            {
                List<UserRepresentation> userResource = getKeycloak().realm(getClientRealm()).users().search(userObj.getScreenName(), "", "",
                        userObj.getEmailAddress(), 0, 1);
                if (!userResource.isEmpty())
                {
                    UserRepresentation user = userResource.get(0);
                    UserResource keycloakUserResource = getKeycloak().realm(getClientRealm()).users().get(user.getId());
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


    @Override
    public void addKeycloakUser(User userObj, String password1, SystemUserExtended extendedUser)
    {
        if (isSSOEnabled)
        {
            try
            {
                CredentialRepresentation credential = new CredentialRepresentation();
                credential.setType(CredentialRepresentation.PASSWORD);
                credential.setValue(password1);
                credential.setTemporary(false);
                UserRepresentation user = new UserRepresentation();
                user.setUsername(userObj.getScreenName());
                user.setFirstName(userObj.getFirstName());
                user.setLastName(userObj.getLastName());
                user.setEmail(userObj.getEmailAddress());
                Map<String, Object> attributes = new HashMap<String, Object>();
                // TODO: CRM Implementation
                // attributes.put("affiliateId",
                // asList(getAffiliateName(extendedUser.getAffiliateIndex())));
                // user.setAttributes(attributes);
                user.setEnabled(true);
                Response result = getKeycloak().realm(getClientRealm()).users().create(user);
                if (result.getStatus() != 201)
                {
                    _log.error("Couldn't create user. " + result.getStatusInfo());
                    return;
                }
                String locationHeader = result.getHeaderString("Location");
                String userId = locationHeader.replaceAll(".*/(.*)$", "$1");
                UserResource userResource = getKeycloak().realm(getClientRealm()).users().get(userId);
                userResource.resetPassword(credential);
                RealmResource realmResource = getKeycloak().realm(clientRealm);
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
            }
            catch (Exception ex)
            {
                _log.error("Error while adding keycloak user :" + ex.getMessage());
                _log.trace(ex);
            }
        }
    }


    @Override
    public void updateKeycloakUserRole(User userObj)
    {
        if (isSSOEnabled)
        {
            try
            {
                List<UserRepresentation> userResource = getKeycloak().realm(getClientRealm()).users().search(userObj.getScreenName(), 0, 1);
                if (!userResource.isEmpty())
                {
                    UserRepresentation user = userResource.get(0);
                    UserResource keycloakUserResource = getKeycloak().realm(getClientRealm()).users().get(user.getId());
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


    private void updateKeycloakUserRole(User userObj, UserResource keycloakUserResource)
    {
        if (isSSOEnabled)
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


    private List<RoleRepresentation> getOnlyLiferaySystemRole(UserResource keycloakUserResource)
    {
        List<String> systemRoles = Arrays.asList(PropsUtil.getArray("system.roles"));
        return keycloakUserResource.roles().realmLevel().listAll().stream().filter(roleRep -> systemRoles.contains(roleRep.getName()))
                .collect(Collectors.toList());
    }


    @Override
    public void addKeycloakRole(String roleName, String description)
    {
        if (isSSOEnabled)
        {
            try
            {
                RealmResource realmResource = getKeycloak().realm(clientRealm);
                RoleRepresentation roleRepresentation = new RoleRepresentation();
                roleRepresentation.setClientRole(true);
                roleRepresentation.setName(roleName);
                roleRepresentation.setDescription(roleName);
                realmResource.roles().create(roleRepresentation);
                _log.debug("Keycloak call executed successfully - Role Added ");
            }
            catch (Exception ex)
            {
                _log.error("Error while adding keycloak role, It seems role already exist on keycloak. " + ex.getMessage());
                _log.trace(ex);
            }
        }
    }


    @Override
    public String getAffiliateName(long affiliateIndex)
    {
        try
        {
            List<Object> affiliateindexList_ = CustomQueryLocalServiceUtil.queryResultSet(
                    "Select affiliateName from affiliates where affiliateIndex=\'" + String.valueOf(affiliateIndex) + "\'", null, null, null, 1);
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


    @Override
    public String getUserName(String tokenString) throws VerificationException
    {
        // AccessToken tokenParsed = RSATokenVerifier.verifyToken(tokenString,
        // deployment.getRealmKey(), deployment.getRealmInfoUrl(), false, false);
        // return tokenParsed.getPreferredUsername();
        return null;
    }


    public String getClientRealm()
    {
        return clientRealm;
    }


    public String getClientId()
    {
        return clientId;
    }


    @Override
    public void deleteRole(Role role)
    {
        if (isSSOEnabled)
        {
            getKeycloak().realm(getClientRealm()).roles().deleteRole(role.getName());
        }
    }


    @Override
    public Keycloak getKeycloak()
    {
        return keycloak;
    }


    public void setKeycloak(Keycloak keycloak)
    {
        this.keycloak = keycloak;
    }


    private KeycloakDeployment resolveDeployment()
    {
        try
        {
            File file = new File(System.getProperties().getProperty("catalina.base") + File.separator + "conf");
            _log.debug("keycloak.json location :" + file.getAbsolutePath());
            URL[] urls = {file.toURI().toURL()};
            ClassLoader loader = new URLClassLoader(urls);
            InputStream configStream = loader.getResourceAsStream("keycloak.json");
            //
            AdapterConfig adapterConfig = KeycloakDeploymentBuilder.loadAdapterConfig(configStream);
            KeycloakDeployment kd = KeycloakDeploymentBuilder.build(adapterConfig);
            //
            HttpClientBuilder builder = new HttpClientBuilder();
            builder.socketTimeout(3000, TimeUnit.MILLISECONDS);
            builder.establishConnectionTimeout(3000, TimeUnit.MILLISECONDS);
            if (adapterConfig.isDisableTrustManager())
            {
                builder.disableTrustManager();
            }
            HttpClient client = builder.build();
            kd.setClient(client);
            _log.info("Keycloak deployment resolved successfully!");
            return kd;
        }
        catch (RuntimeException | MalformedURLException e)
        {
            _log.debug("Unable to find or parse file due to " + e.getMessage(), e);
            _log.trace("Unable to find or parse file due to ", e);
            return null;
        }
    }


    public String directGrantAuth(String username, String password) throws AlepoCustomException
    {
        try
        {
            String authServerBaseUrl = deployment.getAuthServerBaseUrl();
            URI directGrantUri = KeycloakUriBuilder.fromUri(authServerBaseUrl).path(ServiceUrlConstants.TOKEN_PATH).build(deployment.getRealm());
            HttpPost post = new HttpPost(directGrantUri);
            List<NameValuePair> formparams = new ArrayList<NameValuePair>();
            formparams.add(new BasicNameValuePair(OAuth2Constants.GRANT_TYPE, OAuth2Constants.PASSWORD));
            formparams.add(new BasicNameValuePair("username", username));
            formparams.add(new BasicNameValuePair("password", password));
            ClientCredentialsProviderUtils.setClientCredentials(deployment, post, formparams);
            UrlEncodedFormEntity form = new UrlEncodedFormEntity(formparams, "UTF-8");
            post.setEntity(form);
            HttpClient client = deployment.getClient();
            HttpResponse response = client.execute(post);
            int status = response.getStatusLine().getStatusCode();
            HttpEntity entity = response.getEntity();
            if (status != 200)
            {
                StringBuilder errorBuilder = new StringBuilder("Login failed. Invalid status: " + status);
                if (entity != null)
                {
                    InputStream is = entity.getContent();
                    OAuth2ErrorRepresentation errorRep = JsonSerialization.readValue(is, OAuth2ErrorRepresentation.class);
                    errorBuilder.append(", OAuth2 error. Error: " + errorRep.getError())
                            .append(", Error description: " + errorRep.getErrorDescription());
                    if ("Account disabled".equalsIgnoreCase(errorRep.getErrorDescription()))
                    {
                        throw new AlepoCustomException(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE_INACTIVE_USER);
                    }
                }
                String error = errorBuilder.toString();
                _log.warn(error);
                throw new AlepoCustomException(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
            }
            if (entity == null)
            {
                throw new IOException("No Entity");
            }
            InputStream is = entity.getContent();
            AccessTokenResponse accessToken = JsonSerialization.readValue(is, AccessTokenResponse.class);
            return accessToken.getToken();
        }
        catch (AlepoCustomException e)
        {
            throw e;
        }
        catch (IOException e)
        {
            _log.debug("Failed to authenticate" + e.getMessage());
            throw new AlepoCustomException(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
        }
        catch (Exception e)
        {
            _log.debug("Failed to authenticate" + e.getMessage());
            throw new AlepoCustomException(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
        }
    }


    @Override
    public String authenticateBearerToken(String tokenString) throws AlepoCustomException
    {
        try
        {
            PublicKey realmPublicKey = retrieveActivePublicKeyFromPublicRealmEndpoint(deployment.getRealmInfoUrl());
            AccessToken tokenParsed = RSATokenVerifier.verifyToken(tokenString, realmPublicKey, deployment.getRealmInfoUrl(), false, false);
            return tokenParsed.getPreferredUsername();
        }
        catch (VerificationException e)
        {
            _log.debug("Failed to authenticate" + e.getMessage());
            throw new AlepoCustomException(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
        }
    }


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
            e.printStackTrace();
        }
        return null;
    }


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
}
package com.alepo.se.extension.keycloak;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.extension.model.SystemUserExtended;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.security.sso.openid.connect.OpenIdConnectProvider;
import com.liferay.portal.security.sso.openid.connect.OpenIdConnectProviderRegistry;
import com.liferay.portal.security.sso.openid.connect.OpenIdConnectServiceException.ProviderException;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ws.rs.core.Response;

import org.jboss.resteasy.client.jaxrs.ResteasyClientBuilder;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.keycloak.admin.client.resource.ClientResource;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.common.VerificationException;
import org.keycloak.representations.idm.ClientRepresentation;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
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


    @SuppressWarnings({"rawtypes"})
    public OpenIdConnectProviderRegistry getOpenIdConnectProviderRegistry()
    {
        return openIdConnectProviderRegistry;
    }

    public static final Log _log = LogFactoryUtil.getLog(KeycloakImpl.class);


    @Activate
    public void activate()
    {
        _log.info("KeycloakImpl initialized!");
    }


    public KeycloakImpl()
    {
        _log.info("KeycloakImpl initialized!");
    }


    @Override
    public boolean isSSOEnabled()
    {
        return isSSOEnabled;
    }


    private void initializeKeycloakClient()
    {
        _log.info("getKeycloak configuration!");
        KeycloakBuilder resteasyClientBuilder = KeycloakBuilder.builder().resteasyClient(new ResteasyClientBuilder().connectionPoolSize(10).build());
        keycloak = resteasyClientBuilder //
                .serverUrl(serverURL) //
                .realm(masterRealm) //
                // .grantType(OAuth2Constants.PASSWORD) //
                .clientId(masterClientId) //
                // .clientSecret(clientSecret) //
                .username(ConfUtil.getInstance().getKeyValue("keycloak", "username", "")) //
                .password(ConfUtil.getInstance().getKeyValue("keycloak", "password", "")) //
                .build();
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
            if (openIdConnectProviderNames != null && !openIdConnectProviderNames.isEmpty())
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
                _log.debug("Keycloak clientId :" + clientId + ", clientRealm" + clientRealm + " serverURL :" + serverURL);
            }
        }
        catch (ProviderException e)
        {
            _log.error("Keycloak configuration could not be read !");
        }
        catch (JSONException e)
        {
            _log.error("Keycloak configuration could not be read !");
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
                List<UserRepresentation> userResource = keycloak.realm(getClientRealm()).users().search(userObj.getScreenName(), "", "",
                        userObj.getEmailAddress(), 0, 1);
                if (!userResource.isEmpty())
                {
                    UserRepresentation user = userResource.get(0);
                    keycloak.realm(getClientRealm()).users().get(user.getId()).remove();
                }
            }
            catch (Exception ex)
            {
                _log.error(ex);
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
                List<UserRepresentation> userResource = keycloak.realm(getClientRealm()).users().search(userObj.getScreenName(), "", "",
                        userObj.getEmailAddress(), 0, 1);
                if (!userResource.isEmpty())
                {
                    UserRepresentation user = userResource.get(0);
                    keycloak.realm(getClientRealm()).users().get(user.getId()).resetPassword(credential);
                }
            }
            catch (Exception ex)
            {
                _log.error(ex);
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
                List<UserRepresentation> userResource = keycloak.realm(getClientRealm()).users().search(userObj.getScreenName(), 0, 1);
                if (!userResource.isEmpty())
                {
                    UserRepresentation user = userResource.get(0);
                    user.setUsername(userObj.getScreenName());
                    user.setFirstName(userObj.getFirstName());
                    user.setLastName(userObj.getLastName());
                    user.setEmail(userObj.getEmailAddress());
                    UserResource keycloakUserResource = keycloak.realm(getClientRealm()).users().get(user.getId());
                    ClientRepresentation clientRepresentation = keycloak.realm(getClientRealm()).clients().findByClientId(getClientId()).get(0);
                    ClientResource clientResource = keycloak.realm(getClientRealm()).clients().get(clientRepresentation.getId());
                    keycloakUserResource.update(user);
                    List<RoleRepresentation> rolesList = clientResource.roles().list();
                    List<RoleRepresentation> currentRoles = keycloakUserResource.roles().clientLevel(clientRepresentation.getId()).listAll();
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
                    keycloakUserResource.roles().clientLevel(clientRepresentation.getId()).remove(currentRoles);
                    keycloakUserResource.roles().clientLevel(clientRepresentation.getId()).add(rolesAssigned);
                }
                else
                {
                    _log.warn("The user does not exist on the keycloak , adding it!");
                    addKeycloakUser(userObj, userObj.getPassword(), extendedUser);
                }
            }
            catch (Exception ex)
            {
                _log.error(ex);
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
                List<UserRepresentation> userResource = keycloak.realm(getClientRealm()).users().search(userObj.getScreenName(), 0, 1);
                if (!userResource.isEmpty())
                {
                    UserRepresentation user = userResource.get(0);
                    user.setEnabled(status);
                    UserResource keycloakUserResource = keycloak.realm(getClientRealm()).users().get(user.getId());
                    keycloakUserResource.update(user);
                }
            }
            catch (Exception ex)
            {
                _log.error(ex);
            }
        }
    }


    @Override
    public void updateKeycloakUserRoleForOtherClient(User userObj, String ClientName, String roleNames)
    {
        if (isSSOEnabled)
        {
            try
            {
                List<UserRepresentation> userResource = keycloak.realm(getClientRealm()).users().search(userObj.getScreenName(), "", "",
                        userObj.getEmailAddress(), 0, 1);
                if (!userResource.isEmpty())
                {
                    UserRepresentation user = userResource.get(0);
                    UserResource keycloakUserResource = keycloak.realm(getClientRealm()).users().get(user.getId());
                    ClientRepresentation clientRepresentation = keycloak.realm(getClientRealm()).clients().findByClientId(ClientName).get(0);
                    ClientResource clientResource = keycloak.realm(getClientRealm()).clients().get(clientRepresentation.getId());
                    List<RoleRepresentation> rolesList = clientResource.roles().list();
                    List<RoleRepresentation> currentRoles = keycloakUserResource.roles().clientLevel(clientRepresentation.getId()).listAll();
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
                    keycloakUserResource.roles().clientLevel(clientRepresentation.getId()).remove(currentRoles);
                    keycloakUserResource.roles().clientLevel(clientRepresentation.getId()).add(rolesAssigned);
                }
            }
            catch (Exception ex)
            {
                _log.error(ex);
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
                // TODO:
                // attributes.put("affiliateId",
                // asList(getAffiliateName(extendedUser.getAffiliateIndex())));
                // user.setAttributes(attributes);
                user.setEnabled(true);
                Response result = keycloak.realm(getClientRealm()).users().create(user);
                if (result.getStatus() != 201)
                {
                    _log.error("Couldn't create user. " + result.getStatusInfo());
                    return;
                }
                String locationHeader = result.getHeaderString("Location");
                String userId = locationHeader.replaceAll(".*/(.*)$", "$1");
                UserResource userResource = keycloak.realm(getClientRealm()).users().get(userId);
                userResource.resetPassword(credential);
                ClientRepresentation clientRepresentation = keycloak.realm(getClientRealm()).clients().findByClientId(getClientId()).get(0);
                ClientResource clientResource = keycloak.realm(getClientRealm()).clients().get(clientRepresentation.getId());
                List<RoleRepresentation> rolesAssigned = new ArrayList<RoleRepresentation>();
                List<RoleRepresentation> rolesList = clientResource.roles().list();
                List<Role> roles = userObj.getRoles();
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
                userResource.roles().clientLevel(clientRepresentation.getId()).add(rolesAssigned);
            }
            catch (Exception ex)
            {
                _log.error(ex);
            }
        }
    }


    @Override
    public void addKeycloakRole(String roleName, String description)
    {
        if (isSSOEnabled)
        {
            try
            {
                ClientRepresentation clientRepresentation = keycloak.realm(getClientRealm()).clients().findByClientId(getClientId()).get(0);
                ClientResource clientResource = keycloak.realm(getClientRealm()).clients().get(clientRepresentation.getId());
                RoleRepresentation roleRepresentation = new RoleRepresentation();
                roleRepresentation.setClientRole(true);
                roleRepresentation.setName(roleName);
                roleRepresentation.setDescription(roleName);
                clientResource.roles().create(roleRepresentation);
            }
            catch (Exception ex)
            {
                _log.error(ex);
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
            _log.error(ex);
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
}
package com.alepo.se.extension.keycloak;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.extension.model.SystemUserExtended;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.util.File;

import java.util.Map;

import org.keycloak.admin.client.Keycloak;
import org.keycloak.common.VerificationException;
import org.keycloak.representations.idm.RealmRepresentation;


/**
 * The KeycloakService interface defines the contract for services that interact with the
 * Keycloak authentication server.
 *
 * It provides methods for various authentication and authorization operations such as
 * user login, token generation, and access control. Implementations of this interface
 * would typically encapsulate the Keycloak REST API calls and provide a higher-level
 * service layer for other components of the application to use.
 *
 * @AIGeneratedComment.
 */
public interface KeycloakService
{

    boolean isSSOEnabled();


    void initializeKeycloak();


    String getAffiliateName(long affiliateIndex);


    void addKeycloakRole(String roleName, String description);


    void addKeycloakUser(User userObj, String password1, SystemUserExtended extendedUser);


    void updateKeycloakUserRoleForOtherClient(User userObj, String ClientName, String roleNames);


    void updateKeycloakUser(User userObj, SystemUserExtended extendedUser);


    void deleteUser(User userObj);


    void changePassword(User user, String password1, boolean passwordReset) throws PortalException;


    void updateUserStatus(User user, boolean status);


    String getUserName(String tokenString) throws VerificationException;


    void updateKeycloakUserRole(User userObj);


    void deleteRole(Role role);


    Keycloak getKeycloak();


    String directGrantAuth(String username, String password) throws AlepoCustomException;


    String authenticateBearerToken(String tokenString) throws AlepoCustomException;


    JSONObject getAuthTokenObject(String username, String password) throws AlepoCustomException;


    boolean createRealm(String realmName, boolean enabled);


    boolean createRealmWithImportedConfig(String newRealmName, String sourceRealmName);
}

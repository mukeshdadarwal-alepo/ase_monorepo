package com.alepo.se.extension.keycloak;

import com.alepo.se.extension.model.SystemUserExtended;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.AuthException;

import org.keycloak.admin.client.Keycloak;
import org.keycloak.common.VerificationException;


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


    void changePassword(User user, String password1, boolean passwordReset);


    void updateUserStatus(User user, boolean status);


    String getUserName(String tokenString) throws VerificationException;


    void updateKeycloakUserRole(User userObj);


    void deleteRole(Role role);


    void fetchRoleFromKeycloakAndAssignToLiferayUser(User userObj);


    Keycloak getKeycloak();


    void verifyAccessToken(String token) throws AuthException;
}

package com.alepo.se.extension.keycloak;

import com.alepo.se.extension.model.SystemUserExtended;
import com.liferay.portal.kernel.model.User;


public interface KeycloakService
{

    boolean isSSOEnabled();


    void initializeKeycloak();


    String getAffiliateName(long affiliateIndex);


    void addKeycloakRole(String roleName, String description);


    void addKeycloakUser(User userObj, String password1, SystemUserExtended extendedUser);


    void updateKeycloakUserRoleForOtherClient(User userObj, String ClientName, String roleNames);


    void updateKeycloakUser(User userObj, SystemUserExtended extendedUser);


    void changePasswordKeycloakUser(User userObj, String password, boolean passwordReset);


    void deleteUser(User userObj);
}

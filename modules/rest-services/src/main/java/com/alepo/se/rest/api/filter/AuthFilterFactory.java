package com.alepo.se.rest.api.filter;

import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsUtil;
import com.alepo.se.extension.keycloak.KeycloakUtil;

public class AuthFilterFactory
{

    private AuthFilterFactory()
    {
    }


    public static AuthFilterFactory getInstance()
    {
        return new AuthFilterFactory();
    }


    public AuthFilter getAuthFilter(String authScheme)
    {
        boolean isKeycloakSSOEnabled = GetterUtil.getBoolean(PropsUtil.get("alepo.keycloak.sso.enabled"), false);
        if (isKeycloakSSOEnabled && authScheme.equalsIgnoreCase("Bearer"))
        {
            return new KeycloakAuthFilter();
        }
        else
        {
            return new LiferayAuthFilter();
        }
    }
}

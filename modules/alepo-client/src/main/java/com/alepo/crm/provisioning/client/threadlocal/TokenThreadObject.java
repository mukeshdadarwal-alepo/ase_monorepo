package com.alepo.crm.provisioning.client.threadlocal;

import org.keycloak.representations.AccessTokenResponse;


public class TokenThreadObject
{

    private AccessTokenResponse accessTokenResponse;
    private String sourceAuthScheme;


    public TokenThreadObject(AccessTokenResponse _accessTokenResponse)
    {
        this.accessTokenResponse = _accessTokenResponse;
    }


    public AccessTokenResponse getAccessTokenResponse()
    {
        return accessTokenResponse;
    }


    public String getSourceAuthScheme()
    {
        return sourceAuthScheme;
    }


    public void setSourceAuthScheme(String sourceAuthScheme)
    {
        this.sourceAuthScheme = sourceAuthScheme;
    }


    @Override
    public String toString()
    {
        return "{ accessToken:" + accessTokenResponse.getToken() + ", sourceAuthScheme:" + sourceAuthScheme + "}";
    }
}

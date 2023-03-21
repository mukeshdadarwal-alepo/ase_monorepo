package com.alepo.crm.provisioning.rest.client;

import java.util.Calendar;

import org.keycloak.representations.AccessTokenResponse;


public class AccessTokenObject
{

    private AccessTokenResponse accessTokenResponse;
    private Calendar expiresOn;


    public AccessTokenObject(AccessTokenResponse token, Calendar expiration)
    {
        setAccessTokenResponse(token);
        setExpiresOn(expiration);
    }


    public AccessTokenResponse getAccessTokenResponse()
    {
        return accessTokenResponse;
    }


    public void setAccessTokenResponse(AccessTokenResponse accessTokenResponse)
    {
        this.accessTokenResponse = accessTokenResponse;
    }


    public Calendar getExpiresOn()
    {
        return expiresOn;
    }


    public void setExpiresOn(Calendar expiresOn)
    {
        this.expiresOn = expiresOn;
    }
}
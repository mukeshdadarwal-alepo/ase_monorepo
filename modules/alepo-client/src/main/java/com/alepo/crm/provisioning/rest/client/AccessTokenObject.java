package com.alepo.crm.provisioning.rest.client;

import java.util.Calendar;

import org.keycloak.representations.AccessTokenResponse;


/**
 * Represents an object that holds the details of an access token, including its value and
 * expiration.
 *
 * The AccessTokenObject class is used to store the access token information obtained from
 * an authentication process. It provides methods to retrieve and update the access token
 * and its expiration date, ensuring that the token is used within its valid time frame.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class AccessTokenObject
{

    private AccessTokenResponse accessTokenResponse;
    private Calendar expiresOn;


    /**
     * Constructs a new AccessTokenObject with the specified access token response and
     * expiration details. This constructor initializes the AccessTokenObject with the
     * provided AccessTokenResponse and Calendar instances.
     *
     * @param token The AccessTokenResponse instance containing the access token details.
     * @param expiration The Calendar instance representing the expiration date and time
     *            of the access token.
     *
     * @AIGeneratedComment.
     */
    public AccessTokenObject(AccessTokenResponse token, Calendar expiration)
    {
        setAccessTokenResponse(token);
        setExpiresOn(expiration);
    }


    /**
     * Retrieves the access token response object. This method returns the
     * AccessTokenResponse instance stored in the 'accessTokenResponse' field of the
     * AccessTokenObject.
     *
     * @return The AccessTokenResponse instance containing the access token information.
     *
     * @AIGeneratedComment.
     */
    public AccessTokenResponse getAccessTokenResponse()
    {
        return accessTokenResponse;
    }


    /**
     * Sets the access token response object. This method updates the
     * 'accessTokenResponse' field of the AccessTokenObject with the provided
     * AccessTokenResponse instance.
     *
     * @param accessTokenResponse The AccessTokenResponse instance containing the new
     *            access token information.
     *
     * @AIGeneratedComment.
     */
    public void setAccessTokenResponse(AccessTokenResponse accessTokenResponse)
    {
        this.accessTokenResponse = accessTokenResponse;
    }


    /**
     * Retrieves the expiration date and time of the access token. This method returns the
     * Calendar instance representing the 'expiresOn' field of the AccessTokenObject.
     *
     * @return The Calendar instance representing the expiration date and time of the
     *         access token.
     *
     * @AIGeneratedComment.
     */
    public Calendar getExpiresOn()
    {
        return expiresOn;
    }


    /**
     * Sets the expiration date and time of the access token. This method updates the
     * 'expiresOn' field of the AccessTokenObject with the provided Calendar instance.
     *
     * @param expiresOn The Calendar instance representing the new expiration date and
     *            time.
     *
     * @AIGeneratedComment.
     */
    public void setExpiresOn(Calendar expiresOn)
    {
        this.expiresOn = expiresOn;
    }
}
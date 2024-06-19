package com.alepo.crm.provisioning.client.threadlocal;

import org.keycloak.representations.AccessTokenResponse;


/**
 * The TokenThreadObject class encapsulates the details of an access token response within
 * a thread-safe object. It provides methods to set and retrieve the access token, and the
 * authentication scheme, ensuring that token management is handled properly across
 * different threads.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class TokenThreadObject
{

    private AccessTokenResponse accessTokenResponse;
    private String sourceAuthScheme;


    /**
     * Constructs a new TokenThreadObject with the specified AccessTokenResponse. This
     * constructor initializes the object with token information that will be managed by
     * this thread object.
     *
     * @param _accessTokenResponse The initial access token response to be associated with
     *            this object.
     *
     * @AIGeneratedComment.
     */
    public TokenThreadObject(AccessTokenResponse _accessTokenResponse)
    {
        this.accessTokenResponse = _accessTokenResponse;
    }


    /**
     * Obtains the AccessTokenResponse that is held within this token thread object. The
     * AccessTokenResponse typically contains token-related information such as the access
     * token, expiry time, etc.
     *
     * @return The AccessTokenResponse object containing token information.
     *
     * @AIGeneratedComment.
     */
    public AccessTokenResponse getAccessTokenResponse()
    {
        return accessTokenResponse;
    }


    /**
     * Retrieves the source authentication scheme associated with this token thread
     * object. The source authentication scheme indicates the method of authentication
     * that is applied.
     *
     * @return The current source authentication scheme.
     *
     * @AIGeneratedComment.
     */
    public String getSourceAuthScheme()
    {
        return sourceAuthScheme;
    }


    /**
     * Sets the source authentication scheme for this token thread object. The
     * sourceAuthScheme is used to determine the method of authentication that will be
     * applied.
     *
     * @param sourceAuthScheme The authentication scheme to be used.
     *
     * @AIGeneratedComment.
     */
    public void setSourceAuthScheme(String sourceAuthScheme)
    {
        this.sourceAuthScheme = sourceAuthScheme;
    }


    /**
     * Converts the state of the TokenThreadObject to its string representation. This
     * typically includes all the information pertinent to the object, formatted for
     * readability.
     *
     * @return A string representation of the TokenThreadObject's current state.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return "{ accessToken:" + accessTokenResponse.getToken() + ", sourceAuthScheme:" + sourceAuthScheme + "}";
    }
}

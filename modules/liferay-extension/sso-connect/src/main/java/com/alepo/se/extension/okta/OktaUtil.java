package com.alepo.se.extension.okta;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.AlepoRestClientFactory;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.PropsUtil;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

import org.json.JSONObject;
import java.net.URLEncoder;
import com.alepo.se.utils.constants.BasicErrorCodes;


/**
 * OktaUtil - Utility class for Okta operations
 * 
 * This singleton class provides utility methods for interacting with Okta, particularly
 * for token validation via the introspect API.
 * 
 * @AIGeneratedComment.
 * 
 * @author aditi.sardeshpande
 */
public class OktaUtil
{

    private static final Log _log = LogFactoryUtil.getLog(OktaUtil.class);
    private static OktaUtil instance;
    private String issuerUrl;
    private String clientId;
    private String clientSecret;
    // Updated property keys for common configuration
    public static final String PROP_SSO_ISSUER_URL = "alepo.sso.issuerURL";
    public static final String PROP_SSO_CLIENT_ID = "alepo.sso.openIdConnectClientId";
    public static final String PROP_SSO_CLIENT_SECRET = "alepo.sso.openIdConnectClientSecret";


    public OktaUtil()
    {
        // Load configuration from portal-ext.properties using common SSO properties
        this.issuerUrl = PropsUtil.get(PROP_SSO_ISSUER_URL);
        this.clientId = PropsUtil.get(PROP_SSO_CLIENT_ID);
        this.clientSecret = PropsUtil.get(PROP_SSO_CLIENT_SECRET);
        _log.info("OktaUtil initialized with issuer URL: " + issuerUrl);
    }


    /**
     * Get the singleton instance of OktaUtil
     * 
     * @return The OktaUtil singleton instance
     */
    public static synchronized OktaUtil getInstance()
    {
        if (instance == null)
        {
            instance = new OktaUtil();
        }
        return instance;
    }


    /**
     * Verify an access token by calling Okta's introspect API
     * 
     * @param token The access token to verify
     * @return A JSONObject containing the token introspection result
     * @throws AlepoCustomException If token validation fails
     */
    public JSONObject verifyToken(String token) throws AlepoCustomException
    {
        HttpURLConnection conn = null;
        try
        {
            // Form the introspection endpoint URL
            String introspectUrl = issuerUrl + "/v1/introspect";
            URL url = new URL(introspectUrl);
            conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            // Set basic auth header with client credentials
            String auth = clientId + ":" + clientSecret;
            String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));
            conn.setRequestProperty("Authorization", "Basic " + encodedAuth);
            // Configure request
            conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            conn.setDoOutput(true);
            // Send request with token to introspect
            String postData = String.format("token=%s&token_type_hint=access_token", URLEncoder.encode(token, StandardCharsets.UTF_8.toString()));
            try (OutputStream os = conn.getOutputStream())
            {
                byte[] input = postData.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }
            // Get response
            int responseCode = conn.getResponseCode();
            if (responseCode != 200)
            {
                _log.error("Okta introspection failed with status code: " + responseCode);
                throw new AlepoCustomException("Failed to introspect token: HTTP error code " + responseCode);
            }
            // Parse response
            StringBuilder response = new StringBuilder();
            try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8)))
            {
                String responseLine;
                while ((responseLine = br.readLine()) != null)
                {
                    response.append(responseLine);
                }
            }
            JSONObject tokenInfo = new JSONObject(response.toString());
            // Check if token is active
            if (!tokenInfo.optBoolean("active", false))
            {
                _log.warn("Okta token is inactive or invalid");
                return tokenInfo; // Return the token info even if inactive.
            }
            return tokenInfo;
        }
        catch (Exception e)
        {
            _log.error("Error validating Okta token", e);
            throw new AlepoCustomException(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
        }
        finally
        {
            if (conn != null)
            {
                // Close the connection
                conn.disconnect();
            }
        }
    }


    /**
     * Exchanges a refresh token for a new ID token by calling Okta's token endpoint
     *
     * @param refreshToken The refresh token to use for the exchange
     * @return The ID token string
     * @throws AlepoCustomException If the token exchange fails
     */
    public String getIdTokenFromRefreshToken(String refreshToken) throws AlepoCustomException
    {
        try
        {
            // Form the token endpoint URL
            String tokenUrl = issuerUrl + "/v1/token";
            _log.debug("Calling Okta token endpoint: " + tokenUrl);
            // Get REST client instance
            AlepoRESTClient client = AlepoRestClientFactory.getInstance().getClient(clientId, clientSecret, "OktaClient", "Basic");
            // Set up request parameters
            client.addParameter("grant_type", "refresh_token");
            client.addParameter("refresh_token", refreshToken);
            client.addParameter("scope", "openid");
            // Make the POST request
            RestResponse response = client.post(tokenUrl);
            // Check response
            if (response.getStatusCode() != 200)
            {
                _log.error("Okta token exchange failed with status code: " + response.getStatusCode() + ", Response: " + response.getStatusMessage());
                throw new AlepoCustomException("Failed to exchange refresh token: HTTP error code " + response.getStatusCode());
            }
            // Parse response - using Liferay JSONObject
            com.liferay.portal.kernel.json.JSONObject tokenResponse = response.getResponseObject();
            // Extract ID token
            if (!tokenResponse.has("id_token"))
            {
                _log.error("Okta token response does not contain an ID token");
                throw new AlepoCustomException("ID token not found in token response.");
            }
            String idToken = tokenResponse.getString("id_token");
            _log.debug("Successfully retrieved ID token from refresh token.");
            return idToken;
        }
        catch (Exception e)
        {
            _log.error("Error exchanging refresh token for ID token", e);
            throw new AlepoCustomException("Unable to get ID token for logout.");
        }
    }
}

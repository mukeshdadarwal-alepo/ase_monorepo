package com.alepo.se.extension.okta;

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
/**
 * OktaUtil - Utility class for Okta operations
 * 
 * This singleton class provides utility methods for interacting with Okta,
 * particularly for token validation via the introspect API.
 */
public class OktaUtil {
    
    private static final Log _log = LogFactoryUtil.getLog(OktaUtil.class);
    private static OktaUtil instance;
    
    private String issuerUrl;
    private String clientId;
    private String clientSecret;
    
    public static final String PROP_OKTA_ISSUER_URL = "alepo.okta.issuerURL";
    public static final String PROP_OKTA_CLIENT_ID = "alepo.okta.openIdConnectClientId";
    public static final String PROP_OKTA_CLIENT_SECRET = "alepo.okta.openIdConnectClientSecret";

    private OktaUtil() {
        // Load configuration from portal-ext.properties
        this.issuerUrl = PropsUtil.get(PROP_OKTA_ISSUER_URL);
        this.clientId = PropsUtil.get(PROP_OKTA_CLIENT_ID);
        this.clientSecret = PropsUtil.get(PROP_OKTA_CLIENT_SECRET);
        
        _log.info("OktaUtil initialized with issuer URL: " + issuerUrl);
    }
    
    /**
     * Get the singleton instance of OktaUtil
     * 
     * @return The OktaUtil singleton instance
     */
    public static synchronized OktaUtil getInstance() {
        if (instance == null) {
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
    public JSONObject verifyToken(String token) throws AlepoCustomException {
		HttpURLConnection conn = null;
        try {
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
			String postData = String.format("token=%s&token_type_hint=access_token",
					URLEncoder.encode(token, StandardCharsets.UTF_8.toString()));
			try (OutputStream os = conn.getOutputStream()) {
				byte[] input = postData.getBytes(StandardCharsets.UTF_8);
				os.write(input, 0, input.length);
			}
            
            // Get response
            int responseCode = conn.getResponseCode();
            if (responseCode != 200) {
                _log.error("Okta introspection failed with status code: " + responseCode);
                throw new AlepoCustomException("Failed to introspect token: HTTP error code " + responseCode);
            }
            
            // Parse response
            StringBuilder response = new StringBuilder();
            try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
                String responseLine;
                while ((responseLine = br.readLine()) != null) {
                    response.append(responseLine);
                }
            }
            
            JSONObject tokenInfo = new JSONObject(response.toString());
            
            // Check if token is active
            if (!tokenInfo.optBoolean("active", false)) {
                _log.warn("Okta token is inactive or invalid");
                return tokenInfo; // Return the token info even if inactive, let the caller handle it
            }
            
            return tokenInfo;
        } 
        catch (Exception e) {
            _log.error("Error validating Okta token", e);
            throw new AlepoCustomException("Error validating Okta token: " + e.getMessage());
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
}

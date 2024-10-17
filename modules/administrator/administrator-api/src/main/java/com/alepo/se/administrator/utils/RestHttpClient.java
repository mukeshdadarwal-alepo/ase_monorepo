package com.alepo.se.administrator.utils;

import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;


/**
 * Provides functionality to make HTTP requests to RESTful APIs.
 *
 * This class encapsulates the logic required to send HTTP requests and process responses.
 * It is designed to be used for interacting with web services that follow the REST
 * architectural style.
 *
 * @AIGeneratedComment.
 *
 * @author lovish.kalra
 */
public class RestHttpClient
{

    /**
     * Invokes a REST API using the specified URL, request body, HTTP method, and headers.
     *
     * This method handles the creation of an HTTP connection, setting up the request
     * method and headers, sending the request body if applicable, and processing the
     * response into a JSONObject.
     *
     * @param url The URL of the REST API to be called.
     * @param requestBody The body of the request to be sent to the API.
     * @param httpMethod The HTTP method to be used (GET, POST, etc.).
     * @param requestHeaders A map of headers to be included in the request.
     * @return A JSONObject representing the response from the API call.
     * @throws IOException If an I/O error occurs while creating the HTTP request or
     *             reading the response.
     *
     * @AIGeneratedComment.
     */
    public static JSONObject invokeRestAPI(String url, String requestBody, String httpMethod, Map<String, String> requestHeaders) throws IOException
    {
        URL urlObject = new URL(url);
        HttpURLConnection connection = null;
        try
        {
            connection = (HttpURLConnection) urlObject.openConnection();
            connection.setConnectTimeout(5000);
            connection.setRequestMethod(httpMethod.toUpperCase());
            requestHeaders.forEach(connection::setRequestProperty);
            connection.setDoOutput(true);
            try (OutputStream outputStream = connection.getOutputStream())
            {
                outputStream.write(requestBody.getBytes());
            }
            int responseCode = connection.getResponseCode();
            // Read response
            /**
             * Initializes a new StringBuilder instance to construct the response string.
             *
             * This StringBuilder is used to append the data read from the HTTP response.
             *
             * @AIGeneratedComment.
             */
            StringBuilder response = new StringBuilder();
            try (InputStream inputStream = (responseCode == HttpURLConnection.HTTP_OK) ? connection.getInputStream() : connection.getErrorStream();
                    BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream)))
            {
                String line;
                while ((line = reader.readLine()) != null)
                {
                    response.append(line);
                }
            }
            // Create JSON response
            JSONObject jsonResponse = JSONFactoryUtil.createJSONObject();
            jsonResponse.put("responseMessage", response.toString());
            jsonResponse.put("responseCode", responseCode);
            return jsonResponse;
        }
        finally
        {
            if (connection != null)
            {
                // Close the connection
                connection.disconnect();
            }
        }
    }
}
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


public class RestHttpClient
{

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
package com.alepo.crm.provisioning.rest.client;

import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.sun.jersey.api.client.ClientResponse;

import org.apache.commons.lang.StringUtils;


public class RestResponse
{

    private String statusMessage = "";
    private int statusCode = -1;
    private JSONObject responseObject = JSONFactoryUtil.createJSONObject();
    private JSONArray responseArray = JSONFactoryUtil.createJSONArray();
    private String subscriberId = "";


    public RestResponse(int code, String msg)
    {
        statusCode = code;
        statusMessage = msg;
    }


    public RestResponse(ClientResponse clientResponse) throws JSONException
    {
        try
        {
            JSONObject jObject = null;
            String responseEntity = clientResponse.getEntity(String.class);
            if (StringUtils.isNotBlank(responseEntity))
            {
                jObject = JSONFactoryUtil.createJSONObject(responseEntity);
            }
            if (clientResponse.getClientResponseStatus() != null)
            {
                this.statusCode = clientResponse.getClientResponseStatus().getStatusCode();
                this.statusMessage = clientResponse.getClientResponseStatus().getReasonPhrase();
                if (jObject != null)
                {
                    responseObject = jObject;
                    if (jObject.has("subscriberId"))
                    {
                        subscriberId = jObject.get("subscriberId").toString();
                        this.statusCode = clientResponse.getClientResponseStatus().getStatusCode();
                        this.statusMessage = "Request Processed successfully";
                    }
                    else if (jObject.has("status"))
                    {
                        this.statusCode = jObject.getInt("errorCode", clientResponse.getClientResponseStatus().getStatusCode());
                        this.statusMessage = jObject.getString("message", "Error Occured.");
                    }
                    else if (jObject.has("errorCode"))
                    {
                        this.statusCode = jObject.getInt("errorCode", 404);
                        this.statusMessage = jObject.getString("errorMessage", "Error Occured.");
                    }
                    else
                    {
                        this.statusCode = clientResponse.getClientResponseStatus().getStatusCode();
                        this.statusMessage = clientResponse.getClientResponseStatus().getReasonPhrase();
                    }
                }
            }
            else
            {
                this.statusCode = clientResponse.getStatus();
                this.statusMessage = (String) jObject.get("message");
            }
        }
        catch (Exception e)
        {
            if (clientResponse.getClientResponseStatus() != null)
            {
                this.statusCode = clientResponse.getClientResponseStatus().getStatusCode();
                this.statusMessage = clientResponse.getClientResponseStatus().getReasonPhrase();
            }
            else
            {
                this.statusCode = clientResponse.getStatus();
                this.statusMessage = clientResponse.getResponseStatus().getReasonPhrase();
            }
        }
    }


    public void setStatusMessage(String statusMessage)
    {
        this.statusMessage = statusMessage;
    }


    public void setStatusCode(int statusCode)
    {
        this.statusCode = statusCode;
    }


    public String getStatusMessage()
    {
        return this.statusMessage.trim();
    }


    public int getStatusCode()
    {
        return this.statusCode;
    }


    public JSONObject getResponseObject()
    {
        return responseObject;
    }


    public void setResponseObject(JSONObject responseObject)
    {
        this.responseObject = responseObject;
    }


    public JSONArray getResponseArray()
    {
        return responseArray;
    }


    public void setResponseArray(JSONArray responseArray)
    {
        this.responseArray = responseArray;
    }


    public String getSubscriberId()
    {
        return subscriberId;
    }


    public void setSubscriberId(String subscriberId)
    {
        this.subscriberId = subscriberId;
    }


    @Override
    public String toString()
    {
        StringBuilder buffer = new StringBuilder();
        buffer.append("{");
        buffer.append(" statusCode = ");
        buffer.append(statusCode);
        buffer.append(", statusMessage = ");
        buffer.append(statusMessage);
        buffer.append(", subscriberId = ");
        buffer.append(subscriberId);
        buffer.append("}");
        return buffer.toString();
    }
}

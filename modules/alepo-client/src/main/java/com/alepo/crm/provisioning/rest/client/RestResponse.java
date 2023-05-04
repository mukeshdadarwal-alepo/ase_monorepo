package com.alepo.crm.provisioning.rest.client;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;

import java.net.http.HttpResponse;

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


    public RestResponse(HttpResponse<String> response) throws JSONException
    {
        try
        {
            JSONObject jObject = null;
            String responseEntity = response.body();
            if (StringUtils.isNotBlank(responseEntity))
            {
                jObject = JSONFactoryUtil.createJSONObject(responseEntity);
            }
            this.statusCode = response.statusCode();
            if (response.statusCode() == 200)
            {
                if (jObject != null)
                {
                    responseObject = jObject;
                    if (jObject.has("subscriberId"))
                    {
                        subscriberId = jObject.get("subscriberId").toString();
                        this.statusMessage = "Request Processed successfully";
                    }
                    else if (jObject.has("status"))
                    {
                        this.statusCode = jObject.getInt("errorCode", response.statusCode());
                        this.statusMessage = jObject.getString("message", "Error Occured.");
                    }
                    else if (jObject.has("errorCode"))
                    {
                        this.statusCode = jObject.getInt("errorCode", 404);
                        this.statusMessage = jObject.getString("errorMessage", "Error Occured.");
                    }
                    else
                    {
                        this.statusMessage = jObject.getString("errorMessage", this.statusMessage);
                    }
                }
            }
            else
            {
                this.statusMessage = jObject.getString("errorMessage", "Error Occured.");
            }
        }
        catch (Exception e)
        {
            this.statusCode = response.statusCode();
            this.statusMessage = "Error occurred while processing the response : " + e.getMessage();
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
        return GetterUtil.getString(StringUtils.trim(this.statusMessage), StringPool.BLANK);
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

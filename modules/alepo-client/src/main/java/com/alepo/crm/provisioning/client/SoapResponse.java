package com.alepo.crm.provisioning.client;

import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

import com.alepo.websevice.generic.KeyParam;
import com.alepo.websevice.generic.KeyParamArray;
import com.alepo.websevice.generic.Response;


public class SoapResponse
{

    private Map<String, Object> keyparamMap = new ConcurrentHashMap<String, Object>();


    public void setStatusMessage(String statusMessage)
    {
        this.statusMessage = statusMessage;
    }


    public void setStatusCode(long statusCode)
    {
        this.statusCode = statusCode;
    }

    private String statusMessage;
    private long statusCode;


    public SoapResponse(long code, String msg)
    {
        statusCode = code;
        statusMessage = msg;
    }


    public SoapResponse(Response response)
    {
        statusCode = Integer.parseInt(response.getErrorCode().trim());
        statusMessage = response.getErrorMessage();
        KeyParam[] keyparams = response.getKeyParam();
        if (keyparams != null)
        {
            for (int i = 0; i < keyparams.length; i++)
            {
                keyparamMap.put(keyparams[i].getKey(), keyparams[i].getValue());
            }
        }
        KeyParamArray[] keyparamsArray = response.getKeyParamArray();
        if (keyparamsArray != null)
        {
            Map rowMaps[] = new Map[keyparamsArray.length];
            int i = 0;
            for (KeyParamArray keyParamArray : keyparamsArray)
            {
                Map<String, String> temp = new TreeMap<String, String>();
                KeyParam[] columns = keyParamArray.getKeyParam();
                for (KeyParam column : columns)
                {
                    temp.put(column.getKey(), column.getValue());
                }
                rowMaps[i] = temp;
                i++;
            }
            keyparamMap.put("rowMap", rowMaps);
        }
    }


    public String getValue(String key)
    {
        if (keyparamMap.get(key) != null)
        {
            return String.valueOf(keyparamMap.get(key));
        }
        return null;
    }


    public Map[] getListValues()
    {
        return (Map[]) keyparamMap.get("rowMap");
    }


    public String getStatusMessage()
    {
        return statusMessage.trim();
    }


    public long getStatusCode()
    {
        return statusCode;
    }


    public void addResponseParam(String key, Object value)
    {
        getKeyparamMap().put(key, value);
    }


    public void getResponseParam(String key)
    {
        getKeyparamMap().get(key);
    }


    public Map<String, Object> getKeyparamMap()
    {
        return keyparamMap;
    }
}

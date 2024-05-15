package com.alepo.se.batchjob.processor;

import com.liferay.portal.kernel.json.JSONObject;


public class IndexMapper
{

    private String index;
    private JSONObject jsonObject;


    public String getIndex()
    {
        return index;
    }


    public void setIndex(String index)
    {
        this.index = index;
    }


    public JSONObject getJsonObject()
    {
        return jsonObject;
    }


    public void setJsonObject(JSONObject jsonObject)
    {
        this.jsonObject = jsonObject;
    }
}

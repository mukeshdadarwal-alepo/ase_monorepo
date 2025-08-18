package com.alepo.se.crm.provisioning.webhook.model;

import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.json.JSONSerializable;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * Event message containing model data, event type and event time for ActiveMQ messaging.
 *
 * @author AIGenerated
 */
public class EventMessage implements Serializable, JSONSerializable
{

    private static final long serialVersionUID = 1L;
    private String eventType;
    private Date eventTime;
    private long companyId;
    private Map<String, Object> modelData;
    private String modelName;


    public EventMessage()
    {
        this.eventTime = new Date();
        this.modelData = new HashMap<>();
    }


    public String getEventType()
    {
        return eventType;
    }


    public void setEventType(String eventType)
    {
        this.eventType = eventType;
    }


    public Date getEventTime()
    {
        return eventTime;
    }


    public void setEventTime(Date eventTime)
    {
        this.eventTime = eventTime;
    }


    public long getCompanyId()
    {
        return companyId;
    }


    public void setCompanyId(long companyId)
    {
        this.companyId = companyId;
    }


    public Map<String, Object> getModelData()
    {
        return modelData;
    }


    public void setModelData(Map<String, Object> modelData)
    {
        this.modelData = modelData;
    }


    public String getModelName()
    {
        return modelName;
    }


    public void setModelName(String modelName)
    {
        this.modelName = modelName;
    }


    public JSONObject toJSONObject()
    {
        JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
        jsonObject.put("eventType", eventType);
        jsonObject.put("eventTime", eventTime.getTime());
        jsonObject.put("companyId", companyId);
        jsonObject.put("modelName", modelName);
        // Convert model data to JSON
        JSONObject modelDataJson = JSONFactoryUtil.createJSONObject();
        for (Map.Entry<String, Object> entry : modelData.entrySet())
        {
            Object value = entry.getValue();
            if (value instanceof Map)
            {
                // Convert Map to JSONObject to preserve structure
                JSONObject mapJson = JSONFactoryUtil.createJSONObject();
                @SuppressWarnings("unchecked")
                Map<String, Object> mapValue = (Map<String, Object>) value;
                for (Map.Entry<String, Object> mapEntry : mapValue.entrySet())
                {
                    mapJson.put(mapEntry.getKey(), String.valueOf(mapEntry.getValue()));
                }
                modelDataJson.put(entry.getKey(), mapJson);
            }
            else
            {
                modelDataJson.put(entry.getKey(), String.valueOf(value));
            }
        }
        jsonObject.put("modelData", modelDataJson);
        return jsonObject;
    }


    @Override
    public String toString()
    {
        return toJSONObject().toString();
    }


    @Override
    public String toJSONString()
    {
        return toJSONObject().toJSONString();
    }
}
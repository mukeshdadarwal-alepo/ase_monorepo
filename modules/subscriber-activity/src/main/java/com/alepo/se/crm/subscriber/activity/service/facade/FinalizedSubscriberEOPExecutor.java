package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.UUID;

import org.json.JSONException;


public class FinalizedSubscriberEOPExecutor implements Runnable
{

    Object[] string;
    AlepoRESTClient alepoRest;
    ProvisioningTargets provisioningTarget;
    String ffmJobDefiniation;
    private Log logger = LogFactoryUtil.getLog(this.getClass());


    public FinalizedSubscriberEOPExecutor(Object[] string, AlepoRESTClient alepoRest, ProvisioningTargets provisioningTarget,
            String ffmJobDefiniation)
    {
        this.string = string;
        this.alepoRest = alepoRest;
        this.provisioningTarget = provisioningTarget;
        this.ffmJobDefiniation = ffmJobDefiniation;
    }


    public void run()
    {
        try
        {
            com.liferay.portal.kernel.json.JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
            jsonObject.put("SUBSCRIBERINDEX", string[0]);
            jsonObject.put("transactionId", UUID.randomUUID().toString());
            jsonObject.put("definition", ffmJobDefiniation);
            logger.debug("json object send:::" + jsonObject.toString() + "::Target:" + provisioningTarget.getWebServiceEndPoint());
            RestResponse restResponse = alepoRest.postFFM(provisioningTarget.getWebServiceEndPoint(), jsonObject);
            logger.debug("restResponse::" + restResponse.toString());
        }
        catch (JSONException e)
        {
            logger.error(e.getMessage());
        }
    }
}

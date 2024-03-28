package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

import org.json.JSONException;


public class ExpireServiceExecutor implements Runnable
{

    AlepoRESTClient alepoRest;
    ProvisioningTargets provisioningTarget;
    String ffmJobDefiniation;
    String billingDate;
    String query;
    Long userIndex;
    Long billingIndex;
    private Log logger = LogFactoryUtil.getLog(this.getClass());


    public ExpireServiceExecutor(Object userIndex, Object billingIndex, AlepoRESTClient alepoRest, ProvisioningTargets provisioningTarget,
            String ffmJobDefiniation, String billingDate, String query)
    {
        String stringToConvert = String.valueOf(userIndex);
        this.userIndex = Long.parseLong(stringToConvert);
        this.alepoRest = alepoRest;
        this.provisioningTarget = provisioningTarget;
        this.ffmJobDefiniation = ffmJobDefiniation;
        this.billingDate = billingDate;
        this.query = query;
        this.billingIndex = Long.parseLong(String.valueOf(billingIndex));
    }


    @Override
    public void run()
    {
        List<Object[]> transactionList = getTransactions();
        logger.info("Fetch transaction " + transactionList.size() + " UserIndex " + userIndex);
        long count = 0;
        for (Object[] stringArray : transactionList)
        {
            Integer expiresAfterCycles = Integer.parseInt(stringArray[5].toString());
            Integer serviceCycleCount = Integer.parseInt(stringArray[4].toString());
            boolean invokeAPI = isExpireSubscriberService(expiresAfterCycles, serviceCycleCount, String.valueOf(stringArray[0]));
            if (invokeAPI)
            {
                invokeAPI(stringArray);
                count++;
            }
        }
    }


    private boolean isExpireSubscriberService(Integer expiresAfterCycles, Integer serviceCycleCount, String transactionIndex)
    {
        int cycleCount = updateServiceCycleCount(serviceCycleCount);
        if (expiresAfterCycles == (cycleCount + 1))
        {
            return true;
        }
        else
        {
            logger.info("Service Expire After cycles :" + expiresAfterCycles + " Renewed count ::" + (cycleCount) + " so skiping renew ::"
                    + (expiresAfterCycles != (cycleCount + 1)) + " Service Transactions Skipped : " + transactionIndex);
            return false;
        }
    }


    private Integer updateServiceCycleCount(Integer serviceCycleCount)
    {
        try
        {
            if (BillingPolicyLocalServiceUtil.getBillingPolicy(billingIndex).getIsBillInAdvance())
            {
                return serviceCycleCount - 1;
            }
        }
        catch (PortalException | SystemException e)
        {
            logger.error("Enable to fetch billing policy " + e.getMessage());
            return serviceCycleCount;
        }
        return serviceCycleCount;
    }


    private void invokeAPI(Object[] stringArray)
    {
        try
        {
            com.liferay.portal.kernel.json.JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
            jsonObject.put("SERVICETRANSACTIONINDEX", stringArray[0]);
            jsonObject.put("SERVICEOPTIONINDEX", stringArray[1]);
            jsonObject.put("SERVICEINDEX", stringArray[2]);
            jsonObject.put("SUBSCRIBERINDEX", stringArray[3]);
            jsonObject.put("transactionId", UUID.randomUUID().toString());
            jsonObject.put("billingDate", billingDate);
            jsonObject.put("definition", ffmJobDefiniation);
            logger.debug("json object send:::" + jsonObject.toString() + "::Target:" + provisioningTarget.getWebServiceEndPoint());
            RestResponse restResponse = alepoRest.postFFM(provisioningTarget.getWebServiceEndPoint(), jsonObject);
            logger.debug("restResponse::" + restResponse.toString());
        }
        catch (JSONException e)
        {
            logger.error("Error in invoking API " + e.getMessage());
        }
    }


    @SuppressWarnings({"unchecked", "rawtypes"})
    private List<Object[]> getTransactions()
    {
        try
        {
            query = query + " AND SERVICESTRANSACTIONS.USERINDEX=" + userIndex + " AND SERVICESTRANSACTIONS.EndDate = STR_TO_DATE('" + billingDate
                    + "','%Y-%m-%d %H:%i:%s')" + " GROUP BY SERVICETRANSACTIONINDEX";
            logger.trace("query to excecute " + query);
            return (List) CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null, 9999999);
        }
        catch (SystemException e)
        {
            logger.error("Error in fetching Transactions " + e.getMessage());
            return Collections.emptyList();
        }
    }
}

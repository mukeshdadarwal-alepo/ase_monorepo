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
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

import org.json.JSONException;


/**
 * The ExpireServiceExecutor class is responsible for handling the expiration of services.
 * It implements Runnable to allow it to be executed on a separate thread. The class
 * manages the logic for determining which services to expire and when to expire them,
 * based on the service cycle count and other configuration parameters.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ExpireServiceExecutor implements Runnable
{

    private AlepoRESTClient alepoRest;
    private ProvisioningTargets provisioningTarget;
    private String ffmJobDefiniation;
    private String billingDate;
    private String query;
    private Long userIndex;
    private Long billingIndex;
    private long companyId;
    private Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Constructs an ExpireServiceExecutor with necessary parameters to process service
     * expirations. This includes user and billing indexes, REST client for API calls,
     * provisioning targets, job definition, billing date, and the query to execute.
     *
     * @param userIndex The index of the user whose services are to be expired.
     * @param billingIndex The billing index associated with the services.
     * @param alepoRest The REST client for making API calls.
     * @param provisioningTarget The provisioning targets for service expiration.
     * @param ffmJobDefiniation The job definition for the FFM module.
     * @param billingDate The billing date relevant to the service expiration.
     * @param query The query to retrieve services for expiration.
     *
     * @AIGeneratedComment.
     */
    public ExpireServiceExecutor(Object userIndex, Object billingIndex, AlepoRESTClient alepoRest, ProvisioningTargets provisioningTarget,
            String ffmJobDefiniation, String billingDate, String query, long companyId)
    {
        String stringToConvert = String.valueOf(userIndex);
        this.userIndex = Long.parseLong(stringToConvert);
        this.alepoRest = alepoRest;
        this.provisioningTarget = provisioningTarget;
        this.ffmJobDefiniation = ffmJobDefiniation;
        this.billingDate = billingDate;
        this.query = query;
        this.billingIndex = Long.parseLong(String.valueOf(billingIndex));
        this.companyId = companyId;
    }


    /**
     * The entry point for the thread when the executor is run. This method orchestrates
     * the process of expiring services by retrieving transactions, updating cycle counts,
     * and determining which services to expire.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        try
        {
            CompanyThreadLocal.setCompanyId(this.companyId);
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
        finally
        {
            this.userIndex = null;
            this.alepoRest = null;
            this.provisioningTarget = null;
            this.ffmJobDefiniation = null;
            this.billingDate = null;
            this.query = null;
            this.billingIndex = null;
            this.companyId = 0;
            CompanyThreadLocal.setCompanyId(0L);
        }
    }


    /**
     * Determines whether a subscriber's service should be expired based on the cycle
     * count. It checks if the service cycle count has reached the threshold specified by
     * expiresAfterCycles.
     *
     * @param expiresAfterCycles The number of cycles after which the service should
     *            expire.
     * @param serviceCycleCount The current service cycle count.
     * @param transactionIndex An identifier for the transaction.
     * @return True if the service should be expired, false otherwise.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Updates the service cycle count for a subscriber's service. It increments the
     * current service cycle count by one.
     *
     * @param serviceCycleCount The current service cycle count.
     * @return The updated service cycle count after incrementing.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Invokes an external API with the provided string array as the input. The string
     * array typically contains parameters required by the API. This method abstracts the
     * API invocation process and handles any necessary data conversion.
     *
     * @param stringArray The array of strings to be sent to the external API.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves a list of transactions to be processed. Each transaction is represented
     * as an Object array, with array elements containing transaction details. The method
     * queries the database and formats the result into a list of Object arrays.
     *
     * @return A list of Object[] where each array represents a transaction.
     *
     * @AIGeneratedComment.
     */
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

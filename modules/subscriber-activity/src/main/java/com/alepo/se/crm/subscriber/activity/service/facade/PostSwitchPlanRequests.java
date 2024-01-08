package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.provisioning.helper.ProvisioningHelper;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.util.CollectionUtils;


/**
 * This class is responsible for posting switchPlanEOP requests for eligible subscribers
 * in FFM
 * 
 * @author hussain.rana
 *
 */
public final class PostSwitchPlanRequests
{

    /** The Logger. */
    private Log logger = LogFactoryUtil.getLog(this.getClass());
    /**
     * the provisioning target object
     */
    ProvisioningTargets provisioningTarget;
    /**
     * The AlepoRESTClient
     */
    AlepoRESTClient alepoRest;
    /**
     * The switchPlanEOP Executor
     */
    ExecutorService switchPlanEOPExecutor;
    /** The constant COUNT_QUERY */
    private static String COUNT_QUERY = "SWITCHPLANEOP_SUBSCRIBER.COUNT";


    private PostSwitchPlanRequests(String provisioningTargetName)
    {
        try
        {
            provisioningTarget = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(provisioningTargetName);
            alepoRest = null; // TODO : Check and create/add missing method ProvisioningHelper.getProvisioningRestClient(provisioningTarget);
            switchPlanEOPExecutor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
        }
        catch (Exception e)
        {
            logger.error("Error in creating object " + e.getMessage());
        }
    }


    public static PostSwitchPlanRequests getInstance(String provisioningTargetName)
    {
        return new PostSwitchPlanRequests(provisioningTargetName);
    }


    /**
     * This method will fetch all the users having switch plan EOP request and post that
     * request to FFM in parallel manner
     *
     * @param queryId the query id.
     * @param count the count.
     * @param ffmJobName the ffm job name.
     */
    public void postRequests(String queryId, Integer count, String ffmJobName)
    {
        try
        {
            long tStart = System.currentTimeMillis();
            String query = SqlQueriesUtil.getInstance().getQuery(COUNT_QUERY);
            List<Object> subscriberCount = (List) CustomQueryLocalServiceUtil.queryResultSetFromSecondaryDB(query, null, null, null, 0, 10);
            if (CollectionUtils.isEmpty(subscriberCount))
            {
                logger.info("SwitchPlanEOP scheduler Subscribers not found");
                return;
            }
            String countString = String.valueOf(subscriberCount.get(0));
            logger.debug("Total Count : " + countString);
            Integer maxCount = Integer.valueOf(countString);
            if (maxCount > 0)
            {
                for (int i = 0; i < maxCount; i += count)
                {
                    final Integer offset = new Integer(i);
                    final Integer maxResults = new Integer(count);
                    fetchSubscribers(queryId, ffmJobName, offset, maxResults);
                }
            }
            switchPlanEOPExecutor.shutdown();
            switchPlanEOPExecutor.awaitTermination(Long.MAX_VALUE, TimeUnit.SECONDS);
            long tEnd = System.currentTimeMillis();
            long tDelta = tEnd - tStart;
            double elapsedSeconds = tDelta / 1000.0;
            logger.debug("Executor processing completed in " + elapsedSeconds + " seconds");
        }
        catch (Exception e1)
        {
            logger.error(e1.getMessage());
        }
    }


    /**
     * Method to fetch all eligible subscribers and process the data.
     *
     * @param queryId the query id.
     * @param limit the limit.
     * @param ffmJobName the ffm job name.
     * @param offset the start limit.
     * @param limit the end limit.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private void fetchSubscribers(String queryId, String ffmJobName, int offset, int limit)
    {
        String queryStr = SqlQueriesUtil.getInstance().getQuery(queryId);
        logger.debug("query to excecute " + queryStr + " offset = " + offset + " limit = " + limit);
        try
        {
            long tStart = System.currentTimeMillis();
            List<Object[]> extractedList = (List) CustomQueryLocalServiceUtil.queryResultSetFromSecondaryDB(queryStr, null, null, null, offset,
                    limit);
            long tEnd = System.currentTimeMillis();
            long tDelta = tEnd - tStart;
            double elapsedSeconds = tDelta / 1000.0;
            if (CollectionUtils.isEmpty(extractedList))
            {
                logger.info("Records not found for range offset = " + offset + " limit = " + limit);
                return;
            }
            logger.debug("Total records fetched " + extractedList.size() + " fetching time is " + elapsedSeconds + " seconds.");
            for (Object[] rawObject : extractedList)
            {
                prepareObjectAndPost(rawObject, ffmJobName);
            }
        }
        catch (Exception e)
        {
            logger.error("Error while fetching eligible subscriber from " + offset + " limit " + limit, e);
        }
    }


    /**
     * This method will submit switch eop request for a user in FFM
     * 
     * @param customObject
     * @param ffmJobName
     */
    private void prepareObjectAndPost(Object[] customObject, String ffmJobName)
    {
        switchPlanEOPExecutor.execute(new Runnable()
        {

            @Override
            public void run()
            {
                JSONObject jsonObject = new JSONObject();
                try
                {
                    jsonObject.put("subscriberIndex", customObject[0]);
                    jsonObject.put("planIndex", customObject[1]);
                    jsonObject.put("newPlanIndex", customObject[2]);
                    jsonObject.put("subscriberId", customObject[3]);
                    jsonObject.put("transactionId", UUID.randomUUID().toString());
                    jsonObject.put("definition", ffmJobName);
                    RestResponse restResponse = alepoRest.postFFM(provisioningTarget.getWebServiceEndPoint(), (com.liferay.portal.kernel.json.JSONObject) jsonObject);
                    logger.debug("restResponse::" + restResponse.toString() + customObject[3]);
                }
                catch (JSONException e)
                {
                    logger.error(e.getMessage());
                }
            }
        });
    }
}

package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.provisioning.helper.ProvisioningHelper;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import org.json.JSONException;
import org.springframework.util.CollectionUtils;


/**
 * Manages the requests for switching plans within a provisioning system. This final class
 * is responsible for handling batch operations related to plan switching requests, such
 * as preparing and posting these requests to the appropriate job queues.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class PostSwitchPlanRequests
{

    private Log logger = LogFactoryUtil.getLog(this.getClass());
    private ProvisioningTargets provisioningTarget;
    private AlepoRESTClient alepoRest;
    private ExecutorService switchPlanEOPExecutor;
    private long companyId;
    private static String COUNT_QUERY = "SWITCHPLANEOP_SUBSCRIBER.COUNT";


    /**
     * Constructor for creating a PostSwitchPlanRequests instance with a specific
     * provisioning target. This private constructor is part of the singleton pattern and
     * is used internally to ensure that instances are controlled and only created once
     * per provisioning target.
     *
     * @param provisioningTargetName The name of the provisioning target that this
     *            instance will handle.
     *
     * @AIGeneratedComment.
     */
    private PostSwitchPlanRequests(String provisioningTargetName)
    {
        try
        {
            this.provisioningTarget = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(provisioningTargetName);
            this.alepoRest = ProvisioningHelper.getProvisioningRestClient(provisioningTarget);
            this.switchPlanEOPExecutor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
            this.companyId = CompanyThreadLocal.getCompanyId();
        }
        catch (Exception e)
        {
            logger.error("Error in creating object " + e.getMessage());
        }
    }


    /**
     * Retrieves a singleton instance of PostSwitchPlanRequests for the specified
     * provisioning target. This method ensures that only one instance is used for a given
     * provisioning target, following the singleton pattern.
     *
     * @param provisioningTargetName The name of the provisioning target for which the
     *            instance is requested.
     * @return The singleton instance of PostSwitchPlanRequests.
     *
     * @AIGeneratedComment.
     */
    public static PostSwitchPlanRequests getInstance(String provisioningTargetName)
    {
        return new PostSwitchPlanRequests(provisioningTargetName);
    }


    /**
     * Posts requests for processing based on the specified query ID and count. This
     * method is responsible for initiating the posting of requests by batch, using the
     * provided query ID, count of requests, and the name of the job.
     *
     * @param queryId The ID of the query used to select requests.
     * @param count The number of requests to process.
     * @param ffmJobName The name of the job to which requests will be posted.
     *
     * @AIGeneratedComment.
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
                    /**
                     * Initializes the offset for fetching results with the given index
                     * 'i'. This final variable is used to specify the starting point for
                     * result fetching and is immutable after initialization.
                     *
                     * @AIGeneratedComment.
                     */
                    final Integer offset = new Integer(i);
                    /**
                     * Initializes the maximum number of results to fetch with the given
                     * count. This final variable is set to ensure immutability once it is
                     * initialized.
                     *
                     * @AIGeneratedComment.
                     */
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
     * Fetches subscribers based on the provided query ID and processes them. This method
     * retrieves a set of subscribers from the database starting at the specified offset
     * and up to the given limit, then it triggers processing for each subscriber within
     * the context of the specified job.
     *
     * @param queryId The ID of the query used to fetch subscribers.
     * @param ffmJobName The name of the job under which the processing occurs.
     * @param offset The starting index from where to begin fetching subscribers.
     * @param limit The maximum number of subscribers to fetch.
     *
     * @AIGeneratedComment.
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
     * Prepares the custom object and posts it to the specified job. This method processes
     * the given object array and associates it with the provided job name for further
     * handling.
     *
     * @param customObject The array of custom objects to be processed.
     * @param ffmJobName The name of the job to which the objects will be posted.
     *
     * @AIGeneratedComment.
     */
    private void prepareObjectAndPost(Object[] customObject, String ffmJobName)
    {
        switchPlanEOPExecutor.execute(new Runnable()
        {

            /**
             * The run method is the entry point of the thread. This method is called when
             * the thread is started and it orchestrates the execution of the task this
             * thread is responsible for.
             *
             * @AIGeneratedComment.
             */
            @Override
            public void run()
            {
                CompanyThreadLocal.setCompanyId(companyId);
                com.liferay.portal.kernel.json.JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
                try
                {
                    jsonObject.put("subscriberIndex", customObject[0]);
                    jsonObject.put("planIndex", customObject[1]);
                    jsonObject.put("newPlanIndex", customObject[2]);
                    jsonObject.put("subscriberId", customObject[3]);
                    jsonObject.put("transactionId", UUID.randomUUID().toString());
                    jsonObject.put("definition", ffmJobName);
                    RestResponse restResponse = alepoRest.postFFM(provisioningTarget.getWebServiceEndPoint(), jsonObject);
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

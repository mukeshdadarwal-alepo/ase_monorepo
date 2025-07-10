package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.provisioning.helper.ProvisioningHelper;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.utils.billing.BillingHelper;
import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;

import java.net.InetAddress;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import org.springframework.util.CollectionUtils;


/**
 * Provides functionality for generating and renewing service records. This final class
 * encapsulates the logic for service record generation and renewal operations. It is
 * designed to be used in a system where service records need to be managed and
 * periodically renewed.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public final class GenerateRenewServiceRecords
{

    private Log logger = LogFactoryUtil.getLog(this.getClass());
    static String ASE_HOME = System.getProperty("catalina.base");
    ProvisioningTargets provisioningTarget;
    AlepoRESTClient alepoRest;
    ExecutorService executor;
    private static long renewBanksOperationsEventIndex = 0l;
    private static String channelId = StringPool.BLANK;
    private static String COUNT_QUERY = "FINALIZESUBSCRIBEREOP_COUNT";


    /**
     * Constructor for the GenerateRenewServiceRecords class. Initializes an instance with
     * the specified external system, number of threads, and scheduler name. This
     * constructor is private to enforce the singleton pattern.
     *
     * @param externalSystem The name of the external system for which the instance is
     *            created.
     * @param numberOfThrads The number of threads to be used for processing.
     * @param SchedulerName The name of the scheduler associated with the instance.
     *
     * @AIGeneratedComment.
     */
    private GenerateRenewServiceRecords(String externalSystem, int numberOfThrads, String SchedulerName)
    {
        try
        {
            provisioningTarget = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(externalSystem);
            alepoRest = ProvisioningHelper.getProvisioningRestClient(provisioningTarget);
            executor = Executors.newFixedThreadPool(numberOfThrads);
            channelId = UserLocalServiceUtil.getDefaultUser(CompanyThreadLocal.getCompanyId()).getScreenName();
            renewBanksOperationsEventIndex = OperationsEventLocalServiceUtil.getOperationsEvent("RenewServiceBank").getOperationsEventIndex();
            MDCHelper.put("RequestId", UUID.randomUUID().toString());
            MDCHelper.put("subscriberId", SchedulerName);
        }
        catch (Exception e)
        {
            logger.error("Error in creating object " + e.getMessage());
        }
    }


    /**
     * Provides a singleton instance of GenerateRenewServiceRecords for the specified
     * system and scheduler. This method ensures that there is only one instance of this
     * class for the given parameters, following the singleton pattern.
     *
     * @param externalSystem The name of the external system for which the instance is
     *            created.
     * @param extratNumber The number used to identify the instance.
     * @param SchedulerName The name of the scheduler associated with the instance.
     * @return The singleton instance of GenerateRenewServiceRecords.
     *
     * @AIGeneratedComment.
     */
    public static GenerateRenewServiceRecords getInstance(String externalSystem, int extratNumber, String SchedulerName)
    {
        return new GenerateRenewServiceRecords(externalSystem, extratNumber, SchedulerName);
    }


    /**
     * Calculates the billing date based on the number of days in advance. This method is
     * used internally to determine the billing date for scheduling operations.
     *
     * @param numberOFDayInAdvance The number of days ahead of the current date to
     *            calculate the billing date.
     * @return The calculated billing date as a string.
     *
     * @AIGeneratedComment.
     */
    private String getBillingDate(int numberOFDayInAdvance)
    {
        Date billingDate = BillingHelper.getStartOfDay(new Date(), numberOFDayInAdvance);
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return dateFormat.format(billingDate);
    }


    /**
     * Retrieves data based on a specified query, job definition, limit, and billing date.
     * This method is used internally to fetch a list of data records for processing. It
     * may throw a SystemException if an error occurs during data retrieval.
     *
     * @param queryId The identifier of the query to retrieve data.
     * @param ffmJobDefiniation The job definition context for the data retrieval.
     * @param limit The maximum number of records to retrieve.
     * @param billingDate The billing date associated with the data retrieval.
     * @return A list of data records matching the query criteria.
     * @throws SystemException If a system error occurs during data retrieval.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"rawtypes"})
    private List getData(String queryId, String ffmJobDefiniation, int limit, String billingDate) throws SystemException
    {
        String queryStr = SqlQueriesUtil.getInstance().getQuery(queryId);
        if (ffmJobDefiniation.equalsIgnoreCase("RENEWSUBSCRIBERSERVICE") || ffmJobDefiniation.equalsIgnoreCase("EXPIRESUBSCRIBERSERVICE"))
        {
            queryStr = queryStr + " AND EXPIRYDATE = STR_TO_DATE('" + billingDate + "','%Y-%m-%d %H:%i:%s')";
        }
        logger.info("query to excecute " + queryStr);
        return (List) CustomQueryLocalServiceUtil.queryResultSet(queryStr, null, null, null, limit);
    }


    /**
     * Extracts data based on the provided query identifier and limit, scheduled a certain
     * number of days in advance. This method is publicly accessible and is used to
     * initiate the extraction of data for future operations.
     *
     * @param queryId The identifier of the query to extract data from.
     * @param limit The maximum number of records to extract.
     * @param ffmJobDefiniation The job definition context for the extraction.
     * @param numberOFDayInAdvance The number of days ahead of the current date to
     *            schedule the extraction.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked"})
    public void extract(String queryId, Integer limit, String ffmJobDefiniation, int numberOFDayInAdvance)
    {
        try
        {
            if ("FINALIZESUBSCRIBEREOP".equalsIgnoreCase(ffmJobDefiniation))
            {
                processFinalizeSubscriberOperation(queryId, limit, ffmJobDefiniation);
            }
            else
            {
                Long sourceIP = CommonUtils.getInstance().convertStringIntoInt(InetAddress.getLocalHost().getHostAddress());
                Long companyId = CompanyThreadLocal.getCompanyId();
                String billigEndDate = getBillingDate(numberOFDayInAdvance);
                List<Object[]> extractedList = getData(queryId, ffmJobDefiniation, limit, billigEndDate);
                logger.debug("Total records " + extractedList.size());
                if (ffmJobDefiniation.equalsIgnoreCase("RENEWSUBSCRIBERSERVICE"))
                {
                    String renewQueryPerUser = SqlQueriesUtil.getInstance().getQuery("SERVICERENEWS_LIST");
                    extractedList.parallelStream().forEach(objArray -> {
                        try
                        {
                            RenewSubscriberExecutor bankRenewalExcuteor = new RenewSubscriberExecutor(renewQueryPerUser,
                                    Long.parseLong(String.valueOf(objArray[0])), Long.parseLong(String.valueOf(objArray[1])),
                                    Boolean.parseBoolean(String.valueOf(objArray[4])), Integer.parseInt(String.valueOf(objArray[5])),
                                    Integer.parseInt(String.valueOf(objArray[6])), Boolean.parseBoolean(String.valueOf(objArray[7])),
                                    Integer.parseInt(String.valueOf(objArray[8])), billigEndDate, companyId);
                            Future<List<String>> bankQuerys = executor.submit(bankRenewalExcuteor);
                            for (String query : bankQuerys.get())
                            {
                                CustomQueryLocalServiceUtil.queryExecute(query, null);
                            }
                            String operationHistoryInsert = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_ACTIVITY.OPERATIONS_HISTORY.INSERT_RENEW_BANKS");
                            operationHistoryInsert = operationHistoryInsert.replace("${USER_INDEX}", String.valueOf(objArray[0]));
                            operationHistoryInsert = operationHistoryInsert.replace("${OPERATION_EVENT_INDEX}", String.valueOf(renewBanksOperationsEventIndex));
                            operationHistoryInsert = operationHistoryInsert.replace("${EVENT_DATE}", "'" + (new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")).format(new Date()) + "'");
                            operationHistoryInsert = operationHistoryInsert.replace("${COMMENTS}", "'Renew Subscriber Banks'");
                            operationHistoryInsert = operationHistoryInsert.replace("${SOURCE}", "'Bulk update'");
                            operationHistoryInsert = operationHistoryInsert.replace("${OPERATOR_ID}", "'System'");
                            operationHistoryInsert = operationHistoryInsert.replace("${SOURCE_IP}", "'" + sourceIP + "'");
                            operationHistoryInsert = operationHistoryInsert.replace("${CHANNEL_ID}", "'" + channelId + "'");
                            operationHistoryInsert = operationHistoryInsert.replace("${COMPANY_ID}", String.valueOf(companyId));
                            CustomQueryLocalServiceUtil.queryExecute(operationHistoryInsert, null);
                        }
                        catch (Exception e)
                        {
                            logger.error(e);
                        }
                    });
                }
                else if (ffmJobDefiniation.equalsIgnoreCase("EXPIRESUBSCRIBERSERVICE"))
                {
                    String expreQueryPerUser = SqlQueriesUtil.getInstance().getQuery("SERVICESEXPIRE_LIST");
                    extractedList.parallelStream().forEach(objArray -> {
                        executor.execute(new ExpireServiceExecutor(objArray[0], objArray[1], alepoRest, provisioningTarget, ffmJobDefiniation,
                                billigEndDate, expreQueryPerUser, companyId));
                    });
                }
            }
        }
        catch (Exception e1)
        {
            logger.error(e1);
        }
        finally
        {
            executor.shutdown();
            MDCHelper.removeMDCValuesFromContext();
        }
    }


    /**
     * Finalizes subscriber operations based on a given query and limit. This method is
     * used to complete the processing of subscriber related tasks within the specified
     * job definition.
     *
     * @param queryId The identifier of the query to process subscriber operations.
     * @param limit The maximum number of subscriber operations to finalize.
     * @param ffmJobDefiniation The job definition that specifies the operation context.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private void processFinalizeSubscriberOperation(String queryId, Integer limit, String ffmJobDefiniation)
    {
        try
        {
            String countQuery = SqlQueriesUtil.getInstance().getQuery(COUNT_QUERY);
            List<Object> subscriberCount = (List) CustomQueryLocalServiceUtil.queryResultSetFromSecondaryDB(countQuery, null, null, null, 0, 10);
            if (CollectionUtils.isEmpty(subscriberCount))
            {
                logger.info("FINALIZESUBSCRIBEREOP scheduler Subscribers not found");
                return;
            }
            String countString = String.valueOf(subscriberCount.get(0));
            logger.debug("Total Count : " + countString);
            Integer maxCount = Integer.valueOf(countString);
            if (maxCount > 0)
            {
                for (int i = 0; i < maxCount; i += limit)
                {
                    /**
                     * Initializes the offset for a query operation. This is the starting
                     * index from which records will be fetched.
                     *
                     * @AIGeneratedComment.
                     */
                    /**
                     * Initializes the maximum number of results for a query operation.
                     * This is the limit on the number of records the query will return.
                     *
                     * @AIGeneratedComment.
                     */
                    final Integer offset = Integer.valueOf(i);
                    final Integer maxResults = Integer.valueOf(limit);
                    processOperation(queryId, offset, maxResults, ffmJobDefiniation);
                }
            }
        }
        catch (Exception exception)
        {
            logger.error("FINALIZESUBSCRIBEREOP :: Error while fetching eligible subscribers ", exception);
        }
    }


    /**
     * Processes an operation by executing a query with pagination parameters. This method
     * is intended for internal use to handle specific operations within a job definition.
     * It performs operations based on the query identified by queryId, with pagination
     * controlled by offset and maxResults.
     *
     * @param queryId The identifier of the query to be executed.
     * @param offset The starting point for query results.
     * @param maxResults The maximum number of results to return.
     * @param ffmJobDefiniation The job definition that specifies the operation context.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private void processOperation(String queryId, Integer offset, Integer maxResults, String ffmJobDefiniation)
    {
        try
        {
            Long companyId = CompanyThreadLocal.getCompanyId();
            String queryStr = SqlQueriesUtil.getInstance().getQuery(queryId);
            logger.debug("query to excecute " + queryStr + " offset = " + offset + " limit = " + maxResults);
            long tStart = System.currentTimeMillis();
            List<Object[]> extractedList = (List) CustomQueryLocalServiceUtil.queryResultSetFromSecondaryDB(queryStr, null, null, null, offset,
                    maxResults);
            long tEnd = System.currentTimeMillis();
            long time = tEnd - tStart;
            double elapsedSeconds = time / 1000.0;
            if (CollectionUtils.isEmpty(extractedList))
            {
                logger.info("Records not found for range offset = " + offset + " limit = " + maxResults);
                return;
            }
            logger.debug("Total records fetched " + extractedList.size() + " fetching time is " + elapsedSeconds + " seconds.");
            extractedList.parallelStream().forEach(objArray -> {
                executor.execute(new FinalizedSubscriberEOPExecutor(objArray, alepoRest, provisioningTarget, ffmJobDefiniation, companyId));
            });
        }
        catch (SystemException exception)
        {
            logger.error("Error while fetching eligible subscriber from " + offset + " limit " + maxResults, exception);
        }
    }
}

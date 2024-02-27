package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.provisioning.helper.ProvisioningHelper;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.utils.billing.BillingHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.net.InetAddress;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import org.apache.log4j.MDC;
import org.springframework.util.CollectionUtils;


public final class GenerateRenewServiceRecords
{

    /** The _log. */
    private Log logger = LogFactoryUtil.getLog(this.getClass());
    static String ASE_HOME = System.getProperty("catalina.base");
    ProvisioningTargets provisioningTarget;
    AlepoRESTClient alepoRest;
    ExecutorService executor;
    private static long renewBanksOperationsEventIndex = 0l;
    private static String channelId = StringPool.BLANK;
    /** The Constant COUNT_QUERY */
    private static String COUNT_QUERY = "FINALIZESUBSCRIBEREOP_COUNT";


    private GenerateRenewServiceRecords(String externalSystem, int numberOfThrads, String SchedulerName)
    {
        try
        {
            provisioningTarget = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(externalSystem);
            alepoRest = ProvisioningHelper.getProvisioningRestClient(provisioningTarget);
            executor = Executors.newFixedThreadPool(numberOfThrads);
            channelId = UserLocalServiceUtil.getDefaultUser(PortalUtil.getDefaultCompanyId()).getScreenName();
            renewBanksOperationsEventIndex = OperationsEventLocalServiceUtil.getOperationsEvent("RenewServiceBank").getOperationsEventIndex();
            MDC.put("RequestId", UUID.randomUUID().toString());
            MDC.put("subscriberId", SchedulerName);
        }
        catch (Exception e)
        {
            logger.error("Error in creating object " + e.getMessage());
        }
    }


    public static GenerateRenewServiceRecords getInstance(String externalSystem, int extratNumber, String SchedulerName)
    {
        return new GenerateRenewServiceRecords(externalSystem, extratNumber, SchedulerName);
    }


    private String getBillingDate(int numberOFDayInAdvance)
    {
        Date billingDate = BillingHelper.getStartOfDay(new Date(), numberOFDayInAdvance);
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return dateFormat.format(billingDate);
    }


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
                                    Integer.parseInt(String.valueOf(objArray[8])), billigEndDate);
                            Future<List<String>> bankQuerys = executor.submit(bankRenewalExcuteor);
                            for (String query : bankQuerys.get())
                            {
                                CustomQueryLocalServiceUtil.queryExecute(query, null);
                            }
                            String operationHistoryInsert = "INSERT INTO OPERATIONSHISTORY (USERINDEX, OPERATIONSEVENTINDEX, EVENTDATE, COMMENTS, SOURCE, OPERATORID, SOURCEIP,CHANNELID) VALUES ('"
                                    + String.valueOf(objArray[0]) + "', '" + renewBanksOperationsEventIndex + "', '"
                                    + (new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")).format(new Date())
                                    + "', 'Renew Subscriber Banks', 'Bulk update', 'System', '" + sourceIP + "','" + channelId + "')";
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
                                billigEndDate, expreQueryPerUser));
                    });
                }
            }
        }
        catch (Exception e1)
        {
            e1.printStackTrace();
            logger.error(e1);
        }
        finally
        {
            executor.shutdown();
            MDC.remove("RequestId");
            MDC.remove("subscriberId");
        }
    }


    /**
     * Method to process Finalize Subscriber Operation.
     *
     * @param queryId the query.
     * @param limit the limit.
     * @param ffmJobDefiniation the String ffmJobDefiniation.
     * @throws SystemException the system exception.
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
                    final Integer offset = new Integer(i);
                    final Integer maxResults = new Integer(limit);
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
     * Method to process operation.
     *
     * @param queryId the query id.
     * @param offset the offset.
     * @param maxResults the max result.
     * @param ffmJobDefiniation the FFM job definition.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private void processOperation(String queryId, Integer offset, Integer maxResults, String ffmJobDefiniation)
    {
        try
        {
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
                executor.execute(new FinalizedSubscriberEOPExecutor(objArray, alepoRest, provisioningTarget, ffmJobDefiniation));
            });
        }
        catch (SystemException exception)
        {
            logger.error("Error while fetching eligible subscriber from " + offset + " limit " + maxResults, exception);
        }
    }
}

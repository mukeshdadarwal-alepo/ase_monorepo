package com.alepo.se.crm.subscriber.activity.service.schedulers;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class PrepaidSubscriberFullSuspensionService
{

    private Log logger_ = LogFactoryUtil.getLog(PrepaidSubscriberFullSuspensionService.class);
    Integer prepaidAccountFullSuspensionAfterDays = Integer
            .parseInt(ConfUtil.getInstance().getKeyValue("Misc", "prepaidAccountFullSuspensionAfterDays", "admin.conf"));
    ExecutorService executor;
    DateFormat dateFormat;
    Date schedulerRunOn;
    int threadCount;
    String queryId;

    public PrepaidSubscriberFullSuspensionService(int threadCount)
    {
        try
        {
            this.threadCount = threadCount;
            executor = Executors.newFixedThreadPool(threadCount);
            dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            schedulerRunOn = new Date();
        }
        catch (Exception e)
        {
            logger_.error("Error in creating object " + e);
        }
    }


    public static PrepaidSubscriberFullSuspensionService getInstance(int threadCount)
    {
        return new PrepaidSubscriberFullSuspensionService(threadCount);
    }


    public void extract(String queryId, String countQueryId)
    {
        try
        {
            this.queryId = queryId;
            startSuspendPrepaidSubscribers(countQueryId);
        }
        catch (Exception e1)
        {
            e1.printStackTrace();
            logger_.error(e1);
        }
    }


    public void startSuspendPrepaidSubscribers(String countQueryId)
    {
        List<Object> suspendPrepaidSubscriberServicesStatus = getSuspendPrepaidSubscribersServicesStatus(countQueryId);
        if (suspendPrepaidSubscriberServicesStatus.isEmpty())
        {
            logger_.error("Not Stats retrieved for expiring services");
        }
        else
        {
            int maxCount = GetterUtil.getInteger(String.valueOf(suspendPrepaidSubscriberServicesStatus));
            suspendPrepaidSubscriberServices(threadCount, maxCount);
        }
    }


    private void suspendPrepaidSubscriberServices(int perThreadRecords, int maxCount)
    {
        ExecutorService executor = Executors.newFixedThreadPool(threadCount, new SubscriberServicesFactory(threadCount));
        logger_.info("Max qualified count of services for subscribers are " + maxCount);
        if (maxCount > 0)
        {
            for (int i = 0; i < maxCount; i += perThreadRecords)
            {
                executor.execute(new SuspendPrepaidSubscriberServiceExecuter(i, perThreadRecords, schedulerRunOn, queryId,prepaidAccountFullSuspensionAfterDays));
            }
        }
        executor.shutdown();
    }


    private List<Object> getSuspendPrepaidSubscribersServicesStatus(String countQueryId)
    {
        List<Object> prepaidSubscriberServicesList = new ArrayList<Object>();
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery(countQueryId);
            query = query + " " + prepaidAccountFullSuspensionAfterDays + " day";
            logger_.info("Executing Query : " + countQueryId + " : " + query);
            prepaidSubscriberServicesList = CustomQueryLocalServiceUtil.queryResultSet(query, 1);
        }
        catch (Exception ex)
        {
            logger_.error(ex.getMessage());
            logger_.debug(ex);
        }
        return prepaidSubscriberServicesList;
    }
}

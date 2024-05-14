package com.alepo.se.crm.subscriber.activity.processor.subscriber.tags;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;


public class BatchSubscriberTagHandler
{

    /** The _log. */
    private static Log logger = LogFactoryUtil.getLog(BatchSubscriberTagHandler.class);
    /** The thread count. */
    private static int threadCount = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("Invoicing", "InvoicingThread", ""), 5);


    private BatchSubscriberTagHandler()
    {
    }


    public static BatchSubscriberTagHandler getInstance()
    {
        return new BatchSubscriberTagHandler();
    }


    public void updateSubscriberTags(DelegateContext context, String tag)
    {
        List<Object> subscriberUpdateTagsStats = getSubscriberTagsUpdateStats(tag);
        if (subscriberUpdateTagsStats.isEmpty())
        {
            logger.error("Not Stats retrieved for generating bluk tag updates, skipping generation of bluk tag updates. please check query");
        }
        else
        {
            long minCount = getMinCountFromStats(subscriberUpdateTagsStats);
            long maxCount = getMaxCountFromStats(subscriberUpdateTagsStats);
            int perThreadUpdates = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("Invoicing", "NumberOfInvoicePerThreads", ""), 500);
            StringBuilder builder = new StringBuilder();
            builder.append(StringPool.NEW_LINE + "Min Count :" + minCount + StringPool.NEW_LINE);
            builder.append("Max Count :" + maxCount + StringPool.NEW_LINE);
            builder.append("Per Thread Updates :" + perThreadUpdates + StringPool.NEW_LINE);
            builder.append("Number Of Threads :" + threadCount);
            logger.info(builder.toString());
            updateSubscriberTags(context, tag, perThreadUpdates, minCount, maxCount);
        }
    }


    private void updateSubscriberTags(DelegateContext context, String tag, long perThreadUpdates, long minCount, long maxCount)
    {
        ExecutorService executor = Executors.newFixedThreadPool(threadCount, new UpdateThreadFactory());
        if (minCount > 0 && maxCount > 0)
        {
            for (long i = minCount; i <= maxCount; i += perThreadUpdates)
            {
                DelegateContext deepCopyContext = cloneContext(context);
                executor.execute(new SubscriberTagThread(tag, i, ((i - 1) + perThreadUpdates), deepCopyContext));
            }
        }
        executor.shutdown();
    }


    private DelegateContext cloneContext(DelegateContext context)
    {
        DelegateContext cloneContext = new DelegateContext();
        cloneContext.getKeyparamMap().putAll(context.getKeyparamMap());
        cloneContext.setOperationCode(context.getOperationCode());
        cloneContext.setUser((User) context.getUser().clone());
        cloneContext.setSource(context.getSource());
        cloneContext.setOperationEvent(context.getOperationEvent());
        return cloneContext;
    }


    private long getMaxCountFromStats(List<Object> subscriberUpdateTagsStats)
    {
        Object[] countObj = (Object[]) subscriberUpdateTagsStats.get(0);
        return GetterUtil.getLong(String.valueOf(countObj[1]), 0);
    }


    private long getMinCountFromStats(List<Object> subscriberUpdateTagsStats)
    {
        Object[] countObj = (Object[]) subscriberUpdateTagsStats.get(0);
        return GetterUtil.getLong(String.valueOf(countObj[0]), 0);
    }


    private List<Object> getSubscriberTagsUpdateStats(String tag)
    {
        List<Object> subscriberList = new ArrayList<Object>();
        try
        {
            String queryId = "BATCHSUBSCRIBERTAGS.COUNTS";
            String query = SqlQueriesUtil.getInstance().getQuery(queryId);
            query = query.replace("[TAGS]", tag);
            logger.info("Executing Query : " + queryId + " : " + query);
            subscriberList = CustomQueryLocalServiceUtil.queryResultSet(query, 1);
        }
        catch (Exception ex)
        {
            logger.error(ex.getMessage());
            logger.debug(ex);
        }
        return subscriberList;
    }

    /**
     * A factory for creating bluk tag update thread objects.
     */
    private static class UpdateThreadFactory implements ThreadFactory
    {

        /** The integer. */
        private final AtomicInteger integer = new AtomicInteger(1);


        /**
         * Instantiates a new bluk tag update thread factory.
         */
        public UpdateThreadFactory()
        {
            logger.info("Initialized Provisioning ExecutorService with [" + threadCount + "] threads");
        }


        /*
         * (non-Javadoc)
         * 
         * @see java.util.concurrent.ThreadFactory#newThread(java.lang.Runnable)
         */
        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, "bluk tag update-Thread-" + integer.getAndIncrement());
        }
    }
}

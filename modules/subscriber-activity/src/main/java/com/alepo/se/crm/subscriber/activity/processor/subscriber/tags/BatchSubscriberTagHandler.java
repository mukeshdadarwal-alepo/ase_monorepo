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


/**
 * The BatchSubscriberTagHandler class manages tags for batch subscribers.
 *
 * This class is responsible for handling the logic associated with tagging and untagging
 * subscribers in batch operations. It is designed to provide a centralized mechanism to
 * manage subscriber tags efficiently.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class BatchSubscriberTagHandler
{

    private static Log logger = LogFactoryUtil.getLog(BatchSubscriberTagHandler.class);


    private static int getThreadCount()
    {
        return GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("Invoicing", "InvoicingThread", ""), 5);
    }


    /**
     * The constructor for BatchSubscriberTagHandler is private to prevent external
     * instantiation. This constructor is part of the Singleton pattern implementation,
     * ensuring that the instance can only be created within the class.
     *
     * @AIGeneratedComment.
     */
    private BatchSubscriberTagHandler()
    {
    }


    /**
     * Provides a singleton instance of the BatchSubscriberTagHandler class. This method
     * ensures that only one instance of the handler is created and used throughout the
     * application. It implements the Singleton design pattern.
     *
     * @return The single instance of BatchSubscriberTagHandler.
     *
     * @AIGeneratedComment.
     */
    public static BatchSubscriberTagHandler getInstance()
    {
        return new BatchSubscriberTagHandler();
    }


    /**
     * Public method to initiate the updating of subscriber tags for a given tag. It
     * orchestrates the update process by determining the necessary parameters and
     * delegating the actual update work to private methods.
     *
     * @param context The context within which the subscriber tags should be updated.
     * @param tag The tag of the subscribers to be updated.
     *
     * @AIGeneratedComment.
     */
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
            builder.append("Number Of Threads :" + getThreadCount());
            logger.info(builder.toString());
            updateSubscriberTags(context, tag, perThreadUpdates, minCount, maxCount);
        }
    }


    /**
     * Updates the subscriber tags based on the specified parameters. This method handles
     * the logic for updating the subscriber tags in batch, ensuring that updates are
     * distributed across threads and within specified count ranges.
     *
     * @param context The context within which the subscriber tags should be updated.
     * @param tag The tag of the subscribers to be updated.
     * @param perThreadUpdates The number of updates each thread should perform.
     * @param minCount The minimum count to consider for updates.
     * @param maxCount The maximum count to consider for updates.
     *
     * @AIGeneratedComment.
     */
    private void updateSubscriberTags(DelegateContext context, String tag, long perThreadUpdates, long minCount, long maxCount)
    {
        ExecutorService executor = Executors.newFixedThreadPool(getThreadCount(), new UpdateThreadFactory());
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


    /**
     * Creates a deep copy of the provided DelegateContext. This method is used to
     * duplicate the context so that the original remains unchanged.
     *
     * @param context The DelegateContext to be cloned.
     * @return A new instance of DelegateContext that is a deep copy of the original.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Extracts the maximum count of updates from the subscriber update tags statistics.
     * This method parses the statistics list and returns the largest count value found.
     *
     * @param subscriberUpdateTagsStats A list of statistics objects from which the
     *            maximum count is to be extracted.
     * @return The maximum count of updates from the statistics.
     *
     * @AIGeneratedComment.
     */
    private long getMaxCountFromStats(List<Object> subscriberUpdateTagsStats)
    {
        Object[] countObj = (Object[]) subscriberUpdateTagsStats.get(0);
        return GetterUtil.getLong(String.valueOf(countObj[1]), 0);
    }


    /**
     * Extracts the minimum count of updates from the subscriber update tags statistics.
     * This method parses the statistics list and returns the smallest count value found.
     *
     * @param subscriberUpdateTagsStats A list of statistics objects from which the
     *            minimum count is to be extracted.
     * @return The minimum count of updates from the statistics.
     *
     * @AIGeneratedComment.
     */
    private long getMinCountFromStats(List<Object> subscriberUpdateTagsStats)
    {
        Object[] countObj = (Object[]) subscriberUpdateTagsStats.get(0);
        return GetterUtil.getLong(String.valueOf(countObj[0]), 0);
    }


    /**
     * Retrieves a list of statistics related to the update of subscriber tags for a given
     * tag. This method is used internally to gather data on the update process of
     * subscriber tags.
     *
     * @param tag The tag for which update statistics are to be retrieved.
     * @return A list of Objects representing the update statistics for the specified tag.
     *
     * @AIGeneratedComment.
     */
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
     * The UpdateThreadFactory class provides a mechanism for creating new threads. It
     * implements the ThreadFactory interface and ensures that created threads are managed
     * and named appropriately, often used in scenarios where a custom behavior of thread
     * creation is desired.
     *
     * @AIGeneratedComment.
     *
     * @author jitendra.jaware
     */
    private static class UpdateThreadFactory implements ThreadFactory
    {

        /**
         * An AtomicInteger used for thread-safe incrementing of thread IDs within the
         * UpdateThreadFactory.
         *
         * @AIGeneratedComment.
         */
        private final AtomicInteger integer = new AtomicInteger(1);


        /**
         * Constructor for the UpdateThreadFactory class. Initializes a new instance of
         * the factory used for creating threads.
         *
         * @AIGeneratedComment.
         */
        public UpdateThreadFactory()
        {
            logger.info("Initialized Provisioning ExecutorService with [" + getThreadCount() + "] threads");
        }


        /**
         * Creates a new thread to execute the Runnable task provided. The method is part
         * of the UpdateThreadFactory class and is used to create a new thread that will
         * run the specified Runnable.
         *
         * @param runnable The Runnable task to be executed by the new thread.
         * @return A new Thread object that is ready to be started.
         *
         * @AIGeneratedComment.
         */
        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, "bluk tag update-Thread-" + integer.getAndIncrement());
        }
    }
}

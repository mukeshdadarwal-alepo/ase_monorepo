package com.alepo.se.crm.subscriber.activity.processor.dunning;

import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.pojo.Subsystem;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;


/**
 * ChildDunningThread is a class that extends the Thread class to perform dunning
 * operations on child subscribers. It is designed to handle the processing of dunning in
 * a multi-threaded environment for improved performance.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ChildDunningThread extends Thread
{

    private static Log logger = LogFactoryUtil.getLog(ChildDunningThread.class);
    DelegateContext ctx;
    Subscriber parentSubscriber;
    String transactionId;
    private long companyId;
    //
    private UserThreadObject userThreadObject;


    /**
     * Constructs a new ChildDunningThread with the specified parameters. It sets up the
     * thread with the necessary context to perform dunning operations on child
     * subscribers.
     *
     * @param parentSubscriber The parent subscriber associated with the child dunning
     *            thread.
     * @param ctx The context in which the thread operates.
     * @param transactionId The transaction ID for the dunning process.
     * @param userThreadObject An object containing user-specific thread information.
     *
     * @AIGeneratedComment.
     */
    public ChildDunningThread(Subscriber parentSubscriber, DelegateContext ctx, String transactionId, UserThreadObject userThreadObject,
            long companyId)
    {
        this.ctx = ctx;
        this.parentSubscriber = parentSubscriber;
        this.transactionId = transactionId;
        this.userThreadObject = userThreadObject;
        this.companyId = companyId;
    }


    /**
     * The entry point of the thread. This method contains the logic executed by the
     * thread when it is started. In the context of a ChildDunningThread, it would handle
     * the operations specific to dunning a subset of child subscribers.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        try
        {
            MDCHelper.put("subscriberIndex", Long.toString(parentSubscriber.getSubscriberIndex()));
            MDCHelper.put("subscriberId", parentSubscriber.getSubscriberId());
            MDCHelper.put("RequestId", transactionId);
            MDCHelper.put("instanceId", Subsystem.INSTANCE_ID);
            MDCHelper.put("companyId", Long.toString(companyId));
            Optional.ofNullable(companyId).filter(id -> id > 0).map(CompanyLocalServiceUtil::fetchCompany).map(Company::getWebId)
                    .ifPresent(webId -> MDCHelper.put("webId", webId));
            UserObjectThreadLocal.setObject(this.userThreadObject);
            CompanyThreadLocal.setCompanyId(companyId);
            String operationType = String.valueOf(ctx.getStringValue("operationType"));
            String operationName = String.valueOf(ctx.getStringValue("operationType"));
            String action = String.valueOf(ctx.getStringValue("action"));
            if (operationType.equalsIgnoreCase("dunning") || operationType.equalsIgnoreCase("serviceDeactivation")
                    || "revokeSuspention".equalsIgnoreCase(ctx.getStringValue("operationName")))
            {
                operationName = String.valueOf(ctx.getStringValue("operationName"));
            }
            logger.info("Dunning processing childs Of " + parentSubscriber.getSubscriberId());
            List<Subscriber> fetchChlidSubscribersList = parentSubscriber.fetchChlidSubscribers();
            ExecutorService executor = Executors.newFixedThreadPool(5, new ChildDunningThreadFactory());
            int minCount = 0;
            int maxCount = fetchChlidSubscribersList.size();
            int perThreadCount = 10;
            for (int i = minCount; i < maxCount; i += perThreadCount)
            {
                List<Subscriber> subSetOfChilds = new ArrayList<>();
                try
                {
                    int endIndex = (i - 1) + perThreadCount;
                    logger.debug("Start : " + i + " 1 maxCount " + maxCount + " endIndex :" + endIndex);
                    if (maxCount < endIndex)
                    {
                        logger.debug("In If");
                        endIndex = maxCount - 1;
                    }
                    logger.debug("2 maxCount " + maxCount + " endIndex :" + endIndex);
                    subSetOfChilds = this.getSubSetOfChilds(fetchChlidSubscribersList, i, endIndex);
                    executor.execute(new ChildDunningBatchThread(subSetOfChilds, operationName, operationType, action, this.transactionId,
                            this.userThreadObject, CompanyThreadLocal.getCompanyId()));
                }
                catch (RuntimeException e)
                {
                    logger.error("RuntimeException exception occurred while processing " + parentSubscriber + subSetOfChilds);
                }
            }
            executor.shutdown();
        }
        finally
        {
            this.companyId = 0;
            this.ctx = null;
            this.transactionId = null;
            UserObjectThreadLocal.remove();
            CompanyThreadLocal.setCompanyId(0L);
        }
    }


    /**
     * Retrieves a subset of subscriber objects from a list, defined by a start and end
     * index. This method is used to partition the list of subscribers for processing in
     * separate threads.
     *
     * @param list The complete list of subscribers.
     * @param startIndex The start index of the subset to retrieve.
     * @param endIndex The end index of the subset to retrieve.
     * @return A list containing the subscribers from the specified range of the original
     *         list.
     *
     * @AIGeneratedComment.
     */
    private List<Subscriber> getSubSetOfChilds(List<Subscriber> list, int startIndex, int endIndex)
    {
        return list.stream().collect(Collectors.toList()).subList(startIndex, endIndex + 1).stream().collect(Collectors.toList());
    }

    /**
     * The ChildDunningThreadFactory is a static nested class that implements the
     * ThreadFactory interface. It provides a means to create new threads for a specific
     * child dunning process.
     *
     * @AIGeneratedComment.
     *
     * @author jitendra.jaware
     */
    private static class ChildDunningThreadFactory implements ThreadFactory
    {

        /**
         * An atomic integer used to generate unique identifiers for new threads. The
         * initial value is set to 1.
         *
         * @AIGeneratedComment.
         */
        private final AtomicInteger integer = new AtomicInteger(1);


        /**
         * Constructor for ChildDunningThreadFactory. It initializes a new instance of the
         * ChildDunningThreadFactory class.
         *
         * @AIGeneratedComment.
         */
        public ChildDunningThreadFactory()
        {
            System.out.println("Initialized Child Dunning ExecutorService with [5] threads");
        }


        /**
         * Creates a new thread using the provided Runnable object. This method is part of
         * the ThreadFactory interface allowing for customized thread creation logic.
         *
         * @param runnable The Runnable object that the new thread will execute.
         * @return A new thread ready to execute the provided Runnable.
         *
         * @AIGeneratedComment.
         */
        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, "Dunning-Thread-" + integer.getAndIncrement());
        }
    }
}

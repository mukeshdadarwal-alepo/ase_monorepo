package com.alepo.se.crm.subscriber.activity.processor.dunning;

import com.alepo.se.crm.subscriber.model.Subscriber;

import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.pojo.Subsystem;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.apache.log4j.MDC;


public class ChildDunningThread extends Thread
{

    private static Log logger = LogFactoryUtil.getLog(ChildDunningThread.class);
    DelegateContext ctx;
    Subscriber parentSubscriber;
    String transactionId;
    //
    private UserThreadObject userThreadObject;


    public ChildDunningThread(Subscriber parentSubscriber, DelegateContext ctx, String transactionId, UserThreadObject userThreadObject)
    {
        this.ctx = ctx;
        this.parentSubscriber = parentSubscriber;
        this.transactionId = transactionId;
        this.userThreadObject = userThreadObject;
    }


    @Override
    public void run()
    {
        MDC.put("subscriberIndex", parentSubscriber.getSubscriberIndex());
        MDC.put("subscriberId", parentSubscriber.getSubscriberId());
        MDC.put("RequestId", transactionId);
        MDC.put("instanceId", Subsystem.INSTANCE_ID);
        UserObjectThreadLocal.setObject(this.userThreadObject);
        //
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
                executor.execute(
                        new ChildDunningBatchThread(subSetOfChilds, operationName, operationType, action, this.transactionId, this.userThreadObject));
            }
            catch (RuntimeException e)
            {
                logger.error("RuntimeException exception occurred while processing " + parentSubscriber + subSetOfChilds);
            }
        }
        executor.shutdown();
    }


    private List<Subscriber> getSubSetOfChilds(List<Subscriber> list, int startIndex, int endIndex)
    {
        return list.stream().collect(Collectors.toList()).subList(startIndex, endIndex + 1).stream().collect(Collectors.toList());
    }

    private static class ChildDunningThreadFactory implements ThreadFactory
    {

        private final AtomicInteger integer = new AtomicInteger(1);


        public ChildDunningThreadFactory()
        {
            System.out.println("Initialized Child Dunning ExecutorService with [5] threads");
        }


        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, "Dunning-Thread-" + integer.getAndIncrement());
        }
    }
}

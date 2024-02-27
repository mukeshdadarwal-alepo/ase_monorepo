package com.alepo.se.crm.subscriber.activity.processor.subscriber.tags;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.provisioning.executor.ProvisioningCommandExecutor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.history.SubscriberOperationsHistoryUtil;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.apache.log4j.MDC;


public class SubscriberTagThread extends Thread
{

    private String tag;
    private long startIndex;
    private long endIndex;
    private static final Log logger = LogFactoryUtil.getLog(SubscriberTagThread.class);
    private AtomicInteger subscribersUpdated = new AtomicInteger(0);
    DelegateContext context;


    public SubscriberTagThread(String tag, long startIndex, long endIndex, DelegateContext context)
    {
        this.startIndex = startIndex;
        this.endIndex = endIndex;
        this.tag = tag;
        this.context = context;
    }


    @Override
    public void run()
    {
        try
        {
            long startTime = System.currentTimeMillis();
            List<SubscriberDetail> SubscriberDetailList = getSubscriberDetails();
            for (SubscriberDetail subscriberDetail : SubscriberDetailList)
            {
                DelegateHandlerThreadLocal.getThreadObect().setContext(context);
                context.overRideOldObjectValue("oldObject", subscriberDetail.clone());
                context.overRideOldObjectValue("subscriberIndex", subscriberDetail.getUserIndex());
                logger.debug("subscriberDetail:" + subscriberDetail);
                subscriberDetail = updateSubscriberTags(subscriberDetail);
                // Trigger Provisioning & write operation history if the tag is updated
                if (subscriberDetail != null)
                {
                    context.overRideOldObjectValue("newObject", subscriberDetail.clone());
                    triggerProvisioning();
                    writeOpertionhistory();
                }
                // Nullifying the context values, so that operations history is not again
                // written by delegate handler
                DelegateHandlerThreadLocal.getThreadObect().setContext(null);
            }
            logger.info("Total Files Generated  " + subscribersUpdated.get());
            long processTime = System.currentTimeMillis() - startTime;
            logger.info("Invoice Generation Finished in " + processTime + " ms.");
        }
        catch (SystemException e)
        {
            logger.error(e);
        }
    }


    private void writeOpertionhistory()
    {
        String requestId = UIHelper.getNonNullStringValue(MDC.get("RequestId"));
        DelegateResponse response = DelegateResponse.createResponse();
        response.setStatusKey(PipelineOperationsConstants.DELETESUBSCRIBERTAGS, SubscriberActivityErrorKeys.KEY_SUCCESS);
        SubscriberOperationsHistoryUtil historyThread = new SubscriberOperationsHistoryUtil(context, response, requestId,
                UserObjectThreadLocal.getObject());
        // Intentionally calling run method, no thread spwaning required.
        historyThread.run();
    }


    private void triggerProvisioning()
    {
        try
        {
            ProvisioningCommandExecutor executor = new ProvisioningCommandExecutor();
            executor.processCommand(0);
        }
        catch (RuntimeException ex)
        {
            logger.error("Failed to execute provisioning queue ::" + ex.getMessage());
            logger.debug(ex);
        }
    }


    @SuppressWarnings("unchecked")
    private SubscriberDetail updateSubscriberTags(SubscriberDetail subscriberDetail)
    {
        boolean isRemoved = false;
        try
        {
            List<String> subscriberTagsList = new ArrayList<>(Arrays.asList(subscriberDetail.getTags().split(",")));
            isRemoved = subscriberTagsList.remove(tag);
            if (isRemoved)
            {
                String subscriberTags = subscriberTagsList.stream().filter(item -> !item.equalsIgnoreCase("")).map(item -> item.trim())
                        .collect(Collectors.joining(","));
                subscriberDetail.setTags(subscriberTags);
                SubscriberDetailLocalServiceUtil.updateSubscriberDetail(subscriberDetail);
                return subscriberDetail;
            }
            subscribersUpdated.incrementAndGet();
            return null;
        }
        catch (Exception ex)
        {
            logger.error("Failed to generate invoice for " + subscriberDetail);
            logger.error(ex);
        }
        return null;
    }


    @SuppressWarnings("unchecked")
    private List<SubscriberDetail> getSubscriberDetails() throws SystemException
    {
        logger.info("Invoice Generation getBillsToGeneratePDF " + this.toString());
        String queryId = "BATCHSUBSCRIBERTAGS.LIST";
        String queryStr = SqlQueriesUtil.getInstance().getQuery(queryId);
        queryStr = queryStr.replace("[startIndex]", Long.toString(this.startIndex));
        queryStr = queryStr.replace("[endIndex]", Long.toString(this.endIndex));
        queryStr = queryStr.replace("[TAGS]", tag);
        Map<String, Class<?>> classMap = new HashMap<String, Class<?>>();
        classMap.put("userDetails", SubscriberDetail.class);
        String[] billsFilter = new String[]{};
        logger.fatal("Executing Query  : " + queryStr);
        List<SubscriberDetail> subscriberList = (List) CustomQueryLocalServiceUtil.queryResultSet(queryStr, billsFilter, classMap, null);
        return subscriberList;
    }


    @Override
    public String toString()
    {
        return "[startIndex=" + startIndex + ", endIndex=" + endIndex + "]";
    }


    public String getTag()
    {
        return tag;
    }


    public void setTag(String tag)
    {
        this.tag = tag;
    }
}

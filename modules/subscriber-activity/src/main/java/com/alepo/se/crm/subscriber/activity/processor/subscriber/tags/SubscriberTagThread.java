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
import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;


/**
 * The SubscriberTagThread class extends the Thread class to handle specific threading
 * operations related to subscriber tags.
 *
 * This class is designed to run as a separate thread that manages the tagging process for
 * subscribers in a telecommunication system, ensuring that the tagging does not interfere
 * with the main application flow.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SubscriberTagThread extends Thread
{

    private String tag;
    private long startIndex;
    private long endIndex;
    /**
     * Tracks the number of subscribers that have been updated with the new tag.
     *
     * This atomic integer is used to ensure thread-safe incrementation as multiple
     * threads may update this count concurrently.
     *
     * @AIGeneratedComment.
     */
    private AtomicInteger subscribersUpdated = new AtomicInteger(0);
    private static final Log logger = LogFactoryUtil.getLog(SubscriberTagThread.class);
    DelegateContext context;
    private long companyId;


    /**
     * Constructs a new SubscriberTagThread object with the specified parameters.
     *
     * @param tag The tag to be set for subscribers.
     * @param startIndex The starting index for processing subscribers.
     * @param endIndex The ending index for processing subscribers.
     * @param context The context for delegate operations.
     *
     * @AIGeneratedComment.
     */
    public SubscriberTagThread(String tag, long startIndex, long endIndex, DelegateContext context, long companyId)
    {
        this.startIndex = startIndex;
        this.endIndex = endIndex;
        this.tag = tag;
        this.context = context;
        this.companyId = companyId;
    }


    /**
     * The main execution method for the subscriber tag thread.
     *
     * This method is called when the thread starts and handles the entire process of
     * updating subscriber tags, retrieving subscriber details, and triggering
     * provisioning.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        try
        {
            CompanyThreadLocal.setCompanyId(this.companyId);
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
        finally
        {
            this.startIndex = 0;
            this.endIndex = 0;
            this.tag = null;
            this.context = null;
            this.companyId = 0;
            CompanyThreadLocal.setCompanyId(0L);
        }
    }


    /**
     * Records the history of operations performed on subscribers.
     *
     * This method logs the details of tag updates and provisioning operations for audit
     * purposes.
     *
     * @AIGeneratedComment.
     */
    private void writeOpertionhistory()
    {
        String requestId = UIHelper.getNonNullStringValue(MDCHelper.get("RequestId"));
        DelegateResponse response = DelegateResponse.createResponse();
        response.setStatusKey(PipelineOperationsConstants.DELETESUBSCRIBERTAGS, SubscriberActivityErrorKeys.KEY_SUCCESS);
        SubscriberOperationsHistoryUtil historyThread = new SubscriberOperationsHistoryUtil(context, response, requestId,
                UserObjectThreadLocal.getObject(), CompanyThreadLocal.getCompanyId());
        // Intentionally calling run method, no thread spwaning required.
        historyThread.run();
    }


    /**
     * Initiates the provisioning process for subscribers.
     *
     * This method triggers the necessary provisioning actions after updating subscriber
     * tags.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Updates the tags associated with a given subscriber's details.
     *
     * @param subscriberDetail The details of the subscriber to update tags for.
     * @return The updated SubscriberDetail object.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves the details of subscribers within the specified range of indexes.
     *
     * @return A list of SubscriberDetail objects.
     * @throws SystemException if there is an issue retrieving subscriber details.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Provides a string representation of the subscriber tag thread.
     *
     * @return A string that represents the current state of the subscriber tag thread.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return "[startIndex=" + startIndex + ", endIndex=" + endIndex + "]";
    }


    /**
     * Retrieves the tag associated with the subscriber.
     *
     * @return The tag of the subscriber.
     *
     * @AIGeneratedComment.
     */
    public String getTag()
    {
        return tag;
    }


    /**
     * Sets the tag for a subscriber.
     *
     * @param tag The tag to set for the subscriber.
     *
     * @AIGeneratedComment.
     */
    public void setTag(String tag)
    {
        this.tag = tag;
    }
}

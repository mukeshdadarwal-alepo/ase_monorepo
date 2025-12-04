package com.alepo.se.crm.subscriber.activity.service.schedulers;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;


/**
 * The SuspendPrepaidSubscriberServiceExecuter class is responsible for executing the
 * suspension of services for prepaid subscribers.
 *
 * This class implements the Runnable interface, allowing it to be executed by a thread.
 * It is designed to process a batch of subscribers within a specified index range and
 * perform suspension operations based on predefined business rules and criteria.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SuspendPrepaidSubscriberServiceExecuter implements Runnable
{

    Date schedulerRunOn;
    String subscriptionTagToPartialSuspend;
    private Log logger = LogFactoryUtil.getLog(this.getClass());
    private int limit;
    private int offset;
    private String queryId;
    private int prepaidAccountFullSuspensionAfterDays;
    String subscriptionTypesForPartialSuspension = ConfUtil.getInstance().getKeyValue("Misc", "subscriptionTypesForPartialSuspension", "admin.conf");
    private long companyId;


    /**
     * Constructs a new SuspendPrepaidSubscriberServiceExecuter with specified parameters.
     * This constructor initializes the executer with the range of indices to process, the
     * date of the scheduler run, the query ID to use, and the number of days after which
     * a prepaid account should be fully suspended.
     *
     * @param startIndex The starting index of subscribers to be processed.
     * @param endIndex The ending index of subscribers to be processed.
     * @param schedulerRunOn The date when the scheduler is run.
     * @param queryId The ID of the query to fetch eligible services for suspension.
     * @param prepaidAccountFullSuspensionAfterDays The number of days after which a
     *            prepaid account is eligible for full suspension.
     *
     * @AIGeneratedComment.
     */
    public SuspendPrepaidSubscriberServiceExecuter(int startIndex, int endIndex, Date schedulerRunOn, String queryId,
            int prepaidAccountFullSuspensionAfterDays, long companyId)
    {
        this.offset = startIndex;
        this.limit = endIndex;
        this.queryId = queryId;
        this.schedulerRunOn = schedulerRunOn;
        this.prepaidAccountFullSuspensionAfterDays = prepaidAccountFullSuspensionAfterDays;
        this.companyId = companyId;
    }


    /**
     * Retrieves a list of services that are eligible for suspension. This method fetches
     * a collection of service data arrays that meet certain criteria for suspension,
     * potentially involving database queries or business logic.
     *
     * @return A list of Object arrays, each representing a service to be suspended.
     * @throws SystemException if there is a failure in retrieving the suspension list.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private List<Object[]> getSuspendServicesList() throws SystemException
    {
        String queryStr = SqlQueriesUtil.getInstance().getQuery(queryId);
        queryStr = queryStr + " " + prepaidAccountFullSuspensionAfterDays + " day";
        logger.trace("executing query to get qualified service transactions" + queryStr);
        return (List) CustomQueryLocalServiceUtil.queryResultSet(queryStr, offset, limit);
    }


    /**
     * The entry point for the thread execution. This method is invoked when the thread is
     * started and is expected to carry out the main processing logic of the
     * SuspendPrepaidSubscriberServiceExecuter.
     *
     * @AIGeneratedComment.
     */
    public void run()
    {
        try
        {
            CompanyThreadLocal.setCompanyId(this.companyId);
            List<Object[]> extractedList = getSuspendServicesList();
            logger.trace("extracted list for qualified records" + extractedList.size());
            Long userIndex;
            Long serviceTransactionIndex;
            boolean isServiceEligibleForPartialSuspensionFlag = false;
            for (Object[] objects : extractedList)
            {
                serviceTransactionIndex = GetterUtil.getLong(String.valueOf(objects[0]));
                userIndex = GetterUtil.getLong(String.valueOf(objects[1]));
                ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
                Services service = ServicesLocalServiceUtil.getServices((long) serviceTransaction.getServiceIndex());
                if (!StringUtils.isEmpty(subscriptionTypesForPartialSuspension) && !StringUtils.isEmpty(service.getSubscriptionType()))
                {
                    for (String partialSuspensionSubscriptionType : subscriptionTypesForPartialSuspension.split(StringPool.COMMA))
                    {
                        if (service.getSubscriptionType().equalsIgnoreCase(partialSuspensionSubscriptionType))
                        {
                            subscriptionTagToPartialSuspend = service.getSubscriptionType();
                            isServiceEligibleForPartialSuspensionFlag = true;
                            break;
                        }
                    }
                }
                else
                {
                    isServiceEligibleForPartialSuspensionFlag = false;
                }
                if (isServiceEligibleForPartialSuspensionFlag)
                {
                    // Fully Suspend the prepaid subscriber service.
                    logger.info("Fully Suspension of services of partially suspended prepaid subscriber having userindex: " + userIndex
                            + " and serviceTransactionIndex: " + serviceTransactionIndex);
                    callOperations(userIndex, serviceTransactionIndex);
                }
                else
                {
                    logger.info("Prepaid subscriber is not eligible for Full Suspension having userIndex: " + userIndex
                            + " and serviceTransactionIndex: " + serviceTransactionIndex);
                }
            }
        }
        catch (Exception e)
        {
            logger.error("erorr in expireing subscriber service " + e.getMessage());
        }
        finally
        {
            this.offset = 0;
            this.limit = 0;
            this.queryId = null;
            this.schedulerRunOn = null;
            this.prepaidAccountFullSuspensionAfterDays = 0;
            this.companyId = 0;
            CompanyThreadLocal.setCompanyId(0L);
        }
    }


    /**
     * Executes operations for a given user and service transaction. This private method
     * is likely to be called internally to process operations based on the user index and
     * the service transaction index.
     *
     * @param userIndex The index of the user for whom operations are to be executed.
     * @param serviceTransactionIndex The index of the service transaction associated with
     *            the user.
     *
     * @AIGeneratedComment.
     */
    private void callOperations(long userIndex, long serviceTransactionIndex)
    {
        DelegateContext ctx = new DelegateContext();
        ctx.setOperationCode(PipelineOperationsConstants.SUSPENDSUBSCRIPTIONS);
        ctx.setValue("subscriberIndex", userIndex);
        ctx.setValue("subscriptionTag", subscriptionTagToPartialSuspend);
        ctx.setValue("action", "Service Suspension");
        ctx.setValue("reason", "Automated suspension due to no-refill");
        DelegateResponse delResponse = DelegateHandler.getInstance().process(ctx);
        logger.info("PREPAID_FULLY_SUSPEND_SCHEDULER :: suspendSubscriptions response : responseCode:responseMessage: " + delResponse.getStatusCode()
                + " : " + delResponse.getStatusMessage());
    }
}

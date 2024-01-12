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
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;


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

    public SuspendPrepaidSubscriberServiceExecuter(int startIndex, int endIndex, Date schedulerRunOn, String queryId,
            int prepaidAccountFullSuspensionAfterDays)
    {
        this.offset = startIndex;
        this.limit = endIndex;
        this.queryId = queryId;
        this.schedulerRunOn = schedulerRunOn;
        this.prepaidAccountFullSuspensionAfterDays = prepaidAccountFullSuspensionAfterDays;
    }


    @SuppressWarnings({"unchecked", "rawtypes"})
    private List<Object[]> getSuspendServicesList() throws SystemException
    {
        String queryStr = SqlQueriesUtil.getInstance().getQuery(queryId);
        queryStr = queryStr + " " + prepaidAccountFullSuspensionAfterDays + " day";
        logger.trace("executing query to get qualified service transactions" + queryStr);
        return (List) CustomQueryLocalServiceUtil.queryResultSet(queryStr, offset, limit);
    }


    public void run()
    {
        try
        {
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
            e.printStackTrace();
            logger.error("erorr in expireing subscriber service " + e);
        }
    }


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

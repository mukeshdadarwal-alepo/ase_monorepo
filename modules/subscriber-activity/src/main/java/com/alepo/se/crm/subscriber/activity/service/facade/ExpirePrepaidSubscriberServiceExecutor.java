package com.alepo.se.crm.subscriber.activity.service.facade;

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
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;


public class ExpirePrepaidSubscriberServiceExecutor implements Runnable
{

    Date schedulerRunOn;
    String subscriptionTagToPartialSuspend;
    private Log logger = LogFactoryUtil.getLog(this.getClass());
    private int limit;
    private int offset;
    private String queryId;

    public ExpirePrepaidSubscriberServiceExecutor(int startIndex, int endIndex, Date schedulerRunOn, String queryId)
    {
        this.offset = startIndex;
        this.limit = endIndex;
        this.queryId = queryId;
        this.schedulerRunOn = schedulerRunOn;
    }


    @SuppressWarnings({"unchecked", "rawtypes"})
    private List<Object[]> getExpireServicesList() throws SystemException
    {
        String queryStr = SqlQueriesUtil.getInstance().getQuery(queryId);
        logger.trace("executing query to get qualified service transactions" + queryStr);
        return (List) CustomQueryLocalServiceUtil.queryResultSet(queryStr, offset, limit);
    }


    public void run()
    {
        try
        {
            List<Object[]> extractedList = getExpireServicesList();
            logger.trace("extracted list for qualified records" + extractedList.size());
            for (Object[] objects : extractedList)
            {
                long userIndex = Long.parseLong(String.valueOf(objects[1]));
                long serviceTransactionIndex = Long.parseLong(String.valueOf(objects[0]));
                if (isTransactionNeedToExpire(serviceTransactionIndex))
                {
                    long startTime = System.currentTimeMillis();
                    callOperations(userIndex, serviceTransactionIndex);
                    long endTime = System.currentTimeMillis();
                    logger.debug("Processing time for each user " + (endTime - startTime) + " milliseconds.");
                }
                else
                {
                    logger.info("User already performed recharge operation " + serviceTransactionIndex);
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
        try
        {
            if (isServiceEligibleForPartialSuspension(serviceTransactionIndex))
            {
                logger.info("Initiating operation : " + PipelineOperationsConstants.SUSPENDSUBSCRIPTIONS);
                ctx.setOperationCode(PipelineOperationsConstants.SUSPENDSUBSCRIPTIONS);
                ctx.setValue("action", "Outgoing Barred");
                ctx.setValue("reason", "Automated suspension due to no-refill");
            }
            else
            {
                logger.info("Initiating operation : " + PipelineOperationsConstants.EXPIRESUBSCRIBERSERVICE);
                ctx.setOperationCode(PipelineOperationsConstants.EXPIRESUBSCRIBERSERVICE);
            }
            ctx.setValue("subscriberIndex", userIndex);
            ctx.setValue("userIndex", userIndex);
            ctx.setValue("subscriptionTag", this.subscriptionTagToPartialSuspend);
            ctx.setValue("serviceTransactionIndex", serviceTransactionIndex);
            DelegateResponse response = DelegateHandler.getInstance().process(ctx);
            logger.debug("response message : " + response.getStatusMessage());
        }
        catch (PortalException | SystemException e)
        {
            e.printStackTrace();
            logger.error("erorr in expireing during operations call " + e);
        }
    }


    private boolean isTransactionNeedToExpire(long serviceTransactionIndex) throws PortalException, SystemException
    {
        ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
        logger.debug("current end date " + serviceTransaction.getEndDate() + " and scheduler run on " + schedulerRunOn
                + " is transaction need expirations " + !serviceTransaction.getEndDate().after(schedulerRunOn));
        if (serviceTransaction.getEndDate().after(schedulerRunOn))
        {
            return false;
        }
        else
        {
            return true;
        }
    }


    // SER-7200 : As an operator I want the prepaid subscriber to have 'Partially Suspend'
    // and 'Suspend' Status
    private boolean isServiceEligibleForPartialSuspension(long serviceTransactionIndex) throws PortalException, SystemException
    {
        boolean isServiceEligibleForPartialSuspensionFlag = false;
        ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
        Services service = ServicesLocalServiceUtil.getServices((long) serviceTransaction.getServiceIndex());
        String subscriptionTypesForPartialSuspension = ConfUtil.getInstance().getKeyValue("Misc", "subscriptionTypesForPartialSuspension",
                "admin.conf");
        logger.debug("Subscription Type of Prepaid Subscriber service : " + service.getSubscriptionType());
        logger.info("subscriptionTypesForPartialSuspension : " + subscriptionTypesForPartialSuspension);
        if (!StringUtils.isEmpty(subscriptionTypesForPartialSuspension))
        {
            for (String partialSuspensionSubscriptionType : subscriptionTypesForPartialSuspension.split(StringPool.COMMA))
            {
                if (service.getSubscriptionType().equalsIgnoreCase(partialSuspensionSubscriptionType))
                {
                    this.subscriptionTagToPartialSuspend = service.getSubscriptionType();
                    isServiceEligibleForPartialSuspensionFlag = true;
                    logger.debug("Setting isServiceEligibleForPartialSuspensionFlag as true");
                    break;
                }
            }
        }
        return isServiceEligibleForPartialSuspensionFlag;
    }
}

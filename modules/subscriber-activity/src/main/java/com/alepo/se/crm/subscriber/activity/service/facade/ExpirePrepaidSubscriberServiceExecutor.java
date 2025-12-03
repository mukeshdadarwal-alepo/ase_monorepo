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
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;


/**
 * Executes the expiration process for prepaid subscriber services.
 *
 * This class is designed to be run as a task that identifies prepaid subscriber services
 * that need to be expired and carries out the necessary steps to expire them. It
 * implements Runnable to allow it to be executed by a thread or thread pool, providing
 * the ability to process the expirations asynchronously.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class ExpirePrepaidSubscriberServiceExecutor implements Runnable
{

    Date schedulerRunOn;
    String subscriptionTagToPartialSuspend;
    private Log logger = LogFactoryUtil.getLog(this.getClass());
    private int limit;
    private int offset;
    private String queryId;
    private long companyId;


    /**
     * Constructs an instance of ExpirePrepaidSubscriberServiceExecutor with specified
     * parameters. This constructor initializes the executor with the range of indexes to
     * process, the scheduled run date, and the query identifier for fetching services to
     * expire.
     *
     * @param startIndex The starting index of the range of services to be processed.
     * @param endIndex The ending index of the range of services to be processed.
     * @param schedulerRunOn The date and time when the scheduler is set to run.
     * @param queryId The identifier for the database query used to select services for
     *            expiration.
     *
     * @AIGeneratedComment.
     */
    public ExpirePrepaidSubscriberServiceExecutor(int startIndex, int endIndex, Date schedulerRunOn, String queryId, long companyId)
    {
        this.offset = startIndex;
        this.limit = endIndex;
        this.queryId = queryId;
        this.schedulerRunOn = schedulerRunOn;
        this.companyId = companyId;
    }


    /**
     * Retrieves a list of services that are candidates for expiration. This method
     * queries the system to find services based on certain criteria, such as end of
     * service period, and compiles them into a list for further processing.
     *
     * @return A list of service-related data objects that may include information like
     *         service IDs and transaction indices.
     * @throws SystemException if there is a system-level error during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private List<Object[]> getExpireServicesList() throws SystemException
    {
        String queryStr = SqlQueriesUtil.getInstance().getQuery(queryId);
        logger.trace("executing query to get qualified service transactions" + queryStr);
        return (List) CustomQueryLocalServiceUtil.queryResultSet(queryStr, offset, limit);
    }


    /**
     * The main execution method for the thread or runnable task. When an instance of this
     * class is used in a thread, this method is invoked to start the process of expiring
     * prepaid subscriber services. It orchestrates the flow of checking eligible
     * services, performing necessary operations, and handling expirations.
     *
     * @AIGeneratedComment.
     */
    public void run()
    {
        try
        {
            CompanyThreadLocal.setCompanyId(this.companyId);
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
            logger.error("erorr in expireing subscriber service " + e.getMessage());
        }
        finally
        {
            this.offset = 0;
            this.limit = 0;
            this.queryId = null;
            this.schedulerRunOn = null;
            this.companyId = 0;
            CompanyThreadLocal.setCompanyId(0L);
        }
    }


    /**
     * Executes operations associated with a user and service transaction. This method is
     * responsible for invoking the necessary business logic to process operations such as
     * service renewals, terminations, or other actions based on the transaction.
     *
     * @param userIndex The index of the user associated with the operations.
     * @param serviceTransactionIndex The index of the service transaction for which
     *            operations are called.
     *
     * @AIGeneratedComment.
     */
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
            logger.error("erorr in expireing during operations call " + e.getMessage());
        }
    }


    /**
     * Checks if a service transaction needs to be expired. This method evaluates the
     * service transaction's current state and determines if it meets the criteria for
     * expiration, such as end of validity period or other business rules.
     *
     * @param serviceTransactionIndex The index of the service transaction to check.
     * @return True if the transaction needs to expire, false otherwise.
     * @throws PortalException if there is an issue with portal data handling.
     * @throws SystemException if there is a system-level error.
     *
     * @AIGeneratedComment.
     */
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
    /**
     * Determines if a service is eligible for partial suspension based on the given
     * transaction index. This method checks specific conditions within the transaction
     * that may qualify the service for partial suspension rather than a full suspension.
     *
     * @param serviceTransactionIndex The index of the service transaction to evaluate.
     * @return True if the service is eligible for partial suspension, false otherwise.
     * @throws PortalException if there is an issue with portal data handling.
     * @throws SystemException if there is a system-level error.
     *
     * @AIGeneratedComment.
     */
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

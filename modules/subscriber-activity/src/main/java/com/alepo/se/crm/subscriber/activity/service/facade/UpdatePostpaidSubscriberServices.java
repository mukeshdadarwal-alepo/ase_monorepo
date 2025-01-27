package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;

import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


/**
 * Manages the update of postpaid subscriber services and implements the Runnable
 * interface for threaded execution.
 *
 * This class is responsible for updating the services of postpaid subscribers based on
 * specific business logic. It handles the initiation of processing threads and manages
 * the lifecycle of service updates.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class UpdatePostpaidSubscriberServices implements Runnable
{

    boolean isRateCutterRequest;
    private long userIndex;
    private long planIndex;
    private Log logger = LogFactoryUtil.getLog(this.getClass());
    private ExecutorService executor;
    private long companyId;


    /**
     * Constructs a new UpdatePostpaidSubscriberServices instance with the given
     * parameters to handle rate cutter requests.
     *
     * @param isRateCutterRequest A boolean flag indicating if the request is for a rate
     *            cutter service.
     * @param noOfthreads The number of threads to be used for processing.
     *
     * @AIGeneratedComment.
     */
    private UpdatePostpaidSubscriberServices(boolean isRateCutterRequest, int noOfthreads)
    {
        this.isRateCutterRequest = isRateCutterRequest;
        this.executor = Executors.newWorkStealingPool(noOfthreads);
        this.companyId = CompanyThreadLocal.getCompanyId();
    }


    /**
     * Constructs a new UpdatePostpaidSubscriberServices instance with specified user
     * index and plan index.
     *
     * @param userIndex The index of the user to be processed.
     * @param planIndex The index of the plan associated with the user.
     *
     * @AIGeneratedComment.
     */
    private UpdatePostpaidSubscriberServices(long userIndex, long planIndex, long companyId)
    {
        this.userIndex = userIndex;
        this.planIndex = planIndex;
        this.companyId = companyId;
    }


    /**
     * Provides a singleton instance of UpdatePostpaidSubscriberServices with the
     * specified parameters.
     *
     * @param isRateCutterRequest A boolean flag indicating if the request is for a rate
     *            cutter service.
     * @param noOfthreads The number of threads to be used for processing.
     * @return An instance of UpdatePostpaidSubscriberServices.
     *
     * @AIGeneratedComment.
     */
    public static UpdatePostpaidSubscriberServices getInstance(boolean isRateCutterRequest, int noOfthreads)
    {
        return new UpdatePostpaidSubscriberServices(isRateCutterRequest, noOfthreads);
    }


    /**
     * Initiates the processing of subscriber records that match the specified query
     * identifier.
     *
     * @param queryId The identifier of the query used to select the subscriber records
     *            for processing.
     *
     * @AIGeneratedComment.
     */
    public void processSubscriberRecords(String queryId)
    {
        List<Object[]> subscribersList = fetchSubscribersToProcess(queryId);
        logger.debug(" No of subscribers : " + subscribersList.size());
        subscribersList.parallelStream().forEach(perUserArray -> {
            long userIndex = Long.parseLong(String.valueOf(perUserArray[0]));
            long planIndex = Long.parseLong(String.valueOf(perUserArray[1]));
            this.executor.execute(new UpdatePostpaidSubscriberServices(userIndex, planIndex, CompanyThreadLocal.getCompanyId()));
        });
    }


    /**
     * Fetches a list of subscriber records that are queued for processing based on the
     * provided query identifier.
     *
     * @param queryId The identifier of the query used to select the subscriber records.
     * @return A list of Object arrays, where each array contains the data for a single
     *         subscriber record.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    private List<Object[]> fetchSubscribersToProcess(String queryId)
    {
        String subscribersToFetch = SqlQueriesUtil.getInstance().getQuery(queryId);
        logger.info("query to excecute " + subscribersToFetch);
        try
        {
            return (List) CustomQueryLocalServiceUtil.queryResultSet(subscribersToFetch, null, null, null, 999999999);
        }
        catch (Exception e)
        {
            logger.error("Error in fetching Transactions " + e.getMessage());
            return Collections.emptyList();
        }
    }


    /**
     * The entry point for the thread execution that triggers the processing of subscriber
     * records.
     *
     * This method is called when the thread is started and will process all subscriber
     * records queued for updates.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        try
        {
            CompanyThreadLocal.setCompanyId(this.companyId);
            logger.debug("Processing user with userIndex, planindex:" + this.userIndex + ", " + this.planIndex);
            List<ServicesTransactions> servicesTxnsList = getTransactions();
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(this.userIndex);
            SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(this.userIndex);
            servicesTxnsList.parallelStream().forEach(servicesTxn -> {
                processEachtransaction(servicesTxn, subscriber, subscriberDetail);
            });
        }
        catch (PortalException | SystemException e)
        {
            logger.debug(e.getMessage());
        }
    }


    /**
     * Processes an individual service transaction for a given subscriber and their
     * details.
     *
     * @param servicesTxn The service transaction to be processed.
     * @param subscriber The subscriber associated with the transaction.
     * @param subscriberDetail Detailed information about the subscriber.
     *
     * @AIGeneratedComment.
     */
    private void processEachtransaction(ServicesTransactions servicesTxn, Subscriber subscriber, SubscriberDetail subscriberDetail)
    {
        try
        {
            DelegateContext ctx = new DelegateContext();
            ctx.setOperationCode("updatePostpaidService");
            ctx.setValue(Subscriber.class.getName(), subscriber);
            ctx.setValue(SubscriberDetail.class.getName(), subscriberDetail);
            ctx.setValue("servicesTxn", servicesTxn);
            DelegateHandler.getInstance().process(ctx);
        }
        catch (Exception e)
        {
            logger.debug(e.getMessage());
        }
    }


    /**
     * Retrieves a list of service transactions that need to be processed.
     *
     * @return A List of ServicesTransactions objects representing the transactions to be
     *         processed.
     *
     * @AIGeneratedComment.
     */
    private List<ServicesTransactions> getTransactions()
    {
        String[] serviceStates = ConfUtil.get("statesEligibleForRenewal", "0,7,8,6").split(StringPool.COMMA);
        Integer[] servicesStatesInt = toIntegerArray(serviceStates);
        DynamicQuery queryForTransactions = ServicesTransactionsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("userIndex").eq(this.userIndex)).add(PropertyFactoryUtil.forName("planIndex").eq(this.planIndex))
                .add(PropertyFactoryUtil.forName("state").in(servicesStatesInt)).add(RestrictionsFactoryUtil
                        .or(PropertyFactoryUtil.forName("endDate").ge(new Date()), PropertyFactoryUtil.forName("endDate").isNull()))
                .add(PropertyFactoryUtil.forName("billingActionCode").eq(1));
        List activeRenewedServiceTxnList;
        try
        {
            activeRenewedServiceTxnList = ServicesTransactionsLocalServiceUtil.dynamicQuery(queryForTransactions);
            logger.debug("activeRenewedServiceTxnList:" + activeRenewedServiceTxnList.size());
        }
        catch (SystemException e)
        {
            return new ArrayList<ServicesTransactions>();
        }
        return (List<ServicesTransactions>) activeRenewedServiceTxnList;
    }


    /**
     * Converts an array of string representations of integers into an array of Integer
     * objects.
     *
     * @param serviceStates The array of strings to be converted.
     * @return An array of Integer objects parsed from the strings. If a string cannot be
     *         parsed, it will be set as null in the resulting array.
     *
     * @AIGeneratedComment.
     */
    private Integer[] toIntegerArray(String[] serviceStates)
    {
        Integer[] arr = new Integer[serviceStates.length];
        for (int i = 0; i < serviceStates.length; i++)
        {
            arr[i] = Integer.parseInt(serviceStates[i]);
        }
        return arr;
    }
}

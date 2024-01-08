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
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


/**
 * @author hussain.rana
 *
 */
public final class UpdatePostpaidSubscriberServices implements Runnable
{

    boolean isRateCutterRequest;
    private long userIndex;
    private long planIndex;
    private Log logger = LogFactoryUtil.getLog(this.getClass());
    private ExecutorService executor;


    /**
     * constructor to initialize update serviceTxns records request
     * 
     * @param isRateCutterRequest
     * @param noOfthreads
     */
    private UpdatePostpaidSubscriberServices(boolean isRateCutterRequest, int noOfthreads)
    {
        this.isRateCutterRequest = isRateCutterRequest;
        this.executor = Executors.newWorkStealingPool(noOfthreads);
    }


    /**
     * constructor specific to multithreading
     * 
     * @param userIndex
     * @param planIndex
     */
    private UpdatePostpaidSubscriberServices(long userIndex, long planIndex)
    {
        this.userIndex = userIndex;
        this.planIndex = planIndex;
    }


    public static UpdatePostpaidSubscriberServices getInstance(boolean isRateCutterRequest, int noOfthreads)
    {
        return new UpdatePostpaidSubscriberServices(isRateCutterRequest, noOfthreads);
    }


    /**
     * fetch postpaid subscribers and process each
     * 
     * @param queryId
     */
    public void processSubscriberRecords(String queryId)
    {
        List<Object[]> subscribersList = fetchSubscribersToProcess(queryId);
        logger.debug(" No of subscribers : " + subscribersList.size());
        subscribersList.parallelStream().forEach(perUserArray -> {
            long userIndex = Long.parseLong(String.valueOf(perUserArray[0]));
            long planIndex = Long.parseLong(String.valueOf(perUserArray[1]));
            this.executor.execute(new UpdatePostpaidSubscriberServices(userIndex, planIndex));
        });
    }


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


    @Override
    public void run()
    {
        try
        {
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
     * update the serviceTxn/update priorityToken for rateCutter Service and trigger provisioning
     * 
     * @param servicesTxn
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


    private List<ServicesTransactions> getTransactions()
    {
        String[] serviceStates = ConfUtil.get("statesEligibleForRenewal", "0,7,8,6").split(StringPool.COMMA);
        Integer[] servicesStatesInt = toIntegerArray(serviceStates);
        DynamicQuery queryForTransactions = DynamicQueryFactoryUtil.forClass(ServicesTransactions.class)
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

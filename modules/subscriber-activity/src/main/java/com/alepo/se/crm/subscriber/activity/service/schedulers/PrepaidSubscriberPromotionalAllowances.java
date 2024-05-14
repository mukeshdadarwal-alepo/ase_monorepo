package com.alepo.se.crm.subscriber.activity.service.schedulers;

import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;


/**
 * @author hussain.rana
 * 
 *         fetches promotional services on the basis of promotional tokens and provides
 *         monthly or daily allowances
 */
public final class PrepaidSubscriberPromotionalAllowances
{

    // class memory resources
    private static Log logger = LogFactoryUtil.getLog(PrepaidSubscriberPromotionalAllowances.class);
    private static String usersQuery = "select us.userIndex , opt.SERVICEOPTIONNAME , txn.STARTDATE from users us join servicestransactions txn on txn.USERINDEX=us.userIndex join serviceoptions opt on opt.SERVICEOPTIONINDEX=txn.SERVICEOPTIONINDEX where us.AccountStatus not in (5,10,11) and txn.STATE = 0 and date(us.EXPIRYDATE) > date(now()) and opt.SERVICEOPTIONNAME in (";
    private static String instancesQuery = "select instance.BANKINSTANCEINDEX , bkt.BANKNAME , instance.VALIDITYDATE , instance.balance ,instance.STARTDATE from bankinstances instance join banktypes bkt on bkt.BANKTYPEINDEX=instance.BANKTYPEINDEX where instance.ISUNLIMITEDBANK=0 and date(now()) >= date(instance.VALIDITYDATE) and instance.CRMSYSTEMID=";
    private static String usersCountQuery = "select count(*) from users us join servicestransactions txn on txn.USERINDEX=us.userIndex join serviceoptions opt on opt.SERVICEOPTIONINDEX=txn.SERVICEOPTIONINDEX where us.AccountStatus not in (5,10,11) and txn.STATE = 0 and date(us.EXPIRYDATE) > date(now()) and opt.SERVICEOPTIONNAME in (";
    private static OperationsEvent event;
    // object specific resources
    private final AtomicInteger integer = new AtomicInteger(1);
    private ExecutorService executor;
    private Map<String, JSONArray> serviceOptNameAndBanksMap;
    private String promotionalServiceOpts;
    private int batchSize;
    static
    {
        try
        {
            event = OperationsEventLocalServiceUtil.getOperationsEvent("promotionalBenefits");
        }
        catch (NoSuchOperationsEventException | SystemException e)
        {
            event = null;
        }
    }


    /**
     * @param threadCount
     * @return
     */
    public static PrepaidSubscriberPromotionalAllowances getInstance(int threadCount, int batchSize)
    {
        return new PrepaidSubscriberPromotionalAllowances(threadCount, batchSize);
    }


    /**
     * @param threadCount
     * 
     *            constructor to initialize multithreading setup
     */
    private PrepaidSubscriberPromotionalAllowances(int threadCount, int batchSize)
    {
        this.serviceOptNameAndBanksMap = new HashMap<String, JSONArray>();
        this.batchSize = batchSize;
        fetchPromotionalOffers();
        this.executor = Executors.newFixedThreadPool(threadCount, thread -> new Thread(thread,
                Thread.currentThread().getName() + "-PrepaidSubscriberPromotionalAllowances-Thread-" + integer.getAndIncrement()));
    }


    /**
     * fetch promotions configured in system parameters and parse it
     */
    private void fetchPromotionalOffers()
    {
        try
        {
            Map<String, String> promotionalTokens = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "PromotionalOffersConfig");
            logger.debug("configured promotional tokens :" + promotionalTokens);
            StringBuilder serviceOpts = new StringBuilder();
            promotionalTokens.forEach((key, value) -> {
                try
                {
                    JSONObject promotionGroup = new JSONObject(String.valueOf(value));
                    serviceOpts.append(StringPool.COMMA);
                    serviceOpts.append(StringPool.APOSTROPHE);
                    serviceOpts.append(promotionGroup.get("serviceOptionName"));
                    serviceOpts.append(StringPool.APOSTROPHE);
                    serviceOptNameAndBanksMap.put(promotionGroup.getString("serviceOptionName").trim(), promotionGroup.getJSONArray("banks"));
                }
                catch (JSONException e)
                {
                    logger.trace(e.getMessage());
                }
            });
            this.promotionalServiceOpts = serviceOpts.toString().replaceFirst(StringPool.COMMA, StringPool.BLANK);
            logger.debug("promotionalServiceOpts :" + this.promotionalServiceOpts);
        }
        catch (Exception e)
        {
            logger.trace(e.getCause());
        }
    }


    /**
     * entry point : method to provide allowances
     */
    public void provideAllowances()
    {
        int usersCount = fetchUsersToProcessCount();
        logger.debug("usersToProcess :" + usersCount);
        for (int startLimit = 0; startLimit < usersCount; startLimit += batchSize)
        {
            List<Object> usersList = fetchUsersToProcess(startLimit, batchSize);
            for (Object user : usersList)
            {
                this.executor.execute(new PromotionalAllowancesExecutor(instancesQuery, event, user, serviceOptNameAndBanksMap));
            }
        }
        this.executor.shutdown();
        try
        {
            this.executor.awaitTermination(Integer.MAX_VALUE, TimeUnit.SECONDS);
        }
        catch (InterruptedException e)
        {
            logger.trace(e.getMessage());
        }
    }


    private int fetchUsersToProcessCount()
    {
        try
        {
            String queryToExecute = usersCountQuery + promotionalServiceOpts + " )";
            logger.debug("Query To Execute : " + queryToExecute);
            List<Object> count = CustomQueryLocalServiceUtil.queryResultSet(queryToExecute, 1);
            return count.isEmpty() ? 0 : GetterUtil.getInteger(String.valueOf(count));
        }
        catch (SystemException e)
        {
            logger.trace(e.getMessage());
            return 0;
        }
    }


    /**
     * fetches eligible users
     * 
     * @return
     */
    private List<Object> fetchUsersToProcess(int startLimit, int batchSize)
    {
        try
        {
            logger.debug("startLimit:" + startLimit + "batchSize:" + batchSize);
            String queryToExecute = usersQuery + promotionalServiceOpts + " )";
            logger.debug("Query To Execute : " + queryToExecute);
            return (List) CustomQueryLocalServiceUtil.queryResultSet(queryToExecute, startLimit, batchSize);
        }
        catch (SystemException e)
        {
            logger.trace(e.getMessage());
            return (List<Object>) Collections.EMPTY_LIST;
        }
    }
}

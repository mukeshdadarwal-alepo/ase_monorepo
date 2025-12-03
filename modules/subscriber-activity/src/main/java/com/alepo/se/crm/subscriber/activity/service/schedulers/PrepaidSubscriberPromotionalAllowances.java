package com.alepo.se.crm.subscriber.activity.service.schedulers;

import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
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
 * Manages the distribution of promotional allowances to prepaid subscribers. This class
 * encapsulates the logic for identifying eligible users and applying offers.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class PrepaidSubscriberPromotionalAllowances
{

    // class memory resources
    private static Log logger = LogFactoryUtil.getLog(PrepaidSubscriberPromotionalAllowances.class);
    private static String usersQuery = "select us.userIndex, opt.SERVICEOPTIONNAME, txn.STARTDATE from users us join servicestransactions txn on txn.USERINDEX=us.userIndex join serviceoptions opt on opt.SERVICEOPTIONINDEX=txn.SERVICEOPTIONINDEX where us.companyId = ${CompanyId} and txn.companyId = ${CompanyId} and opt.companyId = ${CompanyId} and us.AccountStatus not in (5,10,11) and txn.STATE = 0 and date(us.EXPIRYDATE) > date(now()) and opt.SERVICEOPTIONNAME in (";
    private static String instancesQuery = "select instance.BANKINSTANCEINDEX, bkt.BANKNAME, instance.VALIDITYDATE, instance.balance, instance.STARTDATE from bankinstances instance join banktypes bkt on bkt.BANKTYPEINDEX=instance.BANKTYPEINDEX where instance.companyId = ${CompanyId} and bkt.companyId = ${CompanyId} and instance.ISUNLIMITEDBANK=0 and date(now()) >= date(instance.VALIDITYDATE) and instance.CRMSYSTEMID=";
    private static String usersCountQuery = "select count(*) from users us join servicestransactions txn on txn.USERINDEX=us.userIndex join serviceoptions opt on opt.SERVICEOPTIONINDEX=txn.SERVICEOPTIONINDEX where us.companyId = ${CompanyId} and txn.companyId = ${CompanyId} and opt.companyId = ${CompanyId} and us.AccountStatus not in (5,10,11) and txn.STATE = 0 and date(us.EXPIRYDATE) > date(now()) and opt.SERVICEOPTIONNAME in (";
    private static OperationsEvent event;
    /**
     * An AtomicInteger used for maintaining a thread-safe incremental count. This may be
     * used for generating unique identifiers or counting processed users.
     *
     * @AIGeneratedComment.
     */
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
     * Provides a singleton instance of PrepaidSubscriberPromotionalAllowances with the
     * given thread count and batch size. This method ensures that only one instance is
     * used throughout the application.
     *
     * @param threadCount The number of threads to be used for processing.
     * @param batchSize The size of the batch to process users in parallel.
     * @return The singleton instance of PrepaidSubscriberPromotionalAllowances.
     *
     * @AIGeneratedComment.
     */
    public static PrepaidSubscriberPromotionalAllowances getInstance(int threadCount, int batchSize)
    {
        return new PrepaidSubscriberPromotionalAllowances(threadCount, batchSize);
    }


    /**
     * Constructs an instance of PrepaidSubscriberPromotionalAllowances with the specified
     * thread count and batch size. This constructor initializes the instance with
     * configuration for parallel processing of users.
     *
     * @param threadCount The number of threads to be used for processing users.
     * @param batchSize The number of users each thread will process in a single batch.
     *
     * @AIGeneratedComment.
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
     * Fetches the list of promotional offers currently available. This method is
     * responsible for retrieving offer details that will be applied to eligible users.
     *
     * @AIGeneratedComment.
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
     * Initiates the process of providing promotional allowances to eligible prepaid
     * subscribers. This method orchestrates the fetching, processing, and updating of
     * user allowances.
     *
     * @AIGeneratedComment.
     */
    public void provideAllowances()
    {
        // Early exit if no promotional service options are configured
        if (promotionalServiceOpts == null || promotionalServiceOpts.trim().isEmpty())
        {
            logger.info("No promotional service options configured. Skipping promotional allowances processing.");
            return;
        }
        
        UserThreadObject userThreadObject = UserObjectThreadLocal.getObject();
        int usersCount = fetchUsersToProcessCount();
        logger.debug("usersToProcess :" + usersCount);
        for (int startLimit = 0; startLimit < usersCount; startLimit += batchSize)
        {
            List<Object> usersList = fetchUsersToProcess(startLimit, batchSize);
            long companyId = CompanyThreadLocal.getCompanyId();
            for (Object user : usersList)
            {
                this.executor.execute(
                        new PromotionalAllowancesExecutor(instancesQuery, event, user, serviceOptNameAndBanksMap, userThreadObject, companyId));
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


    /**
     * Counts the total number of users eligible for processing promotional offers. This
     * method is typically called before batch processing to determine the total workload.
     *
     * @return The total count of users to process.
     *
     * @AIGeneratedComment.
     */
    private int fetchUsersToProcessCount()
    {
        try
        {
            // Check if there are any promotional service options configured
            if (promotionalServiceOpts == null || promotionalServiceOpts.trim().isEmpty())
            {
                logger.debug("No promotional service options configured. Skipping user count query.");
                return 0;
            }
            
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
     * Retrieves a batch of users to process based on the specified start limit and batch
     * size. This method is used to paginate through users in the system for processing
     * promotional offers.
     *
     * @param startLimit The starting index from which to fetch users.
     * @param batchSize The number of users to fetch in this batch.
     * @return A list of user objects within the specified range.
     *
     * @AIGeneratedComment.
     */
    private List<Object> fetchUsersToProcess(int startLimit, int batchSize)
    {
        try
        {
            // Check if there are any promotional service options configured
            if (promotionalServiceOpts == null || promotionalServiceOpts.trim().isEmpty())
            {
                logger.debug("No promotional service options configured. Skipping users query.");
                return Collections.emptyList();
            }
            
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

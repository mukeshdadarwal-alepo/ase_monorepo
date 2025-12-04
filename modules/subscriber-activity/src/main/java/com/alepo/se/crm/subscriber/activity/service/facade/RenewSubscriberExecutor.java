package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.utils.DateUtil;
import com.alepo.se.crm.pc.model.RolloverPolicies;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.processor.utils.RolloverPolicyUtility;
import com.alepo.se.crm.subscriber.model.RewardPointsStatement;
import com.alepo.se.crm.subscriber.model.SubscriberRewardPoint;
import com.alepo.se.crm.subscriber.model.SubscriberRewardPointHistory;
import com.alepo.se.crm.subscriber.service.RewardPointsStatementLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberRewardPointHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberRewardPointLocalServiceUtil;
import com.alepo.se.taglib.util.LiferayExtensionHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Callable;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;


/**
 * The RenewSubscriberExecutor class is responsible for executing subscriber renewal
 * logic.
 *
 * It implements the Callable interface and is designed to handle the process of renewing
 * subscribers' services asynchronously. The class takes various parameters to manage
 * billing and renewal cycles.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class RenewSubscriberExecutor implements Callable<List<String>>
{

    String billingDate;
    String renewQuery;
    Long userIndex;
    boolean isBillInAdvance;
    Long billingIndex;
    int cycleDuration;
    int cyclesBeforeInvoicing;
    boolean billOnAnniversary;
    int cycleDate;
    DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private long companyId;
    private Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Constructs a new RenewSubscriberExecutor with the provided parameters.
     *
     * @param renewQuery The query to execute for renewing the subscriber.
     * @param userIndex The index of the user to be renewed.
     * @param billingIndex The index of the billing information.
     * @param isBillInAdvance A boolean indicating if billing should occur in advance.
     * @param cycleDuration The duration of the billing cycle in days.
     * @param cyclesBeforeInvoicing The number of cycles before an invoice is generated.
     * @param billOnAnniversary A boolean indicating if the billing should occur on the
     *            anniversary date.
     * @param cycleDate The day of the month on which the billing cycle occurs.
     * @param billingDate The date when the billing should occur.
     *
     * @AIGeneratedComment.
     */
    public RenewSubscriberExecutor(String renewQuery, long userIndex, long billingIndex, boolean isBillInAdvance, int cycleDuration,
            int cyclesBeforeInvoicing, boolean billOnAnniversary, int cycleDate, String billingDate, long companyId)
    {
        this.renewQuery = renewQuery;
        this.userIndex = userIndex;
        this.isBillInAdvance = isBillInAdvance;
        this.billingDate = billingDate;
        this.billingIndex = billingIndex;
        this.cycleDuration = cycleDuration;
        this.cyclesBeforeInvoicing = cyclesBeforeInvoicing;
        this.billOnAnniversary = billOnAnniversary;
        this.cycleDate = cycleDate;
        this.companyId = companyId;
    }


    /**
     * Executes the callable task and returns a list of results.
     *
     * @return A list of strings representing the results of the callable task.
     * @throws Exception if there is an error during the execution of the task.
     *
     * @AIGeneratedComment.
     */
    @Override
    public List<String> call() throws Exception
    {
        CompanyThreadLocal.setCompanyId(this.companyId);
        long startTime = System.currentTimeMillis();
        List<String> statments = new ArrayList<String>();
        List<Object[]> transactionList = getTransactions();
        logger.debug("Fetched user bank " + transactionList.size());
        List<Long> serviceOptionsList = new ArrayList<>();
        List<Object> carryRewardPoint = new ArrayList<>();
        String queryForCarryRewardPoint = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_ACTIVITY.REWARD_POINTS.SELECT_SUM_TRANSACTION_VALUE");
        queryForCarryRewardPoint = queryForCarryRewardPoint.replace("${BILLING_DATE}", "'" + billingDate + "'");
        queryForCarryRewardPoint = queryForCarryRewardPoint.replace("${USER_INDEX}", String.valueOf(userIndex));
        logger.info("query to excecute :" + queryForCarryRewardPoint);
        carryRewardPoint = CustomQueryLocalServiceUtil.queryResultSet(queryForCarryRewardPoint, 0, 1);
        Long rewardPointsCarry = CollectionUtils.isNotEmpty(carryRewardPoint)
                ? Long.parseLong((String.valueOf(carryRewardPoint.get(0) != null ? carryRewardPoint.get(0) : "0")))
                : 0l;
        logger.info("Carry reward points on renewal : " + rewardPointsCarry);
        for (Object[] transaction : transactionList)
        {
            logger.debug("Details fetch for renew banks " + Arrays.toString(transaction));
            Integer expiresAfterCycles = Integer.parseInt(transaction[5].toString());
            Integer serviceCycleCount = Integer.parseInt(transaction[4].toString());
            Integer renewalOptions = Integer.parseInt(transaction[6].toString());
            boolean autoRenew = "1".equals(String.valueOf(transaction[7])) ? true : false;
            logger.debug("Is auto renew options " + autoRenew);
            boolean isUpdatingBank = isRenewSubscriberBank(expiresAfterCycles, serviceCycleCount, renewalOptions, String.valueOf(transaction[0]));
            logger.debug("Is updating banks " + isUpdatingBank);
            if (isUpdatingBank)
            {
                double rollOveredBalance = 0;
                Date endDate = BillingPolicyLocalServiceUtil.getEndDateOfRenewOption(cycleDuration, cyclesBeforeInvoicing, isUpdatingBank, cycleDate,
                        autoRenew, Integer.parseInt(String.valueOf(transaction[8])), null, dateFormat.parse(billingDate));
                logger.debug("Calculated bank end date " + endDate);
                if (autoRenew)
                {
                    rollOveredBalance = getRollOveredBanks(Long.parseLong(String.valueOf(transaction[0])),
                            Double.valueOf(String.valueOf(transaction[10])), Long.parseLong(String.valueOf(transaction[1])),
                            Long.parseLong(String.valueOf(transaction[12])), String.valueOf(transaction[13]), endDate);
                    logger.debug("RollOvered balance " + rollOveredBalance);
                    logger.info("Reward Points On auto Renew");
                    ServiceOptions serviceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(Long.parseLong(String.valueOf(transaction[1])));
                    if (serviceOptions.getRewardPointsOnRenewal() > 0 && !serviceOptionsList.contains(Long.parseLong(String.valueOf(transaction[1]))))
                    {
                        try
                        {
                            SubscriberRewardPointHistory subscriberRewardPointHistory = SubscriberRewardPointHistoryLocalServiceUtil
                                    .createSubscriberRewardPointHistory(
                                            CounterLocalServiceUtil.increment(SubscriberRewardPointHistory.class.getName()));
                            subscriberRewardPointHistory.setUserIndex(Long.parseLong(String.valueOf(transaction[3])));
                            subscriberRewardPointHistory.setServiceOptionIndex(Long.parseLong(String.valueOf(transaction[1])));
                            subscriberRewardPointHistory.setRewardPoints(serviceOptions.getRewardPointsOnRenewal());
                            subscriberRewardPointHistory.setOperationCode("RenewServiceBank");
                            SubscriberRewardPointHistoryLocalServiceUtil.addSubscriberRewardPointHistory(subscriberRewardPointHistory);
                            List<Object> rewardPointIndexList = new ArrayList<>();
                            String queryForRewardPointIndex = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_ACTIVITY.REWARD_POINTS.SELECT_REWARD_POINT_INDEX");
                            queryForRewardPointIndex = queryForRewardPointIndex.replace("${USER_INDEX}", String.valueOf(transaction[3]));
                            rewardPointIndexList = CustomQueryLocalServiceUtil.queryResultSet(queryForRewardPointIndex, 0, 1);
                            Long rewardPointIndex = CollectionUtils.isNotEmpty(rewardPointIndexList)
                                    ? Long.parseLong((String.valueOf(rewardPointIndexList.get(0) != null ? rewardPointIndexList.get(0) : "0")))
                                    : 0l;
                            if (rewardPointIndex > 0l)
                            {
                                SubscriberRewardPoint subscriberRewardPoint = SubscriberRewardPointLocalServiceUtil
                                        .getSubscriberRewardPoint(rewardPointIndex);
                                subscriberRewardPoint.setRewardPoint(rewardPointsCarry + serviceOptions.getRewardPointsOnRenewal());
                                rewardPointsCarry += serviceOptions.getRewardPointsOnRenewal();
                                subscriberRewardPoint.setEarnedDate(new Date());
                                subscriberRewardPoint.setExpiryDate(DateUtil.calculateRewordPointExpireDate(new Date()));
                                SubscriberRewardPointLocalServiceUtil.updateSubscriberRewardPoint(subscriberRewardPoint);
                            }
                            else
                            {
                                SubscriberRewardPoint subscriberRewardPoint = SubscriberRewardPointLocalServiceUtil
                                        .createSubscriberRewardPoint(CounterLocalServiceUtil.increment(SubscriberRewardPoint.class.getName()));
                                subscriberRewardPoint.setSubscriberIndex(Long.parseLong(String.valueOf(transaction[3])));
                                subscriberRewardPoint.setRewardPoint(serviceOptions.getRewardPointsOnRenewal());
                                rewardPointsCarry += serviceOptions.getRewardPointsOnRenewal();
                                subscriberRewardPoint.setEarnedDate(new Date());
                                subscriberRewardPoint.setExpiryDate(DateUtil.calculateRewordPointExpireDate(new Date()));
                                SubscriberRewardPointLocalServiceUtil.addSubscriberRewardPoint(subscriberRewardPoint);
                            }
                            RewardPointsStatement rewardPointsStatement = RewardPointsStatementLocalServiceUtil
                                    .createRewardPointsStatement(CounterLocalServiceUtil.increment(RewardPointsStatement.class.getName()));
                            Long operationEventIndex = fetchOperationEventIndex("RenewServiceBank");
                            rewardPointsStatement.setSubscriberIndex(Long.parseLong(String.valueOf(transaction[3])));
                            rewardPointsStatement.setTransactionValue(serviceOptions.getRewardPointsOnRenewal());
                            rewardPointsStatement.setTransactionType("Earned");
                            rewardPointsStatement.setOperationsEventIndex(operationEventIndex);
                            rewardPointsStatement.setTransactionDate(new Date());
                            rewardPointsStatement.setExpiryDate(DateUtil.calculateRewordPointExpireDate(new Date()));
                            rewardPointsStatement.setPerformedBy(LiferayExtensionHelper.getLoggedInUserScreenName());
                            rewardPointsStatement.setComments("Reward points accural");
                            rewardPointsStatement.setPaymentNumber(0l);
                            RewardPointsStatementLocalServiceUtil.addRewardPointsStatement(rewardPointsStatement);
                        }
                        catch (Exception e)
                        {
                            logger.error("Error in reward point accural " + e.getMessage());
                        }
                    }
                    if (!serviceOptionsList.contains(Long.parseLong(String.valueOf(transaction[1]))))
                    {
                        serviceOptionsList.add(Long.parseLong(String.valueOf(transaction[1])));
                    }
                }
                double balance = Double.valueOf(String.valueOf(transaction[11]));
                String bankStatement = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_ACTIVITY.BANK_INSTANCES.UPDATE_RENEWAL");
                bankStatement = bankStatement.replace("${VALIDITY_DATE}", "'" + dateFormat.format(endDate) + "'");
                bankStatement = bankStatement.replace("${PREVIOUS_BALANCE}", String.valueOf(transaction[10]));
                bankStatement = bankStatement.replace("${BALANCE}", String.valueOf(balance + rollOveredBalance));
                bankStatement = bankStatement.replace("${BANK_INSTANCE_INDEX}", String.valueOf(transaction[9]));
                statments.add(bankStatement);
            }
        }
        long endTime = System.currentTimeMillis();
        logger.debug("Prcessing time for each user " + (endTime - startTime) + " milliseconds");
        return statments;
    }


    /**
     * Calculates the rolled-over balance for a subscriber's bank.
     *
     * @param serviceTransactionIndex The index of the service transaction.
     * @param balance The current balance of the bank.
     * @param serviceOptionIndex The index of the service option.
     * @param bankTypeIndex The index of the bank type.
     * @param creditLimitTokenLabel The label of the credit limit token.
     * @param calculatedEndDate The end date used for the rollover calculation.
     * @return The rolled-over balance amount.
     * @throws Exception if there is an error during the calculation process.
     *
     * @AIGeneratedComment.
     */
    public double getRollOveredBanks(long serviceTransactionIndex, double balance, long serviceOptionIndex, long bankTypeIndex,
            String creditLimitTokenLabel, Date calculatedEndDate) throws Exception
    {
        double rollOveredBalance = 0;
        if (StringUtils.isNotBlank(creditLimitTokenLabel) && creditLimitTokenLabel.equalsIgnoreCase("UBP"))
        {
            if (balance < 0.0D)
            {
                logger.info("hence the balance is negative so re-setting it to 0");
                return rollOveredBalance;
            }
            rollOveredBalance = balance;
        }
        else
        {
            RolloverPolicies policy = RolloverPolicyUtility.getInstance().fetchRolloverPolicy(serviceOptionIndex, bankTypeIndex);
            if (policy != null)
            {
                policy.setValidFor(calculateRolloverValidity(policy));
                logger.debug("policy:" + policy);
                logger.debug("old balance:" + balance);
                if (policy.getCarryForwardRolloverAmountInto() == 0)
                {
                    return RolloverPolicyUtility.getInstance().calculateRolloverBalance(policy, balance);
                }
                RolloverPolicyUtility.getInstance().rolloverToAnotherBank(policy, serviceTransactionIndex, this.userIndex, balance,
                        serviceOptionIndex, calculatedEndDate);
            }
        }
        return rollOveredBalance;
    }


    /**
     * Calculates the validity period for rollover based on the given rollover policy.
     *
     * @param policy The rollover policy to use for the calculation.
     * @return The calculated rollover validity period in milliseconds.
     *
     * @AIGeneratedComment.
     */
    private long calculateRolloverValidity(RolloverPolicies policy)
    {
        long currentTimeTotalSeconds = new Date().getTime() / 1000;
        try
        {
            long billingDateInSeconds = dateFormat.parse(billingDate).getTime() / 1000;
            return Math.abs(billingDateInSeconds - currentTimeTotalSeconds) + policy.getValidFor();
        }
        catch (ParseException e)
        {
        }
        return policy.getValidFor();
    }


    /**
     * Determines if a subscriber's bank is eligible for renewal based on the provided
     * parameters.
     *
     * @param expiresAfterCycles The number of cycles after which the bank expires.
     * @param serviceCycleCount The current count of service cycles for the subscriber.
     * @param renewalOptions The renewal options set for the subscriber.
     * @param transactionIndex The index identifying the specific transaction.
     * @return True if the subscriber bank is eligible for renewal, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isRenewSubscriberBank(Integer expiresAfterCycles, Integer serviceCycleCount, Integer renewalOptions, String transactionIndex)
    {
        Integer serviceCycle = serviceCycleCount;
        if (renewalOptions == 3)
        {
            if (isBillInAdvance)
                serviceCycle = serviceCycle - 1;
            if (expiresAfterCycles == 0)
            {
                return true;
            }
            else if (expiresAfterCycles != (serviceCycle + 1))
            {
                return true;
            }
            else
            {
                logger.info("Service Expire After cycles :" + expiresAfterCycles + " Service already renew ::" + (serviceCycle + 1)
                        + " so skiping renew ::" + (expiresAfterCycles == (serviceCycle + 1)) + " Service Transactions needed to be expire: "
                        + transactionIndex);
                return false;
            }
        }
        else
        {
            return true;
        }
    }


    /**
     * Retrieves a list of transaction objects.
     *
     * @return A list of Object arrays where each array represents a transaction's
     *         properties.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<Object[]> getTransactions()
    {
        try
        {
            renewQuery = renewQuery + " AND SERVICESTRANSACTIONS.USERINDEX=" + userIndex + " AND SERVICESTRANSACTIONS.EndDate = STR_TO_DATE('"
                    + billingDate + "','%Y-%m-%d %H:%i:%s')" + " GROUP BY BANKINSTANCES.BANKINSTANCEINDEX";
            logger.debug("query to excecute " + renewQuery);
            return (List) CustomQueryLocalServiceUtil.queryResultSet(renewQuery, null, null, null, 9999999);
        }
        catch (SystemException e)
        {
            logger.error("Error in fetching Transactions " + e.getMessage());
            return Collections.emptyList();
        }
    }


    /**
     * Retrieves the operation event index for a given command name from the operation
     * event table.
     *
     * This method queries the database to fetch the corresponding operation event index
     * for the specified command name. It handles the database query and performs
     * necessary error checking and logging.
     *
     * @param commandName The command name to look up (e.g., "RenewServiceBank")
     * @return The operation event index if found, 0L otherwise
     *
     * @AIGeneratedComment.
     */
    private Long fetchOperationEventIndex(String commandName)
    {
        if (StringUtils.isBlank(commandName))
        {
            logger.warn("Command name cannot be null or empty");
            return 0L;
        }
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_ACTIVITY.OPERATIONS_EVENT.SELECT_BY_COMMAND");
            query = query.replace("${COMMAND_NAME}", "'" + commandName + "'");
            List<Object> result = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null);
            if (CollectionUtils.isNotEmpty(result) && result.get(0) != null)
            {
                return Long.parseLong(String.valueOf(result.get(0)));
            }
            logger.warn("Operation event index not found for command name: " + commandName);
            return 0L;
        }
        catch (SystemException e)
        {
            logger.error("Error fetching operation event index for command name " + commandName + ": " + e.getMessage());
            return 0L;
        }
    }
}

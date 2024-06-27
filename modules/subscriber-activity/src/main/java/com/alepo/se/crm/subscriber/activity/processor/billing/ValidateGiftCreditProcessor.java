package com.alepo.se.crm.subscriber.activity.processor.billing;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.pc.model.CreditTransferLimits;
import com.alepo.se.crm.pc.model.CreditTransferPolicy;
import com.alepo.se.crm.pc.service.CreditTransferLimitsLocalServiceUtil;
import com.alepo.se.crm.pc.service.CreditTransferPolicyLocalServiceUtil;
import com.alepo.se.crm.rc.constants.BankCategory;
import com.alepo.se.crm.rc.exception.NoSuchBankTypesException;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.CreditTransferHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.SimpleDateFormat;
import java.time.LocalDate;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The ValidateGiftCreditProcessor class extends ValidateSubscriberBalanceProcessor to
 * provide specialized handling of gift credit validations within the system. It is
 * responsible for ensuring that gift credit transactions are valid and conform to
 * predefined rules and conditions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateGiftCreditProcessor extends ValidateSubscriberBalanceProcessor
{

    protected final static Log logger = LogFactoryUtil.getLog(ValidateGiftCreditProcessor.class.getName());
    private static final String pcrfDataBank = ConfUtil.getInstance().getKeyValue("Misc", "PCRFDataBank", "Message.properties");
    private static final int perTransaction = 1;
    private static final int daily = 2;
    private static final int monthly = 3;
    private static final int perBillingCycle = 4;


    /**
     * Constructor for ValidateGiftCreditProcessor. Initializes the processor with the
     * necessary configurations for validating gift credits. It may throw an exception if
     * there is an issue with the setup or configuration.
     *
     * @throws Exception if there is a failure during initialization.
     *
     * @AIGeneratedComment.
     */
    public ValidateGiftCreditProcessor() throws Exception
    {
        super();
    }


    /**
     * Processes the request using the given DelegateContext. This method handles the
     * specific logic required to validate gift credit transactions. It ensures that the
     * transaction meets the necessary criteria before proceeding.
     *
     * @param ctx The context containing information necessary for processing the request.
     * @return The response indicating the outcome of the processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        try
        {
            response = ValidateGiftCreditProcessor.validateGifterGifteeBanksAndCheckGifterBalance(ctx);
        }
        catch (NumberFormatException | SystemException | PortalException e)
        {
            logger.error(e.getMessage());
        }
        catch (AlepoRollBackException | AlepoCustomException ar)
        {
            response.setStatus(ar);
        }
        return response;
    }


    /**
     * Validates the bank details of both the gifter and giftee and checks the gifter's
     * balance as part of a gift transaction. This combined method streamlines the process
     * of validating bank details and ensuring that the gifter has sufficient balance.
     *
     * @param ctx The delegate context containing subscriber and operation details.
     * @return A DelegateResponse object encapsulating the results of the validation and
     *         balance check.
     *
     * @AIGeneratedComment.
     */
    private static DelegateResponse validateGifterGifteeBanksAndCheckGifterBalance(DelegateContext ctx)
            throws SystemException, NumberFormatException, PortalException, AlepoCustomException, AlepoRollBackException
    {
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        Subscriber gifteeSubscriber = null;
        String[] bankTypeToCredit = String.valueOf(ctx.getValue("bankTypeToCredit")).split(";;");
        String bankType = bankTypeToCredit[0];
        if (bankType.trim().isEmpty())
        {
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING, "bankTypeToCredit");
        }
        if (ctx.containsKey("gifteeSubscriberId"))
        {
            gifteeSubscriber = SubscriberLocalServiceUtil.getSubscriber(ctx.getValue("gifteeSubscriberId").toString());
        }
        CreditTransferPolicy creditTransferPolicy = CreditTransferPolicyLocalServiceUtil
                .getGiftPolicyForTransaction(String.valueOf(subscriber.getProductIndex()), String.valueOf(gifteeSubscriber.getProductIndex()));
        if (creditTransferPolicy == null)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), "NO_GIFTING_POLICY_DEFINED");
        }
        if (!pcrfDataBank.equals(bankType))
        {
            validateGifterGifteeBanks(ctx, subscriber, gifteeSubscriber);
        }
        double chargeAmount = creditTransferPolicy.getChargeAmount();
        ctx.setValue(CreditTransferPolicy.class.getName(), creditTransferPolicy);
        ctx.setValue("chargeAmount", String.valueOf(chargeAmount));
        validateGiftTransferLimits(ctx, subscriber.getSubscriberIndex(), gifteeSubscriber.getSubscriberIndex());
        String valueOf = String.valueOf(ctx.getValue("bankTypeToCredit"));
        int transferType = creditTransferPolicy.getChargeAmountType();
        String[] dataPassList = valueOf.split(",");
        for (String dataPass : dataPassList)
        {
            String[] dataPassParameters = dataPass.split(";;");
            if (dataPassParameters != null && dataPassParameters.length >= 2 && !dataPassParameters[0].equalsIgnoreCase(pcrfDataBank))
            {
                if (StringUtils.isNotBlank(dataPassParameters[0]))
                {
                    BankTypes bankTypes = BankTypesLocalServiceUtil.getBankType(dataPassParameters[0]);
                    if (bankTypes != null && bankTypes.getBankCategory() == BankCategory.WALLET_BANK && transferType == 1)
                    {
                        chargeAmount = calculatePercentage(Double.parseDouble(dataPassParameters[1]), chargeAmount);
                        logger.debug("Percentage Transfer Fee : " + chargeAmount);
                        ctx.setValue("chargeAmount", String.valueOf(chargeAmount));
                    }
                }
            }
            BankTypes type = BankTypesLocalServiceUtil.getBankType(bankType);
            if (StringUtils.isNotBlank(type.getCreditLimitTokenLabel()) && type.getCreditLimitTokenLabel().equalsIgnoreCase("UBP"))
            {
                ctx.setValue("isUBPTokenPresent", true);
                ctx.setValue("mainWalletDeductionAmount", dataPassParameters[1]);
                logger.info("UBP bank token present :" + ctx.getStringValue("isUBPTokenPresent"));
            }
            else
            {
                ctx.setValue("isUBPTokenPresent", false);
            }
        }
        return ValidateGiftCreditProcessor.checkSubscriberBalance(ctx);
    }


    /**
     * Validates the transfer limits for a gift transaction between two subscribers. This
     * method checks if the gift transfer is within the allowed limits set by the system
     * for both the gifter and the giftee.
     *
     * @param ctx The delegate context with the current operation details.
     * @param subcriberIndex The index of the gifter subscriber.
     * @param gifteeIndex The index of the giftee subscriber.
     *
     * @AIGeneratedComment.
     */
    private static void validateGiftTransferLimits(DelegateContext ctx, Long subcriberIndex, Long gifteeIndex)
            throws SystemException, PortalException, AlepoCustomException
    {
        CreditTransferPolicy policy = (CreditTransferPolicy) ctx.getValue(CreditTransferPolicy.class.getName());
        String[] bankTypeToCredit = String.valueOf(ctx.getValue("bankTypeToCredit")).split(";;");
        BankTypes bankType = getBankDefination(bankTypeToCredit[0]);
        CreditTransferLimits perTxnLimit = CreditTransferLimitsLocalServiceUtil.findByPolicyLimitypeAndBank(policy.getCreditTransferPolicyIndex(),
                perTransaction, bankType.getBankTypeIndex());
        double transferBalance = Double.parseDouble(bankTypeToCredit[1].trim());
        logger.debug("perTxnLimit: " + perTxnLimit);
        if (perTxnLimit != null)
        {
            if (checkIfNotInLimit(transferBalance, perTxnLimit.getMinTransactionValue(), perTxnLimit.getMaxTransactionValue(),
                    bankType.getBankCategory()))
            {
                String minlimit = getUnitsForBank(bankType.getBankCategory(), perTxnLimit.getMinTransactionValue());
                String maxlimit = getUnitsForBank(bankType.getBankCategory(), perTxnLimit.getMaxTransactionValue());
                logger.info("MIN:" + minlimit + " MAX:" + maxlimit);
                sendTresholdLimitReachedNotification(subcriberIndex, gifteeIndex);
                throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.PER_TRANSACTION_GIFT_LIMIT_FAILED, minlimit,
                        maxlimit);
            }
        }
        CreditTransferLimits dailyLimit = CreditTransferLimitsLocalServiceUtil.findByPolicyLimitypeAndBank(policy.getCreditTransferPolicyIndex(),
                daily, bankType.getBankTypeIndex());
        logger.debug("dailyLimit: " + dailyLimit);
        if (dailyLimit != null)
        {
            double totalBalanceTransferred = CreditTransferHistoryLocalServiceUtil.getTotalBalanceTransferredToday(subcriberIndex,
                    bankType.getBankTypeIndex());
            logger.debug("TotalBalanceTransferredToday:" + totalBalanceTransferred);
            if (checkIfNotInLimit((totalBalanceTransferred + transferBalance), dailyLimit.getMaxTransactionValue(), bankType.getBankCategory()))
            {
                String limit = getUnitsForBank(bankType.getBankCategory(), dailyLimit.getMaxTransactionValue());
                sendTresholdLimitReachedNotification(subcriberIndex, gifteeIndex);
                throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.DAILY_GIFT_LIMIT_FAILED, limit);
            }
        }
        CreditTransferLimits monthlyLimit = CreditTransferLimitsLocalServiceUtil.findByPolicyLimitypeAndBank(policy.getCreditTransferPolicyIndex(),
                monthly, bankType.getBankTypeIndex());
        logger.debug("Monthly Limit: " + monthlyLimit);
        if (monthlyLimit != null)
        {
            String startDate = LocalDate.now().withDayOfMonth(1).toString();
            String endDate = LocalDate.now().plusMonths(1).withDayOfMonth(1).minusDays(1).toString();
            double totalBalanceTransferred = CreditTransferHistoryLocalServiceUtil.getTotalBalanceTransferredThisMonth(subcriberIndex,
                    bankType.getBankTypeIndex(), startDate, endDate);
            logger.debug("Total Balance Transferred this Month:" + totalBalanceTransferred);
            if (checkIfNotInLimit((totalBalanceTransferred + transferBalance), monthlyLimit.getMaxTransactionValue(), bankType.getBankCategory()))
            {
                String limit = getUnitsForBank(bankType.getBankCategory(), monthlyLimit.getMaxTransactionValue());
                sendTresholdLimitReachedNotification(subcriberIndex, gifteeIndex);
                throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.MONTHLY_GIFT_LIMIT_FAILED, limit);
            }
        }
        CreditTransferLimits billingCycleLimit = CreditTransferLimitsLocalServiceUtil
                .findByPolicyLimitypeAndBank(policy.getCreditTransferPolicyIndex(), perBillingCycle, bankType.getBankTypeIndex());
        logger.debug("Per Billing Cycle Limit: " + billingCycleLimit);
        if (billingCycleLimit != null)
        {
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subcriberIndex);
            // String startDate = formatter.format(subscriber.getStartDate());
            SubscriberDetail subscriberDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subcriberIndex);
            String startDate = formatter.format(subscriberDetails.getLastRenewalDate());
            if (startDate == null)
            {
                startDate = formatter.format(subscriber.getStartDate());
                logger.info("Start Date 2:" + startDate);
            }
            logger.info("Start Date:" + startDate);
            String endDate = formatter.format(subscriber.getExpiryDate());
            logger.info("End Date:" + endDate);
            double totalBalanceTransferred = CreditTransferHistoryLocalServiceUtil.getTotalBalanceTransferredThisBillingCycle(subcriberIndex,
                    bankType.getBankTypeIndex(), startDate, endDate);
            logger.debug("Total Balance Transferred this Billing Cycle:" + totalBalanceTransferred);
            if (checkIfNotInLimit((totalBalanceTransferred + transferBalance), billingCycleLimit.getMaxTransactionValue(),
                    bankType.getBankCategory()))
            {
                String limit = getUnitsForBank(bankType.getBankCategory(), billingCycleLimit.getMaxTransactionValue());
                sendTresholdLimitReachedNotification(subcriberIndex, gifteeIndex);
                throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.BILLING_CYCLE_GIFT_LIMIT_FAILED, limit);
            }
        }
    }


    /**
     * Validates the bank details of both the gifter and giftee subscribers within the
     * delegate context. This method ensures that the bank details associated with both
     * subscribers meet the criteria for a successful gift transaction.
     *
     * @param ctx The delegate context with the current operation details.
     * @param subscriber The gifter subscriber whose bank details are to be validated.
     * @param gifteeSubscriber The giftee subscriber whose bank details are to be
     *            validated.
     *
     * @AIGeneratedComment.
     */
    private static void validateGifterGifteeBanks(DelegateContext ctx, Subscriber subscriber, Subscriber gifteeSubscriber)
            throws SystemException, AlepoRollBackException, AlepoCustomException
    {
        try
        {
            String bankTypeToCreditString = String.valueOf(ctx.getValue("bankTypeToCredit")).split(",")[0];
            String[] bankTypeToCredit = bankTypeToCreditString.split(";;");
            validateGifterbankBalance(ctx, subscriber, gifteeSubscriber, bankTypeToCredit);
            BankInstances destinationBankInstance = getDestinationBankInstance(ctx, gifteeSubscriber, bankTypeToCredit[0]);
            if (destinationBankInstance == null)
            {
                sendRecurringFailedGifteeNotification(subscriber, gifteeSubscriber, bankTypeToCredit[0]);
                if (ctx.containsKey("recurringGiftTransferIndex"))
                {
                    new Thread(new Runnable()
                    {

                        /**
                         * The run method of a thread or a runnable implementation. This
                         * method contains the core logic that is executed when the thread
                         * is started. Its exact behavior is dependent on the context in
                         * which it is used.
                         *
                         * @AIGeneratedComment.
                         */
                        public void run()
                        {
                            logger.info("Deleting Recurring Gift due to unavailability of Giftee's Bank");
                            deleteRecurringGiftTransfer(ctx.getStringValue("recurringGiftTransferIndex"), subscriber);
                        }
                    }).start();
                }
                throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_DESTINATION_BANK_NOT_AVAILABLE);
            }
            checkForExpiry(destinationBankInstance, ctx.getOperationCode());
        }
        catch (NoSuchBankTypesException e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_NO_BANK_EXISTS);
        }
    }


    /**
     * Checks if the given bank instance is expired based on the operation being
     * performed. This method is crucial for operations that depend on the validity of the
     * bank instance. If the bank instance is expired, an exception is thrown.
     *
     * @param bankInstance The bank instance to check for expiry.
     * @param operationName The name of the operation during which the expiry check is
     *            performed.
     * @throws AlepoCustomException If the bank instance is expired.
     *
     * @AIGeneratedComment.
     */
    private static void checkForExpiry(BankInstances bankInstance, String operationName) throws AlepoCustomException
    {
        BankTypes banktype = null;
        try
        {
            banktype = BankTypesLocalServiceUtil.getBankTypes(bankInstance.getBankTypeIndex());
        }
        catch (Exception ex)
        {
            throw new AlepoCustomException(operationName, SubscriberActivityErrorKeys.KEY_NO_BANK_EXISTS);
        }
        if (bankInstance.getValidityDate().before(ContextHelperUtil.getContextDate()) && !"UBP".equalsIgnoreCase(banktype.getCreditLimitTokenLabel()))
        {
            throw new AlepoCustomException(operationName, SubscriberActivityErrorKeys.KEY_BANKISEXPIRED_NOTALLOWED, banktype.getBankName());
        }
    }


    /**
     * Validates the gifter's bank balance for each bank type specified before proceeding
     * with a gifting operation. This method ensures that the gifter has enough balance in
     * the specified bank types to perform the gift. If the balance is insufficient, it
     * throws an exception.
     *
     * @param ctx The delegate context with the current operation details.
     * @param gifterSubscriber The subscriber who is gifting.
     * @param gifteeSubscriber The subscriber who is receiving the gift.
     * @param bankTypeToCredit The array of bank types to check the gifter's balance
     *            against.
     * @throws SystemException If a system error occurs.
     * @throws AlepoRollBackException If a rollback is necessary due to a failed
     *             operation.
     * @throws AlepoCustomException If a custom exception occurs during the operation.
     * @throws NoSuchBankTypesException If the specified bank types do not exist.
     *
     * @AIGeneratedComment.
     */
    private static void validateGifterbankBalance(DelegateContext ctx, Subscriber gifterSubscriber, Subscriber gifteeSubscriber,
            String[] bankTypeToCredit) throws SystemException, AlepoRollBackException, AlepoCustomException, NoSuchBankTypesException
    {
        BankTypes banktypes;
        BankInstances sourceBank = null;
        banktypes = getBankDefination(bankTypeToCredit[0]);
        if (ctx.containsKey("gifterSubscriptionIdentifier"))
        {
            sourceBank = BankInstancesLocalServiceUtil.getSubscriberBankByNameAndIndentifier(banktypes.getBankName(),
                    gifterSubscriber.getSubscriberIndex(), ctx.getStringValue("gifterServiceIdentifierKey"),
                    ctx.getStringValue("gifterServiceIdentifierValue"));
        }
        else
        {
            sourceBank = getBankInstance(gifterSubscriber.getSubscriberIndex(), banktypes.getBankTypeIndex());
        }
        if (sourceBank == null)
        {
            sendRecurringFailedGifterNotification(gifterSubscriber, gifteeSubscriber, bankTypeToCredit[0]);
            if (ctx.containsKey("recurringGiftTransferIndex"))
            {
                new Thread(new Runnable()
                {

                    /**
                     * The run method of a thread or a runnable implementation. This
                     * method contains the core logic that is executed when the thread is
                     * started. Its exact behavior is dependent on the context in which it
                     * is used.
                     *
                     * @AIGeneratedComment.
                     */
                    public void run()
                    {
                        logger.info("Deleting Recurring Gift due to unavailability of Gifter's Bank");
                        deleteRecurringGiftTransfer(ctx.getStringValue("recurringGiftTransferIndex"), gifterSubscriber);
                    }
                }).start();
            }
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_CREDIT_TRANSFER);
        }
        checkForExpiry(sourceBank, ctx.getOperationCode());
        if (sourceBank.getBalance() < Double.parseDouble(bankTypeToCredit[1].trim()))
        {
            sendRecurringFailedNotificationToGifterDueToInsufficientBalance(gifterSubscriber, gifteeSubscriber, bankTypeToCredit[0]);
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVALID_BANK_TRANSFER_VALUE);
        }
    }


    /**
     * Sends a notification to the gifter subscriber when a recurring gift fails due to
     * insufficient balance. This method is called when the system identifies that the
     * gifter does not have enough balance to proceed with the scheduled gift transaction.
     *
     * @param gifterSubscriber The subscriber who initiated the gift.
     * @param gifteeSubscriber The subscriber who is supposed to receive the gift.
     * @param BankName The name of the bank where the balance was insufficient.
     *
     * @AIGeneratedComment.
     */
    private static void sendRecurringFailedNotificationToGifterDueToInsufficientBalance(Subscriber gifterSubscriber, Subscriber gifteeSubscriber,
            String BankName)
    {
        try
        {
            logger.info("Bank Balance insufficient for Gifter to transfer into : " + BankName);
            logger.debug("Sending Recurring Gift Failed Notification due to insufficient balance");
            SubscriberDetail gifter = SubscriberDetailLocalServiceUtil.getSubscriberDetail(gifterSubscriber.getSubscriberIndex());
            SubscriberDetail giftee = SubscriberDetailLocalServiceUtil.getSubscriberDetail(gifteeSubscriber.getSubscriberIndex());
            DelegateContext ctx = new DelegateContext();
            ctx.setOperationCode("recurringGiftTransferFailedDueToInsufficientBalanceGifterNotification");
            ctx.setValue("gifterfirstname", gifter.getFirstName());
            ctx.setValue("gifterlastname", gifter.getLastName());
            ctx.setValue("gifteefirstname", giftee.getFirstName());
            ctx.setValue("gifteelastname", giftee.getLastName());
            ctx.setValue("bankname", BankName);
            ctx.setValue("email", gifter.getEmail());
            ctx.setValue("mobile", gifter.getMobile());
            DelegateResponse response = DelegateHandler.getInstance().process(ctx);
            logger.debug("Response:" + response.getStatusCode() + ">>" + response.getStatusMessage());
        }
        catch (SystemException | PortalException e)
        {
            logger.error(" Insufficient Balance for Bank : " + BankName);
            logger.error(e);
        }
    }


    /**
     * Retrieves the bank instance for the destination subscriber based on the specified
     * bank type. This method is used to determine the appropriate bank instance where
     * operations such as credit or debit will be performed.
     *
     * @param ctx The delegate context with the current operation details.
     * @param gifteeSubscriber The subscriber who will receive the gift.
     * @param bankType The type of the bank to retrieve the instance for.
     * @return The BankInstances object corresponding to the destination bank.
     *
     * @AIGeneratedComment.
     */
    private static BankInstances getDestinationBankInstance(DelegateContext ctx, Subscriber gifteeSubscriber, String bankType)
            throws NoSuchBankTypesException, SystemException, AlepoRollBackException
    {
        BankTypes banktypes = getBankDefination(bankType);
        BankInstances destinationBank;
        if (ctx.containsKey("gifteeSubscriptionIdentifier"))
        {
            destinationBank = BankInstancesLocalServiceUtil.getSubscriberBankByNameAndIndentifier(banktypes.getBankName(),
                    gifteeSubscriber.getSubscriberIndex(), ctx.getStringValue("gifteeServiceIdentifierKey"),
                    ctx.getStringValue("gifteeServiceIdentifierValue"));
        }
        else
        {
            destinationBank = getBankInstance(gifteeSubscriber.getSubscriberIndex(), banktypes.getBankTypeIndex());
        }
        return destinationBank;
    }


    /**
     * Checks the subscriber's balance within the given delegate context. This method
     * ensures that the subscriber has sufficient balance before proceeding with
     * operations that require balance checks.
     *
     * @param ctx The delegate context containing subscriber and operation details.
     * @return A DelegateResponse object encapsulating the result of the balance check.
     *
     * @AIGeneratedComment.
     */
    protected static DelegateResponse checkSubscriberBalance(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        float chargeAmount = GetterUtil.getFloat(String.valueOf(ctx.getValue("chargeAmount")));
        Subscriber subscriber = null;
        double totalBalance = 0d;
        double calculatedBalance = 0d;
        double mainWalletDeductionAmount = 0d;
        try
        {
            if (chargeAmount > 0)
            {
                subscriber = SubscriberLocalServiceUtil.getSubscriber(String.valueOf(ctx.getValue("subscriberId")));
                totalBalance = subscriber.fetchTotalBalanceWithMaxDebt();
                if (GetterUtil.getBoolean(ctx.getStringValue("isUBPTokenPresent"), false))
                {
                    mainWalletDeductionAmount = Double.valueOf(ctx.getStringValue("mainWalletDeductionAmount"));
                }
                calculatedBalance = totalBalance - chargeAmount - mainWalletDeductionAmount;
                logger.info("Balance with max before charge detection" + totalBalance + " after charge deduction " + chargeAmount
                        + (mainWalletDeductionAmount > 0 ? " and taranfer amount " + mainWalletDeductionAmount : "") + " remaining balnace "
                        + calculatedBalance);
                if (calculatedBalance < 0)
                {
                    // insufficient balance
                    response.setStatusKey(ctx.getOperationCode(), SubscriberManagementErrorKeys.KEY_DO_NOT_HAVE_SUFFICIENT_BALANCE,
                            String.valueOf(chargeAmount));
                }
            }
            else
            {
                logger.info("Charge amount is less than zero:" + chargeAmount);
            }
        }
        catch (NoSuchSubscriberException e)
        {
            logger.trace(e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_FETCH_SUBSCRIBER_DETAIL);
        }
        catch (SystemException e)
        {
            logger.error(e.getMessage());
        }
        catch (PortalException e)
        {
            logger.error(e.getMessage());
        }
        return response;
    }


    /**
     * Calculates the percentage of a given volume that has been deducted. This utility
     * method is commonly used in financial calculations where deductions based on
     * percentages are required.
     *
     * @param volumeDeducted The volume from which the percentage is to be calculated.
     * @param percentage The percentage to apply to the volume.
     * @return The calculated percentage of the volume.
     *
     * @AIGeneratedComment.
     */
    private static double calculatePercentage(double volumeDeducted, double percentage)
    {
        return ((volumeDeducted * percentage) / 100);
    }


    /**
     * Retrieves the bank type definition based on the bank type identifier. This method
     * is critical for operations that need to understand the properties and rules
     * associated with a bank type.
     *
     * @param bankType The identifier for the bank type.
     * @return The BankTypes object representing the bank type definition.
     * @throws NoSuchBankTypesException If the bank type does not exist.
     * @throws SystemException If there is a system error while retrieving the bank type.
     *
     * @AIGeneratedComment.
     */
    private static BankTypes getBankDefination(String bankType) throws NoSuchBankTypesException, SystemException
    {
        BankTypes bankDefination = BankTypesLocalServiceUtil.getBankType(bankType);
        return bankDefination;
    }


    /**
     * Retrieves a specific bank instance for a given subscriber and bank type index. This
     * method is useful for operations that require interacting with a subscriber's bank
     * instance.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param bankTypeIndex The index of the bank type.
     * @return The BankInstances object corresponding to the specified indices.
     *
     * @AIGeneratedComment.
     */
    private static BankInstances getBankInstance(Long subscriberIndex, Long bankTypeIndex)
    {
        BankInstances subscriberBankByBankType = BankInstancesLocalServiceUtil.getSubscriberBankByBankType(subscriberIndex, bankTypeIndex);
        return subscriberBankByBankType;
    }


    /**
     * Retrieves the unit of measurement for a bank based on the transaction category and
     * value. This method is used to determine the appropriate units (e.g., currency,
     * points) for displaying transaction amounts.
     *
     * @param category The category of the transaction.
     * @param value The value of the transaction.
     * @return A string representing the units for the bank.
     * @throws SystemException If there is a system error while retrieving the units.
     *
     * @AIGeneratedComment.
     */
    private static String getUnitsForBank(int category, float value) throws SystemException
    {
        StringBuilder unit = new StringBuilder();
        switch (category)
        {
            case 1 :
                unit.append(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "CurrencySymbol")).append(" ")
                        .append(value);
                break;
            case 2 :
                unit.append(value).append(" mins");
                break;
            case 3 :
                unit.append(value).append(" MB");
                break;
            default :
                unit.append(value);
        }
        return unit.toString();
    }


    /**
     * Checks if a given value exceeds the specified maximum limit for a particular
     * category. This method is a simplified check when only the maximum limit is of
     * concern.
     *
     * @param value The value to be checked.
     * @param _maxLimit The maximum allowable limit.
     * @param category The category of the transaction.
     * @return True if the value exceeds the maximum limit, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private static boolean checkIfNotInLimit(double value, float _maxLimit, int category)
    {
        boolean result = true;
        float maxLimit = _maxLimit;
        switch (category)
        {
            case 2 :
                maxLimit = maxLimit * 60;
                break;
            case 3 :
                maxLimit = maxLimit * 1024 * 1024;
                break;
            default :
        }
        result = (value > maxLimit);
        return result;
    }


    /**
     * Checks if a given value is outside the specified minimum and maximum limits for a
     * particular category. This method is used to enforce transfer limits for different
     * categories of transactions.
     *
     * @param value The value to be checked.
     * @param _minLimit The minimum allowable limit.
     * @param _maxLimit The maximum allowable limit.
     * @param category The category of the transaction.
     * @return True if the value is outside the limits, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private static boolean checkIfNotInLimit(double value, float _minLimit, float _maxLimit, int category)
    {
        boolean result = true;
        float minLimit = _minLimit;
        float maxLimit = _maxLimit;
        switch (category)
        {
            case 2 :
                minLimit = minLimit * 60;
                maxLimit = maxLimit * 60;
                break;
            case 3 :
                minLimit = minLimit * 1024 * 1024;
                maxLimit = maxLimit * 1024 * 1024;
                break;
            default :
        }
        result = (value < minLimit || value > maxLimit);
        return result;
    }


    /**
     * Notifies the relevant parties when the threshold limit for gift transfers has been
     * reached. This method is triggered when the cumulative gift transfers exceed a
     * predefined limit.
     *
     * @param gifterIndex The index of the gifter subscriber.
     * @param gifteeIndex The index of the giftee subscriber.
     *
     * @AIGeneratedComment.
     */
    private static void sendTresholdLimitReachedNotification(Long gifterIndex, Long gifteeIndex)
    {
        try
        {
            logger.debug("Sending Gift Threshold Reached Notification for Gifter:" + gifterIndex + " Giftee:" + gifteeIndex);
            SubscriberDetail gifter = SubscriberDetailLocalServiceUtil.getSubscriberDetail(gifterIndex);
            SubscriberDetail giftee = SubscriberDetailLocalServiceUtil.getSubscriberDetail(gifteeIndex);
            DelegateContext ctx = new DelegateContext();
            ctx.setOperationCode("recurringTransferThresholdReachedNotification");
            ctx.setValue("gifterfirstname", gifter.getFirstName());
            ctx.setValue("gifterlastname", gifter.getLastName());
            ctx.setValue("gifteefirstname", giftee.getFirstName());
            ctx.setValue("gifteelastname", giftee.getLastName());
            ctx.setValue("email", gifter.getEmail());
            ctx.setValue("mobile", gifter.getMobile());
            DelegateResponse response = DelegateHandler.getInstance().process(ctx);
            logger.debug("Response:" + response.getStatusCode() + ">>" + response.getStatusMessage());
        }
        catch (SystemException | PortalException e)
        {
            logger.error("Error while fetching subscriber data");
            logger.error(e);
        }
    }


    /**
     * Sends a notification to the gifter subscriber when a recurring gift transfer fails.
     * This method alerts the gifter of the failure and prompts them to take necessary
     * action.
     *
     * @param gifterSubscriber The subscriber who initiated the recurring gift transfer.
     * @param gifteeSubscriber The subscriber who is supposed to receive the gift
     *            transfer.
     * @param BankName The name of the bank involved in the transfer.
     *
     * @AIGeneratedComment.
     */
    private static void sendRecurringFailedGifterNotification(Subscriber gifterSubscriber, Subscriber gifteeSubscriber, String BankName)
    {
        try
        {
            logger.info("Bank unavailable for Gifter: " + BankName);
            logger.debug("Sending Recurring Gift Failed Notification due to Gifter's Bank Unavailability.");
            SubscriberDetail gifter = SubscriberDetailLocalServiceUtil.getSubscriberDetail(gifterSubscriber.getSubscriberIndex());
            SubscriberDetail giftee = SubscriberDetailLocalServiceUtil.getSubscriberDetail(gifteeSubscriber.getSubscriberIndex());
            DelegateContext ctx = new DelegateContext();
            ctx.setOperationCode("recurringGiftTransferFailedGifterNotification");
            ctx.setValue("gifterfirstname", gifter.getFirstName());
            ctx.setValue("gifterlastname", gifter.getLastName());
            ctx.setValue("gifteefirstname", giftee.getFirstName());
            ctx.setValue("gifteelastname", giftee.getLastName());
            ctx.setValue("bankname", BankName);
            ctx.setValue("email", gifter.getEmail());
            ctx.setValue("mobile", gifter.getMobile());
            DelegateResponse response = DelegateHandler.getInstance().process(ctx);
            logger.debug("Response:" + response.getStatusCode() + ">>" + response.getStatusMessage());
        }
        catch (SystemException | PortalException e)
        {
            logger.error("Bank unavailable for Gifter: " + BankName);
            logger.error(e);
        }
    }


    /**
     * Sends a notification to the giftee subscriber when a recurring gift transfer fails.
     * This method informs the giftee about the failure, possibly due to issues with the
     * bank or the gifter's account.
     *
     * @param gifterSubscriber The subscriber who initiated the recurring gift transfer.
     * @param gifteeSubscriber The subscriber who is supposed to receive the gift
     *            transfer.
     * @param BankName The name of the bank involved in the transfer.
     *
     * @AIGeneratedComment.
     */
    private static void sendRecurringFailedGifteeNotification(Subscriber gifterSubscriber, Subscriber gifteeSubscriber, String BankName)
    {
        try
        {
            logger.info("Bank unavailable for Giftee: " + BankName);
            logger.debug("Sending Recurring Gift Failed Notification due to Giftee's Bank Unavailability.");
            SubscriberDetail gifter = SubscriberDetailLocalServiceUtil.getSubscriberDetail(gifterSubscriber.getSubscriberIndex());
            SubscriberDetail giftee = SubscriberDetailLocalServiceUtil.getSubscriberDetail(gifteeSubscriber.getSubscriberIndex());
            DelegateContext ctx = new DelegateContext();
            ctx.setOperationCode("recurringGiftTransferFailedGifteeNotification");
            ctx.setValue("gifterfirstname", gifter.getFirstName());
            ctx.setValue("gifterlastname", gifter.getLastName());
            ctx.setValue("gifteefirstname", giftee.getFirstName());
            ctx.setValue("gifteelastname", giftee.getLastName());
            ctx.setValue("bankname", BankName);
            ctx.setValue("email", gifter.getEmail());
            ctx.setValue("mobile", gifter.getMobile());
            DelegateResponse response = DelegateHandler.getInstance().process(ctx);
            logger.debug("Response:" + response.getStatusCode() + ">>" + response.getStatusMessage());
        }
        catch (SystemException | PortalException e)
        {
            logger.error("Bank unavailable for Giftee: " + BankName);
            logger.error(e);
        }
    }


    /**
     * Deletes the recurring gift transfer entry corresponding to the specified recurring
     * index. This method is called when a recurring gift transfer is no longer valid or
     * needs to be terminated.
     *
     * @param recurringIndex The unique index identifying the recurring gift transfer to
     *            be deleted.
     * @param gifterSubscriber The subscriber who initiated the recurring gift transfer.
     *
     * @AIGeneratedComment.
     */
    private static void deleteRecurringGiftTransfer(String recurringIndex, Subscriber gifterSubscriber)
    {
        logger.info("Deleting recurring gift transfer with index:" + recurringIndex);
        DelegateContext ctx = new DelegateContext();
        ctx.setOperationCode("cancelRecurringGiftTransfer");
        ctx.setValue("recurringGiftTransferIndex", recurringIndex);
        ctx.setValue("gifterSubscriberIndex", gifterSubscriber.getSubscriberIndex());
        DelegateResponse response = DelegateHandler.getInstance().process(ctx);
        logger.debug("Response:" + response.getStatusCode() + ">>" + response.getStatusMessage());
    }
}

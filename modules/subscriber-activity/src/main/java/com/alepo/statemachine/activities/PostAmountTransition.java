package com.alepo.statemachine.activities;

import com.alepo.notification.processors.vo.DataItem;
import com.alepo.notification.processors.vo.TriggerRequest;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.billing.constants.BillingErrorKeys;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.model.Payments;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.crm.billing.service.CurrencyExchangeRatesLocalServiceUtil;
import com.alepo.se.crm.billing.service.PaymentsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.utils.PostAmountHelper;
import com.alepo.se.crm.subscriber.enums.SubscriberEvents;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.CreditLineStatement;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.CreditLineStatementLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.notification.service.NotificationServiceUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.alepo.stateful.Guard;
import com.alepo.stateful.TransitionAction;
import com.alepo.stateful.context.StateFullContext;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;


/**
 * The PostAmountTransition class implements the TransitionAction interface to handle
 * state transitions for Subscriber objects.
 * 
 * This class is responsible for defining the actions to be taken when a Subscriber's
 * state changes. It is used within the context of a state machine that manages
 * SubscriberStates and SubscriberEvents, ensuring that the correct business logic is
 * executed during state transitions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class PostAmountTransition implements TransitionAction<Subscriber, SubscriberState, SubscriberEvents>
{

    private static Log logger = LogFactoryUtil.getLog(PostAmountTransition.class);


    /**
     * Processes the state transition for a subscriber. This method handles the logic for
     * moving a subscriber from one state to another in response to an event. It may
     * involve various checks, actions, and updates to the subscriber's status within the
     * system.
     *
     * @param subscriber The subscriber whose state is being processed.
     * @param sourceState The current state of the subscriber.
     * @param finalState The state to which the subscriber is transitioning.
     * @param e The event that has occurred, triggering the state transition.
     * @param ctx The context providing additional information required for processing the
     *            transition.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void process(Subscriber subscriber, SubscriberState sourceState, SubscriberState finalState, SubscriberEvents e, StateFullContext ctx)
            throws Exception
    {
        Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
        DecimalFormat decimalFormat = new DecimalFormat(constantsMap.get("currencyFormat"));
        boolean isPrepaidUser = false;
        String paymentReceiver = (ctx.containsKey("paymentReceiver") && StringUtils.isNotEmpty(ctx.getStringValue("paymentReceiver")))
                ? ctx.getStringValue("paymentReceiver")
                : ctx.getUser().getScreenName();
        Payments payment = (Payments) UIHelper.getObject(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(Payments.class));
        payment.setUserIndex(subscriber.getSubscriberIndex());
        if (subscriber.isIsAffiliate())
        {
            isPrepaidUser = true;
        }
        else
        {
            isPrepaidUser = subscriber.isPrepaid();
        }
        long pKey = CounterLocalServiceUtil.increment(Payments.class.getName());
        payment.setPrimaryKey(pKey);
        String paymentCurrency = (String) ctx.getValue("paymentCurrency", constantsMap.get("CurrencyName"));
        JSONObject convertCurrency = CurrencyExchangeRatesLocalServiceUtil.convertCurrency(payment.getAmount(), paymentCurrency);
        double amount = 0d;
        String transactionType = ctx.getValue("transactionType").toString();
        if (ctx.containsKey("invoiceNumber") && StringUtils.isNotBlank(ctx.getValue("invoiceNumber").toString()))
        {
            Long invoiceNumber = Long.parseLong(ctx.getValue("invoiceNumber").toString());
            boolean partialInvoicePayment = false;
            double partialInvoiceAmount = 0d;
            if (ctx.containsKey("partialInvoiceAmount") && StringUtils.isNotBlank(ctx.getValue("partialInvoiceAmount").toString()))
            {
                partialInvoicePayment = true;
                partialInvoiceAmount = Double.parseDouble(ctx.getStringValue("partialInvoiceAmount"));
            }
            payment = PaymentsLocalServiceUtil.postPaymentByInvoice(payment, invoiceNumber, paymentReceiver,
                    GetterUtil.getString((String) ctx.getValue("description")), transactionType, paymentCurrency, partialInvoicePayment,
                    partialInvoiceAmount);
            Bills bill = BillsLocalServiceUtil.getBills(invoiceNumber, payment.getUserIndex());
            amount = partialInvoicePayment ? partialInvoiceAmount : bill.getTotal();
        }
        else
        {
            // convert currency value...
            JSONObject convertTransactionFee = CurrencyExchangeRatesLocalServiceUtil
                    .convertCurrency(GetterUtil.getFloat(String.valueOf(ctx.getValue("transactionFee"))), paymentCurrency);
            double amountToPost = Double.valueOf(convertCurrency.getString("totalForeignCurrencyCharge"));
            double transactionFee = Double.valueOf(convertTransactionFee.getString("totalAmountToPost"));
            float exchangeRate = Float.valueOf(convertCurrency.getString("exchangeRate"));
            logger.debug("Exchange Rate : " + exchangeRate);
            boolean isAgingFeatureEnabled = false;
            Map<String, Double> allocateedInvoiceAmountMap = null;
            amount = Double.valueOf(convertCurrency.getString("totalAmountToPost"));
            if (transactionFee != 0)
            {
                amountToPost -= transactionFee;
                payment.setTransactionFee(transactionFee);
                amount -= transactionFee;
            }
            amountToPost = GetterUtil.getDouble(decimalFormat.format(amountToPost));
            amount = GetterUtil.getDouble(decimalFormat.format(amount));
            payment.setAmount(amountToPost);
            payment.setPaymentCurrency(paymentCurrency);
            payment.setPaymentCurrencyRate(exchangeRate);
            if (ctx.containsKey("reversePaymentNumber"))
            {
                long paymentNumber = GetterUtil.getLong(ctx.getStringValue("reversePaymentNumber"), 0);
                isAgingFeatureEnabled = GetterUtil
                        .getBoolean(ConfUtil.getInstance().getKeyValue("Constants", "isAgingFeatureEnabled", StringPool.BLANK), false);
                logger.info("Reversing payment against payment no " + paymentNumber);
                Payments reversalPayment = PaymentsLocalServiceUtil.getPayments(paymentNumber);
                if (reversalPayment.getReversalPaymentNumber() != 0 || reversalPayment.getAmount() < 0)
                {
                    throw new AlepoCustomException(ctx.getOperationCode(), BillingErrorKeys.KEY_INVALID_PAYMENTNO, String.valueOf(paymentNumber));
                }
                payment.setAmount(reversalPayment.getAmount());
                payment.setReversalPaymentNumber(paymentNumber);
                allocateedInvoiceAmountMap = PostAmountHelper.getInstance().getReversalAmountList(reversalPayment, subscriber);
                amount = reversalPayment.getAmount();
                if (!isPrepaidUser)
                {
                    amount = -amount;
                    ctx.setValue("amount", amount);
                }
                notificationEvent(ctx,amount);
            }
            else if (transactionType.equalsIgnoreCase("Credit"))
            {
                logger.info("Cyclic user found. Get all unpaied invoices.");
                isAgingFeatureEnabled = GetterUtil
                        .getBoolean(ConfUtil.getInstance().getKeyValue("Constants", "isAgingFeatureEnabled", StringPool.BLANK), false);
                allocateedInvoiceAmountMap = PostAmountHelper.getInstance().getAllocatedInvoiceAmountList(amount, subscriber);
            }
            if (!isPrepaidUser && isAgingFeatureEnabled && MapUtils.isNotEmpty(allocateedInvoiceAmountMap))
            {
                logger.info("Cyclic user found. Aging is TRUE and Start automatic payment allocation against unpaid invoice");
                payment = PaymentsLocalServiceUtil.agingPostPayment(payment, allocateedInvoiceAmountMap, paymentReceiver,
                        GetterUtil.getString((String) ctx.getValue("description")), transactionType);
                // amount = payment.getAmount();
            }
            else
            {
                logger.debug("Regular Payment.");
                payment = PaymentsLocalServiceUtil.postPayment(payment, paymentReceiver, GetterUtil.getString((String) ctx.getValue("description")),
                        null, transactionType);
                if (transactionType.equalsIgnoreCase("Debit"))
                {
                    double modifiedAmount = PaymentsLocalServiceUtil.settlePostiveUnallocatedPayment(subscriber.getSubscriberIndex(),
                            payment.getPaymentNumber(), amount);
                    amount = -amount;
                    logger.debug("Current Debit Payment amount : " + amount);
                    logger.debug("modified Amount : " + modifiedAmount);
                    payment.setUnAllocatedAmount(modifiedAmount * -1);
                }
                else if (transactionType.equalsIgnoreCase("credit") && isAgingFeatureEnabled && !isPrepaidUser && amount > 0)
                {
                    logger.debug("setting unAllocatedAmount " + amount);
                    logger.debug("payment : " + payment);
                    // considers Debit payments...
                    double modifiedAmount = PaymentsLocalServiceUtil.settleNegativeUnallocatedPayment(subscriber.getSubscriberIndex(),
                            payment.getPaymentNumber(), amount);
                    if (modifiedAmount >= 0)
                    {
                        payment.setUnAllocatedAmount(modifiedAmount);
                    }
                    logger.debug("Current credit Payment amount : " + amount);
                    logger.debug("modified Amount : " + modifiedAmount);
                }
            }
        }
        logger.debug("Final Amount to Post : " + amount);
        ctx.setValue("paymentNumber", payment.getPaymentNumber());
        // insert in billing transactions
        // BillingTransactionsLocalServiceUtil.addBillingTransaction(payment);
        // update user payment balance
        if (isPrepaidUser && transactionType.equalsIgnoreCase("Credit"))
        {
            CreditLineStatement creditLineStatement = fetchCreditLine(subscriber);
            if (creditLineStatement != null && !creditLineStatement.getFeeRecovered() && creditLineStatement.getChargeToRecover() >= 0)
            {
                double chargeToRecover = creditLineStatement.getChargeToRecover();
                logger.info("Charge to recover: " + chargeToRecover);
                logger.info("Amount post for recovery: " + amount);
                if (amount < chargeToRecover)
                {
                    throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_MINIMUM_RECHARGE_FOR_CREDITLINE,
                            String.valueOf(chargeToRecover));
                }
                else
                {
                    logger.debug("Resetting credit line");
                    BankInstancesLocalServiceUtil.resetCreditLine(creditLineStatement.getBankInstanceIndex(), creditLineStatement.getCreditLine());
                    creditLineStatement.setChargeToRecover(0);
                    creditLineStatement.setCreditLine(0);
                    creditLineStatement.setFeeRecovered(true);
                    creditLineStatement.setReset(true);
                    CreditLineStatementLocalServiceUtil.updateCreditLineStatement(creditLineStatement);
                    ctx.setValue("recoveryAmount", chargeToRecover);
                    amount -= chargeToRecover;
                }
            }
        }
        if (isPrepaidUser)
        {
            double balance = 0;
            List<BankInstances> walletBanks = subscriber.fetchWalletBanks();
            if (!CollectionUtils.isEmpty(walletBanks))
            {
                BankInstances bankInstances = walletBanks.get(0);
                balance = bankInstances.getBalance();
            }
            SortedMap<String, Object> originalAttributes = new TreeMap<String, Object>();
            originalAttributes.put("Main Wallet Balance", balance);
            logger.info("old main balance " + balance);
            ctx.setValue("originalAttributes", originalAttributes);
        }
        if (amount != 0)
        {
            SubscriberLocalServiceUtil.updateSubscriberPaymentBalance(subscriber, amount);
        }
        double oldUserPaymentBalance = subscriber.getUserPaymentBalance();
        if (isPrepaidUser)
        {
            double balance = 0;
            double newUserPaymentBalance = subscriber.getUserPaymentBalance();
            PostAmountHelper.getInstance().addBankAdjustmentToContext(ctx, amount, oldUserPaymentBalance, newUserPaymentBalance);
            List<BankInstances> walletBanks = subscriber.fetchWalletBanks();
            if (!CollectionUtils.isEmpty(walletBanks))
            {
                BankInstances bankInstances = walletBanks.get(0);
                balance = bankInstances.getBalance();
            }
            SortedMap<String, Object> changedAttributes = new TreeMap<String, Object>();
            changedAttributes.put("Main Wallet Balance", balance);
            logger.info("new main balance " + balance);
            ctx.setValue("changedAttributes", changedAttributes);
        }
    }


    private void notificationEvent(StateFullContext ctx, double amount)
    {
        List<String> eventList = new ArrayList<String>();
        Map<String, String> keyparamMap = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
        try
        {
            SubscriberDetail subscriberDetailObj = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
            if (!StringUtils.isEmpty(subscriberDetailObj.getEmail()))
            {
                eventList.add("PAYMENT_REVERSAL_EMAIL_UPDATE");
                keyparamMap.put("EMAIL", subscriberDetailObj.getEmail());
            }
            if (!StringUtils.isEmpty(subscriberDetailObj.getMobile()))
            {
                eventList.add("PAYMENT_REVERSAL_SMS_UPDATE");
                keyparamMap.put("MOBILE", subscriberDetailObj.getMobile());
            }
            keyparamMap.put("FIRSTNAME", subscriberDetailObj.getFirstName());
            keyparamMap.put("LASTNAME", subscriberDetailObj.getLastName());
            keyparamMap.put("REVERSALPAYMENTNUMBER", ctx.getStringValue("reversePaymentNumber"));
            keyparamMap.put("REMARK", "remark");
            keyparamMap.put("AMOUNT", String.valueOf(amount));
            keyparamMap.put("CREATEDATE", ctx.getStringValue("createdate"));
            List<DataItem> dataItemsList = new ArrayList<DataItem>();
            for (Map.Entry<String, String> entry : keyparamMap.entrySet())
            {
                DataItem item = new DataItem();
                item.setKey(entry.getKey());
                item.setValue(String.valueOf(entry.getValue()));
                dataItemsList.add(item);
            }
            for (String eventName : eventList)
            {
                logger.info("Triggering event : " + eventName);
                TriggerRequest request = new TriggerRequest();
                request.setEventName(eventName);
                request.setSync(false);
                request.setPriority(4);;
                request.setDataItems(dataItemsList.toArray(new DataItem[dataItemsList.size()]));
                TriggerRequest[] requestArr = new TriggerRequest[1];
                requestArr[0] = request;
                TriggerResponse[] responseArray = NotificationServiceUtil.trigger(requestArr);
                if (responseArray != null)
                {
                    logger.info("Response array is: " + Arrays.toString(responseArray));
                    if (responseArray.length > 0)
                    {
                        if (responseArray[0].getStatusCode() == 102)
                        {
                            logger.info("Event [" + eventName + "] successfully queued with following parametes [" + keyparamMap + "]");
                        }
                        else
                        {
                            logger.info("Event [" + eventName + "] failed. Parametes passed [" + keyparamMap + "]");
                        }
                    }
                }
            }
        }
        catch (Exception e)
        {
            logger.error("Error occured while sending notification" + e.getMessage());
            logger.error(e);
        }
    }


    /**
     * Fetches the credit line statement for a given subscriber. This private method is
     * used internally to retrieve financial information related to the subscriber's
     * credit line.
     *
     * @param subscriber The subscriber for whom the credit line statement is to be
     *            fetched.
     * @return The credit line statement of the subscriber.
     * @throws DatabaseException if there is an error accessing the database.
     *
     * @AIGeneratedComment.
     */
    private CreditLineStatement fetchCreditLine(Subscriber subscriber)
    {
        CreditLineStatement creditLineStatement = null;
        try
        {
            String allowUpfrontRecoveryFlag = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "RecoverCreditLine",
                    "AllowUpfrontRecovery");
            boolean IsAllowUpfrontRecoveryFlag = GetterUtil.getBoolean(allowUpfrontRecoveryFlag, false);
            if (IsAllowUpfrontRecoveryFlag == true)
            {
                List<Object> listOfActiveCreditLine = CreditLineStatementLocalServiceUtil.getActiveCreditLines(subscriber.getSubscriberIndex());
                if (!listOfActiveCreditLine.isEmpty())
                {
                    Long creditStatementIndex = Long.parseLong(listOfActiveCreditLine.get(0).toString());
                    creditLineStatement = CreditLineStatementLocalServiceUtil.getCreditLineStatement(creditStatementIndex);
                }
            }
            else
            {
                creditLineStatement = CreditLineStatementLocalServiceUtil.getUnrecoveredCreditLine(subscriber.getSubscriberIndex(), false);
            }
        }
        catch (SystemException | AlepoRollBackException | PortalException | AlepoCustomException e)
        {
            logger.error("Error occurred in fetching credit line: " + e.getMessage());
        }
        return creditLineStatement;
    }


    /**
     * Retrieves a singleton instance of the TransitionAction class. This method ensures
     * that only one instance of the TransitionAction is used throughout the application,
     * following the singleton design pattern.
     *
     * @return The singleton instance of the TransitionAction class.
     *
     * @AIGeneratedComment.
     */
    public static TransitionAction<Subscriber, SubscriberState, SubscriberEvents> getInstance()
    {
        return new PostAmountTransition();
    }


    /**
     * Provides a guard for maintaining a subscriber in a suspended state. This method is
     * used when certain conditions must be checked before keeping a subscriber in the
     * suspended state, possibly involving a different type of suspension or additional
     * conditions.
     *
     * @return An instance of Guard that can be used to ensure the subscriber remains in
     *         the suspended state.
     *
     * @AIGeneratedComment.
     */
    public static Guard<Subscriber, SubscriberState, SubscriberEvents> getSuspendedToSuspendedSubscriberGuard()
    {
        return new SuspendedSubscriberPostAmount(SubscriberState.SUSPENDED, SubscriberState.SUSPENDED);
    }


    /**
     * Provides a guard for transitioning a suspended subscriber to an active state. This
     * static method creates a guard that checks if the conditions are met for a
     * subscriber to move from a suspended state to an active one.
     *
     * @return An instance of Guard that can be used to control the state transition.
     *
     * @AIGeneratedComment.
     */
    public static Guard<Subscriber, SubscriberState, SubscriberEvents> getSuspendedToActiveSubscriberGuard()
    {
        return new SuspendedSubscriberPostAmount(SubscriberState.SUSPENDED, SubscriberState.ACTIVE);
    }


    /**
     * Provides a guard for transitioning a suspended subscriber to an inactive state. The
     * guard encapsulates the logic to determine if this transition should be allowed
     * based on the current state of the subscriber and other conditions.
     *
     * @return An instance of Guard that can be used to control the state transition.
     *
     * @AIGeneratedComment.
     */
    public static Guard<Subscriber, SubscriberState, SubscriberEvents> getSuspendedToInActiveSubscriberGuard()
    {
        return new SuspendedSubscriberPostAmount(SubscriberState.SUSPENDED, SubscriberState.INACTIVE);
    }

    /**
     * A static nested class that implements the Guard interface to define conditions for
     * transitioning a subscriber from one state to another, specifically when dealing
     * with suspended subscribers and postpaid amounts.
     *
     * @AIGeneratedComment.
     *
     * @author jitendra.jaware
     */
    private static class SuspendedSubscriberPostAmount implements Guard<Subscriber, SubscriberState, SubscriberEvents>
    {

        private SubscriberState allowedFromState;
        private SubscriberState allowedToState;


        /**
         * Constructs a new SuspendedSubscriberPostAmount instance with specified from and
         * to states. This constructor is typically used for creating a guard that will
         * check conditions for a subscriber transitioning from a suspended state with a
         * postpaid amount.
         *
         * @param fromState The initial state of the subscriber before the transition.
         * @param toState The final state of the subscriber after the transition.
         *
         * @AIGeneratedComment.
         */
        public SuspendedSubscriberPostAmount(SubscriberState fromState, SubscriberState toState)
        {
            this.allowedFromState = fromState;
            this.allowedToState = toState;
        }


        /**
         * Retrieves the description of the current state or event. This method may be
         * used to provide human-readable details about the state or event.
         *
         * @return A string representing the description.
         *
         * @AIGeneratedComment.
         */
        @Override
        public String getDescription()
        {
            return "Guard for suspended subscriber";
        }


        /**
         * Determines if the state transition for a subscriber is satisfied based on the
         * given parameters. It checks if the subscriber can move from one state to
         * another when a specific event occurs.
         *
         * @param subscriber The subscriber whose state transition is to be evaluated.
         * @param fromState The current state of the subscriber.
         * @param toState The state to which the subscriber is attempting to transition.
         * @param event The event that triggers the state transition.
         * @param context Additional context that may be required for evaluating the
         *            transition.
         * @return True if the transition is satisfied, false otherwise.
         *
         * @AIGeneratedComment.
         */
        @Override
        public boolean isStatisfied(Subscriber subscriber, SubscriberState fromState, SubscriberState toState, SubscriberEvents event,
                StateFullContext context)
        {
            LogFactoryUtil.getLog(this.getClass()).debug("Transition " + allowedFromState + " : " + allowedToState);
            try
            {
                float subscriberBalance = (float) subscriber.fetchBalance();
                float amount = GetterUtil.getFloat((String) context.getValue("amount"));
                if (context.getValue("transactionType").toString().equalsIgnoreCase("Debit"))
                {
                    amount = -amount;
                }
                subscriberBalance = (subscriberBalance + amount);
                if (subscriberBalance >= 0 && subscriber.isUserActive() && allowedToState == SubscriberState.ACTIVE)
                {
                    return true;
                }
                else if (subscriberBalance < 0 && subscriber.isUserActive() && allowedToState == SubscriberState.SUSPENDED)
                {
                    return true;
                }
                else if (subscriberBalance < 0 && !subscriber.isUserActive() && allowedToState == SubscriberState.SUSPENDED)
                {
                    return true;
                }
                else if (subscriberBalance >= 0 && !subscriber.isUserActive() && allowedToState == SubscriberState.INACTIVE)
                {
                    return true;
                }
            }
            catch (PortalException exception)
            {
                LogFactoryUtil.getLog(this.getClass()).error(exception);
                return false;
            }
            catch (SystemException exception)
            {
                LogFactoryUtil.getLog(this.getClass()).error(exception);
                return false;
            }
            return false;
        }
    }
}

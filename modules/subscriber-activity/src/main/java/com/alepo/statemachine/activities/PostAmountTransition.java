/*
 * Alepo Copyright
 */
package com.alepo.statemachine.activities;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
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
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.CreditLineStatementLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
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
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;


/**
 * The class PostAmountTransition implements transition action to post the transition
 * state details for suspended, active and inactive subscribers.
 */
public class PostAmountTransition implements TransitionAction<Subscriber, SubscriberState, SubscriberEvents>
{

    private static Log logger = LogFactoryUtil.getLog(PostAmountTransition.class);


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.stateful.TransitionAction#process(java.lang.Object,
     * java.lang.Object, java.lang.Object, java.lang.Object,
     * com.alepo.stateful.context.StateFullContext)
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
            if (transactionType.equalsIgnoreCase("Credit"))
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
            if (creditLineStatement != null)
            {
                if (!creditLineStatement.getFeeRecovered() && creditLineStatement.getChargeToRecover() >= 0)
                {
                    double amountToRecover = creditLineStatement.getChargeToRecover();
                    logger.info(amountToRecover + " : amountToRecover");
                    logger.info(amount + " : amount post for recovery");
                    if (amount < amountToRecover)
                    {
                        throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_MINIMUM_RECHARGE_FOR_CREDITLINE,
                                String.valueOf(amountToRecover));
                    }
                    else
                    {
                        BankInstancesLocalServiceUtil.resetCreditLine(creditLineStatement.getBankInstanceIndex(),
                                creditLineStatement.getCreditLine());
                        creditLineStatement.setChargeToRecover(0);
                        creditLineStatement.setCreditLine(0);
                        creditLineStatement.setFeeRecovered(true);
                        creditLineStatement.setReset(true);
                        CreditLineStatementLocalServiceUtil.updateCreditLineStatement(creditLineStatement);
                        ctx.setValue("recoveryAmount", amountToRecover);
                        amount = amount - amountToRecover;
                    }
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
     * Returns the single instance of post amount transition.
     * 
     * @return single instance of PostAmountTransition
     */
    public static TransitionAction<Subscriber, SubscriberState, SubscriberEvents> getInstance()
    {
        return new PostAmountTransition();
    }


    /**
     * Returns the suspended subscriber post amount details.
     * 
     * @return the suspended to suspended subscriber guard
     */
    public static Guard<Subscriber, SubscriberState, SubscriberEvents> getSuspendedToSuspendedSubscriberGuard()
    {
        return new SuspendedSubscriberPostAmount(SubscriberState.SUSPENDED, SubscriberState.SUSPENDED);
    }


    /**
     * Returns the active subscriber post amount details.
     * 
     * @return the suspended to active subscriber guard
     */
    public static Guard<Subscriber, SubscriberState, SubscriberEvents> getSuspendedToActiveSubscriberGuard()
    {
        return new SuspendedSubscriberPostAmount(SubscriberState.SUSPENDED, SubscriberState.ACTIVE);
    }


    /**
     * Returns the inactive subscriber post amount details.
     * 
     * @return the suspended to active subscriber guard
     */
    public static Guard<Subscriber, SubscriberState, SubscriberEvents> getSuspendedToInActiveSubscriberGuard()
    {
        return new SuspendedSubscriberPostAmount(SubscriberState.SUSPENDED, SubscriberState.INACTIVE);
    }

    /**
     * The class SuspendedSubscriberPostAmount.
     */
    private static class SuspendedSubscriberPostAmount implements Guard<Subscriber, SubscriberState, SubscriberEvents>
    {

        /** The allowed from state. */
        private SubscriberState allowedFromState;
        /** The allowed to state. */
        private SubscriberState allowedToState;


        /**
         * Instantiates a new suspended subscriber post amount.
         * 
         * @param fromState the from state
         * @param toState the to state
         */
        public SuspendedSubscriberPostAmount(SubscriberState fromState, SubscriberState toState)
        {
            this.allowedFromState = fromState;
            this.allowedToState = toState;
        }


        /*
         * (non-Javadoc)
         * 
         * @see com.alepo.stateful.Guard#getDescription()
         */
        @Override
        public String getDescription()
        {
            return "Guard for suspended subscriber";
        }


        /*
         * (non-Javadoc)
         * 
         * @see com.alepo.stateful.Guard#isStatisfied(java.lang.Object, java.lang.Object,
         * java.lang.Object, java.lang.Object,
         * com.alepo.stateful.context.StateFullContext)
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

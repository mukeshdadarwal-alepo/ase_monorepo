/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.aspect;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.billing.service.CurrencyExchangeRatesLocalServiceUtil;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.CreditLineStatement;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.CreditLineStatementLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.FinancialTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.lang.StringUtils;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.annotation.SuppressAjWarnings;


/**
 * The class FinancialTransactionsAdvice maintains the cross cutting concerns for adding
 * entry in Financial Transaction. For UPB and Main Wallet Bank.
 */
@Aspect
@SuppressAjWarnings("adviceDidNotMatch")
public class FinancialTransactionsAdvice
{

    /** The Constant LOGGER. */
    private static final Log logger = LogFactoryUtil.getLog(FinancialTransactionsAdvice.class.getName());


    /**
     * Cross cutting concern to add a new add FinancialTransactions.
     *
     * @param jp the jp
     *
     */
    @Pointcut("within(com.alepo.se.crm.subscriber.service.impl.*) && execution(* com.alepo.se.crm.subscriber.service.impl.SubscriberLocalServiceImpl.updateSubscriberPaymentBalance(..))")
    public void updateSubscriberPaymentBalancePointcut()
    {
    }

    /**
     * Adds a financial transaction entry for a subscriber when their payment balance is updated.
     * This method is triggered as an aspect after the execution of the `updateSubscriberPaymentBalance` method
     * in the `SubscriberLocalServiceImpl` class.
     *
     * @param jp the join point representing the `updateSubscriberPaymentBalance` method execution
     * @throws AlepoRollBackException if an error occurs during the transaction processing
     */

    @AfterReturning("updateSubscriberPaymentBalancePointcut()")
    public void addFinancialTransactions(JoinPoint jp) throws AlepoRollBackException
    {
        if (jp.getArgs()[0] instanceof Subscriber)
        {
            Subscriber subscriber = (Subscriber) jp.getArgs()[0];
            double amount = (double) jp.getArgs()[1];
            try
            {
                logger.debug("Subscriber : " + subscriber + " amount : " + amount);
                /*
                 * DelegateContext ctx =
                 * DelegateHandlerThreadLocal.getThreadObect().getContext(); if
                 * (ctx.containsKey("amount")) { amount =
                 * GetterUtil.getDouble(String.valueOf(ctx.getValue("amount"))); }
                 */
                if (!subscriber.isPrepaid())
                {
                    addFinancialTransaction(subscriber.getSubscriberIndex(), amount, "UPB");
                }
            }
            catch (PortalException | SystemException e)
            {
                logger.error(e.getMessage());
                logger.trace(e);
            }
        }
    }


    /**
     * Adds a financial transaction entry for a subscriber's main wallet when the wallet balance is debited
     * or a user bank log is added.
     * This method is triggered as an aspect after the execution of the `debitWalletBalance` method in the
     * `BankInstancesLocalServiceImpl` class or the `addUserBankLog` method in the `UserBankLogLocalServiceImpl` class.
     *
     * @param jp the join point representing the `debitWalletBalance` or `addUserBankLog` method execution
     * @throws AlepoRollBackException if an error occurs during the transaction processing
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.subscriber.service.impl.*) && (execution(* com.alepo.se.crm.subscriber.service.impl.BankInstancesLocalServiceImpl.debitWalletBalance(..)) || execution(* com.alepo.se.crm.subscriber.service.impl.UserBankLogLocalServiceImpl.addUserBankLog(..))) ")
    public void addFinancialTransactionsForMainWallet(JoinPoint jp) throws AlepoRollBackException
    {
        double amount = 0d;
        if (jp.getArgs()[0] instanceof Subscriber)
        {
            // This is debitWalletBalance case
            Subscriber subscriber = (Subscriber) jp.getArgs()[0];
            amount = (double) jp.getArgs()[1];
            addFinancialTransaction(subscriber.getSubscriberIndex(), -amount, "WALLET");
        }
        else if (DelegateHandlerThreadLocal.getThreadObect().getContext() != null && jp.getArgs().length >= 3)
        {
            // Normal userBankLong case
            long userIndex = GetterUtil.getLong((String) jp.getArgs()[0]);
            long bankTypeIndex = (long) jp.getArgs()[2];
            amount = (double) jp.getArgs()[1];
            BankTypes type = null;
            try
            {
                type = BankTypesLocalServiceUtil.getBankTypes(bankTypeIndex);
            }
            catch (PortalException | SystemException e)
            {
                logger.error(e.getMessage());
                logger.trace(e);
            }
            if (StringUtils.isNotBlank(type.getCreditLimitTokenLabel()) && type.getCreditLimitTokenLabel().equalsIgnoreCase("UBP"))
            {
                DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
                if (ctx.containsKey("Charge"))
                {
                    amount = GetterUtil.getDouble(String.valueOf(ctx.getValue("Charge")));
                }
                else if (ctx.containsKey("transactionValue"))
                {
                    amount = GetterUtil.getDouble(String.valueOf(ctx.getValue("transactionValue")));
                }
                else if (ctx.containsKey("amount"))
                {
                    amount = GetterUtil.getDouble(String.valueOf(ctx.getValue("amount")));
                }
                addFinancialTransaction(userIndex, amount, "WALLET");
            }
        }
    }


    /**
     * Adds a financial transaction entry for a subscriber's UPB (User Payment Balance) when the account is debited.
     * This method is triggered as an aspect before the execution of the `debitAccount` method in the
     * `SubscriberLocalServiceImpl` class.
     *
     * @param jp the join point representing the `debitAccount` method execution
     * @throws AlepoRollBackException if an error occurs during the transaction processing
     */
    @Before("execution(* com.alepo.se.crm.subscriber.service.impl.SubscriberLocalServiceImpl.debitAccount(..))")
    public void addFinancialTransactionsForWithOnlyDebitCall(JoinPoint jp) throws AlepoRollBackException
    {
        // Debit Account from userPaymentBalance
        if (jp.getArgs()[0] instanceof Subscriber)
        {
            Subscriber subscriber = (Subscriber) jp.getArgs()[0];
            Double amount = (double) jp.getArgs()[1];
            double balanceDebitingFromUPB = subscriber.getUserPaymentBalance() - amount;
            if (balanceDebitingFromUPB >= 0)
            {
                addFinancialTransaction(subscriber.getSubscriberIndex(), -amount, "UPB");
            }
            else if (subscriber.getUserPaymentBalance() > 0)
            {
                amount = amount - subscriber.getUserPaymentBalance();
                addFinancialTransaction(subscriber.getSubscriberIndex(), -amount, "UPB");
            }
        }
    }


    public void addFinancialTransaction(Long subscriberIndex, Double amount, String deductionFrom)
    {
        try
        {
            long operationsEvent = 0l;
            long transactionType = 2;
            long paymentNumber = 0l;
            Double amountValue = amount;
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
            double totalInPreferredCurrency = 0;
            double balance = subscriber.fetchBalance();
            if (amountValue > 0)
            {
                transactionType = 2;
            }
            else
            {
                amountValue *= -1;
                transactionType = 1;
            }
            String operationCode = "addFinancialTransactions";
            Date currentDate;
            String operationComment = "";
            String performBy = "Customer Care";
            DateFormat dateFormat = new SimpleDateFormat(AjaxHelper.getAlepoDateTimeFormat());
            currentDate = dateFormat.parse(dateFormat.format(new Date()));
            DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
            boolean isCreditlineRecovered = true;
            if (ctx != null)
            {
                isCreditlineRecovered = !ctx.containsKey("amountNotRecovered");
                operationCode = ctx.getOperationCode();
                OperationsEvent operationEvents = OperationsEventLocalServiceUtil.getOperationsEvent(operationCode);
                operationsEvent = operationEvents.getOperationsEventIndex();
                performBy = ctx.getUser().getScreenName();
                currentDate = dateFormat.parse(dateFormat.format(ctx.getDateStamp()));
                if (ctx.containsKey("invoiceNo"))
                {
                    paymentNumber = GetterUtil
                            .getLong(String.valueOf(DelegateHandlerThreadLocal.getThreadObect().getContext().getValue("invoiceNo")));
                }
                else if (ctx.containsKey("paymentNumber"))
                {
                    paymentNumber = GetterUtil.getLong(String.valueOf(ctx.getValue("paymentNumber")));
                }
                if (ctx.containsKey(("transactionType")))
                {
                    if (String.valueOf(ctx.getValue("transactionType")).equalsIgnoreCase("Debit"))
                    {
                        transactionType = 1;
                    }
                    else if (String.valueOf(ctx.getValue("transactionType")).equalsIgnoreCase("Credit"))
                    {
                        transactionType = 2;
                    }
                }
                if (ctx.containsKey("operationComment"))
                {
                    operationComment = String.valueOf(DelegateHandlerThreadLocal.getThreadObect().getContext().getValue("operationComment"));
                }
                else if (ctx.containsKey("remark"))
                {
                    operationComment = String.valueOf(DelegateHandlerThreadLocal.getThreadObect().getContext().getValue("remark"));
                }
                totalInPreferredCurrency = getTotalInPreferredCurrency(ctx, subscriberIndex, amountValue);
            }
            FinancialTransactionsLocalServiceUtil.addFinancialTransactions(currentDate, operationsEvent, amountValue, transactionType,
                    subscriberIndex, performBy, balance, totalInPreferredCurrency, operationComment, paymentNumber);
            String allowUpfrontRecoveryFlag = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "RecoverCreditLine",
                    "AllowUpfrontRecovery");
            boolean IsAllowUpfrontRecoveryFlag = GetterUtil.getBoolean(allowUpfrontRecoveryFlag, false);
            if (transactionType != 1 && isCreditlineRecovered && IsAllowUpfrontRecoveryFlag)
            {
                resetCreditLine(subscriberIndex, amountValue);
            }
        }
        catch (Exception e)
        {
            logger.error(e.getMessage());
            logger.trace(e);
        }
    }


    private double getTotalInPreferredCurrency(DelegateContext ctx, long subscriberIndex, double amount)
    {
        double totalInPreferredCurrency = 0;
        String foreignCurrency = "";
        JSONObject convertCurrency = null;
        if (ctx != null)
        {
            try
            {
                if (ctx.containsKey("currency") && StringUtils.isNotBlank(ctx.getValue("currency").toString()))
                {
                    foreignCurrency = ctx.getValue("currency").toString();
                }
                else if (ctx.containsKey("exchangeCurrency") && StringUtils.isNotBlank(ctx.getValue("exchangeCurrency").toString()))
                {
                    foreignCurrency = ctx.getValue("currency").toString();
                }
                if (StringUtils.isNotBlank(foreignCurrency))
                {
                    if (ctx.containsKey("invoiceNumber") && StringUtils.isNotBlank(ctx.getValue("invoiceNumber").toString()))
                    {
                        Long invoiceNumber = Long.parseLong(ctx.getValue("invoiceNumber").toString());
                        convertCurrency = CurrencyExchangeRatesLocalServiceUtil.convertCurrencyForBill(subscriberIndex, invoiceNumber,
                                foreignCurrency);
                    }
                    else
                    {
                        convertCurrency = CurrencyExchangeRatesLocalServiceUtil.convertCurrency(amount, foreignCurrency);
                    }
                }
                if (convertCurrency != null)
                {
                    totalInPreferredCurrency = Double.valueOf(convertCurrency.getString("totalAmountToPost"));
                }
            }
            catch (AlepoRollBackException e)
            {
                logger.error(e.getMessage());
                logger.trace(e);
            }
        }
        return totalInPreferredCurrency;
    }


    public void resetCreditLine(Long subscriberIndex, Double amount) throws AlepoRollBackException
    {
        CreditLineStatement creditLineStatement = null;
        try
        {
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
            int isRecovery = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("RecoverCreditLine", "Recovery", "Message.properties"));
            creditLineStatement = CreditLineStatementLocalServiceUtil.getUnrecoveredCreditLine(subscriberIndex, false);
            if (subscriber != null && creditLineStatement != null && isRecovery != 0)
            {
                if (subscriber.fetchBalance() >= 0 || creditLineStatement.getCharge() <= amount)
                {
                    logger.debug("Resetting CreditLine" + creditLineStatement.getStatementIndex() + "for Subscriber:" + subscriber.getSubscriberId());
                    DelegateContext ctx = new DelegateContext();
                    ctx.setValue("subscriberIndex", subscriberIndex);
                    ctx.setOperationCode("ResetCreditLine");
                    DelegateHandler.getInstance().process(ctx);
                }
            }
        }
        catch (NoSuchSubscriberException e)
        {
            logger.debug("error in fetch::" + e.getMessage());
        }
        catch (PortalException | SystemException e)
        {
            logger.error(e.getMessage());
            logger.trace(e);
        }
    }
}
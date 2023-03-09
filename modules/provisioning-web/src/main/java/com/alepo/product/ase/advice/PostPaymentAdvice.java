/*
 * Alepo Copyright
 */
package com.alepo.product.ase.advice;

import org.aspectj.lang.JoinPoint;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.ase.utils.PipelineOperationsConstants;
import com.alepo.constants.SubscriberState;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateHandlerThreadLocal;
import com.alepo.delegate.service.facade.ExternalAPIMethodCallFacade;
import com.alepo.product.ase.common.utils.LiferayExtensionHelper;
import com.alepo.product.ase.model.Affiliates;
import com.alepo.product.ase.model.CashRegister;
import com.alepo.product.ase.model.Payments;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.AffiliatesLocalServiceUtil;
import com.alepo.product.ase.service.CashRegisterLedgerLocalServiceUtil;
import com.alepo.product.ase.service.CashRegisterLocalServiceUtil;
import com.alepo.product.ase.service.PaymentsLocalServiceUtil;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * The class FinancialTransactionsAdvice maintains the cross cutting concerns for adding
 * entry in Financial Transaction. For UPB and Main Wallet Bank.
 */
public class PostPaymentAdvice
{

    /** The Constant LOGGER. */
    private static final Log logger = LogFactoryUtil.getLog(PostPaymentAdvice.class.getName());


    /**
     * Cross cutting concern to add a new add FinancialTransactions.
     *
     * @param jp the jp
     *
     */
    public void postPaymentAdvice(JoinPoint jp) throws Throwable
    {
        DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
        if (ctx != null && (ctx.getOperationCode().equalsIgnoreCase(PipelineOperationsConstants.POSTAMOUNT)
                || ctx.getOperationCode().equals(PipelineOperationsConstants.POSTAMOUNTWSRC)))
        {
            // DelegateResponse response = (DelegateResponse) objectToLog;
            Payments payment = (Payments) jp.getArgs()[0];
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            payment = PaymentsLocalServiceUtil.getLastPayment(subscriber.getSubscriberIndex());
            //SER-9516 :Handling Payment Number for Affiliate Login
            if (ctx.containsKey("affiliateIndex"))
            {
                Affiliates aff = AffiliatesLocalServiceUtil.getAffiliates(GetterUtil.get(ctx.getStringValue("affiliateIndex"), 0l));
                logger.debug("Affiliate User Index : " + aff.getUserIndex());
                payment = PaymentsLocalServiceUtil.getLastPayment(aff.getUserIndex());
                logger.debug("Payment of affiliate : " + payment);
            }
            else
            {
                payment = PaymentsLocalServiceUtil.getLastPayment(subscriber.getSubscriberIndex());
            }
            logger.info("Advice called for " + payment);
            boolean isPrepaidUser = true;
            if(!subscriber.isIsAffiliate()) {
                isPrepaidUser = subscriber.isPrepaid();
            }
            if (!isPrepaidUser && subscriber.getAccountStatus() == SubscriberState.DUNNING.getIntValue()
                    && !"Debit".equalsIgnoreCase(ctx.getStringValue("transactionType")))
            {
                ctx.setValue("paymentNumber", payment.getPaymentNumber());
                callCM(ctx);
            }
            Affiliates postPaymentForAffiliates = AffiliatesLocalServiceUtil.getAffiliates(subscriber.getSubscriberId());
            // cash Register not for postPayment done for affiliate.
            long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
            Affiliates affiliates = postPaymentForAffiliates == null && loggedInAffiliateIndex > 0
                    ? AffiliatesLocalServiceUtil.getAffiliates(loggedInAffiliateIndex)
                    : null;
            if (affiliates != null)
            {
                cashRegister(ctx, affiliates, payment.getPaymentNumber().intValue());
            }
        }
    }


    public void callCM(DelegateContext ctx) throws AlepoCustomException, PortalException, SystemException
    {
        ExternalAPIMethodCallFacade methodCall = new ExternalAPIMethodCallFacade("CM");
        (new Thread(Thread.currentThread().getName() + " - CMCallPostAmount-ExecutorThread")
        {

            public void run()
            {
                try
                {
                    methodCall.postPayment(ctx);
                    logger.info("CM called.");
                }
                catch (Exception e)
                {
                    logger.error(e.getMessage());
                }
            }
        }).start();
    }


    public void cashRegister(DelegateContext ctx, Affiliates affiliate, int paymentNumber)
            throws AlepoCustomException, PortalException, SystemException
    {
        String screenName = LiferayExtensionHelper.getLoggedInUserScreenName();
        (new Thread(Thread.currentThread().getName() + " - cashRegisterPostAmount-ExecutorThread")
        {

            public void run()
            {
                try
                {
                    if (affiliate.getPartnerType() != 3)
                    {
                        double amount = GetterUtil.getDouble(ctx.getStringValue("amount"));
                        String transactionType = ctx.getStringValue("transactionType");
                        if ("Debit".equalsIgnoreCase(transactionType))
                        {
                            amount = -amount;
                        }
                        String remarks = ctx.getStringValue("operationComment");
                        remarks += " This payment is made against postpayment with  payment number = " + paymentNumber;
                        int paymentMethod = GetterUtil.getInteger(ctx.getStringValue("paymentMethod"));
                        CashRegister cashRegister = CashRegisterLocalServiceUtil.getCashRegisterAsignee(screenName);
                        if (paymentMethod == 0)
                        {
                            cashRegister.setCurrentBalance(cashRegister.getCurrentBalance() + amount);
                            CashRegisterLocalServiceUtil.updateCashRegister(cashRegister);
                        }
                        CashRegisterLedgerLocalServiceUtil.logCashRegisterLedger(cashRegister.getPrimaryKey(), amount, transactionType, remarks, null,
                                screenName, ctx.getOperationCode(), paymentMethod, paymentNumber, null, 0);
                        logger.info("cashRegister gets created...");
                    }
                    else
                    {
                        logger.info("Cash Register functionality is aplicable for internal affiliates only");
                    }
                }
                catch (Exception e)
                {
                    logger.error(e.getMessage());
                }
            }
        }).start();
    }
}

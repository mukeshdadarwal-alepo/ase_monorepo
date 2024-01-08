/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import java.text.DecimalFormat;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.product.ase.model.Affiliates;
import com.alepo.product.ase.model.Bills;
import com.alepo.product.ase.model.OperationsEvent;
import com.alepo.product.ase.model.Payments;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.model.SubscriberDetail;
import com.alepo.product.ase.model.impl.PaymentsImpl;
import com.alepo.product.ase.processor.AffiliateAllowedStateUtil;
import com.alepo.product.ase.service.AffiliatesLocalServiceUtil;
import com.alepo.product.ase.service.BillsLocalServiceUtil;
import com.alepo.product.ase.service.OperationsEventLocalServiceUtil;
import com.alepo.product.ase.service.PaymentsLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.BillingErrorKeys;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.porcessor.history.SubscriberOperationsHistoryUtil;
import com.alepo.se.crm.subscriber.activity.processor.affiliate.AffiliateManageBalanceFacade;
import com.alepo.se.crm.subscriber.processor.SubscriberUtil;
import com.alepo.utils.UIHelper;
import com.liferay.counter.service.CounterLocalServiceUtil;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.LocaleUtil;


/**
 * The class ValidateAndDebitAffiliateBalance is used to validate post amount operation
 * and perform the debit operation for an affiliate.
 */
public class ValidateAndDebitAffiliateBalance extends RequestProcessor
{

    boolean paymentReponsible = true;
    SubscriberDetail subscriberDetail = null;


    /**
     * Instantiates a new debit affiliate balance.
     * 
     * @throws Exception the exception
     */
    public ValidateAndDebitAffiliateBalance(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        if (StringUtils.isEmpty(configurationParam))
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_PRINTMESSAGE, "Invalid configuration parameter:" + configurationParam);
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response = AffiliateAllowedStateUtil.validateAffiliateState(ctx, getConfigurationParamName());
        if (!response.getStatusKey().equals(BasicErrorCodes.KEY_SUCCESS))
        {
            return response;
        }
        return debitAffiliateBalance(ctx, response);
    }


    /**
     * Returns the affiliate details.
     * 
     * @param ctx the ctx
     * @return the delegate response
     */
    private DelegateResponse debitAffiliateBalance(DelegateContext ctx, DelegateResponse response)
    {
        try
        {
            validateRequestParameters(ctx);
            Affiliates aff = getAffilate(ctx);
            if (aff != null)
            {
                String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                        "associateAffiliateWithPlan");
                boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
                Subscriber affSubscriber = SubscriberLocalServiceUtil.getSubscriber(aff.getUserIndex());
                float postedAmount = 0;
                // affiliatePostedAmount used to log payment entry, as there is
                // conversion already in post payment method on transaction type
                // transaction reversed to log correct payment for affiliate
                postedAmount = ctx.containsKey("invoiceAmount")
                        ? GetterUtil.get(ctx.getStringValue("invoiceAmount"), 0f)
                        : GetterUtil.get(ctx.getStringValue("amount"), 0f);
                double UPB = 0;
                double maxDebt = 0;
                if (isAssociateAffiliateWithPlan)
                {
                    UPB = affSubscriber.getUserPaymentBalance();
                    maxDebt = affSubscriber.getMaxDebt();
                }
                else
                {
                    UPB = aff.getUserPaymentBalance();
                    maxDebt = aff.getCreditLimit();
                }
                if (postedAmount > UPB + maxDebt)
                {
                    response.setStatusKey(ctx.getOperationCode(),
                            SubscriberActivityErrorKeys.KEY_AFFILAITE_DOES_NOT_HAVE_ENOUGH_BALANCE_FOR_POST_PAYMENT);
                    return response;
                }
                logger_.info("Debiting Amount [" + postedAmount + "] from Affilate Balance of [" + UPB + "]");
                if (isAssociateAffiliateWithPlan)
                {
                    SubscriberLocalServiceUtil.updateSubscriberPaymentBalance(affSubscriber, postedAmount * -1);
                }
                else
                {
                    DecimalFormat df = new DecimalFormat(ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf").get("currencyFormat"));
                    double updatedUBP = -1 * postedAmount + aff.getUserPaymentBalance();
                    aff.setUserPaymentBalance(GetterUtil.getDouble(df.format(updatedUBP), 0));
                    AffiliatesLocalServiceUtil.updateAffiliates(aff);
                }
                logPayments(ctx, affSubscriber.getSubscriberIndex().intValue(), postedAmount);
            }
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e.getMessage());
            response.setStatus(e);
        }
        catch (PortalException e)
        {
            logger_.error(e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED, "Error in processing Afilliate Balance");
        }
        catch (SystemException e)
        {
            logger_.error(e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED, "Error in processing Afilliate Balance");
        }
        logCreditEntryLogAffiliate(ctx, response);
        return response;
    }


    public void logCreditEntryLogAffiliate(DelegateContext ctx, DelegateResponse response)
    {
        DelegateContext ctxNew = new DelegateContext();
        if (response.getStatusCode() == 0)
        {
            try
            {
                Affiliates affiliate = getAffilate(ctx);
                if (affiliate != null)
                {
                    String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                            "associateAffiliateWithPlan");
                    boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
                    if (isAssociateAffiliateWithPlan)
                    {
                        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(affiliate.getAffiliateName());
                        ctxNew.setValue("userPaymentBalance", subscriber.getUserPaymentBalance());
                    }
                    else
                    {
                        ctxNew.setValue("userPaymentBalance", affiliate.getUserPaymentBalance());
                    }
                    ctxNew.setValue("affiliateIndex", ctx.getValue("affiliateIndex"));
                    ctxNew.setValue("subscriberId", affiliate.getAffiliateName());
                    ctxNew.setValue("Amount", ctx.getValue("amount"));
                    ctxNew.setValue("transactionType", "Debit");
                    ctxNew.setValue("operationComment", ctx.getValue("operationComment"));
                    OperationsEvent operationsEvent = OperationsEventLocalServiceUtil.getOperationsEvent("postAmount");
                    SubscriberOperationsHistoryUtil.writeOperationsHistory("postAmount", operationsEvent, ctxNew);
                }
            }
            catch (Exception e)
            {
                logger_.error(e.getMessage());
            }
        }
    }


    public void logPayments(DelegateContext ctx, int subscriberIndex, float amountToPost)
    {
        try
        {
            long pKey = CounterLocalServiceUtil.increment(Payments.class.getName());
            Payments payment = (Payments) UIHelper.getObject(ctx.getKeyparamMap(), PaymentsImpl.class);
            payment.setUserIndex(subscriberIndex);
            payment.setAmount(amountToPost);
            payment.setPaymentInfo2(ctx.getStringValue("invoiceNumber"));
            payment.setPrimaryKey(pKey);
            payment = PaymentsLocalServiceUtil.postPayment(payment, ctx.getUser().getScreenName(),
                    GetterUtil.getString((String) ctx.getValue("description")), null, "Debit");
            logger_.debug("Payment logged for Affiliate: " + payment.toString());
        }
        catch (PortalException e)
        {
            logger_.error(e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error(e.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e.getErrorMessage());
        }
        catch (AlepoCustomException e)
        {
            logger_.error(e.getErrorMessage());
        }
    }


    private void validateRequestParameters(DelegateContext ctx) throws AlepoRollBackException, PortalException, SystemException
    {
        try
        {
            subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(GetterUtil.getLong(ctx.getValue("subscriberIndex") + ""));
            paymentReponsible = subscriberDetail.getPaymentResponsible();
        }
        catch (Exception e)
        {
            logger_.error(e.getMessage());
        }
        if (!ctx.containsKey("transactionType") && (!ctx.containsKey("amount") || !ctx.containsKey("invoiceNumber")))
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "(amount,transactionType)");
        }
        if (!ctx.getStringValue("transactionType").equalsIgnoreCase("Debit")
                && !ctx.getStringValue("transactionType").toString().equalsIgnoreCase("Credit"))
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_INVALID_VALUE, ctx.getValue("transactionType").toString(), "transactionType");
        }
        if (ctx.containsKey("invoiceNumber") && StringUtils.isNotBlank(ctx.getStringValue("invoiceNumber")) && ctx.containsKey("amount")
                && NumberUtils.isDigits(ctx.getStringValue("amount")))
        {
            throw new AlepoRollBackException(BillingErrorKeys.KEY_PASS_ONLY_AMOUNT_OR_INVOICENUMBER);
        }
        DelegateResponse response = SubscriberUtil.addSubscriberInContext(ctx);
        if (response.getStatusCode() != 0l)
        {
            throw new AlepoRollBackException(response);
        }
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        boolean isAffiliate = subscriber.getIsAffiliate();
        if (!paymentReponsible && !isAffiliate)
        {
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_PAYMENT_RESPONSIBLE_NOT_PERMITTED,
                    LanguageUtil.get(LocaleUtil.getDefault(), SubscriberActivityErrorKeys.KEY_PAYMENT_RESPONSIBLE_NOT_PERMITTED_MESSAGE));
            throw new AlepoRollBackException(response);
        }
        if (ctx.containsKey("invoiceNumber") && StringUtils.isNotBlank("invoiceNumber"))
        {
            Bills bills = BillsLocalServiceUtil.getBills(Long.parseLong(ctx.getStringValue("invoiceNumber")));
            boolean isActive = bills.getIsActive();
            if (!ctx.containsKey("settleCancelledInvoice") && !isActive)
            {
                throw new AlepoRollBackException(BillingErrorKeys.KEY_PAYMENT_AGAINST_CANCEL_INVOICE);
            }
        }
    }


    private Affiliates getAffilate(DelegateContext ctx)
    {
        if (ctx.containsKey("affiliateIndex"))
        {
            try
            {
                Affiliates aff = AffiliatesLocalServiceUtil.getAffiliates(GetterUtil.get(ctx.getStringValue("affiliateIndex"), 0l));
                return AffiliateManageBalanceFacade.debitBalancePartnerType(aff.getPartnerType()) ? aff : null;
            }
            catch (Exception e)
            {
                logger_.error(e.getMessage());
            }
        }
        return null;
    }
}

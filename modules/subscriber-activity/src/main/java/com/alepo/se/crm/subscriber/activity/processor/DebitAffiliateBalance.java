/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Affiliates;
import com.alepo.product.ase.model.Payments;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.model.impl.PaymentsImpl;
import com.alepo.product.ase.service.AffiliatesLocalServiceUtil;
import com.alepo.product.ase.service.PaymentsLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.BillingErrorKeys;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.affiliate.AffiliateManageBalanceFacade;
import com.alepo.se.crm.subscriber.processor.SubscriberUtil;
import com.alepo.utils.UIHelper;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * The class DebitAffiliateBalance is used to perform the debit operation for an
 * affiliate.
 */
public class DebitAffiliateBalance extends RequestProcessor
{

    /**
     * Instantiates a new debit affiliate balance.
     * 
     * @throws Exception the exception
     */
    public DebitAffiliateBalance() throws Exception
    {
        super(null, false);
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
        return debitAffiliateBalance(ctx);
    }


    /**
     * Returns the affiliate details.
     * 
     * @param ctx the ctx
     * @return the delegate response
     */
    private DelegateResponse debitAffiliateBalance(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        try
        {
            validateRequestParameters(ctx);
            Affiliates aff = getAffilate(ctx);
            if (aff != null)
            {
                Subscriber affSubscriber = SubscriberLocalServiceUtil.getSubscriber(aff.getUserIndex());
                float postedAmount = 0;
                // affiliatePostedAmount used to log payment entry, as there is
                // conversion already in post payment method on transaction type
                // transaction reversed to log correct payment for affiliate
                postedAmount = ctx.containsKey("invoiceAmount")
                        ? GetterUtil.get(ctx.getStringValue("invoiceAmount"), 0f)
                        : GetterUtil.get(ctx.getStringValue("amount"), 0f);
                if (postedAmount > affSubscriber.getUserPaymentBalance())
                {
                    response.setStatusKey(ctx.getOperationCode(),
                            SubscriberActivityErrorKeys.KEY_AFFILAITE_DOES_NOT_HAVE_ENOUGH_BALANCE_FOR_POST_PAYMENT);
                    return response;
                }
                logger_.info("Debiting Amount [" + postedAmount + "] from Affilate Balance of [" + affSubscriber.getUserPaymentBalance() + "]");
                SubscriberLocalServiceUtil.updateSubscriberPaymentBalance(affSubscriber, postedAmount * -1);
                // code to log payment History for affiliate
                logPayments(ctx, affSubscriber.getSubscriberIndex().intValue(), postedAmount);
            }
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e.getMessage());
            response.setStatus(ctx.getOperationCode(), e);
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
        return response;
    }


    public void logPayments(DelegateContext ctx, int subscriberIndex, float amountToPost)
    {
        try
        {
            Payments payment = (Payments) UIHelper.getObject(ctx.getKeyparamMap(), PaymentsImpl.class);
            payment.setUserIndex(subscriberIndex);
            payment.setAmount(amountToPost);
            payment.setPaymentInfo2(ctx.getStringValue("invoiceNumber"));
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


    private void validateRequestParameters(DelegateContext ctx) throws AlepoRollBackException
    {
        if (!ctx.containsKey("transactionType") && (!ctx.containsKey("amount") || !ctx.containsKey("invoiceNumber")))
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "(amount,transactionType)");
        }
        if (!ctx.getStringValue("transactionType").equalsIgnoreCase("Debit")
                && !ctx.getStringValue("transactionType").toString().equalsIgnoreCase("Credit"))
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_INVALID_VALUE, ctx.getValue("transactionType").toString(), "transactionType");
        }
        if (ctx.containsKey("invoiceNumber") && ctx.containsKey("amount"))
        {
            throw new AlepoRollBackException(BillingErrorKeys.KEY_PASS_ONLY_AMOUNT_OR_INVOICENUMBER);
        }
        DelegateResponse response = SubscriberUtil.addSubscriberInContext(ctx);
        if (response.getStatusCode() != 0l)
        {
            throw new AlepoRollBackException(response);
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

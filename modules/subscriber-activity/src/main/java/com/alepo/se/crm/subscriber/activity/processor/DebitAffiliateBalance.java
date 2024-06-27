package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.billing.constants.BillingErrorKeys;
import com.alepo.se.crm.billing.model.Payments;
import com.alepo.se.crm.billing.service.PaymentsLocalServiceUtil;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.affiliate.AffiliateManageBalanceFacade;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.processor.SubscriberUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * Handles the processing of affiliate balance debit requests.
 *
 * This class extends RequestProcessorAbstract and provides functionality to process
 * requests related to debiting the balance of affiliates. It includes methods for
 * validating request parameters, logging payments, and updating affiliate balances.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class DebitAffiliateBalance extends RequestProcessorAbstract
{

    /**
     * Constructor for DebitAffiliateBalance which initializes the necessary components.
     * Throws an exception if initialization fails.
     *
     * @throws Exception if the initialization of internal components encounters an error.
     *
     * @AIGeneratedComment.
     */
    public DebitAffiliateBalance() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request by debiting the affiliate's balance. This is the
     * main entry point for handling the request and orchestrating the debit process.
     *
     * @param ctx The delegate context containing the request details.
     * @return A DelegateResponse with the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return debitAffiliateBalance(ctx);
    }


    /**
     * Attempts to debit the affiliate's balance based on the delegate context. The method
     * constructs a response based on the success or failure of the operation.
     *
     * @param ctx The delegate context containing the affiliate's balance and debit
     *            information.
     * @return A DelegateResponse indicating the result of the debit operation.
     *
     * @AIGeneratedComment.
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
                logPayments(ctx, (int) affSubscriber.getSubscriberIndex(), postedAmount);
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


    /**
     * Logs the payment details for the specified subscriber and amount.
     *
     * @param ctx The delegate context containing the payment information.
     * @param subscriberIndex The index of the subscriber in the context whose payment is
     *            to be logged.
     * @param amountToPost The amount of the payment to be logged.
     *
     * @AIGeneratedComment.
     */
    public void logPayments(DelegateContext ctx, int subscriberIndex, float amountToPost)
    {
        try
        {
            Payments payment = (Payments) UIHelper.getObject(ctx.getKeyparamMap(), Payments.class);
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


    /**
     * Validates the request parameters present in the delegate context. Throws an
     * exception if the validation fails.
     *
     * @param ctx The delegate context containing the request parameters to validate.
     * @throws AlepoRollBackException if the validation of request parameters fails.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves the affiliate associated with the given delegate context.
     *
     * @param ctx The delegate context containing the affiliate information.
     * @return The Affiliates object associated with the context, or null if no affiliate
     *         is found.
     *
     * @AIGeneratedComment.
     */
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

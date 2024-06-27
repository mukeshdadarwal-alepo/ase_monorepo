package com.alepo.se.crm.subscriber.activity.processor.billing;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.billing.service.ManualBillingLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;

import org.apache.commons.lang.StringUtils;


/**
 * The DebitSubscriberProcessor class is responsible for handling the debit operations for
 * subscribers. It extends the RequestProcessorAbstract class and provides implementation
 * for processing debit requests.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class DebitSubscriberProcessor extends RequestProcessorAbstract
{

    private boolean generateInvoice;
    protected final static Log logger = LogFactoryUtil.getLog(DebitSubscriberProcessor.class.getName());


    /**
     * Constructs a new DebitSubscriberProcessor with the provided configuration
     * parameter. The constructor may throw an AlepoCustomException if the configuration
     * is invalid.
     *
     * @param configParam A string representing configuration data for the processor.
     * @throws AlepoCustomException if there is an error with the provided configuration.
     *
     * @AIGeneratedComment.
     */
    public DebitSubscriberProcessor(String configParam) throws AlepoCustomException
    {
        super(configParam, false);
        if (StringUtils.isEmpty(configParam))
        {
            throw new AlepoCustomException("", BasicErrorCodes.KEY_PRINTMESSAGE, "Invalid configuration parameter:" + configParam);
        }
        this.generateInvoice = GetterUtil.getBoolean(configParam);
    }


    /**
     * Initiates the processing of a delegate request based on the given context. This
     * method serves as an entry point for various subscriber debit operations.
     *
     * @param ctx The DelegateContext that contains the details necessary for processing
     *            the request.
     * @return A DelegateResponse with the result of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        return DebitSubscriberProcessor.debitSubscriberAccount(ctx, generateInvoice);
    }


    /**
     * Debits the account of a subscriber based on the delegate context provided. This
     * method serves as a common debit operation, which can be used for different
     * subscriber types.
     *
     * @param ctx The delegate context that contains all necessary information for the
     *            debit operation.
     * @param generateInvoice A boolean indicating whether to generate an invoice for the
     *            transaction.
     * @return A DelegateResponse encapsulating the result of the debit operation.
     *
     * @AIGeneratedComment.
     */
    private static DelegateResponse debitSubscriberAccount(DelegateContext ctx, boolean generateInvoice)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        try
        {
            if (ctx.containsKey(Subscriber.class.getName()))
            {
                try
                {
                    Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
                    boolean isPrepaid = subscriber.isPrepaid();
                    double chargeAmount = GetterUtil.getDouble((String) ctx.getValue("Charge"));
                    String allowUpfrontRecoveryFlag = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "RecoverCreditLine",
                            "AllowUpfrontRecovery");
                    boolean IsAllowUpfrontRecoveryFlag = GetterUtil.getBoolean(allowUpfrontRecoveryFlag, false);
                    if (ctx.getOperationCode().equalsIgnoreCase("debitBalance") && isPrepaid)
                    {
                        double subscriberBalance = subscriber.getUserPaymentBalance();
                        List<BankInstances> walletBanks = subscriber.fetchWalletBanks();
                        if (isPrepaid && !walletBanks.isEmpty())
                        {
                            BankInstances bankInstances = walletBanks.get(0);
                            subscriberBalance = bankInstances.getBalance();
                        }
                        if (subscriberBalance >= 0)
                        {
                            if (IsAllowUpfrontRecoveryFlag)
                            {
                                // check for balance..
                                if (chargeAmount <= 0)
                                {
                                    LogFactoryUtil.getLog(DebitSubscriberProcessor.class)
                                            .debug(String.format("subscriber %s, charge amount is zero or less than, skipping further processing",
                                                    subscriber.getSubscriberId()));
                                    response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
                                }
                                else
                                {
                                    LogFactoryUtil.getLog(DebitSubscriberProcessor.class)
                                            .debug(String.format("subscriber %s, is Prepaid %s", subscriber.getSubscriberId(), isPrepaid + ""));
                                    return DebitSubscriberProcessor.debitPrepaidSubscriber(generateInvoice, subscriber, ctx);
                                }
                            }
                            else
                            {
                                LogFactoryUtil.getLog(DebitSubscriberProcessor.class)
                                        .debug(String.format(
                                                "subscriber %s, balance amount is zero or more than, skipping further processing deduction",
                                                subscriber.getSubscriberId()));
                                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
                            }
                        }
                        else
                        {
                            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INSUFFICIENT_BALANCE,
                                    String.valueOf(subscriberBalance), String.valueOf(chargeAmount));
                        }
                    }
                    else
                    {
                        // check for balance..
                        if (chargeAmount <= 0)
                        {
                            LogFactoryUtil.getLog(DebitSubscriberProcessor.class).debug(String.format(
                                    "subscriber %s, charge amount is zero or less than, skipping further processing", subscriber.getSubscriberId()));
                            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
                        }
                        else
                        {
                            LogFactoryUtil.getLog(DebitSubscriberProcessor.class)
                                    .debug(String.format("subscriber %s, is Prepaid %s", subscriber.getSubscriberId(), isPrepaid + ""));
                            return DebitSubscriberProcessor.debitPrepaidSubscriber(generateInvoice, subscriber, ctx);
                        }
                    }
                }
                catch (AlepoRollBackException exception)
                {
                    throw new AlepoCustomException(ctx.getOperationCode(), exception);
                }
                catch (SystemException exception)
                {
                    logger.error("Failed to debit subscriber balance " + exception);
                    throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_PRINTMESSAGE, exception, exception.getMessage());
                }
                catch (PortalException exception)
                {
                    logger.error("Failed to debit subscriber balance " + exception);
                    throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_PRINTMESSAGE, exception, exception.getMessage());
                }
            }
            else
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "subscriberID/subscriberIndex");
            }
        }
        catch (AlepoCustomException aex)
        {
            LogFactoryUtil.getLog(DebitSubscriberProcessor.class).debug(aex);
            response.setStatus(aex);
        }
        return response;
    }


    /**
     * Conducts the debit process for a postpaid subscriber, optionally generating an
     * invoice. This method adjusts the subscriber's balance and records the transaction
     * as specified.
     *
     * @param generateInvoice A boolean value to determine if an invoice should be
     *            generated.
     * @param subscriber The postpaid subscriber whose account will be debited.
     * @param ctx Contextual information required for the delegate operation.
     * @return A DelegateResponse object representing the result of the debit operation.
     *
     * @AIGeneratedComment.
     */
    private static DelegateResponse debitPostpaidSubscriber(boolean generateInvoice, Subscriber subscriber, DelegateContext ctx)
            throws PortalException, SystemException, AlepoRollBackException
    {
        logger.debug("caling debitPostpaidSubscriberNoBillInAdvance method");
        // postpaid, add manual billing entry
        return DebitSubscriberProcessor.debitPostpaidSubscriberNoBillInAdvance(subscriber, ctx);
    }


    /**
     * Executes the debit transaction for a prepaid subscriber, with the option to
     * generate an invoice.
     *
     * @param generateInvoice Flag indicating whether to generate an invoice for the debit
     *            transaction.
     * @param subscriber The prepaid subscriber whose account is to be debited.
     * @param ctx The context for the delegate operation, including environmental data.
     * @return DelegateResponse indicating the success or failure of the debit process.
     *
     * @AIGeneratedComment.
     */
    private static DelegateResponse debitPrepaidSubscriber(boolean generateInvoice, Subscriber subscriber, DelegateContext ctx)
            throws PortalException, SystemException, AlepoRollBackException
    {
        boolean isBillingCallRequired = GetterUtil.getBoolean(
                SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "eRefillPostpaidBillingCall"), Boolean.TRUE);
        logger.info("Following new flow for eRefill Postpaid Subscriber Billing Call : " + isBillingCallRequired);
        if ((isBillingCallRequired && (!subscriber.isPrepaid() || generateInvoice)) || (!isBillingCallRequired && generateInvoice))
        {
            logger.debug("calling executeBilling method");
            // (old flow with invoice) OR (new flow with postpaid) OR (new flow with
            // prepaid and generate invoice)
            return BillingExecuteProcessor.executeBilling("createInvoice", ctx);
        }
        else
        {
            logger.debug("calling debitBillInAdvanceSubscriberWithoutInvoice method");
            // (old flow and don't generate invoice) OR (new flow with prepaid and don't
            // generate invoice)
            return DebitSubscriberProcessor.debitBillInAdvanceSubscriberWithoutInvoice(subscriber, ctx);
        }
    }


    /**
     * Handles the debit operation for subscribers billed in advance but not requiring an
     * invoice. It updates the subscriber's account balance without creating an invoice
     * record.
     *
     * @param subscriber The subscriber to be debited who is billed in advance.
     * @param ctx The delegate context with necessary information for processing.
     * @return A DelegateResponse with the outcome of the debit action.
     *
     * @AIGeneratedComment.
     */
    public static DelegateResponse debitBillInAdvanceSubscriberWithoutInvoice(Subscriber subscriber, DelegateContext ctx)
            throws PortalException, SystemException, AlepoRollBackException
    {
        DelegateResponse response = DelegateResponse.createResponse();
        double charge = GetterUtil.getDouble(ctx.getStringValue("charge"));
        Subscriber refreshedSubscriber = SubscriberLocalServiceUtil.debitAccount(subscriber, charge);
        ctx.setValue("newObject", refreshedSubscriber);
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        return response;
    }


    /**
     * Processes the debit operation for a postpaid subscriber without generating an
     * advance bill. This method is typically invoked when the billing cycle does not
     * require an advance invoice.
     *
     * @param subscriber The postpaid subscriber to be debited.
     * @param ctx The context of the delegate containing environment and operation
     *            details.
     * @return A DelegateResponse object containing the result of the debit operation.
     *
     * @AIGeneratedComment.
     */
    public static DelegateResponse debitPostpaidSubscriberNoBillInAdvance(Subscriber subscriber, DelegateContext ctx)
            throws PortalException, SystemException, AlepoRollBackException
    {
        DelegateResponse response = DelegateResponse.createResponse();
        float charge = GetterUtil.getFloat(ctx.getStringValue("charge"));
        int glCode = GetterUtil.getInteger(ctx.getStringValue("glCode"));
        String remark = ctx.getStringValue("remark");
        ManualBillingLocalServiceUtil.addManualBilling(subscriber.getSubscriberIndex(), "Debit", ctx.getUser().getUserId(), remark, charge, glCode);
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        return response;
    }
}
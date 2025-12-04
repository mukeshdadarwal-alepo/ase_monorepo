package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.billing.constants.BillingErrorKeys;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.model.Payments;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.crm.billing.service.PaymentsLocalServiceUtil;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.processor.AffiliateAllowedStateUtil;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.affiliate.AffiliateManageBalanceFacade;
import com.alepo.se.crm.subscriber.activity.processor.history.SubscriberOperationsHistoryUtil;
import com.alepo.se.crm.subscriber.activity.processor.utils.PostAmountHelper;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.processor.SubscriberUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.LocaleUtil;

import java.text.DecimalFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The ValidateAndDebitAffiliateBalance class extends RequestProcessorAbstract to provide
 * functionality for validating and debiting affiliate balances as part of request
 * processing.
 *
 * This class handles the specific business logic associated with affiliate transactions
 * within the system, ensuring that all operations are carried out in compliance with the
 * defined business rules.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateAndDebitAffiliateBalance extends RequestProcessorAbstract
{

    boolean paymentResponsible = true;
    SubscriberDetail subscriberDetail = null;


    /**
     * Constructor for ValidateAndDebitAffiliateBalance that initializes with a
     * configuration parameter. It sets up the necessary state for processing affiliate
     * balance debits.
     *
     * @param configurationParam The configuration parameter used to initialize the
     *            processor.
     * @throws AlepoCustomException If the initialization fails due to an invalid
     *             configuration.
     *
     * @AIGeneratedComment.
     */
    public ValidateAndDebitAffiliateBalance(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        if (StringUtils.isEmpty(configurationParam))
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_PRINTMESSAGE, "Invalid configuration parameter:" + configurationParam);
        }
    }


    /**
     * Processes a request using the provided DelegateContext and returns a response. This
     * method encapsulates the business logic for handling the request.
     *
     * @param ctx The DelegateContext containing all necessary data for processing the
     *            request.
     * @return The DelegateResponse with the outcome of the request processing.
     *
     * @AIGeneratedComment.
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
     * Debits the balance of an affiliate based on the context and updates the response
     * accordingly.
     *
     * @param ctx The DelegateContext containing affiliate information and the amount to
     *            debit.
     * @param response The initial DelegateResponse to be updated based on the debit
     *            operation.
     * @return The updated DelegateResponse after performing the debit operation.
     *
     * @AIGeneratedComment.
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
                logPayments(ctx, (int) affSubscriber.getSubscriberIndex(), postedAmount);
            }
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), e.getErrorKey(), e.getArgs());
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


    /**
     * Logs a credit entry for an affiliate based on the response received from a delegate
     * operation.
     *
     * @param ctx The DelegateContext containing the affiliate and operation context.
     * @param response The DelegateResponse containing the results of the operation to be
     *            logged.
     *
     * @AIGeneratedComment.
     */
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
                    Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(affiliate.getAffiliateName());
                    ctxNew.setValue("userPaymentBalance",
                            isAssociateAffiliateWithPlan ? subscriber.getUserPaymentBalance() : affiliate.getUserPaymentBalance());
                    ctxNew.setValue("affiliateIndex", ctx.getValue("affiliateIndex"));
                    ctxNew.setValue("subscriberId", affiliate.getAffiliateName());
                    ctxNew.setValue("Amount", ctx.getValue("amount"));
                    ctxNew.setValue("transactionType", "Debit");
                    ctxNew.setValue(Subscriber.class.getName(), subscriber);
                    ctxNew.setValue("operationComment", ctx.getValue("operationComment"));
                    String postAmountEventCode = PipelineOperationsConstants.POSTAMOUNTFORAFFILIATE.equalsIgnoreCase(ctx.getOperationCode())
                            ? PipelineOperationsConstants.POSTAMOUNTFORAFFILIATE
                            : PipelineOperationsConstants.POSTAMOUNT;
                    OperationsEvent operationsEvent = OperationsEventLocalServiceUtil.getOperationsEvent(postAmountEventCode);
                    SubscriberOperationsHistoryUtil.writeOperationsHistory(postAmountEventCode, operationsEvent, ctxNew);
                }
            }
            catch (Exception e)
            {
                logger_.error(e.getMessage());
            }
        }
    }


    /**
     * Logs payment transactions for a subscriber based on the provided context and
     * amount.
     *
     * @param ctx The DelegateContext with information about the current operation.
     * @param subscriberIndex The index of the subscriber for whom the payment is being
     *            logged.
     * @param amountToPost The amount of the payment to be logged.
     *
     * @AIGeneratedComment.
     */
    public void logPayments(DelegateContext ctx, int subscriberIndex, float amountToPost)
    {
        try
        {
            long pKey = CounterLocalServiceUtil.increment(Payments.class.getName());
            Payments payment = (Payments) UIHelper.getObject(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(Payments.class));
            payment.setUserIndex(subscriberIndex);
            payment.setAmount(amountToPost);
            payment.setPaymentInfo2(ctx.getStringValue("invoiceNumber"));
            payment.setPrimaryKey(pKey);
            payment = PaymentsLocalServiceUtil.postPayment(payment, ctx.getUser().getScreenName(),
                    GetterUtil.getString((String) ctx.getValue("description")), null, "Debit");
            ctx.setValue("payment", payment);
            logger_.debug("Payment logged for Affiliate: " + payment.toString());
        }
        catch (PortalException | SystemException | AlepoRollBackException | AlepoCustomException | ClassNotFoundException e)
        {
            logger_.error(e.getMessage());
        }
    }


    /**
     * Validates the request parameters contained within the DelegateContext. It ensures
     * all necessary parameters are present and correctly formatted.
     *
     * @param ctx The DelegateContext containing the request parameters to validate.
     * @throws AlepoRollBackException If any parameter is invalid, causing a rollback.
     * @throws PortalException If there is an issue specific to the portal's validation
     *             rules.
     * @throws SystemException If there is a system-level error during validation.
     *
     * @AIGeneratedComment.
     */
    private void validateRequestParameters(DelegateContext ctx) throws AlepoRollBackException, PortalException, SystemException
    {
        try
        {
            subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(GetterUtil.getLong(ctx.getValue("subscriberIndex") + ""));
            paymentResponsible = subscriberDetail.getPaymentResponsible();
        }
        catch (PortalException | SystemException e)
        {
            logger_.error(e.getMessage());
        }
        if (!ctx.containsKey("subscriberId"))
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "(subscriberId)");
        }
        if (!ctx.containsKey("reversePaymentNumber"))
        {
            validateAmountAndInvoiceNumber(ctx);
        }
        validateTransactionType(ctx);
        validatePaymentReversal(ctx);
        validatePaymentMethod(ctx);
        DelegateResponse response = SubscriberUtil.addSubscriberInContext(ctx);
        if (response.getStatusCode() != 0l)
        {
            throw new AlepoRollBackException(response);
        }
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        boolean isAffiliate = subscriber.getIsAffiliate();
        if (!paymentResponsible && !isAffiliate)
        {
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_PAYMENT_RESPONSIBLE_NOT_PERMITTED,
                    LanguageUtil.get(LocaleUtil.getDefault(), SubscriberActivityErrorKeys.KEY_PAYMENT_RESPONSIBLE_NOT_PERMITTED_MESSAGE));
            throw new AlepoRollBackException(response);
        }
        if (ctx.containsKey("invoiceNumber") && StringUtils.isNotBlank(ctx.getStringValue("invoiceNumber")))
        {
            Bills bills = BillsLocalServiceUtil.getBills(Long.parseLong(ctx.getStringValue("invoiceNumber")));
            int status = bills.getStatus();
            if (!ctx.containsKey("settleCancelledInvoice") && status == 0)
            {
                throw new AlepoRollBackException(BillingErrorKeys.KEY_PAYMENT_AGAINST_CANCEL_INVOICE);
            }
        }
    }


    private void validateAmountAndInvoiceNumber(DelegateContext ctx)
    {
        if (!ctx.containsKey("amount") && !ctx.containsKey("invoiceNumber"))
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "amount or invoiceNumber");
        }
        else if (ctx.containsKey("invoiceNumber") && ctx.containsKey("amount"))
        {
            throw new AlepoRollBackException(BillingErrorKeys.KEY_PASS_ONLY_AMOUNT_OR_INVOICENUMBER);
        }
        else if (ctx.containsKey("amount") && !NumberUtils.isNumber(ctx.getStringValue("amount")))
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_INVALID_VALUE, ctx.getStringValue("amount"), "amount");
        }
        else if (ctx.containsKey("invoiceNumber") && !NumberUtils.isDigits(ctx.getStringValue("invoiceNumber")))
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_INVALID_VALUE, ctx.getStringValue("invoiceNumber"), "invoiceNumber");
        }
    }


    private void validateTransactionType(DelegateContext ctx)
    {
        if (!ctx.containsKey("reversePaymentNumber") && StringUtils.isBlank(ctx.getStringValue("transactionType")))
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "transactionType");
        }
        else if (StringUtils.isNotBlank(ctx.getStringValue("transactionType")) && !ctx.getStringValue("transactionType").equalsIgnoreCase("Debit")
                && !ctx.getStringValue("transactionType").equalsIgnoreCase("Credit"))
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_INVALID_VALUE, ctx.getStringValue("transactionType"), "transactionType");
        }
    }


    private void validatePaymentReversal(DelegateContext ctx)
    {
        if (ctx.containsKey("reversePaymentNumber") && StringUtils.isNotBlank(ctx.getStringValue("reversePaymentNumber")))
        {
            validatePaymentReversalLimits(ctx);
            String paymentNumber = ctx.getStringValue("reversePaymentNumber");
            long reversePaymentNo = PostAmountHelper.getInstance().isPaymentAlreadyReversed(GetterUtil.getLong(paymentNumber));
            if (reversePaymentNo != 0)
            {
                throw new AlepoRollBackException(BillingErrorKeys.KEY_PAYMENT_ALREADY_REVERSED_AGAINST_PAYMENTNO, paymentNumber,
                        String.valueOf(reversePaymentNo));
            }
            ctx.setValue("transactionType", "Debit");
            if (!ctx.containsKey("operationComment") && !StringUtils.isNotBlank(ctx.getStringValue("operationComment")))
            {
                String message = LanguageUtil.get(LocaleUtil.getDefault(), BillingErrorKeys.KEY_PAYMENT_REVERSED_AGAINST_PAYMENTNO) + paymentNumber;
                if (ctx.containsKey("Comment") && StringUtils.isNotBlank("Comment"))
                {
                    message = message + '.' + " " + ctx.getStringValue("Comment");
                }
                ctx.setValue("operationComment", message);
                ctx.setValue("description", message);
            }
        }
    }


    private void validatePaymentMethod(DelegateContext ctx)
    {
        if (StringUtils.isBlank(ctx.getStringValue("paymentMethod")))
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "paymentMethod");
        }
        else
        {
            String paymentMethod = ctx.getStringValue("paymentMethod");
            if (!NumberUtils.isDigits(paymentMethod))
            {
                throw new AlepoRollBackException(BasicErrorCodes.KEY_INVALID_VALUE, paymentMethod, "paymentMethod");
            }
            Map<String, String> paymentMethodsMap = ConfUtil.getInstance().getKeyValues("paymentmethods", StringPool.BLANK);
            if (!paymentMethodsMap.containsKey(paymentMethod))
            {
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_PAYMENT_METHOD_DOES_NOT_EXIST, ctx.getStringValue("paymentMethod"));
            }
        }
        if (ctx.getStringValue("paymentMethod").equalsIgnoreCase("10") && ctx.containsKey("reversePaymentNumber"))
        {
            throw new AlepoRollBackException(BillingErrorKeys.KEY_PAYMENT_REVERSE_AGAINST_INVALID_PAYMENT_METHOD);
        }
    }


    private void validatePaymentReversalLimits(DelegateContext ctx) throws AlepoRollBackException
    {
        long subscriberIndex = GetterUtil.getLong(ctx.getValue("subscriberIndex"));
        Map<String, String> paymentReversalConfig = ConfUtil.getConfiguration("admin", "", "payment_reversal");
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        Date startDate = calendar.getTime();
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        calendar.set(Calendar.MILLISECOND, 999);
        Date endDate = calendar.getTime();
        DynamicQuery dynamicQuery = PaymentsLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex))
                .add(PropertyFactoryUtil.forName("createDate").ge(startDate)).add(PropertyFactoryUtil.forName("createDate").le(endDate))
                .add(PropertyFactoryUtil.forName("reversalPaymentNumber").ne(0L));
        List<Object> queryResults = PaymentsLocalServiceUtil.dynamicQuery(dynamicQuery);
        String customQuery = StringPool.BLANK;
        int paymentNumberIndex = Integer.parseInt(ctx.getStringValue("reversePaymentNumber"));
        customQuery = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_ACTIVITY.PAYMENTS.SELECT_CREATE_DATE_BY_PAYMENT_NUMBER");
        customQuery = customQuery.replace("${PAYMENT_NUMBER}", String.valueOf(paymentNumberIndex));
        List<Object> items = CustomQueryLocalServiceUtil.queryResultSet(customQuery, 0, 10000);
        for (Object obj : items)
        {
            Date originalPaymentDate = (Date) obj;
            int reversalWindowDays = Integer.parseInt(paymentReversalConfig.get("Reversal_Time_Window"));
            Calendar calendarReversal = Calendar.getInstance();
            calendarReversal.setTime(originalPaymentDate);
            calendarReversal.add(Calendar.DAY_OF_MONTH, reversalWindowDays);
            Date reversalEndDate = calendarReversal.getTime();
            Date currentDate = new Date();
            if (currentDate.after(reversalEndDate))
            {
                throw new AlepoRollBackException(BillingErrorKeys.KEY_PAYMENT_REVERSAL_TIME_WINDOW_RESTRICTION);
            }
        }
        if (queryResults.size() >= Integer.parseInt(paymentReversalConfig.get("Daily_Limit")))
        {
            throw new AlepoRollBackException(BillingErrorKeys.KEY_PAYMENT_REVERSAL_DAILY_COUNT_LIMIT);
        }
        float reversalAmount = GetterUtil.getFloat(ctx.getStringValue("Amount"), 0.0f);
        if (reversalAmount > Float.parseFloat(paymentReversalConfig.get("Per_Transaction_Limit")))
        {
            throw new AlepoRollBackException(BillingErrorKeys.KEY_PAYMENT_REVERSAL_PER_TRANSACTION_LIMIT);
        }
        float totalDailyReversalAmount = 0.0f;
        for (Object result : queryResults)
        {
            float amount = Math.abs(GetterUtil.getFloat(((Payments) result).getAmount(), 0.0f));
            totalDailyReversalAmount += amount;
        }
        totalDailyReversalAmount += reversalAmount;
        if (totalDailyReversalAmount > Float.parseFloat(paymentReversalConfig.get("Daily_Amount_Limit")))
        {
            throw new AlepoRollBackException(BillingErrorKeys.KEY_PAYMENT_REVERSAL_DAILY_AMOUNT_LIMIT);
        }
    }


    /**
     * Retrieves the affiliate information from the provided DelegateContext.
     *
     * @param ctx The DelegateContext containing the necessary data to locate the
     *            affiliate.
     * @return The Affiliates object representing the affiliate data, or null if not
     *         found.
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
